package cn.iocoder.yudao.framework.sse.core;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.ObjectUtil;
import cn.iocoder.yudao.framework.sse.config.SseProperties;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.servlet.mvc.method.annotation.SseEmitter;
import cn.iocoder.yudao.framework.sse.core.dto.SseMessageDTO;

import java.io.IOException;
import java.util.*;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;

/**
 * 管理 SSE 连接
 *
 * @author xiaoxin
 */
@Slf4j
public class SseEmitterManager {

    /**
     * user 与 SseEmitter 映射
     * <p>
     * key1：用户类型
     * key2：用户编号
     */
    private final Map<Integer, Map<Long, CopyOnWriteArrayList<SseEmitter>>> USER_SESSIONS
            = new ConcurrentHashMap<>();

    private final SseProperties sseProperties;

    public SseEmitterManager(SseProperties sseProperties) {
        this.sseProperties = sseProperties;
    }

    /**
     * 跟指定会话建立 SSE 连接
     *
     * @param userId   用户ID
     * @param userType 用户类型
     * @return SseEmitter 实例
     */
    public SseEmitter connect(Long userId, Integer userType) {
        // 校验所有参数存在
        if (userId == null || userType == null) {
            log.error("[connect][参数不完整，无法建立连接][userType:{}][userId:{}]",
                    userType, userId);
            throw new IllegalArgumentException("参数不完整，无法建立连接");
        }

        // 创建一个新的 SseEmitter 实例，默认无限制
        SseEmitter emitter = new SseEmitter(sseProperties.getTimeout());

        // 添加到 userSessions 中
        Map<Long, CopyOnWriteArrayList<SseEmitter>> userSessionsMap = USER_SESSIONS.get(userType);
        if (userSessionsMap == null) {
            userSessionsMap = new ConcurrentHashMap<>();

            if (USER_SESSIONS.putIfAbsent(userType, userSessionsMap) != null) {
                userSessionsMap = USER_SESSIONS.get(userType);
            }
        }
        CopyOnWriteArrayList<SseEmitter> sessions = userSessionsMap.get(userId);
        if (sessions == null) {
            sessions = new CopyOnWriteArrayList<>();
            if (userSessionsMap.putIfAbsent(userId, sessions) != null) {
                sessions = userSessionsMap.get(userId);
            }
        }
        sessions.add(emitter);

        // 回调函数，用于处理连接关闭、超时和错误事件
        setCallback(userId, userType, emitter);

        try {
            // 向客户端发送一条连接成功的事件
            emitter.send(SseEmitter.event().comment("connected"));
        } catch (IOException e) {
            removeSession(userType, userId, emitter);
        }
        return emitter;
    }

    private void setCallback(Long userId, Integer userType, SseEmitter emitter) {
        emitter.onCompletion(() -> removeSession(userType, userId, emitter));
        emitter.onTimeout(() -> removeSession(userType, userId, emitter));
        emitter.onError((e) -> removeSession(userType, userId, emitter));
    }

    /**
     * 移除会话
     *
     * @param userId   用户ID
     * @param userType 用户类型
     * @param emitter  要移除的SseEmitter实例
     */
    private void removeSession(Integer userType, Long userId, SseEmitter emitter) {
        if (emitter != null) {
            try {
                emitter.complete();
            } catch (Exception ignore) {
            }
        }
        Map<Long, CopyOnWriteArrayList<SseEmitter>> userSessionsMap = USER_SESSIONS.get(userType);
        if (Objects.isNull(userSessionsMap)) {
            return;
        }
        CopyOnWriteArrayList<SseEmitter> sessions = userSessionsMap.get(userId);
        if (Objects.isNull(sessions)) {
            return;
        }
        sessions.removeIf(session -> Objects.equals(session, emitter));
        if (CollUtil.isEmpty(sessions)) {
            userSessionsMap.remove(userId);
        }
    }


    /**
     * 断开指定用户的所有 SSE 连接
     *
     * @param userId   用户 ID
     * @param userType 用户类型
     */
    public void disconnect(Integer userType, Long userId) {
        if (userId == null || userType == null) {
            return;
        }

        Map<Long, CopyOnWriteArrayList<SseEmitter>> userSessionsMap = USER_SESSIONS.get(userType);
        if (userSessionsMap == null) {
            return;
        }

        CopyOnWriteArrayList<SseEmitter> sessions = userSessionsMap.remove(userId);
        if (sessions == null) {
            return;
        }

        // 移除所有会话并关闭连接
        for (SseEmitter emitter : sessions) {
            try {
                emitter.send(SseEmitter.event().comment("disconnected"));
                emitter.complete();
            } catch (Exception ignore) {
            }
        }
    }

    /**
     * 向指定的会话发送消息
     *
     * @param emitter SseEmitter实例
     * @param message 要发送的消息内容
     */
    public void sendMessage(Integer useType, Long userId, SseEmitter emitter, String message) {
        if (ObjectUtil.isNull(emitter)) {
            log.warn("[sendMessage] 会话不存在");
            return;
        }
        try {
            emitter.send(SseEmitter.event()
                    .name("message")
                    .data(message));
        } catch (Exception e) {
            log.error("[sendMessage] 发送消息失败", e);
            removeSession(useType, userId, emitter);
        }
    }

    /**
     * 向指定用户的所有会话发送消息
     *
     * @param userId   用户ID
     * @param userType 用户类型
     * @param message  要发送的消息内容
     */
    public void send(Integer userType, Long userId, String message) {
        List<SseEmitter> emitters = getEmitters(userType, userId);
        for (SseEmitter emitter : emitters) {
            sendMessage(userType, userId, emitter, message);
        }
    }

    /**
     * 向指定用户的所有会话发送消息（不指定用户类型）
     *
     * @param message 要发送的消息内容
     */
    public void send(Integer userType, String message) {
        Map<Long, CopyOnWriteArrayList<SseEmitter>> userSessionsMap = USER_SESSIONS.get(userType);
        if (Objects.isNull(userSessionsMap)) {
            return;
        }
        userSessionsMap.forEach((userId, sseEmitters) -> {
            for (SseEmitter emitter : sseEmitters) {
                sendMessage(userType, userId, emitter, message);
            }
        });
    }

    /**
     * 向所有会话发送消息
     *
     * @param message 要发送的消息内容
     */
    public void broadcastMessage(String message) {
        USER_SESSIONS.forEach((userType, userSessionsMap) ->
                userSessionsMap.forEach((userId, sessions) ->
                        sessions.forEach(emitter -> sendMessage(userType, userId, emitter, message))
                )
        );
    }

    /**
     * 发布SSE订阅消息
     *
     * @param messageDTO 要发布的SSE消息对象
     */
    public void publishMessage(SseMessageDTO messageDTO) {
        String topicName = sseProperties.getTopicName();
        RedisHelper.publish(topicName, messageDTO, consumer -> {
            log.info("[publishMessage][SSE 发送主题订阅消息][topic:{}][userType:{}][userId:{}][message:{}]",
                    topicName, messageDTO.getUserType(), messageDTO.getUserIds(), messageDTO.getMessage());
        });
    }


    /**
     * 获取指定用户的所有 SseEmitter
     *
     * @param userType 用户类型
     * @param userId   用户ID
     * @return SseEmitter 列表
     */
    public List<SseEmitter> getEmitters(Integer userType, Long userId) {
        Map<Long, CopyOnWriteArrayList<SseEmitter>> userSessionsMap = USER_SESSIONS.get(userType);
        if (userSessionsMap == null) {
            return Collections.emptyList();
        }

        CopyOnWriteArrayList<SseEmitter> sessions = userSessionsMap.get(userId);
        if (sessions == null) {
            return Collections.emptyList();
        }

        return new ArrayList<>(sessions);
    }


}