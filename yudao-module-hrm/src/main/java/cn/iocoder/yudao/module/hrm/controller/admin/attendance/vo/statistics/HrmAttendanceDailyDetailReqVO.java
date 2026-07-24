package cn.iocoder.yudao.module.hrm.controller.admin.attendance.vo.statistics;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.time.LocalDate;

@Schema(description = "管理后台 - HRM 员工每日考勤明细 Request VO")
@Data
public class HrmAttendanceDailyDetailReqVO {

    @Schema(description = "员工编号")
    @NotNull(message = "员工不能为空")
    private Long employeeId;

    @Schema(description = "考勤日期")
    @NotNull(message = "考勤日期不能为空")
    private LocalDate attendanceDate;

}
