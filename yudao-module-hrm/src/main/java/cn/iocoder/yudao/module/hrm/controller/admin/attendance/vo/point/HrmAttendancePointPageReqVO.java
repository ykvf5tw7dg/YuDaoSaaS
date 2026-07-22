package cn.iocoder.yudao.module.hrm.controller.admin.attendance.vo.point;

import cn.iocoder.yudao.framework.common.pojo.PageParam;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;

@Schema(description = "管理后台 - HRM 打卡地点分页 Request VO")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
public class HrmAttendancePointPageReqVO extends PageParam {

    @Schema(description = "考勤点名称")
    private String name;

    @Schema(description = "考勤组编号")
    private Long groupId;

}
