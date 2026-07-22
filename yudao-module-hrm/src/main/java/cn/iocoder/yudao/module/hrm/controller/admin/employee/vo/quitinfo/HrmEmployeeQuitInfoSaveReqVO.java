package cn.iocoder.yudao.module.hrm.controller.admin.employee.vo.quitinfo;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Schema(description = "管理后台 - HRM 员工离职信息保存 Request VO")
@Data
public class HrmEmployeeQuitInfoSaveReqVO {

    @Schema(description = "离职信息编号", example = "1024")
    private Long id;

    @Schema(description = "员工编号", requiredMode = Schema.RequiredMode.REQUIRED, example = "1")
    @NotNull(message = "员工编号不能为空")
    private Long employeeId;

    @Schema(description = "计划离职时间")
    @NotNull(message = "计划离职时间不能为空")
    private LocalDateTime planQuitTime;

    @Schema(description = "申请离职日期")
    private LocalDate applyQuitTime;

    @Schema(description = "薪资结算日期")
    private LocalDate salarySettlementTime;

    @Schema(description = "离职类型", example = "1")
    private Integer type;

    @Schema(description = "离职原因", example = "1")
    private Integer reason;

    @Schema(description = "备注")
    private String remark;

}
