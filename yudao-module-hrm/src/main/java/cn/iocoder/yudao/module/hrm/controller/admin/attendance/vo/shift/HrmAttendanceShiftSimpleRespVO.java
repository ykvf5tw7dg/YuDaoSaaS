package cn.iocoder.yudao.module.hrm.controller.admin.attendance.vo.shift;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

// TODO @AI：simple 是不是可以去掉哈？（注意，只需要返回必要的字段。）
@Schema(description = "管理后台 - HRM 考勤班次精简 Response VO")
@Data
public class HrmAttendanceShiftSimpleRespVO {

    @Schema(description = "班次编号", example = "1024")
    private Long id;

    @Schema(description = "班次名称", example = "标准班")
    private String name;

    @Schema(description = "班次类型", example = "1")
    private Integer type;

    @Schema(description = "班次时长，单位分钟", example = "480")
    private Integer duration;

}
