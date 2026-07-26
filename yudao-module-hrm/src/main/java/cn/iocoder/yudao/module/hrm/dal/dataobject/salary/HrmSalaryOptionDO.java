package cn.iocoder.yudao.module.hrm.dal.dataobject.salary;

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

// TODO @AI：可以内嵌到 HrmSalaryOptionTemplateDO 里么？
// TODO @AI：需要优化下表结构
/**
 * HRM 工资表薪资项 DO
 *
 * @author 芋道源码
 */
@TableName("hrm_salary_option")
@KeySequence("hrm_salary_option_seq")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class HrmSalaryOptionDO extends BaseDO {

    @TableId
    private Long id;
    /**
     * 薪资项编码
     */
    private Integer code;
    // TODO @AI：有父编码么？
    /**
     * 父薪资项编码
     */
    private Integer parentCode;
    /**
     * 薪资项名称
     */
    private String name;
    // TODO @AI：
    /**
     * 备注
     */
    private String remarks;
    /**
     * 是否固定项
     */
    private Integer fixedFlag;
    /**
     * 加减项类型
     */
    private Integer plusFlag;
    /**
     * 是否计税
     */
    private Integer taxFlag;
    /**
     * 是否展示
     */
    private Integer showFlag;
    /**
     * 是否参与计算
     */
    private Integer computeFlag;
    /**
     * 是否启用
     */
    private Integer openFlag;
    /**
     * 排序
     */
    private Integer sort;

}
