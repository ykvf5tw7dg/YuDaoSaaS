package cn.iocoder.yudao.module.oa.dal.dataobject.schedule;

import lombok.*;

import java.time.LocalDateTime;
import com.baomidou.mybatisplus.annotation.*;
import cn.iocoder.yudao.framework.mybatis.core.dataobject.BaseDO;

/**
 * 日程管理 DO
 *
 * @author gnomeshgh
 */
@TableName("oa_schedule")
@KeySequence("oa_schedule_seq") // 用于 Oracle、PostgreSQL、Kingbase、DB2、H2 数据库的主键自增。如果是 MySQL 等数据库，可不写。
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ScheduleDO extends BaseDO {

    /**
     * ID
     */
    @TableId
    private Long id;

    /**
     * 日程标题
     */
    private String title;

    /**
     * 日程类型：meeting-会议, personal-个人, task-任务
     *
     * 枚举 {@link TODO oa_schedule_type 对应的类}
     */
    private String scheduleType;

    /**
     * 开始时间
     */
    private LocalDateTime startTime;

    /**
     * 结束时间
     */
    private LocalDateTime endTime;

    /**
     * 是否全天（默认 false）
     */
    private Boolean allDay;

    /**
     * 地点
     */
    private String location;

    /**
     * 描述
     */
    private String description;

    /**
     * 参与人IDs，逗号分隔
     */
    private String participants;

    /**
     * 颜色标记
     */
    private String color;

    /**
     * 提前提醒分钟数
     */
    private Integer remindBefore;

    /**
     * 状态（0正常 1取消）
     *
     * 枚举 {@link TODO oa_schedule_status 对应的类}
     */
    private Integer status;

}
