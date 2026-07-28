package cn.iocoder.yudao.module.iot.gateway.protocol.firetcp.handler.downstream;

import cn.iocoder.yudao.module.iot.core.enums.IotDeviceMessageMethodEnum;
import cn.iocoder.yudao.module.iot.core.mq.message.IotDeviceMessage;
import cn.iocoder.yudao.module.iot.gateway.protocol.firetcp.IotFireTcpFrame;
import cn.iocoder.yudao.module.iot.gateway.protocol.firetcp.codec.IotFireContentCodecFactory;
import cn.iocoder.yudao.module.iot.gateway.protocol.firetcp.codec.IotFireTcpFrameCodec;
import cn.iocoder.yudao.module.iot.gateway.protocol.firetcp.enums.IotFireDownstreamActionEnum;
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
     * 广播帧固定 body："@@open##" 的 ASCII 字节
     */
    private static final byte[] BROADCAST_OPEN_BODY = {0x40, 0x40, 0x6F, 0x70, 0x65, 0x6E, 0x23, 0x23};

    private static final Random RANDOM = new Random();

    private final IotFireTcpConnectionManager connectionManager;

    /**
     * TCP 帧编解码器（encode 无状态，可复用单例）
     */
    private final IotFireTcpFrameCodec frameCodec;

    public IotFireTcpDownstreamHandler(IotFireTcpConnectionManager connectionManager,
                                       IotFireTcpFrameCodec frameCodec) {
        this.connectionManager = connectionManager;
        this.frameCodec = frameCodec;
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
                log.warn("[handle][设备离线，连接信息不存在，设备 ID: {}，消息 ID: {}]",
                        message.getDeviceId(), message.getId());
                return;
            }

            // 5. 编码下发内容
            byte[] contentBytes = IotFireContentCodecFactory.get(info.getHostType())
                    .encodeDownstream(params, info.getHostType());

            // 6. 取控制器号
            int controllerNo = toInt(params.get("controllerNo"), 0);

            // 7. 组装控制命令帧 body = 序列号(4B) + 下发动作(2B 大端) + 控制器号(4B 大端) + 下发内容 + 预留(4B 零)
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
            // 控制器号 4 字节大端
            cmdBody.appendByte((byte) ((controllerNo >> 24) & 0xFF));
            cmdBody.appendByte((byte) ((controllerNo >> 16) & 0xFF));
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

            // 8. 构造控制命令帧
            IotFireTcpFrame frame = IotFireTcpFrame.builder()
                    .hostId(info.getHostId())
                    .hostType(info.getHostType())
                    .action(ACTION_DOWNSTREAM)
                    .body(cmdBody.getBytes())
                    .build();

            // 9. 帧编码并发送到设备
            Buffer buffer = frameCodec.encode(frame);
            boolean success = connectionManager.sendToDevice(message.getDeviceId(), buffer.getBytes());
            if (!success) {
                throw new RuntimeException("下行消息发送失败");
            }
            // 10. 成功日志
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
            log.warn("[handleBroadcast][设备离线，连接信息不存在，设备 ID: {}，消息 ID: {}]",
                    message.getDeviceId(), message.getId());
            return;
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
        boolean success = connectionManager.sendToDevice(message.getDeviceId(), buffer.getBytes());
        if (!success) {
            throw new RuntimeException("广播帧发送失败");
        }
        log.info("[handleBroadcast][广播帧发送成功，设备 ID: {}，消息 ID: {}，数据长度: {} 字节]",
                message.getDeviceId(), message.getId(), buffer.length());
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
