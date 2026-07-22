package cn.iocoder.yudao.module.hrm.controller.admin.employee.vo.overtimerecord;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Schema(description = "管理后台 - HRM 员工加班记录保存 Request VO")
@Data
public class HrmEmployeeOvertimeRecordSaveReqVO {

    @Schema(description = "加班记录编号", example = "1024")
    private Long id;

    @Schema(description = "员工编号", requiredMode = Schema.RequiredMode.REQUIRED, example = "1")
    @NotNull(message = "员工不能为空")
    private Long employeeId;

    @Schema(description = "加班类型", requiredMode = Schema.RequiredMode.REQUIRED, example = "1")
    @NotNull(message = "加班类型不能为空")
    private Integer type;

    @Schema(description = "加班开始时间", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotNull(message = "加班开始时间不能为空")
    private LocalDateTime startTime;

    @Schema(description = "加班结束时间", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotNull(message = "加班结束时间不能为空")
    private LocalDateTime endTime;

    @Schema(description = "上班时间")
    private LocalDateTime attendanceTime;

    @Schema(description = "加班时长，单位：小时", requiredMode = Schema.RequiredMode.REQUIRED, example = "2")
    @NotNull(message = "加班时长不能为空")
    private BigDecimal hours;

}
