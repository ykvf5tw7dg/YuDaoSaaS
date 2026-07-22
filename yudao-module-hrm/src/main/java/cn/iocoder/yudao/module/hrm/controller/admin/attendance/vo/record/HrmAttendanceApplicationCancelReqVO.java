package cn.iocoder.yudao.module.hrm.controller.admin.attendance.vo.record;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Schema(description = "管理后台 - HRM 考勤申请取消 Request VO")
@Data
public class HrmAttendanceApplicationCancelReqVO {

    @Schema(description = "编号")
    @NotNull(message = "申请记录不能为空")
    private Long id;

    @Schema(description = "考勤申请取消原因")
    @NotBlank(message = "取消原因不能为空")
    private String reason;

}
