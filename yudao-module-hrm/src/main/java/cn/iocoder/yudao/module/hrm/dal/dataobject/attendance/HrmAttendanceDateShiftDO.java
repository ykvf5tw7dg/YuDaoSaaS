package cn.iocoder.yudao.module.hrm.dal.dataobject.attendance;

import cn.iocoder.yudao.framework.mybatis.core.dataobject.BaseDO;
import cn.iocoder.yudao.module.hrm.dal.dataobject.employee.HrmEmployeeDO;
import cn.iocoder.yudao.module.hrm.enums.DictTypeConstants;
import cn.iocoder.yudao.module.hrm.enums.attendance.HrmAttendanceShiftTypeEnum;
import com.baomidou.mybatisplus.annotation.KeySequence;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;
import lombok.ToString;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;

/**
 * HRM 每日员工班次 DO
 *
 * @author 芋道源码
 */
@TableName("hrm_attendance_date_shift")
@KeySequence("hrm_attendance_date_shift_seq")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class HrmAttendanceDateShiftDO extends BaseDO {

    /**
     * 每日班次编号
     */
    @TableId
    private Long id;
    /**
     * 出勤日期
     */
    private LocalDate date;
    /**
     * 员工编号
     *
     * 关联 {@link HrmEmployeeDO#getId()}
     */
    private Long employeeId;
    /**
     * 班次编号
     *
     * 关联 {@link HrmAttendanceShiftDO#getId()}
     */
    private Long shiftId;
    /**
     * 班次类型
     *
     * 枚举 {@link HrmAttendanceShiftTypeEnum}
     * 字典 {@link DictTypeConstants#HRM_ATTENDANCE_SHIFT_TYPE}
     */
    private Integer type;
    /**
     * 班次名称快照
     */
    private String name;
    /**
     * 班次时长，单位：分钟
     */
    private Integer duration;
    /**
     * 第一段上班时间
     */
    private LocalTime start1;
    /**
     * 第一段下班时间
     */
    private LocalTime end1;
    /**
     * 第二段上班时间
     */
    private LocalTime start2;
    /**
     * 第二段下班时间
     */
    private LocalTime end2;
    /**
     * 第三段上班时间
     */
    private LocalTime start3;
    /**
     * 第三段下班时间
     */
    private LocalTime end3;
    /**
     * 第一段上班最早打卡时间
     */
    private LocalTime advanceCard1;
    /**
     * 第一段上班最晚打卡时间
     */
    private LocalTime lateCard1;
    /**
     * 第二段上班最早打卡时间
     */
    private LocalTime advanceCard2;
    /**
     * 第二段上班最晚打卡时间
     */
    private LocalTime lateCard2;
    /**
     * 第三段上班最早打卡时间
     */
    private LocalTime advanceCard3;
    /**
     * 第三段上班最晚打卡时间
     */
    private LocalTime lateCard3;
    /**
     * 第一段下班最早打卡时间
     */
    private LocalTime earlyCard1;
    /**
     * 第一段下班最晚打卡时间
     */
    private LocalTime postponeCard1;
    /**
     * 第二段下班最早打卡时间
     */
    private LocalTime earlyCard2;
    /**
     * 第二段下班最晚打卡时间
     */
    private LocalTime postponeCard2;
    /**
     * 第三段下班最早打卡时间
     */
    private LocalTime earlyCard3;
    /**
     * 第三段下班最晚打卡时间
     */
    private LocalTime postponeCard3;
    /**
     * 是否启用休息时间
     */
    private Boolean restTimeStatus;
    /**
     * 休息开始时间
     */
    private LocalTime restStartTime;
    /**
     * 休息结束时间
     */
    private LocalTime restEndTime;
    /**
     * 是否默认班次
     */
    private Boolean defaultSetting;
    /**
     * 生效时间
     */
    private LocalDateTime effectTime;

}
