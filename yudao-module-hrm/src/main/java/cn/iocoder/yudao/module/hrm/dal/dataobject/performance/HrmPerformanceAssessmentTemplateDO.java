package cn.iocoder.yudao.module.hrm.dal.dataobject.performance;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.StrUtil;
import cn.iocoder.yudao.framework.common.validation.InEnum;
import cn.iocoder.yudao.framework.common.enums.CommonStatusEnum;
import cn.iocoder.yudao.framework.mybatis.core.dataobject.BaseDO;
import cn.iocoder.yudao.module.hrm.enums.performance.HrmPerformanceQuotaScoreTypeEnum;
import cn.iocoder.yudao.module.hrm.enums.performance.HrmPerformanceQuotaTypeEnum;
import cn.iocoder.yudao.module.hrm.enums.performance.HrmPerformanceScoreCalculationEnum;
import cn.iocoder.yudao.module.hrm.enums.performance.HrmPerformanceUpperLimitTypeEnum;
import com.baomidou.mybatisplus.annotation.KeySequence;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.baomidou.mybatisplus.extension.handlers.JacksonTypeHandler;
import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.validation.Valid;
import jakarta.validation.constraints.AssertTrue;
import jakarta.validation.constraints.DecimalMax;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;
import lombok.ToString;

import java.math.BigDecimal;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

import static cn.iocoder.yudao.framework.common.util.number.MoneyUtils.PERCENT_100;

/**
 * HRM 绩效考核模板 DO
 *
 * @author 芋道源码
 */
@TableName(value = "hrm_performance_assessment_template", autoResultMap = true)
@KeySequence("hrm_performance_assessment_template_seq")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class HrmPerformanceAssessmentTemplateDO extends BaseDO {

    /**
     * 绩效考核模板编号
     */
    @TableId
    private Long id;

    /**
     * 模板名称
     */
    private String name;
    /**
     * 模板说明
     */
    private String illustrate;
    /**
     * 计分方式
     *
     * 枚举 {@link HrmPerformanceScoreCalculationEnum}
     */
    private Integer scoreCalculation;
    /**
     * 分数上限类型
     *
     * 枚举 {@link HrmPerformanceUpperLimitTypeEnum}
     */
    private Integer upperLimitType;
    /**
     * 分数上限
     */
    private BigDecimal upperLimitScore;
    /**
     * 维度数量
     */
    private Integer dimensionCount;
    /**
     * 指标数量
     */
    private Integer quotaCount;
    /**
     * 考核维度配置
     */
    @TableField(typeHandler = JacksonTypeHandler.class)
    private List<Dimension> dimensions;
    /**
     * 状态
     *
     * 枚举 {@link CommonStatusEnum}
     */
    private Integer status;

    /**
     * 绩效考核配置快照
     */
    @Data
    @Builder
    @NoArgsConstructor
    @AllArgsConstructor
    public static class AssessmentConfig {

        /**
         * 模板名称
         */
        @NotBlank(message = "模板名称不能为空")
        private String name;
        /**
         * 计分方式
         *
         * 枚举 {@link HrmPerformanceScoreCalculationEnum}
         */
        @NotNull(message = "计分方式不能为空")
        @InEnum(value = HrmPerformanceScoreCalculationEnum.class, message = "计分方式必须是 {value}")
        private Integer scoreCalculation;
        /**
         * 分数上限类型
         *
         * 枚举 {@link HrmPerformanceUpperLimitTypeEnum}
         */
        @NotNull(message = "分数上限类型不能为空")
        @InEnum(value = HrmPerformanceUpperLimitTypeEnum.class, message = "分数上限类型必须是 {value}")
        private Integer upperLimitType;
        /**
         * 分数上限
         */
        @NotNull(message = "分数上限不能为空")
        @DecimalMin(value = "0", message = "分数上限不能小于 0")
        private BigDecimal upperLimitScore;
        /**
         * 考核维度配置
         */
        @Valid
        @NotEmpty(message = "至少需要一个考核维度")
        private List<@NotNull(message = "考核维度不能为空") Dimension> dimensions;

        @AssertTrue(message = "考核维度名称不能重复")
        @JsonIgnore
        public boolean isDimensionNamesUnique() {
            if (CollUtil.isEmpty(dimensions)) {
                return true;
            }
            Set<String> names = new HashSet<>();
            for (Dimension dimension : dimensions) {
                if (dimension != null && StrUtil.isNotBlank(dimension.getName())
                        && !names.add(dimension.getName().trim())) {
                    return false;
                }
            }
            return true;
        }

        @AssertTrue(message = "考核指标名称不能重复")
        @JsonIgnore
        public boolean isQuotaNamesUnique() {
            if (CollUtil.isEmpty(dimensions)) {
                return true;
            }
            Set<String> names = new HashSet<>();
            for (Dimension dimension : dimensions) {
                if (dimension == null || CollUtil.isEmpty(dimension.getQuotas())) {
                    continue;
                }
                for (Quota quota : dimension.getQuotas()) {
                    if (quota != null && StrUtil.isNotBlank(quota.getName())
                            && !names.add(quota.getName().trim())) {
                        return false;
                    }
                }
            }
            return true;
        }

        @AssertTrue(message = "维度权重总和必须等于 100%")
        @JsonIgnore
        public boolean isDimensionWeightTotalValid() {
            if (CollUtil.isEmpty(dimensions)) {
                return true;
            }
            BigDecimal totalWeight = BigDecimal.ZERO;
            for (Dimension dimension : dimensions) {
                if (dimension == null || dimension.getWeight() == null) {
                    return true;
                }
                totalWeight = totalWeight.add(dimension.getWeight());
            }
            return totalWeight.compareTo(PERCENT_100) == 0;
        }

        @AssertTrue(message = "不可编辑维度的指标权重总和必须等于 100%")
        @JsonIgnore
        public boolean isFixedQuotaWeightTotalValid() {
            if (CollUtil.isEmpty(dimensions)) {
                return true;
            }
            for (Dimension dimension : dimensions) {
                if (dimension == null || !Boolean.FALSE.equals(dimension.getAllowEdit())
                        || CollUtil.isEmpty(dimension.getQuotas())) {
                    continue;
                }
                BigDecimal totalWeight = BigDecimal.ZERO;
                for (Quota quota : dimension.getQuotas()) {
                    if (quota == null || quota.getWeight() == null) {
                        return true;
                    }
                    totalWeight = totalWeight.add(quota.getWeight());
                }
                if (totalWeight.compareTo(PERCENT_100) != 0) {
                    return false;
                }
            }
            return true;
        }

        @AssertTrue(message = "可编辑维度的指标权重总和不能大于 100%")
        @JsonIgnore
        public boolean isEditableQuotaWeightTotalValid() {
            if (CollUtil.isEmpty(dimensions)) {
                return true;
            }
            for (Dimension dimension : dimensions) {
                if (dimension == null || !Boolean.TRUE.equals(dimension.getAllowEdit())
                        || CollUtil.isEmpty(dimension.getQuotas())) {
                    continue;
                }
                BigDecimal totalWeight = BigDecimal.ZERO;
                for (Quota quota : dimension.getQuotas()) {
                    if (quota == null || quota.getWeight() == null) {
                        return true;
                    }
                    totalWeight = totalWeight.add(quota.getWeight());
                }
                if (totalWeight.compareTo(PERCENT_100) > 0) {
                    return false;
                }
            }
            return true;
        }
    }

    /**
     * 绩效考核维度
     */
    @Data
    @Builder
    @NoArgsConstructor
    @AllArgsConstructor
    public static class Dimension {

        /**
         * 维度名称
         */
        @NotBlank(message = "维度名称不能为空")
        private String name;
        /**
         * 指标类型
         *
         * 枚举 {@link HrmPerformanceQuotaTypeEnum}
         */
        @NotNull(message = "指标类型不能为空")
        @InEnum(value = HrmPerformanceQuotaTypeEnum.class, message = "指标类型必须是 {value}")
        private Integer quotaType;
        /**
         * 维度权重
         */
        @NotNull(message = "维度权重不能为空")
        @DecimalMin(value = "0", message = "维度权重不能小于 0")
        @DecimalMax(value = "100", message = "维度权重不能大于 100")
        private BigDecimal weight;
        /**
         * 备注
         */
        private String remark;
        /**
         * 是否允许员工编辑
         */
        @NotNull(message = "是否允许员工编辑不能为空")
        private Boolean allowEdit;
        /**
         * 考核指标配置
         */
        @Valid
        @NotEmpty(message = "每个考核维度至少需要一个指标")
        private List<@NotNull(message = "考核指标不能为空") Quota> quotas;
    }

    /**
     * 绩效考核指标
     */
    @Data
    @Builder
    @NoArgsConstructor
    @AllArgsConstructor
    public static class Quota {

        /**
         * 指标名称
         */
        @NotBlank(message = "指标名称不能为空")
        private String name;
        /**
         * 指标说明
         */
        private String illustrate;
        /**
         * 评分标准
         */
        @NotBlank(message = "评分标准不能为空")
        private String standard;
        /**
         * 指标权重
         */
        @NotNull(message = "指标权重不能为空")
        @DecimalMin(value = "0", message = "指标权重不能小于 0")
        @DecimalMax(value = "100", message = "指标权重不能大于 100")
        private BigDecimal weight;
        /**
         * 评分类型
         *
         * 枚举 {@link HrmPerformanceQuotaScoreTypeEnum}
         */
        @NotNull(message = "评分类型不能为空")
        @InEnum(value = HrmPerformanceQuotaScoreTypeEnum.class, message = "评分类型必须是 {value}")
        private Integer scoreType;
    }

}
