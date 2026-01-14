package cn.iocoder.yudao.module.iot.gateway.protocol.tcp.router;

import cn.hutool.core.map.MapUtil;
import cn.hutool.core.util.BooleanUtil;
import cn.hutool.core.util.IdUtil;
import cn.hutool.core.util.StrUtil;
import cn.hutool.extra.spring.SpringUtil;
import cn.iocoder.yudao.framework.common.pojo.CommonResult;
import cn.iocoder.yudao.framework.common.util.json.JsonUtils;
import cn.iocoder.yudao.module.iot.core.biz.IotDeviceCommonApi;
import cn.iocoder.yudao.module.iot.core.biz.dto.IotDeviceAuthReqDTO;
import cn.iocoder.yudao.module.iot.core.biz.dto.IotDeviceRespDTO;
import cn.iocoder.yudao.module.iot.core.mq.message.IotDeviceMessage;
import cn.iocoder.yudao.module.iot.core.util.IotDeviceAuthUtils;
import cn.iocoder.yudao.module.iot.gateway.codec.hex.IotHexDeviceMessageCodec;
import cn.iocoder.yudao.module.iot.gateway.codec.tcp.IotTcpBinaryDeviceMessageCodec;
import cn.iocoder.yudao.module.iot.gateway.codec.tcp.IotTcpJsonDeviceMessageCodec;
import cn.iocoder.yudao.module.iot.gateway.protocol.tcp.IotTcpDownstreamSubscriber;
import cn.iocoder.yudao.module.iot.gateway.protocol.tcp.IotTcpUpstreamProtocol;
import cn.iocoder.yudao.module.iot.gateway.protocol.tcp.decoder.ModbusFrameDecoder;
import cn.iocoder.yudao.module.iot.gateway.protocol.tcp.manager.IotTcpConnectionManager;
import cn.iocoder.yudao.module.iot.gateway.service.device.IotDeviceService;
import cn.iocoder.yudao.module.iot.gateway.service.device.message.IotDeviceMessageService;
import io.vertx.core.Handler;
import io.vertx.core.buffer.Buffer;
import io.vertx.core.net.NetSocket;
import lombok.extern.slf4j.Slf4j;

/**
 * TCP 上行消息处理器
 *
 * @author 芋道源码
 */
@Slf4j
public class IotTcpUpstreamHandler implements Handler<NetSocket> {

    private static final String CODEC_TYPE_JSON = IotTcpJsonDeviceMessageCodec.TYPE;
    private static final String CODEC_TYPE_BINARY = IotTcpBinaryDeviceMessageCodec.TYPE;

    private static final String AUTH_METHOD = "auth";

    private final IotDeviceMessageService deviceMessageService;

    private final IotDeviceService deviceService;

    private final IotTcpConnectionManager connectionManager;

    private final IotDeviceCommonApi deviceApi;

    private final String serverId;

    public IotTcpUpstreamHandler(IotTcpUpstreamProtocol protocol,
                                 IotDeviceMessageService deviceMessageService,
                                 IotDeviceService deviceService,
                                 IotTcpConnectionManager connectionManager) {
        this.deviceMessageService = deviceMessageService;
        this.deviceService = deviceService;
        this.connectionManager = connectionManager;
        this.deviceApi = SpringUtil.getBean(IotDeviceCommonApi.class);
        this.serverId = protocol.getServerId();
    }

    @Override
    public void handle(NetSocket socket) {
        String clientId = IdUtil.simpleUUID();
        log.debug("[handle][设备连接，客户端 ID: {}，地址: {}]", clientId, socket.remoteAddress());

        // 创建帧解码器(处理粘包/拆包)
        ModbusFrameDecoder frameDecoder = new ModbusFrameDecoder();

        // 设置异常和关闭处理器
        socket.exceptionHandler(ex -> {
            log.warn("[handle][连接异常，客户端 ID: {}，地址: {}]", clientId, socket.remoteAddress());
            frameDecoder.reset();
            cleanupConnection(socket);
        });
        socket.closeHandler(v -> {
            log.debug("[handle][连接关闭，客户端 ID: {}，地址: {}]", clientId, socket.remoteAddress());
            frameDecoder.reset();
            cleanupConnection(socket);
        });

        // 设置消息处理器(集成帧解码器)
        socket.handler(buffer -> {
            try {
                // 解码完整帧
                java.util.List<Buffer> frames = frameDecoder.decode(buffer);

                // 处理每个完整帧
                for (Buffer frame : frames) {
                    processMessage(clientId, frame, socket);
                }

            } catch (Exception e) {
                log.error("[handle][消息处理失败，断开连接，客户端 ID: {}，地址: {}，错误: {}]",
                        clientId, socket.remoteAddress(), e.getMessage());
                frameDecoder.reset();
                cleanupConnection(socket);
                socket.close();
            }
        });
    }

    /**
     * 处理消息
     *
     * @param clientId 客户端 ID
     * @param buffer   消息
     * @param socket   网络连接
     * @throws Exception 消息解码失败时抛出异常
     */
    private void processMessage(String clientId, Buffer buffer, NetSocket socket) throws Exception {
        // 1. 基础检查
        if (buffer == null || buffer.length() == 0) {
            return;
        }

        // 2. 获取消息格式类型
        String codecType = getMessageCodecType(buffer, socket);

        // 3. 解码消息
        IotDeviceMessage message;
        try {
            message = deviceMessageService.decodeDeviceMessage(buffer.getBytes(), codecType);
            if (message == null) {
                throw new Exception("解码后消息为空");
            }
        } catch (Exception e) {
            // 消息格式错误时抛出异常，由上层处理连接断开
            throw new Exception("消息解码失败: " + e.getMessage(), e);
        }

        // 4. 根据消息类型路由处理
        try {
            String method = message.getMethod();

            if (AUTH_METHOD.equals(method)) {
                // 标准认证请求(JSON/Binary)
                handleAuthenticationRequest(clientId, message, codecType, socket);
            } else if ("device.register".equals(method)) {
                // Modbus 设备注册(首包认证)
                handleModbusDeviceRegistration(clientId, message, socket);
            } else if ("thing.state.update".equals(method)) {
                // 心跳消息
                handleHeartbeat(clientId, message, socket);
            } else {
                // 业务消息
                handleBusinessRequest(clientId, message, codecType, socket);
            }
        } catch (Exception e) {
            log.error("[processMessage][处理消息失败，客户端 ID: {}，消息方法: {}]",
                    clientId, message.getMethod(), e);
            // 发送错误响应，避免客户端一直等待
            try {
                sendErrorResponse(socket, message.getRequestId(), "消息处理失败", codecType);
            } catch (Exception responseEx) {
                log.error("[processMessage][发送错误响应失败，客户端 ID: {}]", clientId, responseEx);
            }
        }
    }

    /**
     * 处理认证请求
     *
     * @param clientId  客户端 ID
     * @param message   消息信息
     * @param codecType 消息编解码类型
     * @param socket    网络连接
     */
    private void handleAuthenticationRequest(String clientId, IotDeviceMessage message, String codecType,
                                             NetSocket socket) {
        try {
            // 1.1 解析认证参数
            IotDeviceAuthReqDTO authParams = parseAuthParams(message.getParams());
            if (authParams == null) {
                log.warn("[handleAuthenticationRequest][认证参数解析失败，客户端 ID: {}]", clientId);
                sendErrorResponse(socket, message.getRequestId(), "认证参数不完整", codecType);
                return;
            }
            // 1.2 执行认证
            if (!validateDeviceAuth(authParams)) {
                log.warn("[handleAuthenticationRequest][认证失败，客户端 ID: {}，username: {}]",
                        clientId, authParams.getUsername());
                sendErrorResponse(socket, message.getRequestId(), "认证失败", codecType);
                return;
            }

            // 2.1 解析设备信息
            IotDeviceAuthUtils.DeviceInfo deviceInfo = IotDeviceAuthUtils.parseUsername(authParams.getUsername());
            if (deviceInfo == null) {
                sendErrorResponse(socket, message.getRequestId(), "解析设备信息失败", codecType);
                return;
            }
            // 2.2 获取设备信息
            IotDeviceRespDTO device = deviceService.getDeviceFromCache(deviceInfo.getProductKey(),
                    deviceInfo.getDeviceName());
            if (device == null) {
                sendErrorResponse(socket, message.getRequestId(), "设备不存在", codecType);
                return;
            }

            // 3.1 注册连接
            registerConnection(socket, device, clientId, codecType);
            // 3.2 发送上线消息
            sendOnlineMessage(device);
            // 3.3 发送成功响应
            sendSuccessResponse(socket, message.getRequestId(), "认证成功", codecType);
            log.info("[handleAuthenticationRequest][认证成功，设备 ID: {}，设备名: {}]",
                    device.getId(), device.getDeviceName());
        } catch (Exception e) {
            log.error("[handleAuthenticationRequest][认证处理异常，客户端 ID: {}]", clientId, e);
            sendErrorResponse(socket, message.getRequestId(), "认证处理异常", codecType);
        }
    }

    /**
     * 处理业务请求
     *
     * @param clientId  客户端 ID
     * @param message   消息信息
     * @param codecType 消息编解码类型
     * @param socket    网络连接
     */
    private void handleBusinessRequest(String clientId, IotDeviceMessage message, String codecType, NetSocket socket) {
        try {
            // 1. 检查认证状态
            if (connectionManager.isNotAuthenticated(socket)) {
                log.warn("[handleBusinessRequest][设备未认证，客户端 ID: {}]", clientId);
                sendErrorResponse(socket, message.getRequestId(), "请先进行认证", codecType);
                return;
            }

            // 2. 获取认证信息
            IotTcpConnectionManager.ConnectionInfo connectionInfo = connectionManager.getConnectionInfo(socket);

            // 3. 如果是 HEX 响应，转换为标准属性上报
            if ("hex.response".equals(message.getMethod())) {
                Long deviceId = message.getDeviceId();
                if (deviceId == null && connectionInfo != null) {
                    // 通过连接信息获取设备ID
                    deviceId = connectionInfo.getDeviceId();
                    message.setDeviceId(deviceId);
                }

                if (deviceId != null) {
                    message = convertHexResponseToPropertyPost(message, deviceId);
                } else {
                    log.warn("[handleBusinessRequest][无法获取 deviceId，跳过 HEX 响应转换] 客户端 ID: {}", clientId);
                }
            }

            // 4. 发送消息到消息总线
            deviceMessageService.sendDeviceMessage(message, connectionInfo.getProductKey(),
                    connectionInfo.getDeviceName(), serverId);
            log.info("[handleBusinessRequest][发送消息到消息总线，客户端 ID: {}，消息: {}",
                    clientId, message.toString());
        } catch (Exception e) {
            log.error("[handleBusinessRequest][业务请求处理异常，客户端 ID: {}]", clientId, e);
        }
    }

    /**
     * 将 HEX 响应转换为标准的属性上报消息
     * <p>
     * 支持两种协议:
     * - Modbus RTU: 使用 FIFO 队列匹配属性
     * - Modbus TCP: 使用事务ID匹配属性
     *
     * @param hexMessage HEX 响应消息
     * @param deviceId   设备 ID
     * @return 标准属性上报消息
     */
    @SuppressWarnings("unchecked")
    private IotDeviceMessage convertHexResponseToPropertyPost(IotDeviceMessage hexMessage, Long deviceId) {
        try {
            // 1. 提取 HEX 响应中的值
            if (!(hexMessage.getParams() instanceof java.util.Map)) {
                log.warn("[convertHexResponseToPropertyPost][参数格式错误] 设备: {}", deviceId);
                return hexMessage;
            }

            java.util.Map<String, Object> hexParams = (java.util.Map<String, Object>) hexMessage.getParams();
            Object value = hexParams.get("value");
            if (value == null) {
                log.warn("[convertHexResponseToPropertyPost][值为空] 设备: {}", deviceId);
                return hexMessage;
            }

            // 2. 获取下行处理器
            IotTcpDownstreamSubscriber downstreamSubscriber = SpringUtil.getBean(IotTcpDownstreamSubscriber.class);
            String propertyIdentifier = null;

            // 3. 根据协议类型选择匹配方式
            String protocolType = (String) hexParams.get("protocolType");
            
            if ("TCP".equals(protocolType)) {
                // 3.1 Modbus TCP: 使用事务ID匹配
                Integer transactionId = (Integer) hexParams.get("transactionId");
                if (transactionId != null) {
                    try {
                        // 从轮询服务获取 requestId（动态获取 Bean，避免编译时依赖）
                        Object pollingService = SpringUtil.getBean("iotDevicePollingServiceImpl");
                        if (pollingService != null) {
                            // 使用反射调用方法
                            java.lang.reflect.Method method = pollingService.getClass()
                                    .getMethod("getRequestIdByTransactionId", Long.class, int.class);
                            String requestId = (String) method.invoke(pollingService, deviceId, transactionId);
                            
                            if (requestId != null) {
                                // 根据 requestId 查找属性标识符
                                propertyIdentifier = downstreamSubscriber.getDownstreamHandler().pollModbusPollingContext(deviceId);
                                log.debug("[convertHexResponseToPropertyPost][Modbus TCP 匹配] 设备: {}, 事务ID: {}, requestId: {}, 属性: {}",
                                        deviceId, transactionId, requestId, propertyIdentifier);
                            } else {
                                log.warn("[convertHexResponseToPropertyPost][未找到事务ID映射] 设备: {}, 事务ID: {}", 
                                        deviceId, transactionId);
                            }
                        }
                    } catch (Exception e) {
                        log.error("[convertHexResponseToPropertyPost][调用轮询服务失败] 设备: {}, 事务ID: {}", 
                                deviceId, transactionId, e);
                    }
                } else {
                    log.warn("[convertHexResponseToPropertyPost][TCP响应缺少事务ID] 设备: {}", deviceId);
                }
            } else {
                // 3.2 Modbus RTU: 使用 FIFO 队列匹配（现有逻辑）
                propertyIdentifier = downstreamSubscriber.getDownstreamHandler().pollModbusPollingContext(deviceId);
                log.debug("[convertHexResponseToPropertyPost][Modbus RTU 匹配] 设备: {}, 属性: {}", 
                        deviceId, propertyIdentifier);
            }

            // 4. 如果队列为空，尝试从 params 中获取属性标识符（主动上报模式）
            if (propertyIdentifier == null) {
                Object propertyIdentifierObj = hexParams.get("propertyIdentifier");
                if (propertyIdentifierObj != null) {
                    propertyIdentifier = propertyIdentifierObj.toString();
                    log.debug("[convertHexResponseToPropertyPost][主动上报模式] 设备: {}, 属性: {}", deviceId, propertyIdentifier);
                } else {
                    log.warn("[convertHexResponseToPropertyPost][无法确定属性标识符] 设备: {}, 协议: {}, 请求队列为空且未携带 propertyIdentifier", 
                            deviceId, protocolType);
                    return hexMessage;
                }
            }

            // 5. 构建标准属性上报消息
            java.util.Map<String, Object> propertyParams = new java.util.HashMap<>();
            propertyParams.put(propertyIdentifier, value);

            IotDeviceMessage propertyMessage = IotDeviceMessage.requestOf("thing.property.post", propertyParams);
            propertyMessage.setId(hexMessage.getId())
                    .setDeviceId(hexMessage.getDeviceId())
                    .setTenantId(hexMessage.getTenantId())
                    .setReportTime(hexMessage.getReportTime());

            log.info("[convertHexResponseToPropertyPost][HEX 响应转换成功] 设备: {}, 协议: {}, 属性: {}, 值: {}",
                    deviceId, protocolType, propertyIdentifier, value);

            return propertyMessage;
        } catch (Exception e) {
            log.error("[convertHexResponseToPropertyPost][转换失败] 设备: {}", deviceId, e);
            return hexMessage;
        }
    }

    /**
     * 获取消息编解码类型
     *
     * @param buffer 消息
     * @param socket 网络连接
     * @return 消息编解码类型
     */
    private String getMessageCodecType(Buffer buffer, NetSocket socket) {
        // 1. 如果已认证,优先使用缓存的编解码类型
        IotTcpConnectionManager.ConnectionInfo connectionInfo = connectionManager.getConnectionInfo(socket);
        if (connectionInfo != null && connectionInfo.isAuthenticated() &&
                StrUtil.isNotBlank(connectionInfo.getCodecType())) {
            return connectionInfo.getCodecType();
        }

        // 2. 未认证时检测消息格式类型
        byte[] bytes = buffer.getBytes();
        
        // 2.1 优先检测 HEX 格式 (Modbus 设备)
        // HEX 格式特征: 纯十六进制字符 (0-9, a-f, A-F)
        if (isHexFormat(bytes)) {
            return IotHexDeviceMessageCodec.TYPE;
        }
        
        // 2.2 检测 Binary 格式
        if (IotTcpBinaryDeviceMessageCodec.isBinaryFormatQuick(bytes)) {
            return CODEC_TYPE_BINARY;
        }
        
        // 2.3 默认使用 JSON 格式
        return CODEC_TYPE_JSON;
    }
    
    /**
     * 判断是否为 HEX 格式
     * 
     * @param bytes 数据
     * @return 是否为 HEX 格式
     */
    private boolean isHexFormat(byte[] bytes) {
        if (bytes == null || bytes.length == 0) {
            return false;
        }
        
        // 转换为字符串
        String str = new String(bytes, java.nio.charset.StandardCharsets.UTF_8).trim();
        
        // 检查是否全部为十六进制字符
        // HEX 格式: 只包含 0-9, a-f, A-F
        return str.matches("^[0-9A-Fa-f]+$") && str.length() >= 10;
    }

    /**
     * 注册连接信息
     *
     * @param socket    网络连接
     * @param device    设备
     * @param clientId  客户端 ID
     * @param codecType 消息编解码类型
     */
    private void registerConnection(NetSocket socket, IotDeviceRespDTO device,
                                    String clientId, String codecType) {
        IotTcpConnectionManager.ConnectionInfo connectionInfo = new IotTcpConnectionManager.ConnectionInfo()
                .setDeviceId(device.getId())
                .setProductKey(device.getProductKey())
                .setDeviceName(device.getDeviceName())
                .setClientId(clientId)
                .setCodecType(codecType)
                .setAuthenticated(true);
        // 注册连接
        connectionManager.registerConnection(socket, device.getId(), connectionInfo);
    }

    /**
     * 发送设备上线消息
     *
     * @param device 设备信息
     */
    private void sendOnlineMessage(IotDeviceRespDTO device) {
        try {
            IotDeviceMessage onlineMessage = IotDeviceMessage.buildStateUpdateOnline();
            deviceMessageService.sendDeviceMessage(onlineMessage, device.getProductKey(),
                    device.getDeviceName(), serverId);
        } catch (Exception e) {
            log.error("[sendOnlineMessage][发送上线消息失败，设备: {}]", device.getDeviceName(), e);
        }
    }

    /**
     * 清理连接
     *
     * @param socket 网络连接
     */
    private void cleanupConnection(NetSocket socket) {
        try {
            // 1. 发送离线消息（如果已认证）
            IotTcpConnectionManager.ConnectionInfo connectionInfo = connectionManager.getConnectionInfo(socket);
            if (connectionInfo != null) {
                IotDeviceMessage offlineMessage = IotDeviceMessage.buildStateOffline();
                deviceMessageService.sendDeviceMessage(offlineMessage, connectionInfo.getProductKey(),
                        connectionInfo.getDeviceName(), serverId);

                // 清理设备的 Modbus 请求队列
                try {
                    IotTcpDownstreamSubscriber downstreamSubscriber = SpringUtil.getBean(IotTcpDownstreamSubscriber.class);
                    downstreamSubscriber.getDownstreamHandler().clearDeviceContext(connectionInfo.getDeviceId());
                } catch (Exception e) {
                    log.error("[cleanupConnection][清理设备请求队列失败，设备 ID: {}]", connectionInfo.getDeviceId(), e);
                }
            }

            // 2. 注销连接
            connectionManager.unregisterConnection(socket);
        } catch (Exception e) {
            log.error("[cleanupConnection][清理连接失败]", e);
        }
    }

    /**
     * 发送响应消息
     *
     * @param socket    网络连接
     * @param success   是否成功
     * @param message   消息
     * @param requestId 请求 ID
     * @param codecType 消息编解码类型
     */
    private void sendResponse(NetSocket socket, boolean success, String message, String requestId, String codecType) {
        try {
            Object responseData = MapUtil.builder()
                    .put("success", success)
                    .put("message", message)
                    .build();

            int code = success ? 0 : 401;
            IotDeviceMessage responseMessage = IotDeviceMessage.replyOf(requestId, AUTH_METHOD, responseData,
                    code, message);

            byte[] encodedData = deviceMessageService.encodeDeviceMessage(responseMessage, codecType);
            socket.write(Buffer.buffer(encodedData));

        } catch (Exception e) {
            log.error("[sendResponse][发送响应失败，requestId: {}]", requestId, e);
        }
    }

    /**
     * 验证设备认证信息
     *
     * @param authParams 认证参数
     * @return 是否认证成功
     */
    private boolean validateDeviceAuth(IotDeviceAuthReqDTO authParams) {
        try {
            CommonResult<Boolean> result = deviceApi.authDevice(new IotDeviceAuthReqDTO()
                    .setClientId(authParams.getClientId()).setUsername(authParams.getUsername())
                    .setPassword(authParams.getPassword()));
            result.checkError();
            return BooleanUtil.isTrue(result.getData());
        } catch (Exception e) {
            log.error("[validateDeviceAuth][设备认证异常，username: {}]", authParams.getUsername(), e);
            return false;
        }
    }

    /**
     * 发送错误响应
     *
     * @param socket       网络连接
     * @param requestId    请求 ID
     * @param errorMessage 错误消息
     * @param codecType    消息编解码类型
     */
    private void sendErrorResponse(NetSocket socket, String requestId, String errorMessage, String codecType) {
        sendResponse(socket, false, errorMessage, requestId, codecType);
    }

    /**
     * 发送成功响应
     *
     * @param socket    网络连接
     * @param requestId 请求 ID
     * @param message   消息
     * @param codecType 消息编解码类型
     */
    @SuppressWarnings("SameParameterValue")
    private void sendSuccessResponse(NetSocket socket, String requestId, String message, String codecType) {
        sendResponse(socket, true, message, requestId, codecType);
    }

    /**
     * 解析认证参数
     *
     * @param params 参数对象（通常为 Map 类型）
     * @return 认证参数 DTO，解析失败时返回 null
     */
    @SuppressWarnings("unchecked")
    private IotDeviceAuthReqDTO parseAuthParams(Object params) {
        if (params == null) {
            return null;
        }

        try {
            // 参数默认为 Map 类型，直接转换
            if (params instanceof java.util.Map) {
                java.util.Map<String, Object> paramMap = (java.util.Map<String, Object>) params;
                return new IotDeviceAuthReqDTO()
                        .setClientId(MapUtil.getStr(paramMap, "clientId"))
                        .setUsername(MapUtil.getStr(paramMap, "username"))
                        .setPassword(MapUtil.getStr(paramMap, "password"));
            }

            // 如果已经是目标类型，直接返回
            if (params instanceof IotDeviceAuthReqDTO) {
                return (IotDeviceAuthReqDTO) params;
            }

            // 其他情况尝试 JSON 转换
            String jsonStr = JsonUtils.toJsonString(params);
            return JsonUtils.parseObject(jsonStr, IotDeviceAuthReqDTO.class);
        } catch (Exception e) {
            log.error("[parseAuthParams][解析认证参数({})失败]", params, e);
            return null;
        }
    }

    /**
     * 处理 Modbus 设备注册(首包认证)
     *
     * @param clientId 客户端 ID
     * @param message  消息信息
     * @param socket   网络连接
     */
    @SuppressWarnings("unchecked")
    private void handleModbusDeviceRegistration(String clientId, IotDeviceMessage message, NetSocket socket) {
        try {
            // 1. 提取设备密码
            if (!(message.getParams() instanceof java.util.Map)) {
                log.warn("[handleModbusDeviceRegistration][参数格式错误,客户端 ID: {}]", clientId);
                socket.close();
                return;
            }

            java.util.Map<String, Object> params = (java.util.Map<String, Object>) message.getParams();
            String password = MapUtil.getStr(params, "password");

            if (StrUtil.isBlank(password)) {
                log.warn("[handleModbusDeviceRegistration][设备密码为空,客户端 ID: {}]", clientId);
                socket.close();
                return;
            }

            // 2. 通过密码查询设备
            IotDeviceRespDTO device = deviceService.getDeviceByPassword(password);
            if (device == null) {
                log.warn("[handleModbusDeviceRegistration][设备不存在,密码: {}, 客户端 ID: {}]", password, clientId);
                socket.close();
                return;
            }

            // 3. 注册连接
            registerConnection(socket, device, clientId, IotHexDeviceMessageCodec.TYPE);

            // 4. 发送设备上线消息
            sendOnlineMessage(device);

            log.info("[handleModbusDeviceRegistration][Modbus 设备认证成功,设备: {}, 客户端 ID: {}]",
                    device.getDeviceName(), clientId);

        } catch (Exception e) {
            log.error("[handleModbusDeviceRegistration][Modbus 设备认证异常,客户端 ID: {}]", clientId, e);
            socket.close();
        }
    }

    /**
     * 处理心跳消息
     * 支持两种模式:
     * 1. 新格式: 心跳包包含 ProductKey:DeviceName,验证设备身份
     * 2. 旧格式: 心跳包只包含 ProductKey,仅更新时间戳(兼容模式)
     *
     * @param clientId 客户端 ID
     * @param message  消息信息
     * @param socket   网络连接
     */
    @SuppressWarnings("unchecked")
    private void handleHeartbeat(String clientId, IotDeviceMessage message, NetSocket socket) {
        try {
            // 1. 获取连接信息
            IotTcpConnectionManager.ConnectionInfo info = connectionManager.getConnectionInfo(socket);
            if (info == null || !info.isAuthenticated()) {
                log.warn("[handleHeartbeat][设备未认证,忽略心跳,客户端 ID: {}]", clientId);
                return;
            }

            // 2. 验证心跳包中的设备标识(如果提供)
            if (message.getParams() instanceof java.util.Map) {
                java.util.Map<String, Object> params = (java.util.Map<String, Object>) message.getParams();
                String heartbeatProductKey = (String) params.get("productKey");
                String heartbeatDeviceName = (String) params.get("deviceName");

                // 2.1 如果心跳包包含 deviceName,验证是否匹配
                if (StrUtil.isNotBlank(heartbeatDeviceName)) {
                    if (!info.getProductKey().equals(heartbeatProductKey) || 
                        !info.getDeviceName().equals(heartbeatDeviceName)) {
                        log.warn("[handleHeartbeat][心跳设备标识不匹配,客户端 ID: {},心跳: {}:{},连接: {}:{}]",
                                clientId, heartbeatProductKey, heartbeatDeviceName,
                                info.getProductKey(), info.getDeviceName());
                        return;
                    }
                    log.debug("[handleHeartbeat][收到心跳,客户端 ID: {},设备标识: {}:{}]",
                            clientId, info.getProductKey(), info.getDeviceName());
                } else {
                    // 2.2 兼容旧格式: 只验证 productKey
                    if (StrUtil.isNotBlank(heartbeatProductKey) && 
                        !info.getProductKey().equals(heartbeatProductKey)) {
                        log.warn("[handleHeartbeat][心跳ProductKey不匹配,客户端 ID: {},心跳: {},连接: {}]",
                                clientId, heartbeatProductKey, info.getProductKey());
                        return;
                    }
                    log.debug("[handleHeartbeat][收到心跳(旧格式),客户端 ID: {},设备标识: {}:{}]",
                            clientId, info.getProductKey(), info.getDeviceName());
                }
            }

            // 3. 更新心跳时间戳
            connectionManager.updateHeartbeat(socket);

        } catch (Exception e) {
            log.error("[handleHeartbeat][心跳处理异常,客户端 ID: {}]", clientId, e);
        }
    }

}