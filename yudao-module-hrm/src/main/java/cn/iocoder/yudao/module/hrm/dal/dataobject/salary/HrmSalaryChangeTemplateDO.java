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

/**
 * HRM 调薪模板 DO
 *
 * @author 芋道源码
 */
@TableName("hrm_salary_change_template")
@KeySequence("hrm_salary_change_template_seq")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class HrmSalaryChangeTemplateDO extends BaseDO {

    /**
     * 调薪模板编号
     */
    @TableId
    private Long id;
    /**
     * 模板名称
     */
    private String name;
    /**
     * 是否默认模板
     */
    private Boolean defaultStatus;
    // TODO @AI：value 应该有个对象去承载呀。而且应该是 values？
    /**
     * 调薪项配置，JSON 格式
     */
    private String value;

}
