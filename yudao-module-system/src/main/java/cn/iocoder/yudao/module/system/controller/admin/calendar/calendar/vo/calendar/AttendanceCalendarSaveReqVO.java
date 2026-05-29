package cn.iocoder.yudao.module.system.controller.admin.calendar.vo.calendar;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.time.LocalDate;

@Schema(description = "管理后台 - 出勤日历保存 Request VO")
@Data
public class AttendanceCalendarSaveReqVO {

    @Schema(description = "主键 ID", example = "1")
    private Long calendarId;

    @Schema(description = "日期", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotNull(message = "日期不能为空")
    private LocalDate workDate;

    @Schema(description = "日期类型", requiredMode = Schema.RequiredMode.REQUIRED, example = "1")
    @NotNull(message = "日期类型不能为空")
    private Integer dayType;

    @Schema(description = "节日名称", example = "春节")
    private String holidayName;

    @Schema(description = "是否计薪", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotNull(message = "计薪标记不能为空")
    private Boolean isPaid;

    @Schema(description = "默认班次 ID", example = "1")
    private Long shiftId;

    @Schema(description = "组织 ID", requiredMode = Schema.RequiredMode.REQUIRED, example = "0")
    @NotNull(message = "组织不能为空")
    private Long orgId;
}
