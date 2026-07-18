package cn.iocoder.yudao.module.oa.controller.admin.schedule.vo.schedule;

import cn.idev.excel.annotation.ExcelIgnoreUnannotated;
import cn.idev.excel.annotation.ExcelProperty;
import com.fasterxml.jackson.annotation.JsonFormat;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;

import java.time.LocalDateTime;

import static cn.iocoder.yudao.framework.common.util.date.DateUtils.FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND;

@Schema(description = "管理后台 - 日程管理 Response VO")
@Data
@ExcelIgnoreUnannotated
public class ScheduleRespVO {

    @Schema(description = "ID", requiredMode = Schema.RequiredMode.REQUIRED, example = "18149")
    @ExcelProperty("ID")
    private Long id;

    @Schema(description = "日程标题", requiredMode = Schema.RequiredMode.REQUIRED, example = "项目周会")
    @ExcelProperty("日程标题")
    private String title;

    @Schema(description = "日程类型：meeting-会议, personal-个人, task-任务", example = "meeting")
    @ExcelProperty("日程类型")
    private String scheduleType;

    @Schema(description = "开始时间", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("开始时间")
    @JsonFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private LocalDateTime startTime;

    @Schema(description = "结束时间", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("结束时间")
    @JsonFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private LocalDateTime endTime;

    @Schema(description = "是否全天", example = "false")
    @ExcelProperty("是否全天")
    private Boolean allDay;

    @Schema(description = "地点", example = "3号会议室")
    @ExcelProperty("地点")
    private String location;

    @Schema(description = "描述", example = "讨论本周项目进展")
    @ExcelProperty("描述")
    private String description;

    @Schema(description = "参与人IDs，逗号分隔", example = "1,2,3")
    @ExcelProperty("参与人IDs")
    private String participants;

    @Schema(description = "颜色标记", example = "#1890ff")
    @ExcelProperty("颜色标记")
    private String color;

    @Schema(description = "提前提醒分钟数", example = "15")
    @ExcelProperty("提前提醒分钟数")
    private Integer remindBefore;

    @Schema(description = "状态（0正常 1取消）", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("状态")
    private Integer status;

    @Schema(description = "创建时间", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("创建时间")
    private LocalDateTime createTime;

    @Schema(description = "更新时间", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("更新时间")
    private LocalDateTime updateTime;

}
