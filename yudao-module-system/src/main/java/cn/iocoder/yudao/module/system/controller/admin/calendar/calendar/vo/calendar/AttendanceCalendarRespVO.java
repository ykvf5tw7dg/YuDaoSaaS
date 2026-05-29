package cn.iocoder.yudao.module.system.controller.admin.calendar.vo.calendar;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Schema(description = "管理后台 - 出勤日历 Response VO")
@Data
public class AttendanceCalendarRespVO {

    @Schema(description = "主键 ID", example = "1")
    private Long calendarId;

    @Schema(description = "日期")
    private LocalDate workDate;

    @Schema(description = "日期类型", example = "1")
    private Integer dayType;

    @Schema(description = "节日名称", example = "春节")
    private String holidayName;

    @Schema(description = "是否计薪", example = "true")
    private Boolean isPaid;

    @Schema(description = "默认班次 ID", example = "1")
    private Long shiftId;

    @Schema(description = "组织 ID", example = "0")
    private Long orgId;

    @Schema(description = "创建时间")
    private LocalDateTime createTime;

    @Schema(description = "更新时间")
    private LocalDateTime updateTime;
}
