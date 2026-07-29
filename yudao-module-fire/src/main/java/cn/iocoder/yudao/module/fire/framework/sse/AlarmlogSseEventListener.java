package cn.iocoder.yudao.module.fire.framework.sse;

import cn.iocoder.yudao.framework.common.util.json.JsonUtils;
import cn.iocoder.yudao.framework.common.util.object.BeanUtils;
import cn.iocoder.yudao.module.fire.controller.admin.alarmlog.vo.AlarmlogRespVO;
import jakarta.annotation.Resource;
import lombok.extern.slf4j.Slf4j;
import org.springframework.context.event.EventListener;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Component;

/**
 * 监听 {@link AlarmlogCreatedEvent}：把新建报警转为 {@link AlarmlogRespVO} JSON，再发布 Redis 广播。
 *
 * 使用 {@code @Async} 把 Redis 发布移出 HTTP 请求线程——即使 Redis 抖动也绝不阻塞报警写入。
 * {@code YudaoAsyncAutoConfiguration}（job starter，fire 已依赖）已 {@code @EnableAsync}，
 * 并通过 TtlRunnable 包装器自动透传租户/安全上下文到异步线程，无需自建 Executor。
 */
@Slf4j
@Component
public class AlarmlogSseEventListener {

    @Resource
    private AlarmlogSsePublisher publisher;

    @Async
    @EventListener
    public void onAlarmlogCreated(AlarmlogCreatedEvent event) {
        try {
            AlarmlogRespVO respVO = BeanUtils.toBean(event.getAlarmlog(), AlarmlogRespVO.class);
            publisher.publish(event.getAlarmlog().getTenantCode(), JsonUtils.toJsonString(respVO));
        } catch (Throwable t) {
            // 推送失败绝不影响主流程（报警已落库）
            log.error("[sse][onAlarmlogCreated][推送报警失败]", t);
        }
    }

}
