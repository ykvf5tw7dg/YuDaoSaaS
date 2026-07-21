package cn.iocoder.yudao.module.hrm.dal.dataobject.employee;

import cn.iocoder.yudao.framework.mybatis.core.dataobject.BaseDO;
import cn.iocoder.yudao.module.bpm.enums.task.BpmProcessInstanceStatusEnum;
import cn.iocoder.yudao.module.hrm.enums.DictTypeConstants;
import cn.iocoder.yudao.module.hrm.enums.employee.HrmEmployeeOvertimeTypeEnum;
import com.baomidou.mybatisplus.annotation.KeySequence;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;
import lombok.ToString;

import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * HRM 员工加班记录 DO
 *
 * @author 芋道源码
 */
@TableName("hrm_employee_overtime_record")
@KeySequence("hrm_employee_overtime_record_seq")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class HrmEmployeeOvertimeRecordDO extends BaseDO {

    /**
     * 加班记录编号
     */
    @TableId
    private Long id;
    /**
     * 员工编号
     *
     * 关联 {@link HrmEmployeeDO#getId()}
     */
    private Long employeeId;
    // TODO @AI：是不是去掉 overtime 前缀，直接叫 type、startTime、endTime、hours
    /**
     * 加班类型
     *
     * 枚举 {@link HrmEmployeeOvertimeTypeEnum}
     * 字典 {@link DictTypeConstants#HRM_ATTENDANCE_OVERTIME_TYPE}
     */
    private Integer overtimeType;
    /**
     * 加班开始时间
     */
    private LocalDateTime overtimeStartTime;
    /**
     * 加班结束时间
     */
    private LocalDateTime overtimeEndTime;
    /**
     * 上班时间
     */
    private LocalDateTime attendanceTime;
    /**
     * 加班时长，单位：小时
     */
    private BigDecimal overtimeHours;
    /**
     * 审批状态
     *
     * 枚举 {@link BpmProcessInstanceStatusEnum}；为空时表示历史已生效记录
     */
    private Integer approvalStatus;
    /**
     * BPM 流程实例编号
     *
     * 关联 ProcessInstance 的 id 属性
     */
    private String processInstanceId;
    /**
     * 审批完成时间
     */
    private LocalDateTime approvalTime;
    /**
     * 审批或取消原因
     */
    private String approvalReason;

}
