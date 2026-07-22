package cn.iocoder.yudao.module.hrm.controller.admin.attendance.vo.rule;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

@Schema(description = "管理后台 - HRM 考勤规则精简 Response VO")
@Data
public class HrmAttendanceRuleSimpleRespVO {

    @Schema(description = "规则编号", example = "1024")
    private Long id;

    @Schema(description = "规则名称", example = "标准考勤规则")
    private String name;

}
