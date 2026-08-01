package cn.iocoder.yudao.module.hrm.controller.admin.performance.vo.assessment;

import cn.iocoder.yudao.framework.common.pojo.PageParam;
import cn.iocoder.yudao.framework.common.validation.InEnum;
import cn.iocoder.yudao.module.hrm.enums.performance.assessment.HrmPerformanceAppealStatusEnum;
import cn.iocoder.yudao.module.hrm.enums.performance.plan.HrmPerformancePlanStatusEnum;
import cn.iocoder.yudao.module.hrm.enums.performance.plan.HrmPerformanceStageTypeEnum;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.util.List;

@Schema(description = "管理后台 - HRM 绩效计划员工分页 Request VO")
@Data
@EqualsAndHashCode(callSuper = true)
public class HrmPerformanceAssessmentPageReqVO extends PageParam {

    @Schema(description = "绩效计划编号")
    private Long planId;

    @Schema(description = "员工编号")
    private Long employeeId;

    @Schema(description = "员工编号列表")
    private List<Long> employeeIds;

    @Schema(description = "员工姓名或工号")
    private String search;

    @Schema(description = "部门编号")
    private Long deptId;

    @Schema(description = "聘用形式")
    private Integer employeeType;

    @Schema(description = "员工状态")
    private Integer employeeStatus;

    @InEnum(value = HrmPerformancePlanStatusEnum.class, message = "考核状态必须是 {value}")
    @Schema(description = "考核状态")
    private Integer status;

    @InEnum(value = HrmPerformanceStageTypeEnum.class, message = "阶段状态必须是 {value}")
    @Schema(description = "阶段状态")
    private Integer stageType;

    @InEnum(value = HrmPerformanceAppealStatusEnum.class, message = "申诉状态必须是 {value}")
    @Schema(description = "申诉状态")
    private Integer appealStatus;

    @Schema(description = "结果等级")
    private String resultLevel;

    @Schema(description = "结果等级是否为空")
    private Boolean resultLevelEmpty;

}
