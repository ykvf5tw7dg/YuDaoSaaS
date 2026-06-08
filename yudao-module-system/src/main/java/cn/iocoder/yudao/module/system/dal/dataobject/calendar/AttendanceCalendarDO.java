package cn.iocoder.yudao.module.system.dal.dataobject.calendar;

import cn.iocoder.yudao.framework.mybatis.core.dataobject.BaseDO;
import cn.iocoder.yudao.framework.tenant.core.aop.TenantIgnore;
import com.baomidou.mybatisplus.annotation.KeySequence;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.time.LocalDate;

@TableName("att_calendar")
@KeySequence("att_calendar_seq")
@TenantIgnore
@Data
@EqualsAndHashCode(callSuper = true)
public class AttendanceCalendarDO extends BaseDO {

    @TableId(value = "calendar_id")
    private Long calendarId;

    private LocalDate workDate;

    private Integer dayType;

    private String holidayName;

    private Boolean isPaid;

    private Long shiftId;

    private Long orgId;

    @TableField("is_deleted")
    private Boolean deleted;
}
