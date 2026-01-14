package cn.iocoder.yudao.module.iot.gateway.protocol.tcp.router;

import cn.hutool.core.map.MapUtil;
import cn.iocoder.yudao.module.iot.core.biz.dto.IotDeviceRespDTO;
import cn.iocoder.yudao.module.iot.core.mq.message.IotDeviceMessage;
import cn.iocoder.yudao.module.iot.gateway.protocol.tcp.manager.IotTcpConnectionManager;
import cn.iocoder.yudao.module.iot.gateway.service.device.IotDeviceService;
import cn.iocoder.yudao.module.iot.gateway.service.device.message.IotDeviceMessageService;
import lombok.Data;
import lombok.RequiredArgsConstructor;
import lombok.experimental.Accessors;
import lombok.extern.slf4j.Slf4j;

import java.time.LocalDateTime;
import java.util.Map;
import java.util.Queue;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentLinkedQueue;

/**
 * IoT 网关 TCP 下行消息处理器
 *
 * @author 芋道源码
 */
@Slf4j
@RequiredArgsConstructor
public class IotTcpDownstreamHandler {

    private final IotDeviceMessageService deviceMessageService;

    private final IotDeviceService deviceService;

    private final IotTcpConnectionManager connectionManager;

    /**
     * 设备请求队列 Map
     * Key: 设备 ID
     * Value: 请求 ID 队列（FIFO）
     */
    private final Map<Long, Queue<String>> deviceRequestQueues = new ConcurrentHashMap<>();

    /**
     * 请求上下文 Map
     * Key: 请求 ID
     * Value: 请求上下文
     */
    private final Map<String, ModbusPollingContext> requestContexts = new ConcurrentHashMap<>();

    /**
     * 处理下行消息
     */
    public void handle(IotDeviceMessage message) {
        try {
            log.info("[handle][处理下行消息，设备 ID: {}，方法: {}，消息 ID: {}]",
                    message.getDeviceId(), message.getMethod(), message.getId());

            // 1.1 获取设备信息
            IotDeviceRespDTO deviceInfo = deviceService.getDeviceFromCache(message.getDeviceId());
            if (deviceInfo == null) {
                log.error("[handle][设备不存在，设备 ID: {}]", message.getDeviceId());
                return;
            }
            // 1.2 检查设备是否在线
            if (connectionManager.isDeviceOffline(message.getDeviceId())) {
                log.warn("[handle][设备不在线，设备 ID: {}]", message.getDeviceId());
                return;
            }

            // 2. 如果是 modbus.poll 方法，记录请求上下文
            if ("modbus.poll".equals(message.getMethod())) {
                saveModbusPollingContext(message);
            }

            // 3. 根据产品 Key 和设备名称编码消息并发送到设备
            byte[] bytes = deviceMessageService.encodeDeviceMessage(message, deviceInfo.getProductKey(),
                    deviceInfo.getDeviceName());
            boolean success = connectionManager.sendToDevice(message.getDeviceId(), bytes);
            if (success) {
                log.info("[handle][下行消息发送成功，设备 ID: {}，方法: {}，消息 ID: {}，数据长度: {} 字节]",
                        message.getDeviceId(), message.getMethod(), message.getId(), bytes.length);
            } else {
                log.error("[handle][下行消息发送失败，设备 ID: {}，方法: {}，消息 ID: {}]",
                        message.getDeviceId(), message.getMethod(), message.getId());
            }
        } catch (Exception e) {
            log.error("[handle][处理下行消息失败，设备 ID: {}，方法: {}，消息内容: {}]",
                    message.getDeviceId(), message.getMethod(), message, e);
        }
    }

    /**
     * 保存 Modbus 轮询请求上下文
     */
    @SuppressWarnings("unchecked")
    private void saveModbusPollingContext(IotDeviceMessage message) {
        try {
            Long deviceId = message.getDeviceId();
            String requestId = message.getRequestId();

            // 提取属性标识符
            if (!(message.getParams() instanceof Map)) {
                log.warn("[saveModbusPollingContext][参数格式错误] 设备: {}, requestId: {}", deviceId, requestId);
                return;
            }

            Map<String, Object> params = (Map<String, Object>) message.getParams();
            String propertyIdentifier = MapUtil.getStr(params, "propertyIdentifier");

            if (propertyIdentifier == null) {
                log.warn("[saveModbusPollingContext][缺少属性标识符] 设备: {}, requestId: {}", deviceId, requestId);
                return;
            }

            // 保存请求上下文
            ModbusPollingContext context = new ModbusPollingContext()
                    .setDeviceId(deviceId)
                    .setRequestId(requestId)
                    .setPropertyIdentifier(propertyIdentifier)
                    .setSendTime(LocalDateTime.now());

            requestContexts.put(requestId, context);

            // 添加到设备请求队列
            deviceRequestQueues.computeIfAbsent(deviceId, k -> new ConcurrentLinkedQueue<>()).offer(requestId);

            log.debug("[saveModbusPollingContext][保存请求上下文] 设备: {}, requestId: {}, 属性: {}, 队列长度: {}",
                    deviceId, requestId, propertyIdentifier, deviceRequestQueues.get(deviceId).size());

        } catch (Exception e) {
            log.error("[saveModbusPollingContext][保存上下文失败] 设备: {}, requestId: {}",
                    message.getDeviceId(), message.getRequestId(), e);
        }
    }

    /**
     * 从设备请求队列中获取属性标识符（FIFO）
     * 
     * @param deviceId 设备 ID
     * @return 属性标识符，如果队列为空则返回 null
     */
    public String pollModbusPollingContext(Long deviceId) {
        try {
            Queue<String> requestQueue = deviceRequestQueues.get(deviceId);
            if (requestQueue == null || requestQueue.isEmpty()) {
                log.debug("[pollModbusPollingContext][设备请求队列为空] 设备: {}", deviceId);
                return null;
            }

            // 从队列头部取出请求 ID（FIFO）
            String requestId = requestQueue.poll();
            if (requestId != null) {
                ModbusPollingContext context = requestContexts.remove(requestId);
                if (context != null) {
                    log.debug("[pollModbusPollingContext][匹配请求] 设备: {}, requestId: {}, 属性: {}, 剩余队列: {}",
                            deviceId, requestId, context.getPropertyIdentifier(), requestQueue.size());
                    return context.getPropertyIdentifier();
                } else {
                    log.warn("[pollModbusPollingContext][请求上下文不存在] 设备: {}, requestId: {}", deviceId, requestId);
                }
            }

            return null;
        } catch (Exception e) {
            log.error("[pollModbusPollingContext][获取上下文失败] 设备: {}", deviceId, e);
            return null;
        }
    }

    /**
     * 清理设备的所有请求上下文（设备离线时调用）
     */
    public void clearDeviceContext(Long deviceId) {
        try {
            Queue<String> requestQueue = deviceRequestQueues.remove(deviceId);
            if (requestQueue != null) {
                // 清理所有请求上下文
                requestQueue.forEach(requestContexts::remove);
                log.debug("[clearDeviceContext][清理设备上下文] 设备: {}, 清理请求数: {}", deviceId, requestQueue.size());
            }
        } catch (Exception e) {
            log.error("[clearDeviceContext][清理失败] 设备: {}", deviceId, e);
        }
    }

    /**
     * Modbus 轮询请求上下文
     */
    @Data
    @Accessors(chain = true)
    public static class ModbusPollingContext {
        /**
         * 设备 ID
         */
        private Long deviceId;

        /**
         * 请求 ID
         */
        private String requestId;

        /**
         * 属性标识符
         */
        private String propertyIdentifier;

        /**
         * 发送时间
         */
        private LocalDateTime sendTime;
    }

}