package cn.iocoder.yudao.module.hrm.dal.dataobject.insurance;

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

import java.math.BigDecimal;

// TODO @AI：你在确认下，有没逻辑需要使用到 project.id ？如果不用，是不是 schema 直接内嵌 project 就好了。进一步简化
/**
 * HRM 社保方案项目 DO
 *
 * @author 芋道源码
 */
@TableName("hrm_insurance_scheme_project")
@KeySequence("hrm_insurance_scheme_project_seq")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class HrmInsuranceSchemeProjectDO extends BaseDO {

    @TableId
    private Long id;
    /**
     * 社保方案编号
     *
     * 关联 {@link HrmInsuranceSchemeDO#getId()}
     */
    private Long schemeId;
    // TODO @AI：注释缺少
    /**
     * 项目类型
     */
    private Integer type;
    // TODO @AI：注释缺少
    /**
     * 项目名称
     */
    private String name;
    /**
     * 缴纳基数
     */
    private BigDecimal baseAmount;
    /**
     * 公司缴纳比例
     */
    private BigDecimal corporateRate;
    /**
     * 个人缴纳比例
     */
    private BigDecimal personalRate;
    /**
     * 公司缴纳金额
     */
    private BigDecimal corporateAmount;
    /**
     * 个人缴纳金额
     */
    private BigDecimal personalAmount;

}
