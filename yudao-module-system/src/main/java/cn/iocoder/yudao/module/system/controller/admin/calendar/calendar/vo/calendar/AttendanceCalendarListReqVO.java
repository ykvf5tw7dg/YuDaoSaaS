package cn.iocoder.yudao.module.system.controller.admin.calendar.vo.calendar;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

@Schema(description = "管理后台 - 出勤日历列表 Request VO")
@Data
public class AttendanceCalendarListReqVO {

    @Schema(description = "年份", example = "2026")
    private Integer year;

    @Schema(description = "组织 ID", example = "0")
    private Long orgId;
}
