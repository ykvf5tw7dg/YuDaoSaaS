package cn.iocoder.yudao.module.iot.gateway.protocol.mqttws.manager;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.StrUtil;
import io.vertx.core.http.ServerWebSocket;
import jakarta.annotation.Resource;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.stereotype.Component;

import java.time.Duration;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArraySet;

/**
 * IoT MQTT WebSocket 连接管理器
 *
 * @author 芋道源码
 */
@Slf4j
@Component
public class IotMqttWsConnectionManager {

    /**
     * 存储设备连接
     * Key: 设备标识（deviceKey）
     * Value: WebSocket 连接
     */
    private final Map<String, ServerWebSocket> connections = new ConcurrentHashMap<>();

    /**
     * 存储设备标识与 Socket ID 的映射
     * Key: 设备标识（deviceKey）
     * Value: Socket ID（UUID）
     */
    private final Map<String, String> deviceKeyToSocketId = new ConcurrentHashMap<>();

    /**
     * 存储 Socket ID 与设备标识的映射
     * Key: Socket ID（UUID）
     * Value: 设备标识（deviceKey）
     */
    private final Map<String, String> socketIdToDeviceKey = new ConcurrentHashMap<>();

    /**
     * 存储设备订阅的主题
     * Key: 设备标识（deviceKey）
     * Value: 订阅的主题集合
     */
    private final Map<String, Set<String>> deviceSubscriptions = new ConcurrentHashMap<>();

    /**
     * 存储设备标识与设备 ID 的映射
     * Key: 设备标识（deviceKey）
     * Value: 设备 ID（deviceId）
     */
    private final Map<String, Long> deviceKeyToDeviceId = new ConcurrentHashMap<>();

    /**
     * Redis Key 前缀：设备连接信息
     * iot:device:connection:{deviceId} = serverId
     */
    private static final String REDIS_KEY_DEVICE_CONNECTION = "iot:device:connection:%d";

    /**
     * Redis 过期时间（设备离线后保留30秒，用于快速重连）
     */
    private static final Duration REDIS_EXPIRATION = Duration.ofSeconds(30);

    @Resource
    private StringRedisTemplate stringRedisTemplate;

    /**
     * 当前 Gateway 的 serverId
     */
    private String serverId;

    /**
     * 设置 serverId（由上层协议初始化时调用）
     */
    public void setServerId(String serverId) {
        this.serverId = serverId;
        log.info("[setServerId][设置 Gateway serverId: {}]", serverId);
    }

    /**
     * 添加连接
     *
     * @param deviceKey 设备标识
     * @param socket    WebSocket 连接
     * @param socketId  Socket ID（UUID）
     * @param deviceId  设备 ID
     */
    public void addConnection(String deviceKey, ServerWebSocket socket, String socketId, Long deviceId) {
        connections.put(deviceKey, socket);
        deviceKeyToSocketId.put(deviceKey, socketId);
        socketIdToDeviceKey.put(socketId, deviceKey);
        if (deviceId != null) {
            deviceKeyToDeviceId.put(deviceKey, deviceId);
            // 将设备连接信息存储到 Redis（用于定时任务查询）
            saveDeviceConnectionToRedis(deviceId);
        }
        log.info("[addConnection][设备连接已添加，deviceKey: {}，socketId: {}，deviceId: {}， 当前连接数: {}]",
                deviceKey, socketId, deviceId, connections.size());
    }

    /**
     * 移除连接
     *
     * @param deviceKey 设备标识
     */
    public void removeConnection(String deviceKey) {
        ServerWebSocket socket = connections.remove(deviceKey);
        String socketId = deviceKeyToSocketId.remove(deviceKey);
        Long deviceId = deviceKeyToDeviceId.remove(deviceKey);
        if (socketId != null) {
            socketIdToDeviceKey.remove(socketId);
        }
        // 从 Redis 删除设备连接信息（30秒后过期，用于快速重连）
        if (deviceId != null) {
            removeDeviceConnectionFromRedis(deviceId);
        }
        if (socket != null) {
            log.info("[removeConnection][设备连接已移除，deviceKey: {}，socketId: {}，deviceId: {}，当前连接数: {}]",
                    deviceKey, socketId, deviceId, connections.size());
        }
    }

    /**
     * 根据 Socket ID 移除连接
     *
     * @param socketId WebSocket 文本框架 ID
     */
    public void removeConnectionBySocketId(String socketId) {
        String deviceKey = socketIdToDeviceKey.remove(socketId);
        if (deviceKey != null) {
            connections.remove(deviceKey);
            deviceKeyToSocketId.remove(deviceKey);
            Long deviceId = deviceKeyToDeviceId.remove(deviceKey);
            // 从 Redis 删除设备连接信息（30秒后过期，用于快速重连）
            if (deviceId != null) {
                removeDeviceConnectionFromRedis(deviceId);
            }
            log.info("[removeConnectionBySocketId][设备连接已移除，socketId: {}，deviceKey: {}，deviceId: {}，当前连接数: {}]",
                    socketId, deviceKey, deviceId, connections.size());
        }
    }

    /**
     * 获取连接
     *
     * @param deviceKey 设备标识
     * @return WebSocket 连接
     */
    public ServerWebSocket getConnection(String deviceKey) {
        return connections.get(deviceKey);
    }

    /**
     * 根据 Socket ID 获取设备标识
     *
     * @param socketId WebSocket 文本框架 ID
     * @return 设备标识
     */
    public String getDeviceKeyBySocketId(String socketId) {
        return socketIdToDeviceKey.get(socketId);
    }

    /**
     * 检查设备是否在线
     *
     * @param deviceKey 设备标识
     * @return 是否在线
     */
    public boolean isOnline(String deviceKey) {
        return connections.containsKey(deviceKey);
    }

    /**
     * 获取当前连接数
     *
     * @return 连接数
     */
    public int getConnectionCount() {
        return connections.size();
    }

    /**
     * 关闭所有连接
     */
    public void closeAllConnections() {
        // 清理所有设备的 Redis 连接信息
        deviceKeyToDeviceId.values().forEach(this::removeDeviceConnectionFromRedis);
        connections.forEach((deviceKey, socket) -> {
            try {
                socket.close();
                log.info("[closeAllConnections][关闭设备连接，deviceKey: {}]", deviceKey);
            } catch (Exception e) {
                log.error("[closeAllConnections][关闭设备连接失败，deviceKey: {}]", deviceKey, e);
            }
        });
        connections.clear();
        deviceKeyToSocketId.clear();
        socketIdToDeviceKey.clear();
        deviceKeyToDeviceId.clear();
        deviceSubscriptions.clear();
        log.info("[closeAllConnections][所有连接已关闭]");
    }

    /**
     * 将设备连接信息存储到 Redis
     */
    private void saveDeviceConnectionToRedis(Long deviceId) {
        if (deviceId == null || StrUtil.isBlank(serverId)) {
            return;
        }
        try {
            String key = String.format(REDIS_KEY_DEVICE_CONNECTION, deviceId);
            stringRedisTemplate.opsForValue().set(key, serverId, REDIS_EXPIRATION);
            log.debug("[saveDeviceConnectionToRedis][存储设备连接信息到 Redis] 设备: {}, serverId: {}",
                    deviceId, serverId);
        } catch (Exception e) {
            log.error("[saveDeviceConnectionToRedis][存储失败] 设备: {}, serverId: {}", deviceId, serverId, e);
        }
    }

    /**
     * 从 Redis 删除设备连接信息（设置为短期过期）
     */
    private void removeDeviceConnectionFromRedis(Long deviceId) {
        if (deviceId == null) {
            return;
        }
        try {
            String key = String.format(REDIS_KEY_DEVICE_CONNECTION, deviceId);
            // 不立即删除，设置短期过期，用于设备快速重连
            stringRedisTemplate.expire(key, REDIS_EXPIRATION);
            log.debug("[removeDeviceConnectionFromRedis][设置设备连接信息过期] 设备: {}", deviceId);
        } catch (Exception e) {
            log.error("[removeDeviceConnectionFromRedis][操作失败] 设备: {}", deviceId, e);
        }
    }

    // ==================== 订阅管理方法 ====================

    /**
     * 添加订阅
     *
     * @param deviceKey 设备标识
     * @param topic     订阅主题
     */
    public void addSubscription(String deviceKey, String topic) {
        deviceSubscriptions.computeIfAbsent(deviceKey, k -> new CopyOnWriteArraySet<>()).add(topic);
        log.debug("[addSubscription][设备订阅主题，deviceKey: {}，topic: {}]", deviceKey, topic);
    }

    /**
     * 移除订阅
     *
     * @param deviceKey 设备标识
     * @param topic     订阅主题
     */
    public void removeSubscription(String deviceKey, String topic) {
        Set<String> topics = deviceSubscriptions.get(deviceKey);
        if (topics != null) {
            topics.remove(topic);
            log.debug("[removeSubscription][设备取消订阅，deviceKey: {}，topic: {}]", deviceKey, topic);
        }
    }

    /**
     * 检查设备是否订阅了指定主题
     * 支持 MQTT 通配符匹配（+ 和 #）
     *
     * @param deviceKey 设备标识
     * @param topic     发布主题
     * @return 是否匹配
     */
    public boolean isSubscribed(String deviceKey, String topic) {
        Set<String> subscriptions = deviceSubscriptions.get(deviceKey);
        if (CollUtil.isEmpty(subscriptions)) {
            return false;
        }

        // 检查是否有匹配的订阅
        for (String subscription : subscriptions) {
            if (topicMatches(subscription, topic)) {
                return true;
            }
        }
        return false;
    }

    /**
     * 获取设备的所有订阅
     *
     * @param deviceKey 设备标识
     * @return 订阅主题集合
     */
    public Set<String> getSubscriptions(String deviceKey) {
        return deviceSubscriptions.get(deviceKey);
    }

    // TODO @haohao：这个方法，是不是也可以考虑抽到 IotMqttTopicUtils 里面去哈；感觉更简洁一点？
    /**
     * MQTT 主题匹配
     * 支持通配符：
     * - +：匹配单层主题
     * - #：匹配多层主题（必须在末尾）
     *
     * @param subscription 订阅主题（可能包含通配符）
     * @param topic        发布主题（不包含通配符）
     * @return 是否匹配
     */
    private boolean topicMatches(String subscription, String topic) {
        // 完全匹配
        if (subscription.equals(topic)) {
            return true;
        }

        // 不包含通配符
        // TODO @haohao：这里要不要枚举下哈；+ #
        if (!subscription.contains("+") && !subscription.contains("#")) {
            return false;
        }

        String[] subscriptionParts = subscription.split("/");
        String[] topicParts = topic.split("/");
        int i = 0;
        for (; i < subscriptionParts.length && i < topicParts.length; i++) {
            String subPart = subscriptionParts[i];
            String topicPart = topicParts[i];

            // # 匹配剩余所有层级，且必须在末尾
            if (subPart.equals("#")) {
                return i == subscriptionParts.length - 1;
            }

            // 不是通配符且不匹配
            if (!subPart.equals("+") && !subPart.equals(topicPart)) {
                return false;
            }
        }

        // 检查是否都匹配完
        return i == subscriptionParts.length && i == topicParts.length;
    }

}
