package cn.iocoder.yudao.module.hrm.controller.admin.attendance.vo.rule;

import cn.iocoder.yudao.framework.common.pojo.PageParam;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;

@Schema(description = "管理后台 - HRM 考勤规则分页 Request VO")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
public class HrmAttendanceRulePageReqVO extends PageParam {

    @Schema(description = "规则名称", example = "标准")
    private String name;

    @Schema(description = "是否默认配置", example = "0")
    private Boolean defaultSetting;

}
