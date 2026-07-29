package cn.iocoder.yudao.module.fire.framework.sse;

import cn.iocoder.yudao.framework.mq.redis.core.pubsub.AbstractRedisChannelMessageListener;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Component;

/**
 * {@link AlarmlogSseMessage} 消费者：收到 Redis 广播后，把报警推给本实例上对应 tenantCode 的 SSE 连接。
 *
 * 注册成 {@code @Component} 后，{@code YudaoRedisMQConsumerAutoConfiguration} 会通过
 * {@code List<AbstractRedisChannelMessageListener<?>>} 自动把它加进 {@code RedisMessageListenerContainer}，
 * 订阅 channel = {@code "AlarmlogSseMessage"}。无需自建监听容器、无需额外 autoconfig 配置。
 */
@Component
public class AlarmlogSseConsumer extends AbstractRedisChannelMessageListener<AlarmlogSseMessage> {

    @Resource
    private SseEmitterManager sseEmitterManager;

    @Override
    public void onMessage(AlarmlogSseMessage message) {
        sseEmitterManager.sendToTenantCode(message.getTenantCode(), message.getAlarmJson());
    }

}
