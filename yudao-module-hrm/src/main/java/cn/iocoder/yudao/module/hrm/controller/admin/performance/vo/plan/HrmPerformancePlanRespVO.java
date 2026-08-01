package cn.iocoder.yudao.module.hrm.controller.admin.performance.vo.plan;

import cn.iocoder.yudao.module.hrm.dal.dataobject.performance.config.HrmPerformanceAssessmentTemplateDO.AssessmentConfig;
import cn.iocoder.yudao.module.hrm.dal.dataobject.performance.plan.HrmPerformancePlanDO.HandlerStage;
import cn.iocoder.yudao.module.hrm.dal.dataobject.performance.plan.HrmPerformancePlanDO.ResultConfig;
import cn.iocoder.yudao.module.hrm.dal.dataobject.performance.plan.HrmPerformancePlanDO.ReviewStage;
import cn.iocoder.yudao.module.hrm.dal.dataobject.performance.plan.HrmPerformancePlanDO.Scope;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;

// TODO DONE @AI：字段按项目 VO 风格逐项分行，避免相邻字段连写。
@Schema(description = "管理后台 - HRM 绩效计划 Response VO")
@Data
public class HrmPerformancePlanRespVO {

    @Schema(description = "编号")
    private Long id;

    @Schema(description = "绩效计划名称")
    private String name;

    @Schema(description = "考核周期类型")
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

    @Schema(description = "考评范围列表")
    private List<Scope> scopes;

    @Schema(description = "考核模板编号")
    private Long assessmentTemplateId;

    @Schema(description = "考核配置快照")
    private AssessmentConfig assessmentConfig;

    @Schema(description = "结果模板编号")
    private Long resultTemplateId;

    @Schema(description = "结果配置快照")
    private ResultConfig resultConfig;

    @Schema(description = "指标设置类型")
    private Integer quotaSettingType;

    @Schema(description = "是否需要目标确认")
    private Boolean targetConfirmation;

    @Schema(description = "目标确认节点")
    private HandlerStage targetConfirmationStage;

    @Schema(description = "评分阶段列表")
    private List<ReviewStage> reviewStages;

    @Schema(description = "是否需要结果审核")
    private Boolean resultAudit;

    @Schema(description = "结果审核节点列表")
    private List<HandlerStage> resultAuditStages;

    @Schema(description = "是否需要结果确认")
    private Boolean resultConfirmation;

    @Schema(description = "申诉处理节点列表")
    private List<HandlerStage> appealStages;

    @Schema(description = "申诉超期天数")
    private Integer appealTimeoutDays;

    @Schema(description = "申诉超期处理方式")
    private Integer appealTimeoutAction;

    @Schema(description = "是否同步薪资")
    private Boolean syncToSalary;

    @Schema(description = "计薪月份")
    private String paidForMonth;

    @Schema(description = "各阶段员工数量")
    private Map<Integer, Long> stageCountMap;

    @Schema(description = "阶段状态")
    private Integer stageType;

    @Schema(description = "绩效计划状态")
    private Integer status;

    @Schema(description = "当前操作阶段")
    private Integer operationType;

    @Schema(description = "终止时间")
    private LocalDateTime terminateTime;

    @Schema(description = "考核模板名称")
    private String assessmentTemplateName;

    @Schema(description = "结果模板名称")
    private String resultTemplateName;

    @Schema(description = "员工数量")
    private Integer employeeCount;

    @Schema(description = "已完成数量")
    private Integer finishedCount;

    @Schema(description = "是否可开始评分")
    private Boolean scoringReady;

    @Schema(description = "是否可开始面谈")
    private Boolean interviewReady;

    @Schema(description = "是否可归档")
    private Boolean archiveReady;

    @Schema(description = "创建时间")
    private LocalDateTime createTime;

}
