package cn.iocoder.yudao.module.hrm.dal.dataobject.salary;

import cn.iocoder.yudao.framework.mybatis.core.dataobject.BaseDO;
import cn.iocoder.yudao.module.hrm.dal.dataobject.employee.HrmEmployeeDO;
import cn.iocoder.yudao.module.hrm.enums.salary.HrmSalaryArchiveChangeTypeEnum;
import cn.iocoder.yudao.module.hrm.enums.salary.HrmSalaryChangeReasonEnum;
import com.baomidou.mybatisplus.annotation.KeySequence;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.baomidou.mybatisplus.extension.handlers.JacksonTypeHandler;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;
import lombok.ToString;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

/**
 * HRM 薪资档案 DO
 *
 * @author 芋道源码
 */
@TableName(value = "hrm_salary_archive", autoResultMap = true)
@KeySequence("hrm_salary_archive_seq")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class HrmSalaryArchiveDO extends BaseDO {

    /**
     * 编号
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
     * 定薪、调薪原因
     *
     * 枚举 {@link HrmSalaryChangeReasonEnum}
     */
    private Integer changeReason;
    // TODO @AI：LocalDateTime 噢；
    /**
     * 生效日期
     */
    private LocalDate effectDate;
    /**
     * 薪资档案变更类型
     *
     * 枚举 {@link HrmSalaryArchiveChangeTypeEnum}
     */
    private Integer changeType;
    /**
     * 试用期工资
     */
    private BigDecimal probationSalary;
    /**
     * 正式工资
     */
    private BigDecimal regularSalary;
    /**
     * 备注
     */
    private String remark;
    /**
     * 正式薪资项
     *
     * 薪资项随员工薪资档案整体维护
     */
    @TableField(typeHandler = JacksonTypeHandler.class)
    private List<SalaryOption> salaryOptions;
    /**
     * 试用期薪资项
     *
     * 薪资项随员工薪资档案整体维护
     */
    @TableField(typeHandler = JacksonTypeHandler.class)
    private List<SalaryOption> probationSalaryOptions;

    /**
     * 薪资项快照
     */
    @Data
    @Builder
    @NoArgsConstructor
    @AllArgsConstructor
    public static class SalaryOption {

        /**
         * 薪资项编码
         *
         * 来源 {@link HrmSalaryOptionDO#getCode()}
         */
        private Integer code;
        /**
         * 薪资项名称
         *
         * 来源 {@link HrmSalaryOptionDO#getName()}
         */
        private String name;
        /**
         * 薪资项金额
         */
        private BigDecimal value;
    }

}
