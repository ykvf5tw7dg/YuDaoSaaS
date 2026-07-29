package cn.iocoder.yudao.module.fire.framework.sse;

import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;
import org.springframework.web.servlet.mvc.method.annotation.SseEmitter;
import jakarta.annotation.PreDestroy;

import java.io.IOException;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/**
 * 报警日志 SSE 连接管理器（按 tenantCode 场所编码分组）。
 *
 * 仅管理本实例的 SseEmitter 连接；跨实例广播由 {@link AlarmlogSsePublisher} / {@link AlarmlogSseConsumer}
 * 经 Redis Pub/Sub 完成。产生报警的实例把消息发到 Redis channel，每个实例的 Consumer 收到后
 * 调用 {@link #sendToTenantCode} 下发给本地匹配场所的连接。
 */
@Slf4j
@Component
public class SseEmitterManager {

    /**
     * 连接超时时间：0L 表示永不超时（依赖心跳与客户端断连进行清理）
     */
    public static final long SSE_TIMEOUT = 0L;

    /**
     * 场所编码 -> 该场所下所有 SSE 连接（线程安全）
     */
    private final Map<String, Set<SseEmitter>> emitters = new ConcurrentHashMap<>();

    /**
     * 心跳调度器：每 25s 发送 keep-alive 注释帧，同时探测并剔除失效连接
     */
    private final ScheduledExecutorService heartbeat = new ScheduledThreadPoolExecutor(1, r -> {
        Thread t = new Thread(r, "fire-sse-heartbeat");
        t.setDaemon(true);
        return t;
    });

    public SseEmitterManager() {
        heartbeat.scheduleAtFixedRate(this::sendHeartbeat, 25, 25, TimeUnit.SECONDS);
    }

    /**
     * 注册一个 SSE 连接到指定场所
     *
     * @param tenantCode 场所编码
     * @param emitter    SSE 连接
     */
    public void addConnection(String tenantCode, SseEmitter emitter) {
        Set<SseEmitter> set = emitters.computeIfAbsent(tenantCode, k -> ConcurrentHashMap.newKeySet());
        set.add(emitter);
        // 三种结束态统一触发清理（SseEmitter 实际只会回调其中一种）
        emitter.onCompletion(() -> removeConnection(tenantCode, emitter));
        emitter.onTimeout(() -> {
            emitter.complete();
            removeConnection(tenantCode, emitter);
        });
        emitter.onError(e -> {
            emitter.complete();
            removeConnection(tenantCode, emitter);
        });
        log.info("[sse][addConnection][tenantCode({}) 当前连接数={}]", tenantCode, set.size());
    }

    /**
     * 移除指定场所下的一个 SSE 连接
     */
    public void removeConnection(String tenantCode, SseEmitter emitter) {
        Set<SseEmitter> set = emitters.get(tenantCode);
        if (set == null) {
            return;
        }
        boolean removed = set.remove(emitter);
        if (removed && set.isEmpty()) {
            // 防并发：仅当值仍是该 set 时才移除 key
            emitters.remove(tenantCode, set);
        }
    }

    /**
     * 向指定场所的所有连接推送一条报警（由本地 Consumer 调用）
     *
     * @param tenantCode 场所编码
     * @param alarmJson  报警 JSON（AlarmlogRespVO 序列化）
     */
    public void sendToTenantCode(String tenantCode, String alarmJson) {
        Set<SseEmitter> set = emitters.get(tenantCode);
        if (set == null || set.isEmpty()) {
            return;
        }
        SseEmitter.SseEventBuilder event = SseEmitter.event()
                .name("alarm")
                .data(alarmJson)
                .id(String.valueOf(System.currentTimeMillis()));
        for (SseEmitter emitter : set) {
            try {
                emitter.send(event);
            } catch (IOException | IllegalStateException ex) {
                log.warn("[sse][sendToTenantCode][连接已失效，移除: {}]", ex.getMessage());
                removeConnection(tenantCode, emitter);
            }
        }
    }

    /**
     * 心跳：发送 keep-alive 注释帧 + 探测死连接
     */
    private void sendHeartbeat() {
        emitters.forEach((tenantCode, set) -> {
            for (SseEmitter emitter : set) {
                try {
                    emitter.send(SseEmitter.event().comment("keep-alive"));
                } catch (IOException | IllegalStateException ex) {
                    removeConnection(tenantCode, emitter);
                }
            }
        });
    }

    @PreDestroy
    public void destroy() {
        heartbeat.shutdownNow();
        emitters.values().forEach(set -> set.forEach(emitter -> {
            try {
                emitter.complete();
            } catch (Exception ignore) {
            }
        }));
        emitters.clear();
    }

}
