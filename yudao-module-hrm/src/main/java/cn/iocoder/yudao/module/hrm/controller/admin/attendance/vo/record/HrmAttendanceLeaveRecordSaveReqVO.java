package cn.iocoder.yudao.module.hrm.controller.admin.attendance.vo.record;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Schema(description = "管理后台 - HRM 请假记录保存 Request VO")
@Data
public class HrmAttendanceLeaveRecordSaveReqVO {

    @Schema(description = "编号")
    private Long id;

    @Schema(description = "员工编号")
    @NotNull(message = "员工不能为空")
    private Long employeeId;

    @Schema(description = "考勤请假记录类型")
    @NotNull(message = "请假类型不能为空")
    private String type;

    @Schema(description = "开始时间")
    @NotNull(message = "请假开始时间不能为空")
    private LocalDateTime startTime;

    @Schema(description = "结束时间")
    @NotNull(message = "请假结束时间不能为空")
    private LocalDateTime endTime;

    @Schema(description = "天数")
    @NotNull(message = "请假天数不能为空")
    private BigDecimal day;

    @Schema(description = "考勤请假记录原因")
    private String reason;

    @Schema(description = "备注")
    private String remark;

}
