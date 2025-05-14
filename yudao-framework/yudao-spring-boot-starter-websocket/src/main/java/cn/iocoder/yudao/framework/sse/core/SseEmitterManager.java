package cn.iocoder.yudao.framework.sse.core;

import cn.hutool.core.util.ObjectUtil;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.servlet.mvc.method.annotation.SseEmitter;

import java.io.IOException;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/**
 * 管理 Server-Sent Events (SSE) 连接
 *
 * @author xiaoxin
 */
@Slf4j
public class SseEmitterManager {

    private record SessionKey(Long userId, String token) {
    }

    /**
     * 会话标识与 SseEmitter 的映射
     */
    private final static Map<SessionKey, SseEmitter> SESSION_EMITTERS = new ConcurrentHashMap<>();

    /**
     * 跟指定会话建立 SSE 连接
     *
     * @param userId 用户ID
     * @param token  用户的会话token
     * @return SseEmitter 实例
     */
    public SseEmitter connect(Long userId, String token) {
        // 创建一个新的 SseEmitter 实例，超时时间设置为 0 表示无限制
        SseEmitter emitter = new SseEmitter(0L);

        // 创建会话标识
        SessionKey sessionKey = new SessionKey(userId, token);

        // 存储用户的连接
        SESSION_EMITTERS.put(sessionKey, emitter);

        // 回调函数，用于处理连接关闭、超时和错误事件
        setCallback(sessionKey, emitter);

        try {
            // 向客户端发送一条连接成功的事件
            emitter.send(SseEmitter.event().comment("connected"));
        } catch (IOException e) {
            SESSION_EMITTERS.remove(sessionKey);
        }
        return emitter;
    }

    private static void setCallback(SessionKey sessionKey, SseEmitter emitter) {
        emitter.onCompletion(() -> SESSION_EMITTERS.remove(sessionKey));
        emitter.onTimeout(() -> SESSION_EMITTERS.remove(sessionKey));
        emitter.onError((e) -> SESSION_EMITTERS.remove(sessionKey));
    }

    /**
     * 断开指定会话的 SSE 连接
     *
     * @param userId 用户 ID
     * @param token  用户的会话 token
     */
    public void disconnect(Long userId, String token) {
        if (userId == null || token == null) {
            return;
        }
        SessionKey sessionKey = new SessionKey(userId, token);
        SseEmitter emitter = SESSION_EMITTERS.get(sessionKey);
        if (emitter != null) {
            try {
                emitter.send(SseEmitter.event().comment("disconnected"));
                emitter.complete();
            } catch (Exception ignore) {
                // 忽略异常
            }
            SESSION_EMITTERS.remove(sessionKey);
        }
    }

    /**
     * 向指定的会话发送消息
     *
     * @param userId  用户ID
     * @param token   用户的会话token
     * @param message 要发送的消息内容
     * @return 是否发送成功
     */
    public boolean sendMessage(Long userId, String token, String message) {
        SessionKey sessionKey = new SessionKey(userId, token);
        SseEmitter emitter = SESSION_EMITTERS.get(sessionKey);
        if (ObjectUtil.isNotNull(emitter)) {
            try {
                emitter.send(SseEmitter.event()
                        .name("message")
                        .data(message));
                return true;
            } catch (Exception e) {
                SESSION_EMITTERS.remove(sessionKey);
                log.error("[userId:{}][token:{}] 发送消息失败", userId, token, e);
            }
        }
        log.warn("[userId:{}][token:{}] 会话不存在", userId, token);
        return false;
    }

    /**
     * 向指定用户的所有会话发送消息
     *
     * @param userId  用户ID
     * @param message 要发送的消息内容
     */
    public void sendMessageToUser(Long userId, String message) {
        SESSION_EMITTERS.forEach((sessionKey, emitter) -> {
            if (ObjectUtil.equals(sessionKey.userId(), userId)) {
                sendMessage(userId, sessionKey.token(), message);
            }
        });
    }

    /**
     * 向所有会话发送消息
     *
     * @param message 要发送的消息内容
     */
    public void broadcastMessage(String message) {
        SESSION_EMITTERS.forEach((sessionKey, emitter) ->
                sendMessage(sessionKey.userId(), sessionKey.token(), message));
    }

    /**
     * 获取当前连接数
     *
     * @return 当前连接数
     */
    public int getConnectionCount() {
        return SESSION_EMITTERS.size();
    }

    /**
     * 获取指定用户的会话数
     *
     * @param userId 用户ID
     * @return 会话数
     */
    public int getUserConnectionCount(Long userId) {
        return (int) SESSION_EMITTERS.keySet().stream()
                .filter(key -> key.userId().equals(userId))
                .count();
    }
}