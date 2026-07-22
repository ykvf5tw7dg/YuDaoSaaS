package cn.iocoder.yudao.module.hrm.controller.admin.attendance.vo.group;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.time.LocalDate;

@Schema(description = "管理后台 - HRM 考勤组特殊日期 VO")
@Data
public class HrmAttendanceGroupSpecialDateVO {

    @Schema(description = "特殊日期", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotNull(message = "特殊日期不能为空")
    private LocalDate date;

    @Schema(description = "班次编号", requiredMode = Schema.RequiredMode.REQUIRED, example = "1024")
    @NotNull(message = "班次不能为空")
    private Long shiftId;

}
