package cn.iocoder.yudao.module.fire.framework.sse;

import cn.iocoder.yudao.module.fire.dal.dataobject.alarmlog.AlarmlogDO;
import lombok.Getter;
import org.springframework.context.ApplicationEvent;

/**
 * 报警日志新建事件。
 *
 * 在 {@code AlarmlogServiceImpl.createAlarmlog} 落库成功后发布，
 * 由 {@link AlarmlogSseEventListener} 异步监听并推送 SSE。
 */
@Getter
public class AlarmlogCreatedEvent extends ApplicationEvent {

    /**
     * 新建的报警（insert 后主键 id 已回填）
     */
    private final AlarmlogDO alarmlog;

    public AlarmlogCreatedEvent(Object source, AlarmlogDO alarmlog) {
        super(source);
        this.alarmlog = alarmlog;
    }

}
