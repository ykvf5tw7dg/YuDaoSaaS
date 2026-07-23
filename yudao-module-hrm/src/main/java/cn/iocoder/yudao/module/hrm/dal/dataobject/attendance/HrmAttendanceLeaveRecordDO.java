package cn.iocoder.yudao.module.hrm.dal.dataobject.attendance;

import cn.iocoder.yudao.framework.mybatis.core.dataobject.BaseDO;
import cn.iocoder.yudao.module.bpm.enums.task.BpmProcessInstanceStatusEnum;
import cn.iocoder.yudao.module.hrm.dal.dataobject.employee.HrmEmployeeDO;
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

// TODO @AI：是不是直接 Leave 就好了？不用请假记录 Record 这样一个后缀哈？
/**
 * HRM 考勤请假记录 DO
 *
 * @author 芋道源码
 */
@TableName("hrm_attendance_leave_record")
@KeySequence("hrm_attendance_leave_record_seq")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class HrmAttendanceLeaveRecordDO extends BaseDO {

    /**
     * 请假记录编号
     */
    @TableId
    private Long id;
    /**
     * 员工编号
     *
     * 关联 {@link HrmEmployeeDO#getId()}
     */
    private Long employeeId;
    // TODO DONE @AI：类名已限定请假语义，字段去掉 leave 前缀。
    // TODO @AI：搞成字典？
    /**
     * 请假类型
     */
    private String type;
    /**
     * 请假开始时间
     */
    private LocalDateTime startTime;
    /**
     * 请假结束时间
     */
    private LocalDateTime endTime;
    /**
     * 请假时长
     */
    private BigDecimal day;
    /**
     * 请假理由
     */
    private String reason;
    /**
     * 备注
     */
    private String remark;
    /**
     * 审批状态
     *
     * 枚举 {@link BpmProcessInstanceStatusEnum}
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
