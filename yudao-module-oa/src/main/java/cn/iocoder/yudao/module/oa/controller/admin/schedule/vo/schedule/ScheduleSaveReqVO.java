package cn.iocoder.yudao.module.oa.controller.admin.schedule.vo.schedule;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;

import java.time.LocalDateTime;
import jakarta.validation.constraints.*;

@Schema(description = "管理后台 - 日程管理新增/修改 Request VO")
@Data
public class ScheduleSaveReqVO {

    @Schema(description = "ID", requiredMode = Schema.RequiredMode.REQUIRED, example = "18149")
    private Long id;

    @Schema(description = "日程标题", requiredMode = Schema.RequiredMode.REQUIRED, example = "项目周会")
    @NotEmpty(message = "日程标题不能为空")
    private String title;

    @Schema(description = "日程类型：meeting-会议, personal-个人, task-任务", example = "meeting")
    private String scheduleType;

    @Schema(description = "开始时间", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotNull(message = "开始时间不能为空")
    private LocalDateTime startTime;

    @Schema(description = "结束时间", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotNull(message = "结束时间不能为空")
    private LocalDateTime endTime;

    @Schema(description = "是否全天", example = "false")
    private Boolean allDay;

    @Schema(description = "地点", example = "3号会议室")
    private String location;

    @Schema(description = "描述", example = "讨论本周项目进展")
    private String description;

    @Schema(description = "参与人IDs，逗号分隔", example = "1,2,3")
    private String participants;

    @Schema(description = "颜色标记", example = "#1890ff")
    private String color;

    @Schema(description = "提前提醒分钟数", example = "15")
    private Integer remindBefore;

    @Schema(description = "状态（0正常 1取消）")
    private Integer status;

}
