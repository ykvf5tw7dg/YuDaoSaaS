package cn.iocoder.yudao.module.fire.framework.sse;

import cn.iocoder.yudao.framework.mq.redis.core.pubsub.AbstractRedisChannelMessage;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * 报警日志 SSE 广播消息（基于 Redis Pub/Sub 跨实例广播）。
 *
 * channel 自动取类名 {@code AlarmlogSseMessage}（见 {@link AbstractRedisChannelMessage#getChannel()}）。
 */
@Data
@EqualsAndHashCode(callSuper = true)
public class AlarmlogSseMessage extends AbstractRedisChannelMessage {

    /**
     * 场所编码（订阅过滤维度）
     */
    private String tenantCode;

    /**
     * 报警 JSON（{@code AlarmlogRespVO} 序列化，原样透传给前端）
     */
    private String alarmJson;

}
