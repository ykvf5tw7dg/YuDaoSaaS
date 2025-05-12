package cn.iocoder.yudao.framework.sse.core;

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

    /**
     * 用户 ID 与 SseEmitter 的映射
     */
    private final static Map<Long, SseEmitter> USER_EMITTERS = new ConcurrentHashMap<>();

    /**
     * 跟指定用户建立 SSE 连接
     *
     * @param userId 用户的唯一标识符
     * @return SseEmitter 实例
     */
    public SseEmitter connect(Long userId) {
        // 创建一个新的 SseEmitter 实例，超时时间设置为 0 表示无限制
        SseEmitter emitter = new SseEmitter(0L);

        // 存储用户的连接
        USER_EMITTERS.put(userId, emitter);

        // 回调函数，用于处理连接关闭、超时和错误事件
        setCallback(userId, emitter);

        try {
            // 向客户端发送一条连接成功的事件
            emitter.send(SseEmitter.event().comment("connected"));
        } catch (IOException e) {
            USER_EMITTERS.remove(userId);
        }
        return emitter;
    }

    private static void setCallback(Long userId, SseEmitter emitter) {
        emitter.onCompletion(() -> USER_EMITTERS.remove(userId));
        emitter.onTimeout(() -> USER_EMITTERS.remove(userId));
        emitter.onError((e) -> USER_EMITTERS.remove(userId));
    }

    /**
     * 断开指定用户的 SSE 连接
     *
     * @param userId 用户的唯一标识符
     */
    public void disconnect(Long userId) {
        if (userId == null) {
            return;
        }
        SseEmitter emitter = USER_EMITTERS.get(userId);
        if (emitter != null) {
            try {
                emitter.send(SseEmitter.event().comment("disconnected"));
                emitter.complete();
            } catch (Exception ignore) {
                // 忽略异常
            }
            USER_EMITTERS.remove(userId);
        }
    }

    /**
     * 向指定的用户发送消息
     *
     * @param userId  要发送消息的用户id
     * @param message 要发送的消息内容
     * @return 是否发送成功
     */
    public boolean sendMessage(Long userId, String message) {
        SseEmitter emitter = USER_EMITTERS.get(userId);
        if (emitter != null) {
            try {
                emitter.send(SseEmitter.event()
                        .name("message")
                        .data(message));
                return true;
            } catch (Exception e) {
                USER_EMITTERS.remove(userId);
                log.error("向用户 {} 发送消息失败", userId, e);
            }
        }
        log.warn("用户 {} 会话不存在", userId);
        return false;
    }

    /**
     * 向所有用户发送消息
     *
     * @param message 要发送的消息内容
     */
    public void broadcastMessage(String message) {
        for (Long userId : USER_EMITTERS.keySet()) {
            sendMessage(userId, message);
        }
    }

    /**
     * 获取当前连接数
     *
     * @return 当前连接数
     */
    public int getConnectionCount() {
        return USER_EMITTERS.size();
    }
}