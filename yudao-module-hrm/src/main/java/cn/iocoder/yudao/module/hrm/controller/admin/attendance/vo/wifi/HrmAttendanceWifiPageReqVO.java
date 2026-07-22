package cn.iocoder.yudao.module.hrm.controller.admin.attendance.vo.wifi;

import cn.iocoder.yudao.framework.common.pojo.PageParam;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;

@Schema(description = "管理后台 - HRM 考勤 WiFi 分页 Request VO")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
public class HrmAttendanceWifiPageReqVO extends PageParam {

    @Schema(description = "WiFi 名称")
    private String ssid;

    @Schema(description = "考勤组编号")
    private Long groupId;

}
