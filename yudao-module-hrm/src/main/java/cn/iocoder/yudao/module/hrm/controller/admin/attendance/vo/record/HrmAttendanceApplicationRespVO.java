package cn.iocoder.yudao.module.hrm.controller.admin.attendance.vo.record;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

@Schema(description = "管理后台 - HRM 考勤申请 Response VO")
@Data
public class HrmAttendanceApplicationRespVO {

    @Schema(description = "编号")
    private Long id;

    @Schema(description = "流程实例编号")
    private String processInstanceId;

}
