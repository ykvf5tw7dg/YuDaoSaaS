package cn.iocoder.yudao.module.fire.framework.sse;

import cn.iocoder.yudao.framework.mq.redis.core.RedisMQTemplate;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Component;

/**
 * 报警 SSE 消息发布器：把报警广播到 Redis channel，所有后端实例都能收到。
 *
 * channel 自动取消息类名 {@code AlarmlogSseMessage}，无需手填。
 */
@Component
public class AlarmlogSsePublisher {

    @Resource
    private RedisMQTemplate redisMQTemplate;

    /**
     * 发布一条报警广播
     *
     * @param tenantCode 场所编码（用于订阅端按场所过滤）
     * @param alarmJson  报警 JSON（AlarmlogRespVO 序列化）
     */
    public void publish(String tenantCode, String alarmJson) {
        AlarmlogSseMessage message = new AlarmlogSseMessage();
        message.setTenantCode(tenantCode);
        message.setAlarmJson(alarmJson);
        redisMQTemplate.send(message);
    }

}
