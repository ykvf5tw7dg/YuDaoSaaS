package cn.iocoder.yudao.module.hrm.controller.admin.attendance.vo.report;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.time.LocalDate;

@Schema(description = "管理后台 - HRM 团队每日考勤汇总 Request VO")
@Data
public class HrmAttendanceTeamDailyTotalReqVO {

    @Schema(description = "员工姓名或工号，模糊匹配", example = "张三")
    private String search;

    @Schema(description = "部门编号", example = "100")
    private Long deptId;

    @Schema(description = "考勤日期", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotNull(message = "考勤日期不能为空")
    private LocalDate attendanceDate;

}
