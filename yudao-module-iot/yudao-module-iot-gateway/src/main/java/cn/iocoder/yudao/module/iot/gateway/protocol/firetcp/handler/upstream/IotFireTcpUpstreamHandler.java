package cn.iocoder.yudao.module.iot.gateway.protocol.firetcp.handler.upstream;

import cn.hutool.core.util.HexUtil;
import cn.hutool.extra.spring.SpringUtil;
import cn.iocoder.yudao.module.iot.core.biz.dto.IotDeviceRespDTO;
import cn.iocoder.yudao.module.iot.core.enums.IotDeviceMessageMethodEnum;
import cn.iocoder.yudao.module.iot.core.mq.message.IotDeviceMessage;
import cn.iocoder.yudao.module.iot.gateway.protocol.firetcp.IotFireTcpConfig;
import cn.iocoder.yudao.module.iot.gateway.protocol.firetcp.IotFireTcpFrame;
import cn.iocoder.yudao.module.iot.gateway.protocol.firetcp.log.IotFireTcpMessageLogger;
import cn.iocoder.yudao.module.iot.gateway.protocol.firetcp.codec.IotFireContentCodecFactory;
import cn.iocoder.yudao.module.iot.gateway.protocol.firetcp.codec.IotFireTcpFrameCodec;
import cn.iocoder.yudao.module.iot.gateway.protocol.firetcp.enums.IotFireEventTypeEnum;
import cn.iocoder.yudao.module.iot.gateway.protocol.firetcp.manager.IotFireTcpConnectionManager;
import cn.iocoder.yudao.module.iot.gateway.service.device.IotDeviceService;
import cn.iocoder.yudao.module.iot.gateway.service.device.message.IotDeviceMessageService;
import io.vertx.core.Handler;
import io.vertx.core.buffer.Buffer;
import io.vertx.core.net.NetSocket;
import lombok.extern.slf4j.Slf4j;

import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

/**
 * IoT 消防 TCP 上行消息处理器
 * <p>
 * 处理消防边缘网关 TCP 连接的生命周期与帧分发：
 * 1. 连接建立时设置异常/关闭/消息处理器
 * 2. 按 {@link IotFireTcpFrame#getAction()} 路由到认证（0x01）/心跳（0x05）/事件上报（0x02）
 * 3. 认证通过后注册连接并上报上线，关闭时上报离线并清理连接
 *
 * @author eli
 */
@Slf4j
public class IotFireTcpUpstreamHandler implements Handler<NetSocket> {

    /**
     * 设备动作：认证
     */
    private static final byte ACTION_AUTH = 0x01;
    /**
     * 设备动作：事件上报
     */
    private static final byte ACTION_EVENT = 0x02;
    /**
     * 设备动作：心跳
     */
    private static final byte ACTION_HEARTBEAT = 0x05;

    private final String serverId;
    /**
     * 消防 TCP 协议配置
     */
    private final IotFireTcpConfig config;
    /**
     * 帧编解码器（仅用于 encode 下发/回复，encode 无状态可复用；decode 因含累加缓冲状态需每连接独立创建）
     */
    private final IotFireTcpFrameCodec frameCodec;
    /**
     * TCP 连接管理器
     */
    private final IotFireTcpConnectionManager connectionManager;

    private final IotDeviceMessageService deviceMessageService;
    private final IotDeviceService deviceService;

    public IotFireTcpUpstreamHandler(String serverId,
                                     IotFireTcpConfig config,
                                     IotFireTcpFrameCodec frameCodec,
                                     IotFireTcpConnectionManager connectionManager) {
        this.serverId = serverId;
        this.config = config;
        this.frameCodec = frameCodec;
        this.connectionManager = connectionManager;
        this.deviceMessageService = SpringUtil.getBean(IotDeviceMessageService.class);
        this.deviceService = SpringUtil.getBean(IotDeviceService.class);
    }

    @Override
    @SuppressWarnings("DuplicatedCode")
    public void handle(NetSocket socket) {
        String remoteAddress = String.valueOf(socket.remoteAddress());
        log.debug("[handle][设备连接，地址: {}]", remoteAddress);

        // 1. 设置异常和关闭处理器
        socket.exceptionHandler(ex -> {
            log.warn("[handle][连接异常，地址: {}]", remoteAddress, ex);
            socket.close();
        });
        socket.closeHandler(v -> {
            log.debug("[handle][连接关闭，地址: {}]", remoteAddress);
            cleanupConnection(socket);
        });

        // 2. 每连接独立解码器（decode 有内部累加缓冲状态，不能复用注入的 frameCodec 做 decode）
        IotFireTcpFrameCodec decoder = new IotFireTcpFrameCodec();
        Handler<Buffer> messageHandler = buffer -> {
            try {
                // 记录原始 TCP 字节（开关打开时）
                if (Boolean.TRUE.equals(config.getMessageLogEnabled())) {
                    IotFireTcpMessageLogger.logUpstream(remoteAddress,
                            HexUtil.encodeHexStr(buffer.getBytes()).toUpperCase(),
                            "设备发送的原始 TCP 数据（可能包含一个或多个完整协议帧）");
                }
                decoder.decode(buffer, frame -> processFrame(frame, socket));
            } catch (Exception e) {
                log.error("[handle][消息处理失败，地址: {}]", remoteAddress, e);
                socket.close();
            }
        };
        socket.handler(messageHandler);
    }

    /**
     * 处理解析出的协议帧，按动作分发
     *
     * @param frame  协议帧
     * @param socket 网络连接
     */
    private void processFrame(IotFireTcpFrame frame, NetSocket socket) {
        switch (frame.getAction()) {
            case ACTION_AUTH:
                handleAuth(frame, socket);
                break;
            case ACTION_HEARTBEAT:
                handleHeartbeat(frame, socket);
                break;
            case ACTION_EVENT:
                handleEvent(frame, socket);
                break;
            default:
                log.warn("[processFrame][未知的设备动作: {}]", frame.getAction());
        }
    }

    /**
     * 处理认证帧
     * <p>
     * body = 设备 MAC(6B) + 版本(1B)
     *
     * @param frame  协议帧
     * @param socket 网络连接
     */
    @SuppressWarnings("DuplicatedCode")
    private void handleAuth(IotFireTcpFrame frame, NetSocket socket) {
        // 记录认证请求帧（开关打开时）
        if (Boolean.TRUE.equals(config.getMessageLogEnabled())) {
            IotFireTcpMessageLogger.logUpstream(socket.remoteAddress().toString(),
                    HexUtil.encodeHexStr(frameCodec.encode(frame).getBytes()).toUpperCase(),
                    "设备认证请求：设备上报 MAC 地址和版本号，平台据此识别设备身份并注册连接");
        }
        // 1. 校验 body 长度：MAC(6B) + 版本(1B) = 7B
        byte[] body = frame.getBody();
        if (body == null || body.length < 7) {
            log.warn("[handleAuth][认证帧 body 长度不足，期望 >= 7，实际: {}，地址: {}]",
                    body == null ? 0 : body.length, socket.remoteAddress());
            return;
        }
        // 2. 解析 MAC（前 6 字节，转大写 hex 作为 deviceName）和版本
        String macHex = HexUtil.encodeHexStr(Arrays.copyOf(body, 6)).toUpperCase();
        int version = body[6] & 0xFF;
        // 3. 查询设备
        IotDeviceRespDTO device = deviceService.getDeviceFromCache(config.getProductKey(), macHex);
        if (device == null) {
            log.warn("[handleAuth][设备不存在，MAC: {}，地址: {}]", macHex, socket.remoteAddress());
            return;
        }
        // 4. 注册连接
        IotFireTcpConnectionManager.ConnectionInfo connectionInfo = new IotFireTcpConnectionManager.ConnectionInfo();
        connectionInfo.setDeviceId(device.getId());
        connectionInfo.setProductKey(device.getProductKey());
        connectionInfo.setDeviceName(macHex);
        connectionInfo.setMac(macHex);
        connectionInfo.setHostId(frame.getHostId());
        connectionInfo.setHostType(frame.getHostType());
        connectionInfo.setVersion(version);
        connectionManager.registerConnection(socket, device.getId(), connectionInfo);
        // 5. 发送上线消息
        deviceMessageService.sendDeviceMessage(IotDeviceMessage.buildStateUpdateOnline(),
                device.getProductKey(), device.getDeviceName(), serverId);
        // 6. 回复认证应答帧：时间戳(8B 大端) + 主机号(1B)
        long currentTime = System.currentTimeMillis();
        byte[] respBody = new byte[9];
        for (int i = 0; i < 8; i++) {
            respBody[i] = (byte) ((currentTime >> ((7 - i) * 8)) & 0xFF);
        }
        respBody[8] = (byte) (config.getDefaultHostNo() & 0xFF);
        IotFireTcpFrame ackFrame = IotFireTcpFrame.builder()
                .hostId(frame.getHostId())
                .hostType(frame.getHostType())
                .action(ACTION_AUTH)
                .body(respBody)
                .build();
        writeFrame(socket, ackFrame);
        if (Boolean.TRUE.equals(config.getMessageLogEnabled())) {
            IotFireTcpMessageLogger.logDownstream(socket.remoteAddress().toString(),
                    HexUtil.encodeHexStr(frameCodec.encode(ackFrame).getBytes()).toUpperCase(),
                    "平台认证应答：返回当前时间戳和主机号，设备据此同步时间");
        }
        log.info("[handleAuth][认证成功，设备 ID: {}，MAC: {}，版本: {}，地址: {}]",
                device.getId(), macHex, version, socket.remoteAddress());
    }

    /**
     * 处理心跳帧
     * <p>
     * 仅回复心跳应答，不发送任何总线消息
     *
     * @param frame  协议帧
     * @param socket 网络连接
     */
    private void handleHeartbeat(IotFireTcpFrame frame, NetSocket socket) {
        IotFireTcpFrame ackFrame = IotFireTcpFrame.builder()
                .hostId(frame.getHostId())
                .hostType(frame.getHostType())
                .action(ACTION_HEARTBEAT)
                .body(new byte[0])
                .build();
        if (Boolean.TRUE.equals(config.getMessageLogEnabled())) {
            IotFireTcpMessageLogger.logUpstream(socket.remoteAddress().toString(),
                    HexUtil.encodeHexStr(frameCodec.encode(frame).getBytes()).toUpperCase(),
                    "设备心跳保活：设备定期发送以维持 TCP 连接");
        }
        writeFrame(socket, ackFrame);
        if (Boolean.TRUE.equals(config.getMessageLogEnabled())) {
            IotFireTcpMessageLogger.logDownstream(socket.remoteAddress().toString(),
                    HexUtil.encodeHexStr(frameCodec.encode(ackFrame).getBytes()).toUpperCase(),
                    "平台心跳应答：确认连接存活");
        }
    }

    /**
     * 处理事件上报帧
     * <p>
     * body = 上报事件(2B) + 设备地址(2B) + 上报内容(剩余)
     *
     * @param frame  协议帧
     * @param socket 网络连接
     */
    @SuppressWarnings("DuplicatedCode")
    private void handleEvent(IotFireTcpFrame frame, NetSocket socket) {
        // 1. 校验已认证
        IotFireTcpConnectionManager.ConnectionInfo info = connectionManager.getConnectionInfo(socket);
        if (info == null) {
            log.warn("[handleEvent][设备未认证，拒绝处理事件，地址: {}]", socket.remoteAddress());
            return;
        }
        if (Boolean.TRUE.equals(config.getMessageLogEnabled())) {
            IotFireTcpMessageLogger.logUpstream(info.getDeviceName() + "(ID:" + info.getDeviceId() + ")",
                    HexUtil.encodeHexStr(frameCodec.encode(frame).getBytes()).toUpperCase(),
                    "设备事件上报：设备上报火警/故障/消音/复位等事件，平台解析后写入消息总线");
        }
        // 2. 校验 body 长度：事件类型(2B) + 设备地址(2B) = 4B
        byte[] body = frame.getBody();
        if (body == null || body.length < 4) {
            log.warn("[handleEvent][事件帧 body 长度不足，期望 >= 4，实际: {}，地址: {}]",
                    body == null ? 0 : body.length, socket.remoteAddress());
            return;
        }
        // 3. 事件类型 2B 大端
        short type = (short) (((body[0] & 0xFF) << 8) | (body[1] & 0xFF));
        IotFireEventTypeEnum eventType = IotFireEventTypeEnum.of(type);
        String eventTypeHex = HexUtil.encodeHexStr(new byte[]{body[0], body[1]}).toUpperCase();
        // 4. 设备地址 2B 大端
        String addrHex = HexUtil.encodeHexStr(new byte[]{body[2], body[3]}).toUpperCase();
        // 5. 上报内容（剩余字节）
        byte[] contentBytes = Arrays.copyOfRange(body, 4, body.length);
        // 6. 按主机类型解码内容
        Map<String, Object> content = IotFireContentCodecFactory.get(info.getHostType())
                .decodeUpstream(contentBytes, info.getHostType());
        // 7. 构造事件上报参数
        Map<String, Object> params = new HashMap<>();
        params.put("eventType", eventTypeHex);
        params.put("eventLabel", eventType == null ? null : eventType.getName());
        params.put("deviceAddress", addrHex);
        params.put("content", content);
        params.put("rawHex", HexUtil.encodeHexStr(body).toUpperCase());
        // 8. 发送事件上报消息到消息总线
        IotDeviceMessage message = IotDeviceMessage.requestOf(
                IotDeviceMessageMethodEnum.EVENT_POST.getMethod(), params);
        deviceMessageService.sendDeviceMessage(message, info.getProductKey(), info.getDeviceName(), serverId);
        // 9. 回复应答帧（动作 0x05，body 空，hostId/hostType 同请求帧）
        IotFireTcpFrame ackFrame = IotFireTcpFrame.builder()
                .hostId(frame.getHostId())
                .hostType(frame.getHostType())
                .action(ACTION_HEARTBEAT)
                .body(new byte[0])
                .build();
        writeFrame(socket, ackFrame);
        if (Boolean.TRUE.equals(config.getMessageLogEnabled())) {
            IotFireTcpMessageLogger.logDownstream(info.getDeviceName() + "(ID:" + info.getDeviceId() + ")",
                    HexUtil.encodeHexStr(frameCodec.encode(ackFrame).getBytes()).toUpperCase(),
                    "平台事件应答：确认事件已接收");
        }
    }

    /**
     * 清理连接：发送离线消息并注销连接
     *
     * @param socket 网络连接
     */
    private void cleanupConnection(NetSocket socket) {
        // 1. 发送离线消息
        IotFireTcpConnectionManager.ConnectionInfo info = connectionManager.getConnectionInfo(socket);
        if (info != null) {
            deviceMessageService.sendDeviceMessage(IotDeviceMessage.buildStateOffline(),
                    info.getProductKey(), info.getDeviceName(), serverId);
        }
        // 2. 注销连接
        connectionManager.unregisterConnection(socket);
    }

    /**
     * 写入帧到 Socket（复用注入的 frameCodec 做 encode，encode 无状态）
     *
     * @param socket 网络连接
     * @param frame  协议帧
     */
    private void writeFrame(NetSocket socket, IotFireTcpFrame frame) {
        socket.write(frameCodec.encode(frame));
    }

}
