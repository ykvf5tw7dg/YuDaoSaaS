package cn.iocoder.yudao.module.hrm.controller.admin.attendance.vo.group;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

// TODO @AI：simple 是不是可以去掉哈？（注意，只需要返回必要的字段。）
@Schema(description = "管理后台 - HRM 考勤组精简 Response VO")
@Data
public class HrmAttendanceGroupSimpleRespVO {

    @Schema(description = "编号")
    private Long id;

    @Schema(description = "考勤组名称")
    private String name;

    @Schema(description = "考勤规则编号")
    private Long ruleId;

    @Schema(description = "是否默认考勤组")
    private Boolean defaultSetting;

}
