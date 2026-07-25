package cn.iocoder.yudao.module.hrm.dal.dataobject.insurance;

import cn.iocoder.yudao.framework.mybatis.core.dataobject.BaseDO;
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

import java.math.BigDecimal;

// TODO @AI：注释缺少，参考 system user 那；
/**
 * HRM 月度社保表 DO
 *
 * @author 芋道源码
 */
@TableName("hrm_insurance_month_record")
@KeySequence("hrm_insurance_month_record_seq")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class HrmInsuranceMonthRecordDO extends BaseDO {

    @TableId
    private Long id;

    private String title;
    // TODO @AI：year、month 应该不是特殊字符把？
    @TableField("`year`")
    private Integer year;
    @TableField("`month`")
    private Integer month;
    private Integer insuredEmployeeCount;
    private Integer stoppedEmployeeCount;
    private Integer status;
    private BigDecimal personalInsuranceAmount;
    private BigDecimal personalProvidentFundAmount;
    private BigDecimal corporateInsuranceAmount;
    private BigDecimal corporateProvidentFundAmount;

}
