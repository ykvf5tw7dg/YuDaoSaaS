package cn.iocoder.yudao.module.hrm.controller.admin.attendance.vo.wifi;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.time.LocalDateTime;

@Schema(description = "管理后台 - HRM 考勤 WiFi Response VO")
@Data
public class HrmAttendanceWifiRespVO {

    @Schema(description = "WiFi 编号", example = "1024")
    private Long id;

    @Schema(description = "考勤组编号", example = "1024")
    private Long groupId;

    @Schema(description = "WiFi 名称", example = "office_wifi")
    private String ssid;

    @Schema(description = "MAC 地址", example = "00:11:22:33:44:55")
    private String mac;

    @Schema(description = "创建时间")
    private LocalDateTime createTime;

}
