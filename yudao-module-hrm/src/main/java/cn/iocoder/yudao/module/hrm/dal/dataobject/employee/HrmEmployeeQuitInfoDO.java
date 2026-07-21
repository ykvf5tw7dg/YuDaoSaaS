package cn.iocoder.yudao.module.hrm.dal.dataobject.employee;

import cn.iocoder.yudao.framework.mybatis.core.dataobject.BaseDO;
import cn.iocoder.yudao.module.hrm.enums.employee.HrmEmployeeQuitReasonEnum;
import cn.iocoder.yudao.module.hrm.enums.employee.HrmEmployeeQuitTypeEnum;
import cn.iocoder.yudao.module.hrm.enums.employee.HrmEmployeeStatusEnum;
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

/**
 * HRM 员工离职信息 DO
 *
 * @author 芋道源码
 */
@TableName("hrm_employee_quit_info")
@KeySequence("hrm_employee_quit_info_seq")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class HrmEmployeeQuitInfoDO extends BaseDO {

    /**
     * 离职信息编号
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
     * 计划离职时间
     */
    private LocalDateTime planQuitTime;
    /**
     * 申请离职日期
     */
    private LocalDate applyQuitTime;
    /**
     * 薪资结算日期
     */
    private LocalDate salarySettlementTime;
    // TODO @AI：是不是去掉 quit 前缀，直接叫 type、reason
    /**
     * 离职类型
     *
     * 枚举 {@link HrmEmployeeQuitTypeEnum}
     */
    private Integer quitType;
    /**
     * 离职原因
     *
     * 枚举 {@link HrmEmployeeQuitReasonEnum}
     */
    private Integer quitReason;
    /**
     * 备注
     */
    private String remarks;
    // TODO @AI：oldEmployeeStatus ？
    /**
     * 离职前员工状态
     *
     * 枚举 {@link HrmEmployeeStatusEnum}
     */
    private Integer oldStatus;

}
