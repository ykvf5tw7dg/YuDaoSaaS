package cn.iocoder.yudao.module.hrm.dal.dataobject.employee;

import cn.iocoder.yudao.framework.mybatis.core.dataobject.BaseDO;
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

/**
 * HRM 员工工作经历 DO
 *
 * @author 芋道源码
 */
@TableName("hrm_employee_work_experience")
@KeySequence("hrm_employee_work_experience_seq")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class HrmEmployeeWorkExperienceDO extends BaseDO {

    /**
     * 工作经历编号
     */
    @TableId
    private Long id;
    /**
     * 员工编号
     *
     * 关联 {@link HrmEmployeeDO#getId()}
     */
    private Long employeeId;
    /**
     * 工作单位
     */
    private String workUnit;
    // TODO @AI：postName？
    /**
     * 职务
     */
    private String post;
    // TODO @AI：是不是去掉 work 前缀，直接叫 startTime、endTime、reason、witness、witnessPhone、remarks
    /**
     * 工作开始日期
     */
    private LocalDate workStartTime;
    /**
     * 工作结束日期
     */
    private LocalDate workEndTime;
    /**
     * 离职原因
     */
    private String leavingReason;
    // TODO @AI：witnessName？
    /**
     * 证明人
     */
    private String witness;
    /**
     * 证明人手机号
     */
    private String witnessPhone;
    // TODO @AI：remark？
    /**
     * 工作备注
     */
    private String workRemarks;
    /**
     * 显示顺序
     */
    private Integer sort;

}
