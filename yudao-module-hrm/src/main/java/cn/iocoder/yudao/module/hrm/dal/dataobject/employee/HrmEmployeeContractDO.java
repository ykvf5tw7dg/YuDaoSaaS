package cn.iocoder.yudao.module.hrm.dal.dataobject.employee;

import cn.iocoder.yudao.framework.mybatis.core.dataobject.BaseDO;
import cn.iocoder.yudao.module.hrm.enums.employee.HrmEmployeeContractStatusEnum;
import cn.iocoder.yudao.module.hrm.enums.employee.HrmEmployeeContractTypeEnum;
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
 * HRM 员工合同 DO
 *
 * @author 芋道源码
 */
@TableName("hrm_employee_contract")
@KeySequence("hrm_employee_contract_seq")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class HrmEmployeeContractDO extends BaseDO {

    /**
     * 合同编号
     */
    @TableId
    private Long id;
    /**
     * 员工编号
     *
     * 关联 {@link HrmEmployeeDO#getId()}
     */
    private Long employeeId;
    // TODO @AI：按照项目风格，是不是要简化掉 contract 前缀；
    /**
     * 合同编号
     */
    private String contractNum;
    /**
     * 合同类型
     *
     * 枚举 {@link HrmEmployeeContractTypeEnum}
     */
    private Integer contractType;
    /**
     * 合同开始日期
     */
    private LocalDate startTime;
    /**
     * 合同结束日期
     */
    private LocalDate endTime;
    /**
     * 合同期限，单位：月
     */
    private Integer term;
    /**
     * 合同状态
     *
     * 枚举 {@link HrmEmployeeContractStatusEnum}
     */
    private Integer status;
    /**
     * 签约公司
     */
    private String signCompany;
    /**
     * 合同签订日期
     */
    private LocalDate signTime;
    // TODO @AI：remark？
    /**
     * 备注
     */
    private String remarks;
    // TODO @AI：Boolean？
    /**
     * 是否到期提醒
     *
     * 0：否，1：是
     */
    private Integer expireRemind;
    /**
     * 显示顺序
     */
    private Integer sort;
    // TODO @AI：这个字段需要哇？
    /**
     * 附件批次编号
     */
    private String batchId;

}
