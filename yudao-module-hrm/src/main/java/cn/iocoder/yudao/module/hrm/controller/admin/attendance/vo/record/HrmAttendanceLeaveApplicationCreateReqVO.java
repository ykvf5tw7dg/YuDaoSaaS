package cn.iocoder.yudao.module.hrm.controller.admin.attendance.vo.record;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Schema(description = "管理后台 - HRM 员工请假申请 Request VO")
@Data
public class HrmAttendanceLeaveApplicationCreateReqVO {

    @Schema(description = "考勤请假申请类型")
    @NotBlank(message = "请假类型不能为空")
    private String type;

    @Schema(description = "开始时间")
    @NotNull(message = "请假开始时间不能为空")
    private LocalDateTime startTime;

    @Schema(description = "结束时间")
    @NotNull(message = "请假结束时间不能为空")
    private LocalDateTime endTime;

    @Schema(description = "天数")
    @NotNull(message = "请假天数不能为空")
    @Positive(message = "请假天数必须大于 0")
    private BigDecimal day;

    @Schema(description = "考勤请假申请原因")
    @NotBlank(message = "请假事由不能为空")
    private String reason;

    @Schema(description = "备注")
    private String remark;

}
