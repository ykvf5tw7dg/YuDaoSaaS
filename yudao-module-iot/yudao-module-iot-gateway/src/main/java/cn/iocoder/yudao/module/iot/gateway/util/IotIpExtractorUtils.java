package cn.iocoder.yudao.module.iot.gateway.util;

import cn.hutool.core.util.StrUtil;
import io.vertx.core.net.NetSocket;
import io.vertx.ext.web.RoutingContext;
import io.vertx.mqtt.MqttEndpoint;
import lombok.experimental.UtilityClass;
import lombok.extern.slf4j.Slf4j;

import java.util.Arrays;
import java.util.List;

/**
 * IoT IP地址提取工具类
 *
 * 支持从各种IoT协议连接中提取客户端IP地址
 * 包括MQTT、TCP、HTTP等协议的IP地址提取
 *
 * @author alwayssuper
 */
@UtilityClass
@Slf4j
public class IotIpExtractorUtils {

    private static final String UNKNOWN_IP = "unknown";

    /**
     * HTTP代理头列表，按优先级排序
     */
    private static final List<String> PROXY_HEADERS = Arrays.asList(
        "X-Forwarded-For",
        "X-Real-IP",
        "Proxy-Client-IP",
        "WL-Proxy-Client-IP",
        "HTTP_X_FORWARDED_FOR",
        "HTTP_X_FORWARDED",
        "HTTP_X_CLUSTER_CLIENT_IP",
        "HTTP_CLIENT_IP",
        "HTTP_FORWARDED_FOR",
        "HTTP_FORWARDED"
    );

    /**
     * 从MQTT连接提取IP地址
     *
     * @param endpoint MQTT连接端点
     * @return 客户端IP地址
     */
    public static String extractFromMqtt(MqttEndpoint endpoint) {
        try {
            if (endpoint == null) {
                return UNKNOWN_IP;
            }
            String address = endpoint.remoteAddress().toString();
            return parseIpFromAddress(address);
        } catch (Exception e) {
            log.debug("[extractFromMqtt][提取MQTT客户端IP失败] error={}", e.getMessage());
            return UNKNOWN_IP;
        }
    }

    /**
     * 从TCP连接提取IP地址
     *
     * @param socket TCP连接套接字
     * @return 客户端IP地址
     */
    public static String extractFromTcp(NetSocket socket) {
        try {
            if (socket == null) {
                return UNKNOWN_IP;
            }
            String address = socket.remoteAddress().toString();
            return parseIpFromAddress(address);
        } catch (Exception e) {
            log.debug("[extractFromTcp][提取TCP客户端IP失败] error={}", e.getMessage());
            return UNKNOWN_IP;
        }
    }

    /**
     * 从HTTP请求提取IP地址（支持代理场景）
     *
     * @param context HTTP路由上下文
     * @return 客户端IP地址
     */
    public static String extractFromHttp(RoutingContext context) {
        try {
            if (context == null) {
                return UNKNOWN_IP;
            }

            // 1. 优先从代理头获取真实IP
            String ip = extractIpFromHeaders(context);
            if (StrUtil.isNotBlank(ip) && !UNKNOWN_IP.equals(ip)) {
                return ip;
            }

            // 2. 从直连地址获取
            return context.request().remoteAddress().host();

        } catch (Exception e) {
            log.debug("[extractFromHttp][提取HTTP客户端IP失败] error={}", e.getMessage());
            return UNKNOWN_IP;
        }
    }

    /**
     * 从地址字符串中解析IP部分
     *
     * @param address 地址字符串，格式: /IP:PORT 或 IP:PORT
     * @return IP地址
     */
    private static String parseIpFromAddress(String address) {
        if (StrUtil.isBlank(address)) {
            return UNKNOWN_IP;
        }

        // 移除前缀斜杠: /127.0.0.1:12345 -> 127.0.0.1:12345
        if (address.startsWith("/")) {
            address = address.substring(1);
        }

        // 移除端口部分: 127.0.0.1:12345 -> 127.0.0.1
        int colonIndex = address.lastIndexOf(":");
        return colonIndex > 0 ? address.substring(0, colonIndex) : address;
    }

    /**
     * 从HTTP头中提取真实IP地址
     *
     * @param context HTTP路由上下文
     * @return IP地址，如果未找到返回null
     */
    private static String extractIpFromHeaders(RoutingContext context) {
        for (String header : PROXY_HEADERS) {
            String ip = context.request().getHeader(header);
            if (isValidIp(ip)) {
                // X-Forwarded-For 可能包含多个IP，格式: clientIP, proxy1IP, proxy2IP
                // 取第一个IP作为真实客户端IP
                if (ip.contains(",")) {
                    ip = ip.split(",")[0].trim();
                }
                if (isValidIp(ip)) {
                    return ip;
                }
            }
        }
        return null;
    }

    /**
     * 验证IP是否有效
     *
     * @param ip IP地址字符串
     * @return 是否为有效的IP地址
     */
    private static boolean isValidIp(String ip) {
        return StrUtil.isNotBlank(ip) &&
               !UNKNOWN_IP.equalsIgnoreCase(ip) &&
               !"null".equalsIgnoreCase(ip);
    }

}