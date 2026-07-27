package cn.iocoder.yudao.module.hrm.dal.dataobject.performance;

import cn.iocoder.yudao.framework.common.enums.CommonStatusEnum;
import cn.iocoder.yudao.framework.mybatis.core.dataobject.BaseDO;
import com.baomidou.mybatisplus.annotation.KeySequence;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.baomidou.mybatisplus.extension.handlers.JacksonTypeHandler;
import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.validation.constraints.AssertTrue;
import jakarta.validation.constraints.DecimalMax;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.Digits;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;
import lombok.ToString;

import java.math.BigDecimal;
import java.util.List;

/**
 * HRM 绩效结果模板 DO
 *
 * @author 芋道源码
 */
@TableName(value = "hrm_performance_result_template", autoResultMap = true)
@KeySequence("hrm_performance_result_template_seq")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class HrmPerformanceResultTemplateDO extends BaseDO {

    /**
     * 绩效结果模板编号
     */
    @TableId
    private Long id;
    /**
     * 模板名称
     */
    private String name;
    /**
     * 状态
     *
     * 枚举 {@link CommonStatusEnum}
     */
    private Integer status;
    /**
     * 结果等级配置
     */
    @TableField(typeHandler = JacksonTypeHandler.class)
    private List<Level> levels;

    /**
     * 绩效结果等级
     */
    @Data
    @Builder
    @NoArgsConstructor
    @AllArgsConstructor
    public static class Level {

        /**
         * 等级名称
         */
        @NotBlank(message = "等级名称不能为空")
        @Size(max = 255, message = "等级名称不能超过 255 个字符")
        private String name;
        /**
         * 最低分数
         */
        @NotNull(message = "最低分数不能为空")
        @DecimalMin(value = "0", message = "最低分数不能小于 0")
        @DecimalMax(value = "100", message = "最低分数不能大于 100")
        @Digits(integer = 3, fraction = 2, message = "最低分数最多保留两位小数")
        private BigDecimal minScore;
        /**
         * 最高分数
         */
        @NotNull(message = "最高分数不能为空")
        @DecimalMin(value = "0", message = "最高分数不能小于 0")
        @DecimalMax(value = "100", message = "最高分数不能大于 100")
        @Digits(integer = 3, fraction = 2, message = "最高分数最多保留两位小数")
        private BigDecimal maxScore;
        /**
         * 绩效系数
         */
        @NotNull(message = "绩效系数不能为空")
        @DecimalMin(value = "0", message = "绩效系数不能小于 0")
        @Digits(integer = 8, fraction = 2, message = "绩效系数最多保留两位小数")
        private BigDecimal coefficient;

        /**
         * 校验最低分数不大于最高分数
         */
        @AssertTrue(message = "最低分数不能大于最高分数")
        @JsonIgnore
        public boolean isScoreRangeValid() {
            return minScore == null || maxScore == null || minScore.compareTo(maxScore) <= 0;
        }
    }

}
