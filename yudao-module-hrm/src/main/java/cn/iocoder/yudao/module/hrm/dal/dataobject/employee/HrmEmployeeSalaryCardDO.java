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

/**
 * HRM 员工工资卡 DO
 *
 * @author 芋道源码
 */
@TableName("hrm_employee_salary_card")
@KeySequence("hrm_employee_salary_card_seq")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class HrmEmployeeSalaryCardDO extends BaseDO {

    @TableId
    private Long id;

    /**
     * 员工编号
     *
     * 关联 {@link HrmEmployeeDO#getId()}
     */
    private Long employeeId;

    /**
     * 工资卡号
     */
    private String salaryCardNum;

    /**
     * 开户城市
     */
    private String accountOpeningCity;

    /**
     * 银行名称
     */
    private String bankName;

    /**
     * 开户行
     */
    private String openingBank;

}
