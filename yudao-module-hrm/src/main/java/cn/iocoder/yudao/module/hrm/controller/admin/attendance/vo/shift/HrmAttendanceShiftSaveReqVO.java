package cn.iocoder.yudao.module.hrm.controller.admin.attendance.vo.shift;

import cn.iocoder.yudao.framework.common.validation.InEnum;
import cn.iocoder.yudao.module.hrm.enums.attendance.HrmAttendanceShiftTypeEnum;
import com.fasterxml.jackson.annotation.JsonFormat;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.time.LocalDateTime;
import java.time.LocalTime;

@Schema(description = "管理后台 - HRM 考勤班次保存 Request VO")
@Data
public class HrmAttendanceShiftSaveReqVO {

    @Schema(description = "班次编号", example = "1024")
    private Long id;

    @Schema(description = "班次类型", example = "1")
    @NotNull(message = "班次类型不能为空")
    @InEnum(value = HrmAttendanceShiftTypeEnum.class, message = "班次类型必须是 {value}")
    private Integer type;

    @Schema(description = "班次名称", example = "标准班")
    @NotBlank(message = "班次名称不能为空")
    private String name;

    @Schema(description = "班次时长，单位分钟", example = "480")
    private Integer duration;

    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "HH:mm")
    @Schema(description = "第一段上班时间")
    private LocalTime start1;

    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "HH:mm")
    @Schema(description = "第一段下班时间")
    private LocalTime end1;

    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "HH:mm")
    @Schema(description = "第二段上班时间")
    private LocalTime start2;

    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "HH:mm")
    @Schema(description = "第二段下班时间")
    private LocalTime end2;

    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "HH:mm")
    @Schema(description = "第三段上班时间")
    private LocalTime start3;

    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "HH:mm")
    @Schema(description = "第三段下班时间")
    private LocalTime end3;

    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "HH:mm")
    @Schema(description = "第一段上班最早打卡时间")
    private LocalTime advanceCard1;

    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "HH:mm")
    @Schema(description = "第一段上班最晚打卡时间")
    private LocalTime lateCard1;

    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "HH:mm")
    @Schema(description = "第二段上班最早打卡时间")
    private LocalTime advanceCard2;

    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "HH:mm")
    @Schema(description = "第二段上班最晚打卡时间")
    private LocalTime lateCard2;

    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "HH:mm")
    @Schema(description = "第三段上班最早打卡时间")
    private LocalTime advanceCard3;

    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "HH:mm")
    @Schema(description = "第三段上班最晚打卡时间")
    private LocalTime lateCard3;

    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "HH:mm")
    @Schema(description = "第一段下班最早打卡时间")
    private LocalTime earlyCard1;

    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "HH:mm")
    @Schema(description = "第一段下班最晚打卡时间")
    private LocalTime postponeCard1;

    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "HH:mm")
    @Schema(description = "第二段下班最早打卡时间")
    private LocalTime earlyCard2;

    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "HH:mm")
    @Schema(description = "第二段下班最晚打卡时间")
    private LocalTime postponeCard2;

    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "HH:mm")
    @Schema(description = "第三段下班最早打卡时间")
    private LocalTime earlyCard3;

    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "HH:mm")
    @Schema(description = "第三段下班最晚打卡时间")
    private LocalTime postponeCard3;

    @Schema(description = "是否启用休息时间")
    private Boolean restTimeStatus;

    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "HH:mm")
    @Schema(description = "休息开始时间")
    private LocalTime restStartTime;

    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "HH:mm")
    @Schema(description = "休息结束时间")
    private LocalTime restEndTime;

    @Schema(description = "是否默认班次")
    private Boolean defaultSetting;

    @Schema(description = "生效时间")
    private LocalDateTime effectTime;

}
