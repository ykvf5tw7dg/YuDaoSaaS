package cn.iocoder.yudao.module.hrm.controller.admin.employee.vo.leaverecord;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Schema(description = "管理后台 - HRM 员工请假记录保存 Request VO")
@Data
public class HrmEmployeeLeaveRecordSaveReqVO {

    @Schema(description = "请假记录编号", example = "1024")
    private Long id;

    @Schema(description = "员工编号", requiredMode = Schema.RequiredMode.REQUIRED, example = "1")
    @NotNull(message = "员工不能为空")
    private Long employeeId;

    @Schema(description = "请假类型", requiredMode = Schema.RequiredMode.REQUIRED, example = "事假")
    @NotNull(message = "请假类型不能为空")
    private String type;

    @Schema(description = "请假开始时间", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotNull(message = "请假开始时间不能为空")
    private LocalDateTime startTime;

    @Schema(description = "请假结束时间", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotNull(message = "请假结束时间不能为空")
    private LocalDateTime endTime;

    @Schema(description = "请假时长，单位：天", requiredMode = Schema.RequiredMode.REQUIRED, example = "1")
    @NotNull(message = "请假天数不能为空")
    private BigDecimal day;

    @Schema(description = "请假理由", example = "家庭事务")
    private String reason;

    @Schema(description = "备注", example = "补充说明")
    private String remark;

}
