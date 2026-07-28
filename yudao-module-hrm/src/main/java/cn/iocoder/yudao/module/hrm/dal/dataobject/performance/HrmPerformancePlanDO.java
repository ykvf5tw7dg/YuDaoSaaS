package cn.iocoder.yudao.module.hrm.dal.dataobject.performance;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.StrUtil;
import cn.iocoder.yudao.framework.common.validation.InEnum;
import cn.iocoder.yudao.framework.mybatis.core.dataobject.BaseDO;
import cn.iocoder.yudao.module.hrm.dal.dataobject.employee.HrmEmployeeDO;
import cn.iocoder.yudao.module.hrm.dal.dataobject.performance.HrmPerformanceResultTemplateDO.Level;
import cn.iocoder.yudao.module.hrm.enums.employee.HrmEmployeeStatusEnum;
import cn.iocoder.yudao.module.hrm.enums.employee.HrmEmployeeTypeEnum;
import cn.iocoder.yudao.module.hrm.enums.performance.HrmPerformanceAppealTimeoutActionEnum;
import cn.iocoder.yudao.module.hrm.enums.performance.HrmPerformanceCycleTypeEnum;
import cn.iocoder.yudao.module.hrm.enums.performance.HrmPerformancePlanOperationTypeEnum;
import cn.iocoder.yudao.module.hrm.enums.performance.HrmPerformancePlanScopeTypeEnum;
import cn.iocoder.yudao.module.hrm.enums.performance.HrmPerformancePlanStatusEnum;
import cn.iocoder.yudao.module.hrm.enums.performance.HrmPerformanceQuarterEnum;
import cn.iocoder.yudao.module.hrm.enums.performance.HrmPerformanceQuotaSettingTypeEnum;
import cn.iocoder.yudao.module.hrm.enums.performance.HrmPerformanceRaterTypeEnum;
import cn.iocoder.yudao.module.hrm.enums.performance.HrmPerformanceReviewScoringTypeEnum;
import cn.iocoder.yudao.module.hrm.enums.performance.HrmPerformanceReviewVisibleContentEnum;
import cn.iocoder.yudao.module.hrm.enums.performance.HrmPerformanceStageTypeEnum;
import cn.iocoder.yudao.module.system.dal.dataobject.dept.DeptDO;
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
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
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
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

/**
 * HRM 绩效考核计划 DO
 *
 * @author 芋道源码
 */
@TableName(value = "hrm_performance_plan", autoResultMap = true)
@KeySequence("hrm_performance_plan_seq")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class HrmPerformancePlanDO extends BaseDO {

    /**
     * 计划编号
     */
    @TableId
    private Long id;
    /**
     * 计划状态
     *
     * 枚举 {@link HrmPerformancePlanStatusEnum}
     */
    private Integer status;
    /**
     * 当前业务阶段类型
     *
     * 枚举 {@link HrmPerformanceStageTypeEnum}
     */
    private Integer stageType;
    /**
     * 当前可执行操作类型
     *
     * 枚举 {@link HrmPerformancePlanOperationTypeEnum}
     */
    private Integer operationType;

    // ==================== 1. 基础设置 ====================

    /**
     * 计划名称
     */
    private String name;
    /**
     * 考核周期类型
     *
     * 枚举 {@link HrmPerformanceCycleTypeEnum}
     */
    private Integer cycleType;
    /**
     * 考核周期
     */
    private String cycle;
    /**
     * 季度
     *
     * 枚举 {@link HrmPerformanceQuarterEnum}
     */
    private Integer quarter;
    /**
     * 开始时间
     */
    private LocalDateTime startTime;
    /**
     * 结束时间
     */
    private LocalDateTime endTime;
    /**
     * 考核说明
     */
    private String description;
    /**
     * 考评范围列表
     */
    @Valid
    @TableField(typeHandler = JacksonTypeHandler.class)
    private List<Scope> scopes;

    // ==================== 2. 指标设置 ====================

    /**
     * 考核模板编号
     *
     * 关联 {@link HrmPerformanceAssessmentTemplateDO#getId()}
     */
    private Long assessmentTemplateId;
    /**
     * 考核配置快照
     */
    @TableField(typeHandler = JacksonTypeHandler.class)
    private HrmPerformanceAssessmentTemplateDO.AssessmentConfig assessmentConfig;

    // ==================== 3. 流程设置 ====================

    /**
     * 指标制定类型
     *
     * 枚举 {@link HrmPerformanceQuotaSettingTypeEnum}
     */
    private Integer quotaSettingType;
    /**
     * 是否开启目标确认
     */
    private Boolean targetConfirmation;
    /**
     * 目标确认节点
     */
    @Valid
    @TableField(typeHandler = JacksonTypeHandler.class)
    private HandlerStage targetConfirmationStage;
    /**
     * 评分阶段列表
     */
    @Valid
    @NotEmpty(message = "评分阶段不能为空")
    @TableField(typeHandler = JacksonTypeHandler.class)
    private List<@NotNull(message = "评分阶段不能为空") ReviewStage> reviewStages;
    /**
     * 是否开启结果审核
     */
    private Boolean resultAudit;
    /**
     * 结果审核节点列表
     */
    @Valid
    @TableField(typeHandler = JacksonTypeHandler.class)
    private List<@NotNull(message = "结果审核节点不能为空") HandlerStage> resultAuditStages;
    /**
     * 是否开启结果确认
     */
    private Boolean resultConfirmation;
    /**
     * 申诉处理节点列表
     */
    @Valid
    @TableField(typeHandler = JacksonTypeHandler.class)
    private List<@NotNull(message = "申诉处理节点不能为空") HandlerStage> appealStages;
    /**
     * 申诉超期天数
     */
    private Integer appealTimeoutDays;
    /**
     * 申诉超期处理动作
     *
     * 枚举 {@link HrmPerformanceAppealTimeoutActionEnum}
     */
    private Integer appealTimeoutAction;

    // ==================== 4. 结果设置 ====================

    /**
     * 结果模板编号
     *
     * 关联 {@link HrmPerformanceResultTemplateDO#getId()}
     */
    private Long resultTemplateId;
    /**
     * 结果配置快照
     */
    @TableField(typeHandler = JacksonTypeHandler.class)
    private ResultConfig resultConfig;
    /**
     * 是否同步到薪资
     */
    private Boolean syncToSalary;
    /**
     * 计薪月份
     */
    private String paidForMonth;

    /**
     * 绩效计划考评范围
     */
    @Data
    @Builder
    @NoArgsConstructor
    @AllArgsConstructor
    public static class Scope {

        /**
         * 范围类型
         *
         * 枚举 {@link HrmPerformancePlanScopeTypeEnum}
         */
        @NotNull(message = "考评范围类型不能为空")
        @InEnum(value = HrmPerformancePlanScopeTypeEnum.class, message = "考评范围类型必须是 {value}")
        private Integer type;

        /**
         * 员工编号列表
         *
         * 关联 {@link HrmEmployeeDO#getId()}
         */
        private List<@NotNull(message = "员工编号不能为空") Long> employeeIds;
        /**
         * 部门编号列表
         *
         * 关联 {@link DeptDO#getId()}
         */
        private List<@NotNull(message = "部门编号不能为空") Long> deptIds;
        /**
         * 聘用形式
         *
         * 枚举 {@link HrmEmployeeTypeEnum}
         */
        @InEnum(value = HrmEmployeeTypeEnum.class, message = "聘用形式必须是 {value}")
        private Integer employeeType;
        /**
         * 员工状态列表
         *
         * 枚举 {@link HrmEmployeeStatusEnum}
         */
        @InEnum(value = HrmEmployeeStatusEnum.class, message = "员工状态必须是 {value}")
        private List<Integer> employeeStatuses;
    }

    /**
     * 绩效计划评分阶段
     */
    @Data
    @Builder
    @NoArgsConstructor
    @AllArgsConstructor
    public static class ReviewStage {

        /**
         * 评分阶段名称
         */
        @NotBlank(message = "评分阶段名称不能为空")
        private String name;
        /**
         * 评分人
         */
        @Valid
        @NotNull(message = "评分人不能为空")
        private HandlerStage rater;
        /**
         * 评分权重
         */
        @NotNull(message = "评分权重不能为空")
        @DecimalMin(value = "0.01", message = "评分权重必须大于 0")
        @DecimalMax(value = "100", message = "评分权重不能大于 100")
        private BigDecimal weight;
        /**
         * 评分方式
         *
         * 枚举 {@link HrmPerformanceReviewScoringTypeEnum}
         */
        @NotNull(message = "评分方式不能为空")
        @InEnum(value = HrmPerformanceReviewScoringTypeEnum.class, message = "评分方式必须是 {value}")
        private Integer scoringType;
        /**
         * 评分内容可见范围
         *
         * 枚举 {@link HrmPerformanceReviewVisibleContentEnum}
         */
        @NotNull(message = "评分内容可见范围不能为空")
        @InEnum(value = HrmPerformanceReviewVisibleContentEnum.class, message = "评分内容可见范围必须是 {value}")
        private Integer visibleContent;
        /**
         * 评语是否必填
         */
        @NotNull(message = "评语是否必填不能为空")
        private Boolean requiredSetting;
        /**
         * 是否允许驳回
         */
        @NotNull(message = "是否允许驳回不能为空")
        private Boolean rejectAuthority;
    }

    /**
     * 绩效计划处理节点
     */
    @Data
    @Builder
    @NoArgsConstructor
    @AllArgsConstructor
    public static class HandlerStage {

        /**
         * 处理人类型
         *
         * 枚举 {@link HrmPerformanceRaterTypeEnum}
         */
        @NotNull(message = "处理人类型不能为空")
        @InEnum(value = HrmPerformanceRaterTypeEnum.class, message = "处理人类型必须是 {value}")
        private Integer type;
        /**
         * 上级或部门层级
         */
        @Min(value = 1, message = "处理人层级不能小于 1")
        @Max(value = 10, message = "处理人层级不能大于 10")
        private Integer level;
        /**
         * 指定处理员工编号
         *
         * 关联 {@link HrmEmployeeDO#getId()}
         */
        private Long employeeId;
    }

    /**
     * 绩效结果配置快照
     */
    @Data
    @Builder
    @NoArgsConstructor
    @AllArgsConstructor
    public static class ResultConfig {

        private static final BigDecimal MIN_SCORE = BigDecimal.ZERO;
        private static final BigDecimal MAX_SCORE = BigDecimal.valueOf(100);
        private static final BigDecimal SCORE_STEP = new BigDecimal("0.01");

        /**
         * 模板名称
         */
        @NotBlank(message = "结果模板名称不能为空")
        private String name;
        /**
         * 结果等级配置
         */
        @Valid
        @NotEmpty(message = "至少需要一个结果等级")
        private List<@NotNull(message = "结果等级不能为空") Level> levels;

        /**
         * 校验结果等级名称唯一
         */
        @AssertTrue(message = "结果等级名称不能重复")
        @JsonIgnore
        public boolean isLevelNamesUnique() {
            if (CollUtil.isEmpty(levels)) {
                return true;
            }
            Set<String> names = new HashSet<>();
            for (Level level : levels) {
                if (level != null && StrUtil.isNotBlank(level.getName())
                        && !names.add(level.getName().trim())) {
                    return false;
                }
            }
            return true;
        }

        /**
         * 校验结果等级分数区间连续覆盖 0 到 100 分
         */
        @AssertTrue(message = "结果等级分数区间必须连续覆盖 0 到 100 分")
        @JsonIgnore
        public boolean isScoreRangeContinuous() {
            if (CollUtil.isEmpty(levels)) {
                return true;
            }
            List<Level> sortedLevels = new ArrayList<>(levels);
            if (sortedLevels.stream().anyMatch(level -> level == null
                    || level.getMinScore() == null || level.getMaxScore() == null)) {
                return true;
            }
            sortedLevels.sort(Comparator.comparing(Level::getMinScore));
            if (CollUtil.getFirst(sortedLevels).getMinScore().compareTo(MIN_SCORE) != 0) {
                return false;
            }
            for (int i = 1; i < sortedLevels.size(); i++) {
                Level previous = sortedLevels.get(i - 1);
                Level current = sortedLevels.get(i);
                if (current.getMinScore().compareTo(previous.getMaxScore().add(SCORE_STEP)) != 0) {
                    return false;
                }
            }
            return CollUtil.getLast(sortedLevels).getMaxScore().compareTo(MAX_SCORE) == 0;
        }
    }

}
