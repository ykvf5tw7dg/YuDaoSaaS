package cn.iocoder.yudao.module.hrm.controller.admin.employee.vo.leaverecord;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Schema(description = "管理后台 - HRM 员工请假记录 Response VO")
@Data
public class HrmEmployeeLeaveRecordRespVO {

    @Schema(description = "请假记录编号", requiredMode = Schema.RequiredMode.REQUIRED, example = "1024")
    private Long id;

    @Schema(description = "员工编号", requiredMode = Schema.RequiredMode.REQUIRED, example = "1")
    private Long employeeId;

    @Schema(description = "请假类型", example = "事假")
    private String type;

    @Schema(description = "请假开始时间")
    private LocalDateTime startTime;

    @Schema(description = "请假结束时间")
    private LocalDateTime endTime;

    @Schema(description = "请假时长，单位：天", example = "1")
    private BigDecimal day;

    @Schema(description = "请假理由", example = "家庭事务")
    private String reason;

    @Schema(description = "备注", example = "补充说明")
    private String remark;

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
