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

/**
 * HRM 社保方案 DO
 *
 * @author 芋道源码
 */
@TableName("hrm_insurance_scheme")
@KeySequence("hrm_insurance_scheme_seq")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class HrmInsuranceSchemeDO extends BaseDO {

    @TableId
    private Long id;

    /**
     * 方案名称
     */
    private String name;
// TODO @AI：注释缺少，参考 system user 那；
    /**
     * 参保地区编号
     */
    private Integer areaId;
// TODO @AI：注释缺少，参考 system user 那；
    /**
     * 户籍类型
     */
    private String householdType;
// TODO @AI：注释缺少，参考 system user 那；
    /**
     * 方案类型
     */
    private Integer type;

}
