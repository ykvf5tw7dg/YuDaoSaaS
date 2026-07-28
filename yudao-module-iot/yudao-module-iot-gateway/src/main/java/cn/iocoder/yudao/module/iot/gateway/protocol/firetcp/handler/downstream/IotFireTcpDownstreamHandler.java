package cn.iocoder.yudao.module.iot.gateway.protocol.firetcp.handler.downstream;

import cn.hutool.core.util.HexUtil;
import cn.iocoder.yudao.module.iot.core.enums.IotDeviceMessageMethodEnum;
import cn.iocoder.yudao.module.iot.core.mq.message.IotDeviceMessage;
import cn.iocoder.yudao.module.iot.gateway.protocol.firetcp.IotFireTcpFrame;
import cn.iocoder.yudao.module.iot.gateway.protocol.firetcp.codec.IotFireContentCodecFactory;
import cn.iocoder.yudao.module.iot.gateway.protocol.firetcp.codec.IotFireTcpFrameCodec;
import cn.iocoder.yudao.module.iot.gateway.protocol.firetcp.enums.IotFireDownstreamActionEnum;
import cn.iocoder.yudao.module.iot.gateway.protocol.firetcp.log.IotFireTcpMessageLogger;
import cn.iocoder.yudao.module.iot.gateway.protocol.firetcp.manager.IotFireTcpConnectionManager;
import io.vertx.core.buffer.Buffer;
import lombok.extern.slf4j.Slf4j;

import java.util.HashMap;
import java.util.Map;
import java.util.Random;

/**
 * IoT 网关消防 TCP 下行消息处理器
 * <p>
 * 处理云平台下发到消防主机的控制命令，按消防协议组装控制命令帧并发送给设备。
 * 本类非 Spring Bean，由协议主类通过 new 创建，故使用普通构造器 + final 字段。
 *
 * @author eli
 */
@Slf4j
public class IotFireTcpDownstreamHandler {

    /**
     * 控制命令帧的设备动作（0x03 下发）
     */
    private static final byte ACTION_DOWNSTREAM = 0x03;

    /**
     * 广播帧的设备动作（0x08 广播）
     */
    private static final byte ACTION_BROADCAST = 0x08;

    /**
     * 固件更新帧的设备动作（0x06 固件更新）
     */
    private static final byte ACTION_FIRMWARE_UPDATE = 0x06;

    /**
     * 广播帧固定 body："@@open##" 的 ASCII 字节
     */
    private static final byte[] BROADCAST_OPEN_BODY = {0x40, 0x40, 0x6F, 0x70, 0x65, 0x6E, 0x23, 0x23};

    private static final Random RANDOM = new Random();

    private final IotFireTcpConnectionManager connectionManager;

    /**
     * TCP 帧编解码器（encode 无状态，可复用单例）
     */
    private final IotFireTcpFrameCodec frameCodec;

    /**
     * 是否开启原始协议消息记录
     */
    private final boolean messageLogEnabled;

    public IotFireTcpDownstreamHandler(IotFireTcpConnectionManager connectionManager,
                                       IotFireTcpFrameCodec frameCodec,
                                       boolean messageLogEnabled) {
        this.connectionManager = connectionManager;
        this.frameCodec = frameCodec;
        this.messageLogEnabled = messageLogEnabled;
    }

    /**
     * 处理下行消息
     *
     * @param message 下行消息（method 必须为 thing.service.invoke）
     */
    public void handle(IotDeviceMessage message) {
        try {
            // 1. 校验是否是服务调用消息
            if (!IotDeviceMessageMethodEnum.SERVICE_INVOKE.getMethod().equals(message.getMethod())) {
                log.warn("[handle][忽略非服务调用消息: {}]", message.getMethod());
                return;
            }
            log.info("[handle][处理下行消息，设备 ID: {}，方法: {}，消息 ID: {}]",
                    message.getDeviceId(), message.getMethod(), message.getId());

            // 2. 解析下发参数（params 实际为 Map<String,Object>）
            @SuppressWarnings("unchecked")
            Map<String, Object> params = (Map<String, Object>) message.getParams();
            if (params == null) {
                params = new HashMap<>();
            }

            // 2.5 检查是否为广播帧
            Object frameActionObj = params.get("frameAction");
            Integer frameAction = toInt(frameActionObj, -1);
            if (frameAction == 8) {
                handleBroadcast(message, params);
                return;
            }
            if (frameAction == 6) {
                handleFirmwareUpdate(message, params);
                return;
            }

            // 3. 取下发动作
            Object actionObj = params.get("downstreamAction");
            Short actionShort = toShort(actionObj);
            if (actionShort == null) {
                log.warn("[handle][下发动作非法或缺失，设备 ID: {}，消息 ID: {}，downstreamAction: {}]",
                        message.getDeviceId(), message.getId(), actionObj);
                return;
            }
            IotFireDownstreamActionEnum actionEnum = IotFireDownstreamActionEnum.of(actionShort);
            if (actionEnum == null) {
                log.warn("[handle][下发动作未匹配枚举，设备 ID: {}，消息 ID: {}，action: {}]",
                        message.getDeviceId(), message.getId(), actionShort);
                return;
            }

            // 4. 取连接信息
            IotFireTcpConnectionManager.ConnectionInfo info = connectionManager.getConnectionInfoByDeviceId(message.getDeviceId());
            if (info == null) {
                if (messageLogEnabled) {
                    // Mock：无真实设备连接时，使用默认连接信息继续编码并记录
                    log.info("[handle][消息记录模式：设备未连接，使用 mock 连接信息，设备 ID: {}]", message.getDeviceId());
                    info = new IotFireTcpConnectionManager.ConnectionInfo();
                    info.setDeviceId(message.getDeviceId());
                    info.setHostType(null); // null 表示 OTHER 类型
                    info.setHostId(null);
                } else {
                    log.warn("[handle][设备离线，连接信息不存在，设备 ID: {}，消息 ID: {}]",
                            message.getDeviceId(), message.getId());
                    return;
                }
            }

            // 5. 编码下发内容
            byte[] contentBytes = IotFireContentCodecFactory.get(info.getHostType())
                    .encodeDownstream(params, info.getHostType());

            // 6. 取控制器号（默认 1，与设备实际主机编号一致）
            int controllerNo = toInt(params.get("controllerNo"), 1);

            // 7. 组装控制命令帧 body = 序列号(4B) + 下发动作(2B) + 控制器号(2B) + 下发内容 + 预留(4B)
            Buffer cmdBody = Buffer.buffer();
            // 序列号 4 字节大端
            int seq = RANDOM.nextInt();
            cmdBody.appendByte((byte) ((seq >> 24) & 0xFF));
            cmdBody.appendByte((byte) ((seq >> 16) & 0xFF));
            cmdBody.appendByte((byte) ((seq >> 8) & 0xFF));
            cmdBody.appendByte((byte) (seq & 0xFF));
            // 下发动作 2 字节大端
            int actionInt = actionShort & 0xFFFF;
            cmdBody.appendByte((byte) ((actionInt >> 8) & 0xFF));
            cmdBody.appendByte((byte) (actionInt & 0xFF));
            // 控制器号 2 字节大端
            cmdBody.appendByte((byte) ((controllerNo >> 8) & 0xFF));
            cmdBody.appendByte((byte) (controllerNo & 0xFF));
            // 下发内容
            if (contentBytes != null && contentBytes.length > 0) {
                cmdBody.appendBytes(contentBytes);
            }
            // 预留 4 字节
            cmdBody.appendByte((byte) 0x00);
            cmdBody.appendByte((byte) 0x00);
            cmdBody.appendByte((byte) 0x00);
            cmdBody.appendByte((byte) 0x00);
            // 7. 构造控制命令帧
            IotFireTcpFrame frame = IotFireTcpFrame.builder()
                    .hostId(info.getHostId())
                    .hostType(info.getHostType())
                    .action(ACTION_DOWNSTREAM)
                    .body(cmdBody.getBytes())
                    .build();

            // 8. 帧编码并发送到设备
            Buffer buffer = frameCodec.encode(frame);
            // 记录下行原始报文（开关打开时）
            if (messageLogEnabled) {
                String pointDesc = params.get("pointDescription") != null ? String.valueOf(params.get("pointDescription")) : "";
                String actionLabel = pointDesc.isEmpty() ? actionEnum.getName() : pointDesc + "（" + actionEnum.getName() + "）";
                IotFireTcpMessageLogger.logDownstream("设备ID:" + message.getDeviceId(),
                        HexUtil.encodeHexStr(buffer.getBytes()).toUpperCase(),
                        "平台下发控制命令：" + actionLabel + "，平台向消防主机发送控制指令，主机执行对应操作");
            }
            boolean success = connectionManager.sendToDevice(message.getDeviceId(), buffer.getBytes());
            if (!success) {
                if (messageLogEnabled) {
                    log.info("[handle][消息记录模式：设备未连接，跳过实际发送，设备 ID: {}]", message.getDeviceId());
                } else {
                    throw new RuntimeException("下行消息发送失败");
                }
            }
            // 9. 成功日志
            log.info("[handle][下行消息发送成功，设备 ID: {}，方法: {}，消息 ID: {}，动作: {}，数据长度: {} 字节]",
                    message.getDeviceId(), message.getMethod(), message.getId(),
                    actionEnum.getName(), buffer.length());
        } catch (Exception e) {
            log.error("[handle][处理下行消息失败，设备 ID: {}，方法: {}，消息内容: {}]",
                    message.getDeviceId(), message.getMethod(), message, e);
        }
    }

    /**
     * 处理广播帧下发
     */
    private void handleBroadcast(IotDeviceMessage message, Map<String, Object> params) {
        // 取连接信息
        IotFireTcpConnectionManager.ConnectionInfo info = connectionManager.getConnectionInfoByDeviceId(message.getDeviceId());
        if (info == null) {
            if (messageLogEnabled) {
                log.info("[handleBroadcast][消息记录模式：设备未连接，使用 mock 连接信息，设备 ID: {}]", message.getDeviceId());
                info = new IotFireTcpConnectionManager.ConnectionInfo();
                info.setDeviceId(message.getDeviceId());
                info.setHostType(null);
                info.setHostId(null);
            } else {
                log.warn("[handleBroadcast][设备离线，连接信息不存在，设备 ID: {}，消息 ID: {}]",
                        message.getDeviceId(), message.getId());
                return;
            }
        }
        // 构造广播帧
        IotFireTcpFrame frame = IotFireTcpFrame.builder()
                .hostId(info.getHostId())
                .hostType(info.getHostType())
                .action(ACTION_BROADCAST)
                .body(BROADCAST_OPEN_BODY)
                .build();
        // 编码并发送
        Buffer buffer = frameCodec.encode(frame);
        if (messageLogEnabled) {
            IotFireTcpMessageLogger.logDownstream("设备ID:" + message.getDeviceId(),
                    HexUtil.encodeHexStr(buffer.getBytes()).toUpperCase(),
                    "平台下发广播帧：向所有已连接设备广播 @@open## 指令");
        }
        boolean success = connectionManager.sendToDevice(message.getDeviceId(), buffer.getBytes());
        if (!success) {
            if (messageLogEnabled) {
                log.info("[handleBroadcast][消息记录模式：设备未连接，跳过实际发送，设备 ID: {}]", message.getDeviceId());
            } else {
                throw new RuntimeException("广播帧发送失败");
            }
        }
        log.info("[handleBroadcast][广播帧发送成功，设备 ID: {}，消息 ID: {}，数据长度: {} 字节]",
                message.getDeviceId(), message.getId(), buffer.length());
    }

    /**
     * 处理固件更新帧下发
     */
    private void handleFirmwareUpdate(IotDeviceMessage message, Map<String, Object> params) {
        // 取连接信息
        IotFireTcpConnectionManager.ConnectionInfo info = connectionManager.getConnectionInfoByDeviceId(message.getDeviceId());
        if (info == null) {
            if (messageLogEnabled) {
                log.info("[handleFirmwareUpdate][消息记录模式：设备未连接，使用 mock 连接信息，设备 ID: {}]", message.getDeviceId());
                info = new IotFireTcpConnectionManager.ConnectionInfo();
                info.setDeviceId(message.getDeviceId());
                info.setHostType(null);
                info.setHostId(null);
            } else {
                log.warn("[handleFirmwareUpdate][设备离线，连接信息不存在，设备 ID: {}，消息 ID: {}]",
                        message.getDeviceId(), message.getId());
                return;
            }
        }
        // 读取固件版本号和下载URL
        int firmwareVersion = toInt(params.get("firmwareVersion"), 1);
        String firmwareUrl = params.get("firmwareUrl") != null ? String.valueOf(params.get("firmwareUrl")) : "";
        if (firmwareUrl.isEmpty()) {
            log.warn("[handleFirmwareUpdate][下载URL为空，设备 ID: {}，消息 ID: {}]", message.getDeviceId(), message.getId());
            return;
        }
        // 编码 body = 版本号(1B) + URL(ASCII bytes)
        byte[] urlBytes = firmwareUrl.getBytes(java.nio.charset.StandardCharsets.UTF_8);
        Buffer fwBody = Buffer.buffer();
        fwBody.appendByte((byte) (firmwareVersion & 0xFF));
        fwBody.appendBytes(urlBytes);
        // 构造固件更新帧
        IotFireTcpFrame frame = IotFireTcpFrame.builder()
                .hostId(info.getHostId())
                .hostType(info.getHostType())
                .action(ACTION_FIRMWARE_UPDATE)
                .body(fwBody.getBytes())
                .build();
        // 编码并发送
        Buffer buffer = frameCodec.encode(frame);
        if (messageLogEnabled) {
            IotFireTcpMessageLogger.logDownstream("设备ID:" + message.getDeviceId(),
                    HexUtil.encodeHexStr(buffer.getBytes()).toUpperCase(),
                    "平台下发固件更新：版本=" + firmwareVersion + "，URL=" + firmwareUrl);
        }
        boolean success = connectionManager.sendToDevice(message.getDeviceId(), buffer.getBytes());
        if (!success) {
            if (messageLogEnabled) {
                log.info("[handleFirmwareUpdate][消息记录模式：设备未连接，跳过实际发送，设备 ID: {}]", message.getDeviceId());
            } else {
                throw new RuntimeException("固件更新帧发送失败");
            }
        }
        log.info("[handleFirmwareUpdate][固件更新帧发送成功，设备 ID: {}，消息 ID: {}，版本: {}，URL: {}，数据长度: {} 字节]",
                message.getDeviceId(), message.getId(), firmwareVersion, firmwareUrl, buffer.length());
    }

    /**
     * 将参数对象转换为 Short
     *
     * @param obj 参数对象（Number 或 String）
     * @return Short 值（非法或为空返回 null）
     */
    private static Short toShort(Object obj) {
        if (obj instanceof Number) {
            return ((Number) obj).shortValue();
        }
        if (obj instanceof String) {
            try {
                return Short.parseShort((String) obj);
            } catch (NumberFormatException e) {
                return null;
            }
        }
        return null;
    }

    /**
     * 将参数对象转换为 int
     *
     * @param obj          参数对象（Number 或 String）
     * @param defaultValue 默认值
     * @return int 值（非法或为空返回默认值）
     */
    private static int toInt(Object obj, int defaultValue) {
        if (obj instanceof Number) {
            return ((Number) obj).intValue();
        }
        if (obj instanceof String) {
            try {
                return Integer.parseInt((String) obj);
            } catch (NumberFormatException e) {
                return defaultValue;
            }
        }
        return defaultValue;
    }

}
