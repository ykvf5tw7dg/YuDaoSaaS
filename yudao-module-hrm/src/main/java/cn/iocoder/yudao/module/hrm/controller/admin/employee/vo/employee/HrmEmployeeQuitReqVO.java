package cn.iocoder.yudao.module.hrm.controller.admin.employee.vo.employee;

import cn.iocoder.yudao.framework.common.validation.InEnum;
import cn.iocoder.yudao.module.hrm.enums.employee.HrmEmployeeQuitReasonEnum;
import cn.iocoder.yudao.module.hrm.enums.employee.HrmEmployeeQuitTypeEnum;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.time.LocalDateTime;

@Schema(description = "管理后台 - HRM 员工离职 Request VO")
@Data
public class HrmEmployeeQuitReqVO {

    @Schema(description = "员工编号", requiredMode = Schema.RequiredMode.REQUIRED, example = "1")
    @NotNull(message = "员工编号不能为空")
    private Long employeeId;

    @Schema(description = "计划离职时间", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotNull(message = "计划离职时间不能为空")
    private LocalDateTime planQuitTime;

    @Schema(description = "申请离职时间", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotNull(message = "申请离职时间不能为空")
    private LocalDateTime applyQuitTime;

    @Schema(description = "薪资结算时间", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotNull(message = "薪资结算时间不能为空")
    private LocalDateTime salarySettlementTime;

    @Schema(description = "离职类型", requiredMode = Schema.RequiredMode.REQUIRED, example = "1")
    @NotNull(message = "离职类型不能为空")
    @InEnum(value = HrmEmployeeQuitTypeEnum.class, message = "离职类型必须是 {value}")
    private Integer type;

    @Schema(description = "离职原因", example = "1")
    @InEnum(value = HrmEmployeeQuitReasonEnum.class, message = "离职原因必须是 {value}")
    private Integer reason;

    @Schema(description = "备注")
    private String remark;

}
