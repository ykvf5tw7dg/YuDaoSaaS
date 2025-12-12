package cn.iocoder.yudao.module.iot.gateway.protocol.mqtt.router;

import cn.hutool.core.util.StrUtil;
import cn.iocoder.yudao.module.iot.core.mq.message.IotDeviceMessage;
import cn.iocoder.yudao.module.iot.core.util.IotDeviceMessageUtils;
import cn.iocoder.yudao.module.iot.gateway.protocol.mqtt.manager.IotMqttConnectionManager;
import cn.iocoder.yudao.module.iot.gateway.service.device.message.IotDeviceMessageService;
import cn.iocoder.yudao.module.iot.gateway.util.IotMqttTopicUtils;
import io.netty.handler.codec.mqtt.MqttQoS;
import lombok.extern.slf4j.Slf4j;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Queue;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentLinkedQueue;

/**
 * IoT 网关 MQTT 协议：下行消息处理器
 * <p>
 * 专门处理下行消息的业务逻辑，包括：
 * 1. 消息编码
 * 2. 主题构建
 * 3. 消息发送
 *
 * @author 芋道源码
 */
@Slf4j
public class IotMqttDownstreamHandler {

    private final IotDeviceMessageService deviceMessageService;

    private final IotMqttConnectionManager connectionManager;
    
    /**
     * Modbus 轮询上下文 - 请求队列
     * 为每个设备维护一个请求队列（FIFO），用于按顺序匹配响应
     * key: deviceId
     * value: requestId 队列（按发送顺序）
     */
    private final Map<Long, Queue<String>> deviceRequestQueues = new ConcurrentHashMap<>();
    
    /**
     * Modbus 轮询上下文 - 请求详情
     * 记录每个请求的详细信息（属性标识符）
     * key: requestId
     * value: 属性标识符（propertyIdentifier）
     */
    private final Map<String, String> modbusPollingContext = new ConcurrentHashMap<>();
    
    /**
     * Modbus 轮询上下文 - 请求详情（扩展）
     * 记录每个请求的完整信息，用于精确匹配
     * key: requestId
     * value: 请求详情（包含寄存器地址、属性标识符、时间戳、轮询间隔、超时时间等）
     */
    private static class ModbusRequestInfo {
        private final String requestId;
        private final Long deviceId;
        private final String propertyIdentifier;
        private final Integer registerAddress;
        private final LocalDateTime timestamp;
        private final Integer pollingInterval; // 轮询间隔（秒）
        private final Integer timeoutSeconds; // 超时时间（秒），基于轮询间隔计算
        
        public ModbusRequestInfo(String requestId, Long deviceId, String propertyIdentifier, 
                                Integer registerAddress, LocalDateTime timestamp,
                                Integer pollingInterval, Integer timeoutSeconds) {
            this.requestId = requestId;
            this.deviceId = deviceId;
            this.propertyIdentifier = propertyIdentifier;
            this.registerAddress = registerAddress;
            this.timestamp = timestamp;
            this.pollingInterval = pollingInterval;
            this.timeoutSeconds = timeoutSeconds;
        }
        
        // Getters
        public String getRequestId() { return requestId; }
        public Long getDeviceId() { return deviceId; }
        public String getPropertyIdentifier() { return propertyIdentifier; }
        public Integer getRegisterAddress() { return registerAddress; }
        public LocalDateTime getTimestamp() { return timestamp; }
        public Integer getPollingInterval() { return pollingInterval; }
        public Integer getTimeoutSeconds() { return timeoutSeconds; }
    }
    
    /**
     * Modbus 轮询上下文 - 请求详情映射
     * key: requestId
     * value: 请求详情
     */
    private final Map<String, ModbusRequestInfo> modbusRequestInfoMap = new ConcurrentHashMap<>();
    
    /**
     * Modbus 轮询上下文 - 请求时间戳
     * 记录每个请求的发送时间，用于超时清理
     * key: requestId
     * value: 发送时间
     */
    private final Map<String, LocalDateTime> requestTimestamps = new ConcurrentHashMap<>();
    
    /**
     * 默认请求超时时间（秒）
     * 当消息中没有提供轮询间隔时，使用此默认超时时间
     * 超过此时间未匹配到响应的请求将被清理
     */
    private static final int DEFAULT_REQUEST_TIMEOUT_SECONDS = 30;
    
    /**
     * 超时时间系数
     * 超时时间 = 轮询间隔 * TIMEOUT_FACTOR
     * 设置为 1.5-2.0，给设备足够的处理时间
     * 例如：轮询间隔5秒，超时时间=5*1.8=9秒
     * 这样设备在下一个轮询周期到来之前有充足时间响应
     */
    private static final double TIMEOUT_FACTOR = 1.8;
    
    /**
     * 最小超时时间（秒）
     * 即使轮询间隔很小，超时时间也不能小于此值
     */
    private static final int MIN_TIMEOUT_SECONDS = 5;
    
    /**
     * 最大超时时间（秒）
     * 即使轮询间隔很大，超时时间也不能超过此值
     */
    private static final int MAX_TIMEOUT_SECONDS = 60;

    public IotMqttDownstreamHandler(IotDeviceMessageService deviceMessageService,
                                    IotMqttConnectionManager connectionManager) {
        this.deviceMessageService = deviceMessageService;
        this.connectionManager = connectionManager;
    }

    /**
     * 处理下行消息
     *
     * @param message 设备消息
     * @return 是否处理成功
     */
    public boolean handleDownstreamMessage(IotDeviceMessage message) {
        try {
            // 1. 基础校验
            if (message == null || message.getDeviceId() == null) {
                log.warn("[handleDownstreamMessage][消息或设备 ID 为空，忽略处理]");
                return false;
            }

            // 2. 检查设备是否在线
            if (connectionManager.isDeviceOffline(message.getDeviceId())) {
                log.warn("[handleDownstreamMessage][设备离线，无法发送消息，设备 ID：{}]", message.getDeviceId());
                return false;
            }

            // 3. 获取连接信息
            IotMqttConnectionManager.ConnectionInfo connectionInfo = connectionManager.getConnectionInfoByDeviceId(message.getDeviceId());
            if (connectionInfo == null) {
                log.warn("[handleDownstreamMessage][连接信息不存在，设备 ID：{}]", message.getDeviceId());
                return false;
            }

            // 4. 如果是 Modbus 轮询命令，保存上下文（属性标识符）
            if ("modbus.poll".equals(message.getMethod())) {
                saveModbusPollingContext(message);
            }

            // 5. 编码消息
            byte[] payload = deviceMessageService.encodeDeviceMessage(message, connectionInfo.getProductKey(),
                    connectionInfo.getDeviceName());
            if (payload == null || payload.length == 0) {
                log.warn("[handleDownstreamMessage][消息编码失败，设备 ID：{}]", message.getDeviceId());
                return false;
            }

            // 6. 发送消息到设备
            return sendMessageToDevice(message, connectionInfo, payload);
        } catch (Exception e) {
            if (message != null) {
                log.error("[handleDownstreamMessage][处理下行消息异常，设备 ID：{}，错误：{}]",
                        message.getDeviceId(), e.getMessage(), e);
            }
            return false;
        }
    }

    /**
     * 发送消息到设备
     *
     * @param message        设备消息
     * @param connectionInfo 连接信息
     * @param payload        消息负载
     * @return 是否发送成功
     */
    private boolean sendMessageToDevice(IotDeviceMessage message,
                                        IotMqttConnectionManager.ConnectionInfo connectionInfo,
                                        byte[] payload) {
        // 1. 构建主题
        String topic = buildDownstreamTopic(message, connectionInfo);
        if (StrUtil.isBlank(topic)) {
            log.warn("[sendMessageToDevice][主题构建失败，设备 ID：{}，方法：{}]",
                    message.getDeviceId(), message.getMethod());
            return false;
        }

        // 2. 发送消息
        boolean success = connectionManager.sendToDevice(message.getDeviceId(), topic, payload, MqttQoS.AT_LEAST_ONCE.value(), false);
        if (success) {
            log.debug("[sendMessageToDevice][消息发送成功，设备 ID：{}，主题：{}，方法：{}]",
                    message.getDeviceId(), topic, message.getMethod());
        } else {
            log.warn("[sendMessageToDevice][消息发送失败，设备 ID：{}，主题：{}，方法：{}]",
                    message.getDeviceId(), topic, message.getMethod());
        }
        return success;
    }

    /**
     * 构建下行消息主题
     *
     * @param message        设备消息
     * @param connectionInfo 连接信息
     * @return 主题
     */
    private String buildDownstreamTopic(IotDeviceMessage message,
                                        IotMqttConnectionManager.ConnectionInfo connectionInfo) {
        String method = message.getMethod();
        if (StrUtil.isBlank(method)) {
            return null;
        }

        // 使用工具类构建主题，支持回复消息处理
        boolean isReply = IotDeviceMessageUtils.isReplyMessage(message);
        return IotMqttTopicUtils.buildTopicByMethod(method, connectionInfo.getProductKey(),
                connectionInfo.getDeviceName(), isReply);
    }

    /**
     * 保存 Modbus 轮询上下文
     * <p>
     * 1. 将 requestId -> propertyIdentifier 保存到上下文
     * 2. 将 requestId 加入设备的请求队列（FIFO）
     * <p>
     * 支持多设备、多属性并发轮询，按顺序匹配响应
     *
     * @param message Modbus 轮询消息
     */
    private void saveModbusPollingContext(IotDeviceMessage message) {
        try {
            String requestId = message.getRequestId();
            Long deviceId = message.getDeviceId();
            
            if (requestId == null || deviceId == null) {
                log.warn("[saveModbusPollingContext][requestId 或 deviceId 为空] 设备: {}, requestId: {}", 
                        deviceId, requestId);
                return;
            }
            
            if (message.getParams() instanceof Map) {
                Map<String, Object> params = (Map<String, Object>) message.getParams();
                Object propertyIdentifier = params.get("propertyIdentifier");
                Object registerAddressObj = params.get("registerAddress");
                Object pollingIntervalObj = params.get("pollingInterval");
                
                if (propertyIdentifier != null) {
                    LocalDateTime now = LocalDateTime.now();
                    Integer registerAddress = registerAddressObj != null ? 
                            (registerAddressObj instanceof Integer ? (Integer) registerAddressObj : 
                             Integer.valueOf(registerAddressObj.toString())) : null;
                    
                    // 计算超时时间（基于轮询间隔）
                    Integer pollingInterval = pollingIntervalObj != null ? 
                            (pollingIntervalObj instanceof Integer ? (Integer) pollingIntervalObj : 
                             Integer.valueOf(pollingIntervalObj.toString())) : null;
                    Integer timeoutSeconds = calculateTimeoutSeconds(pollingInterval);
                    
                    // 1. 保存 requestId -> propertyIdentifier（兼容旧代码）
                    modbusPollingContext.put(requestId, propertyIdentifier.toString());
                    
                    // 2. 保存请求详情（包含寄存器地址、轮询间隔、超时时间）
                    ModbusRequestInfo requestInfo = new ModbusRequestInfo(
                            requestId, deviceId, propertyIdentifier.toString(), 
                            registerAddress, now, pollingInterval, timeoutSeconds);
                    modbusRequestInfoMap.put(requestId, requestInfo);
                    
                    // 3. 记录请求发送时间
                    requestTimestamps.put(requestId, now);
                    
                    // 4. 将 requestId 加入设备的请求队列（用于 FIFO 匹配，作为备选方案）
                    deviceRequestQueues.computeIfAbsent(deviceId, k -> new ConcurrentLinkedQueue<>())
                            .offer(requestId);
                    
                    log.debug("[saveModbusPollingContext][保存 Modbus 轮询上下文] requestId: {}, 设备: {}, 属性: {}, 寄存器地址: {}, 轮询间隔: {}秒, 超时时间: {}秒, 队列大小: {}",
                            requestId, deviceId, propertyIdentifier, registerAddress, 
                            pollingInterval, timeoutSeconds,
                            deviceRequestQueues.get(deviceId).size());
                }
            }
        } catch (Exception e) {
            log.error("[saveModbusPollingContext][保存上下文失败] 设备: {}, requestId: {}", 
                    message.getDeviceId(), message.getRequestId(), e);
        }
    }

    /**
     * 计算超时时间（基于轮询间隔）
     * <p>
     * 超时时间 = 轮询间隔 * TIMEOUT_FACTOR
     * 如果轮询间隔为空或无效，使用默认超时时间
     * 
     * @param pollingInterval 轮询间隔（秒），可为 null
     * @return 超时时间（秒）
     */
    private Integer calculateTimeoutSeconds(Integer pollingInterval) {
        if (pollingInterval == null || pollingInterval <= 0) {
            return DEFAULT_REQUEST_TIMEOUT_SECONDS;
        }
        
        // 计算超时时间：轮询间隔 * 系数
        int calculatedTimeout = (int) Math.round(pollingInterval * TIMEOUT_FACTOR);
        
        // 限制在最小值和最大值之间
        if (calculatedTimeout < MIN_TIMEOUT_SECONDS) {
            return MIN_TIMEOUT_SECONDS;
        } else if (calculatedTimeout > MAX_TIMEOUT_SECONDS) {
            return MAX_TIMEOUT_SECONDS;
        }
        
        return calculatedTimeout;
    }
    
    /**
     * 获取设备的 Modbus 请求上下文（FIFO 匹配 + 超时清理）
     * <p>
     * Modbus 设备通常按照请求顺序返回响应，因此使用 FIFO 队列匹配是最准确的方案。
     * <p>
     * 匹配策略：
     * 1. 从队列头部取出请求（FIFO）
     * 2. 如果请求超时，自动跳过并继续查找下一个有效请求
     * 3. 每个请求使用自己的超时时间（基于轮询间隔）
     * 4. 这样即使某个请求的响应丢失，也不会影响后续请求的匹配
     *
     * @param deviceId 设备 ID
     * @return 属性标识符，如果不存在则返回 null
     */
    public String pollModbusPollingContext(Long deviceId) {
        try {
            Queue<String> queue = deviceRequestQueues.get(deviceId);
            if (queue == null || queue.isEmpty()) {
                log.debug("[pollModbusPollingContext][设备请求队列为空] 设备: {}", deviceId);
                return null;
            }
            
            LocalDateTime now = LocalDateTime.now();
            int skippedCount = 0;
            String requestId;
            
            // FIFO 匹配：从队列头部取出请求，跳过超时请求
            while ((requestId = queue.poll()) != null) {
                ModbusRequestInfo requestInfo = modbusRequestInfoMap.get(requestId);
                LocalDateTime requestTime = requestTimestamps.get(requestId);
                
                // 获取该请求的超时时间（每个请求可能有不同的超时时间）
                int timeoutSeconds = requestInfo != null && requestInfo.getTimeoutSeconds() != null 
                        ? requestInfo.getTimeoutSeconds() 
                        : DEFAULT_REQUEST_TIMEOUT_SECONDS;
                
                // 检查请求是否超时
                if (requestTime != null && requestTime.plusSeconds(timeoutSeconds).isBefore(now)) {
                    // 请求已超时，清理并跳过
                    removeRequestContext(requestId);
                    skippedCount++;
                    if (requestInfo != null) {
                        log.warn("[pollModbusPollingContext][跳过超时请求] 设备: {}, requestId: {}, 属性: {}, 寄存器地址: {}, 发送时间: {}, 轮询间隔: {}秒, 超时时间: {}秒",
                                deviceId, requestId, requestInfo.getPropertyIdentifier(), 
                                requestInfo.getRegisterAddress(), requestTime, 
                                requestInfo.getPollingInterval(), timeoutSeconds);
                    } else {
                        log.warn("[pollModbusPollingContext][跳过超时请求] 设备: {}, requestId: {}, 发送时间: {}, 超时: {}秒",
                                deviceId, requestId, requestTime, timeoutSeconds);
                    }
                    continue;
                }
                
                // 找到有效请求，查找并返回属性标识符
                String propertyIdentifier = modbusPollingContext.remove(requestId);
                if (propertyIdentifier != null) {
                    removeRequestContext(requestId);
                    if (skippedCount > 0) {
                        log.warn("[pollModbusPollingContext][匹配请求（跳过了{}个超时请求）] 设备: {}, requestId: {}, 属性: {}, 剩余队列: {}",
                                skippedCount, deviceId, requestId, propertyIdentifier, queue.size());
                    } else {
                        log.debug("[pollModbusPollingContext][匹配请求] 设备: {}, requestId: {}, 属性: {}, 剩余队列: {}",
                                deviceId, requestId, propertyIdentifier, queue.size());
                    }
                    return propertyIdentifier;
                } else {
                    log.warn("[pollModbusPollingContext][请求上下文不存在] 设备: {}, requestId: {}", deviceId, requestId);
                }
            }
            
            // 队列已空或全部超时
            if (skippedCount > 0) {
                log.warn("[pollModbusPollingContext][队列已空，共跳过{}个超时请求] 设备: {}", skippedCount, deviceId);
            }
            
            // 如果队列为空，清理设备队列
            if (queue.isEmpty()) {
                deviceRequestQueues.remove(deviceId);
            }
            
            return null;
        } catch (Exception e) {
            log.error("[pollModbusPollingContext][获取上下文失败] 设备: {}", deviceId, e);
            return null;
        }
    }
    
    /**
     * 移除请求上下文（清理所有相关数据）
     */
    private void removeRequestContext(String requestId) {
        modbusPollingContext.remove(requestId);
        modbusRequestInfoMap.remove(requestId);
        requestTimestamps.remove(requestId);
    }

    /**
     * 清除设备的所有 Modbus 轮询上下文
     * <p>
     * 用于设备离线时清理残留的请求队列
     *
     * @param deviceId 设备 ID
     */
    public void clearDeviceContext(Long deviceId) {
        try {
            Queue<String> queue = deviceRequestQueues.remove(deviceId);
            if (queue != null) {
                // 清理队列中所有 requestId 对应的上下文、请求详情和时间戳
                queue.forEach(requestId -> {
                    removeRequestContext(requestId);
                });
                log.info("[clearDeviceContext][清除设备所有上下文] 设备: {}, 清除数量: {}", 
                        deviceId, queue.size());
            }
        } catch (Exception e) {
            log.error("[clearDeviceContext][清除上下文失败] 设备: {}", deviceId, e);
        }
    }
    
    /**
     * 定期清理所有超时请求（建议定时任务调用）
     * <p>
     * 遍历所有设备队列，清理超时的请求，防止内存泄漏
     *
     * @return 清理的请求数量
     */
    public int cleanupExpiredRequests() {
        int cleanedCount = 0;
        LocalDateTime now = LocalDateTime.now();
        
        try {
            // 遍历所有设备的请求队列
            for (Map.Entry<Long, Queue<String>> entry : deviceRequestQueues.entrySet()) {
                Long deviceId = entry.getKey();
                Queue<String> queue = entry.getValue();
                
                // 创建临时队列存放有效请求
                Queue<String> validQueue = new ConcurrentLinkedQueue<>();
                
                // 检查每个请求
                String requestId;
                while ((requestId = queue.poll()) != null) {
                    LocalDateTime requestTime = requestTimestamps.get(requestId);
                    ModbusRequestInfo requestInfo = modbusRequestInfoMap.get(requestId);
                    
                    // 获取该请求的超时时间（每个请求可能有不同的超时时间）
                    int timeoutSeconds = requestInfo != null && requestInfo.getTimeoutSeconds() != null 
                            ? requestInfo.getTimeoutSeconds() 
                            : DEFAULT_REQUEST_TIMEOUT_SECONDS;
                    
                    if (requestTime != null && requestTime.plusSeconds(timeoutSeconds).isBefore(now)) {
                        // 请求已超时，清理所有相关数据
                        removeRequestContext(requestId);
                        cleanedCount++;
                        log.warn("[cleanupExpiredRequests][清理超时请求] 设备: {}, requestId: {}, 发送时间: {}, 超时时间: {}秒",
                                deviceId, requestId, requestTime, timeoutSeconds);
                    } else {
                        // 请求未超时，保留
                        validQueue.offer(requestId);
                    }
                }
                
                // 替换队列（保留空队列，避免并发问题）
                deviceRequestQueues.put(deviceId, validQueue);
            }
            
            if (cleanedCount > 0) {
                log.info("[cleanupExpiredRequests][定期清理完成] 清理超时请求数: {}, 剩余设备队列数: {}, 剩余请求数: {}",
                        cleanedCount, deviceRequestQueues.size(), modbusPollingContext.size());
            }
        } catch (Exception e) {
            log.error("[cleanupExpiredRequests][定期清理异常]", e);
        }
        
        return cleanedCount;
    }

}
