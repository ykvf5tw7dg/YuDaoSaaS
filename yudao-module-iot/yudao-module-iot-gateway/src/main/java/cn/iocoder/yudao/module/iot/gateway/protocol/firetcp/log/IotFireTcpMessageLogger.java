package cn.iocoder.yudao.module.iot.gateway.protocol.firetcp.log;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * 消防 TCP 协议原始消息记录器
 * <p>
 * 使用独立 Logger（FIRE_PROTOCOL_MESSAGE）将原始协议报文写入独立日志文件，
 * 由 logback-spring.xml 配置路由到 fire-protocol-messages.log。
 *
 * @author eli
 */
public class IotFireTcpMessageLogger {

    private static final Logger MESSAGE_LOG = LoggerFactory.getLogger("FIRE_PROTOCOL_MESSAGE");

    /**
     * 记录上行原始消息（设备 → 平台）
     *
     * @param deviceInfo 设备信息（如 MAC、设备 ID）
     * @param rawHex     原始报文 HEX 字符串
     * @param purpose    消息用途说明
     */
    public static void logUpstream(String deviceInfo, String rawHex, String purpose) {
        MESSAGE_LOG.info("[UPSTREAM] 设备: {} | 原始报文: {} | 用途: {}", deviceInfo, rawHex, purpose);
    }

    /**
     * 记录下行原始消息（平台 → 设备）
     *
     * @param deviceInfo 设备信息（如设备 ID）
     * @param rawHex     原始报文 HEX 字符串
     * @param purpose    消息用途说明
     */
    public static void logDownstream(String deviceInfo, String rawHex, String purpose) {
        MESSAGE_LOG.info("[DOWNSTREAM] 设备: {} | 原始报文: {} | 用途: {}", deviceInfo, rawHex, purpose);
    }

}
