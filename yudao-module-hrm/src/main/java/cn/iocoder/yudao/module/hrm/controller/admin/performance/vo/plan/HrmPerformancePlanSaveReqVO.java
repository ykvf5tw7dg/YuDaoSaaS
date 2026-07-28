package cn.iocoder.yudao.module.hrm.controller.admin.performance.vo.plan;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.StrUtil;
import cn.iocoder.yudao.framework.common.util.object.ObjectUtils;
import cn.iocoder.yudao.framework.common.validation.InEnum;
import cn.iocoder.yudao.module.hrm.dal.dataobject.performance.HrmPerformanceAssessmentTemplateDO.AssessmentConfig;
import cn.iocoder.yudao.module.hrm.dal.dataobject.performance.HrmPerformancePlanDO.HandlerStage;
import cn.iocoder.yudao.module.hrm.dal.dataobject.performance.HrmPerformancePlanDO.ResultConfig;
import cn.iocoder.yudao.module.hrm.dal.dataobject.performance.HrmPerformancePlanDO.ReviewStage;
import cn.iocoder.yudao.module.hrm.dal.dataobject.performance.HrmPerformancePlanDO.Scope;
import cn.iocoder.yudao.module.hrm.enums.performance.HrmPerformanceAppealTimeoutActionEnum;
import cn.iocoder.yudao.module.hrm.enums.performance.HrmPerformanceCycleTypeEnum;
import cn.iocoder.yudao.module.hrm.enums.performance.HrmPerformancePlanScopeTypeEnum;
import cn.iocoder.yudao.module.hrm.enums.performance.HrmPerformanceQuotaSettingTypeEnum;
import cn.iocoder.yudao.module.hrm.enums.performance.HrmPerformanceRaterTypeEnum;
import com.fasterxml.jackson.annotation.JsonIgnore;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.Valid;
import jakarta.validation.constraints.AssertTrue;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Objects;
import java.util.Set;

import static cn.iocoder.yudao.framework.common.util.number.MoneyUtils.PERCENT_100;

@Schema(description = "管理后台 - HRM 绩效计划保存 Request VO")
@Data
public class HrmPerformancePlanSaveReqVO {

    @Schema(description = "编号")
    private Long id;

    @Schema(description = "绩效计划名称")
    @NotBlank(message = "计划名称不能为空")
    private String name;

    @Schema(description = "考核周期类型")
    @NotNull(message = "考核周期类型不能为空")
    @InEnum(value = HrmPerformanceCycleTypeEnum.class, message = "考核周期类型必须是 {value}")
    private Integer cycleType;

    @Schema(description = "考核周期")
    private String cycle;

    @Schema(description = "季度")
    private Integer quarter;

    @Schema(description = "开始日期")
    private LocalDateTime startTime;

    @Schema(description = "结束日期")
    private LocalDateTime endTime;

    @Schema(description = "考核说明")
    private String description;

    @Schema(description = "考评范围列表", requiredMode = Schema.RequiredMode.REQUIRED)
    @Valid
    @NotEmpty(message = "考评范围不能为空")
    @Size(max = 3, message = "考评范围不能超过 3 个")
    private List<@NotNull(message = "考评范围不能为空") Scope> scopes;

    @Schema(description = "考核模板编号")
    @NotNull(message = "考核模板不能为空")
    private Long assessmentTemplateId;

    @Schema(description = "考核配置快照", requiredMode = Schema.RequiredMode.REQUIRED)
    @Valid
    @NotNull(message = "考核配置不能为空")
    private AssessmentConfig assessmentConfig;

    @Schema(description = "指标设置类型")
    @NotNull(message = "指标设置类型不能为空")
    @InEnum(value = HrmPerformanceQuotaSettingTypeEnum.class, message = "指标设置类型必须是 {value}")
    private Integer quotaSettingType;

    @Schema(description = "是否需要目标确认")
    @NotNull(message = "是否需要目标确认不能为空")
    private Boolean targetConfirmation;

    @Schema(description = "目标确认节点")
    @Valid
    private HandlerStage targetConfirmationStage;

    @Schema(description = "评分阶段列表", requiredMode = Schema.RequiredMode.REQUIRED)
    @Valid
    @NotEmpty(message = "评分阶段不能为空")
    private List<@NotNull(message = "评分阶段不能为空") ReviewStage> reviewStages;

    @Schema(description = "是否需要结果审核")
    @NotNull(message = "是否需要结果审核不能为空")
    private Boolean resultAudit;

    @Schema(description = "结果审核节点列表")
    @Valid
    private List<@NotNull(message = "结果审核节点不能为空") HandlerStage> resultAuditStages;

    @Schema(description = "是否需要结果确认")
    @NotNull(message = "是否需要结果确认不能为空")
    private Boolean resultConfirmation;

    @Schema(description = "申诉处理节点列表")
    @Valid
    private List<@NotNull(message = "申诉处理节点不能为空") HandlerStage> appealStages;

    @Schema(description = "申诉超期天数", requiredMode = Schema.RequiredMode.REQUIRED)
    @Min(value = 1, message = "申诉超期天数不能小于 1 天")
    @Max(value = 100, message = "申诉超期天数不能超过 100 天")
    @NotNull(message = "申诉超期天数不能为空")
    private Integer appealTimeoutDays;

    @Schema(description = "申诉超期处理方式", requiredMode = Schema.RequiredMode.REQUIRED)
    @InEnum(HrmPerformanceAppealTimeoutActionEnum.class)
    @NotNull(message = "申诉超期处理方式不能为空")
    private Integer appealTimeoutAction;

    @Schema(description = "结果模板编号")
    @NotNull(message = "结果模板不能为空")
    private Long resultTemplateId;

    @Schema(description = "结果配置快照", requiredMode = Schema.RequiredMode.REQUIRED)
    @Valid
    @NotNull(message = "结果配置不能为空")
    private ResultConfig resultConfig;

    @Schema(description = "是否同步薪资")
    @NotNull(message = "是否同步薪资不能为空")
    private Boolean syncToSalary;

    @Schema(description = "计薪月份")
    private String paidForMonth;

    // Service 只校验模板、员工和部门等数据引用。
    @AssertTrue(message = "考评范围配置不正确")
    @JsonIgnore
    public boolean isScopeConfigValid() {
        if (CollUtil.isEmpty(scopes)) {
            return true;
        }
        for (Scope scope : scopes) {
            if (scope == null || scope.getType() == null) {
                continue;
            }
            if (Objects.equals(scope.getType(), HrmPerformancePlanScopeTypeEnum.EMPLOYEE_DEPT.getType())) {
                if (CollUtil.isEmpty(scope.getEmployeeIds()) && CollUtil.isEmpty(scope.getDeptIds())) {
                    return false;
                }
            } else if (Objects.equals(scope.getType(), HrmPerformancePlanScopeTypeEnum.EMPLOYMENT.getType())) {
                if (scope.getEmployeeType() == null || CollUtil.isEmpty(scope.getEmployeeStatuses())) {
                    return false;
                }
            } else if (Objects.equals(scope.getType(),
                    HrmPerformancePlanScopeTypeEnum.EXCLUDED_EMPLOYEE.getType())) {
                return false;
            }
        }
        return true;
    }

    @AssertTrue(message = "评分人配置不正确")
    @JsonIgnore
    public boolean isReviewStageConfigValid() {
        if (CollUtil.isEmpty(reviewStages)) {
            return true;
        }
        for (ReviewStage reviewStage : reviewStages) {
            if (reviewStage == null || reviewStage.getRater() == null) {
                continue;
            }
            if (!isHandlerStageValid(reviewStage.getRater(), true)
                    || Objects.equals(reviewStage.getRater().getType(), HrmPerformanceRaterTypeEnum.SELF.getType())
                    && Boolean.TRUE.equals(reviewStage.getRejectAuthority())) {
                return false;
            }
        }
        return true;
    }

    @AssertTrue(message = "评分权重总和必须等于 100%")
    @JsonIgnore
    public boolean isReviewStageWeightTotalValid() {
        if (CollUtil.isEmpty(reviewStages)) {
            return true;
        }
        BigDecimal totalWeight = BigDecimal.ZERO;
        for (ReviewStage reviewStage : reviewStages) {
            if (reviewStage == null || reviewStage.getWeight() == null) {
                return true;
            }
            totalWeight = totalWeight.add(reviewStage.getWeight());
        }
        return totalWeight.compareTo(PERCENT_100) == 0;
    }

    @AssertTrue(message = "评分人不能重复")
    @JsonIgnore
    public boolean isReviewStageRaterUnique() {
        if (CollUtil.isEmpty(reviewStages)) {
            return true;
        }
        List<HandlerStage> raters = new ArrayList<>();
        for (ReviewStage reviewStage : reviewStages) {
            if (reviewStage != null) {
                raters.add(reviewStage.getRater());
            }
        }
        return isHandlerStageUnique(raters);
    }

    @AssertTrue(message = "目标确认配置不正确")
    @JsonIgnore
    public boolean isTargetConfirmationConfigValid() {
        if (quotaSettingType == null || targetConfirmation == null) {
            return true;
        }
        if (Objects.equals(quotaSettingType, HrmPerformanceQuotaSettingTypeEnum.SYSTEM.getType())) {
            return !targetConfirmation;
        }
        return !targetConfirmation || targetConfirmationStage != null
                && isHandlerStageValid(targetConfirmationStage, true);
    }

    @AssertTrue(message = "结果审核节点配置不正确")
    @JsonIgnore
    public boolean isResultAuditConfigValid() {
        return !Boolean.TRUE.equals(resultAudit) || isHandlerStagesValid(resultAuditStages);
    }

    @AssertTrue(message = "申诉节点配置不正确")
    @JsonIgnore
    public boolean isResultConfirmationConfigValid() {
        return !Boolean.TRUE.equals(resultConfirmation) || isHandlerStagesValid(appealStages);
    }

    @AssertTrue(message = "同步到薪资时计薪月份不能为空")
    @JsonIgnore
    public boolean isSalaryConfigValid() {
        return !Boolean.TRUE.equals(syncToSalary) || StrUtil.isNotBlank(paidForMonth);
    }

    private boolean isHandlerStagesValid(List<HandlerStage> stages) {
        if (CollUtil.isEmpty(stages) || stages.size() > 3) {
            return false;
        }
        for (HandlerStage stage : stages) {
            if (stage != null && !isHandlerStageValid(stage, false)) {
                return false;
            }
        }
        return isHandlerStageUnique(stages);
    }

    private boolean isHandlerStageValid(HandlerStage stage, boolean allowSelf) {
        if (stage == null || stage.getType() == null) {
            return true;
        }
        if (Objects.equals(stage.getType(), HrmPerformanceRaterTypeEnum.SELF.getType())) {
            return allowSelf;
        }
        // TODO DONE @AI：使用 ObjectUtils.equalsAny 统一判断需要配置层级的处理人类型。
        if (ObjectUtils.equalsAny(stage.getType(), HrmPerformanceRaterTypeEnum.SUPERIOR.getType(),
                HrmPerformanceRaterTypeEnum.DEPT_LEADER.getType())) {
            return stage.getLevel() != null && stage.getLevel() >= 1 && stage.getLevel() <= 10;
        }
        if (Objects.equals(stage.getType(), HrmPerformanceRaterTypeEnum.SPECIFIED.getType())) {
            return stage.getEmployeeId() != null;
        }
        return true;
    }

    private boolean isHandlerStageUnique(List<HandlerStage> stages) {
        if (CollUtil.isEmpty(stages)) {
            return true;
        }
        Set<String> handlerKeys = new HashSet<>();
        for (HandlerStage stage : stages) {
            String handlerKey = buildHandlerKey(stage);
            if (handlerKey != null && !handlerKeys.add(handlerKey)) {
                return false;
            }
        }
        return true;
    }

    private String buildHandlerKey(HandlerStage stage) {
        if (stage == null || stage.getType() == null) {
            return null;
        }
        if (Objects.equals(stage.getType(), HrmPerformanceRaterTypeEnum.SELF.getType())) {
            return String.valueOf(stage.getType());
        }
        if (Objects.equals(stage.getType(), HrmPerformanceRaterTypeEnum.SPECIFIED.getType())) {
            return stage.getEmployeeId() == null ? null : stage.getType() + ":" + stage.getEmployeeId();
        }
        // TODO DONE @AI：使用 ObjectUtils.equalsAny 统一判断按层级区分的处理人类型。
        if (ObjectUtils.equalsAny(stage.getType(), HrmPerformanceRaterTypeEnum.SUPERIOR.getType(),
                HrmPerformanceRaterTypeEnum.DEPT_LEADER.getType())) {
            return stage.getLevel() == null ? null : stage.getType() + ":" + stage.getLevel();
        }
        return null;
    }

}
