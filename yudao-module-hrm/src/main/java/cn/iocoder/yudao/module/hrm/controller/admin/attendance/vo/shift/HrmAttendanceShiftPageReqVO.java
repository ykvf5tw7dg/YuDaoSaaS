package cn.iocoder.yudao.module.hrm.controller.admin.attendance.vo.shift;

import cn.iocoder.yudao.framework.common.pojo.PageParam;
import cn.iocoder.yudao.framework.common.validation.InEnum;
import cn.iocoder.yudao.module.hrm.enums.attendance.HrmAttendanceShiftTypeEnum;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;

@Schema(description = "管理后台 - HRM 考勤班次分页 Request VO")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
public class HrmAttendanceShiftPageReqVO extends PageParam {

    @Schema(description = "班次名称", example = "标准")
    private String name;

    @Schema(description = "班次类型", example = "1")
    @InEnum(value = HrmAttendanceShiftTypeEnum.class, message = "班次类型必须是 {value}")
    private Integer type;

    @Schema(description = "是否默认配置", example = "0")
    private Boolean defaultSetting;

}
