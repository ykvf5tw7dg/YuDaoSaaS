package cn.iocoder.yudao.module.hrm.dal.dataobject.employee;

import cn.iocoder.yudao.framework.mybatis.core.dataobject.BaseDO;
import cn.iocoder.yudao.framework.mybatis.core.type.StringListTypeHandler;
import cn.iocoder.yudao.module.hrm.enums.employee.HrmEmployeeContractStatusEnum;
import cn.iocoder.yudao.module.hrm.enums.employee.HrmEmployeeContractTypeEnum;
import com.baomidou.mybatisplus.annotation.KeySequence;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;
import lombok.ToString;

import java.time.LocalDate;
import java.util.List;

/**
 * HRM 员工合同 DO
 *
 * @author 芋道源码
 */
@TableName(value = "hrm_employee_contract", autoResultMap = true)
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
    // TODO DONE @AI：类名已限定合同语义，编号和类型字段去掉 contract 前缀。
    /**
     * 合同编号
     */
    private String no;
    /**
     * 合同类型
     *
     * 枚举 {@link HrmEmployeeContractTypeEnum}
     */
    private Integer type;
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
    // TODO DONE @AI：对齐 BaseDO 业务实体的单数 remark 命名。
    /**
     * 备注
     */
    private String remark;
    // TODO DONE @AI：二值字段使用 Boolean，与 System、CRM 模块一致。
    /**
     * 是否到期提醒
     *
     */
    private Boolean expireRemind;
    /**
     * 显示顺序
     */
    private Integer sort;
    // TODO DONE @AI：Wukong 使用 batchId 承载合同附件；目标复用芋道文件 URL，不迁移文件批次体系。
    /**
     * 附件地址数组
     */
    @TableField(typeHandler = StringListTypeHandler.class)
    private List<String> fileUrls;

}
