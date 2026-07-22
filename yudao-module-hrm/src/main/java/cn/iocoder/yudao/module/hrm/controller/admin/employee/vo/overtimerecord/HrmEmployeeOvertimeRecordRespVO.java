package cn.iocoder.yudao.module.hrm.controller.admin.employee.vo.overtimerecord;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Schema(description = "管理后台 - HRM 员工加班记录 Response VO")
@Data
public class HrmEmployeeOvertimeRecordRespVO {

    @Schema(description = "加班记录编号", requiredMode = Schema.RequiredMode.REQUIRED, example = "1024")
    private Long id;

    @Schema(description = "员工编号", requiredMode = Schema.RequiredMode.REQUIRED, example = "1")
    private Long employeeId;

    @Schema(description = "加班类型", example = "1")
    private Integer type;

    @Schema(description = "加班开始时间")
    private LocalDateTime startTime;

    @Schema(description = "加班结束时间")
    private LocalDateTime endTime;

    @Schema(description = "上班时间")
    private LocalDateTime attendanceTime;

    @Schema(description = "加班时长，单位：小时", example = "2")
    private BigDecimal hours;

    @Schema(description = "审批状态", example = "2")
    private Integer approvalStatus;

    @Schema(description = "BPM 流程实例编号", example = "123456")
    private String processInstanceId;

    @Schema(description = "审批完成时间")
    private LocalDateTime approvalTime;

    @Schema(description = "审批或取消原因", example = "管理员补录")
    private String approvalReason;

    @Schema(description = "创建时间", requiredMode = Schema.RequiredMode.REQUIRED)
    private LocalDateTime createTime;

}
