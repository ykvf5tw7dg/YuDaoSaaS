package cn.iocoder.yudao.module.hrm.controller.admin.attendance.vo.record;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Schema(description = "管理后台 - HRM 加班记录保存 Request VO")
@Data
public class HrmAttendanceOvertimeRecordSaveReqVO {

    @Schema(description = "编号")
    private Long id;

    @Schema(description = "员工编号")
    @NotNull(message = "员工不能为空")
    private Long employeeId;

    @Schema(description = "考勤加班记录类型")
    @NotNull(message = "加班类型不能为空")
    private Integer type;

    @Schema(description = "开始时间")
    @NotNull(message = "加班开始时间不能为空")
    private LocalDateTime startTime;

    @Schema(description = "结束时间")
    @NotNull(message = "加班结束时间不能为空")
    private LocalDateTime endTime;

    @Schema(description = "应打卡时间")
    private LocalDateTime attendanceTime;

    @Schema(description = "小时数")
    @NotNull(message = "加班时长不能为空")
    private BigDecimal hours;

}
