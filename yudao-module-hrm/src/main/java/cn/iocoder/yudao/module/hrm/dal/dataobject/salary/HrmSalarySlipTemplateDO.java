package cn.iocoder.yudao.module.hrm.dal.dataobject.salary;

import cn.iocoder.yudao.framework.mybatis.core.dataobject.BaseDO;
import cn.iocoder.yudao.module.hrm.enums.salary.HrmSalarySlipTemplateOptionTypeEnum;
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

import java.util.List;

/**
 * HRM 工资条模板 DO
 *
 * @author 芋道源码
 */
@TableName(value = "hrm_salary_slip_template", autoResultMap = true)
@KeySequence("hrm_salary_slip_template_seq")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class HrmSalarySlipTemplateDO extends BaseDO {

    /**
     * 编号
     */
    @TableId
    private Long id;
    /**
     * 模板名称
     */
    private String name;
    /**
     * 是否隐藏空项
     */
    private Boolean hideEmpty;
    /**
     * 是否默认模板
     */
    private Boolean defaultStatus;
    /**
     * 工资条模板项
     *
     * 模板项随工资条模板整体维护，通过 {@link Option#getChildren()} 表达父子关系
     */
    @TableField(typeHandler = JacksonTypeHandler.class)
    private List<Option> options;

    /**
     * 工资条模板项
     */
    @Data
    @Builder
    @NoArgsConstructor
    @AllArgsConstructor
    public static class Option {

        /**
         * 名称
         *
         * 关联 {@link HrmSalaryOptionDO#getName()}
         */
        private String name;
        /**
         * 类型
         *
         * 枚举 {@link HrmSalarySlipTemplateOptionTypeEnum}
         */
        private Integer type;
        /**
         * 薪资项编码
         *
         * 关联 {@link HrmSalaryOptionDO#getCode()}
         */
        private Integer code;
        /**
         * 说明
         */
        private String remark;
        /**
         * 是否隐藏
         */
        private Boolean hidden;
        // TODO DONE @AI：工资条项没有独立编号；sort 从工资条模板复制，作为已发工资条的历史顺序快照。
        // TODO DONE @AI：标准薪资项的初始排序关联 HrmSalaryOptionDO，模板保存后允许独立调整。
        // TODO @AI：没有 sort 这个？？？
        /**
         * 排序
         *
         * 标准薪资项默认来源 {@link HrmSalaryOptionDO#getSort()}
         */
        private Integer sort;
        /**
         * 子项
         */
        private List<Option> children;
    }

}
