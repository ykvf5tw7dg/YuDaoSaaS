package cn.iocoder.yudao.module.hrm.controller.admin.attendance.vo.wifi;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import lombok.Data;

@Schema(description = "管理后台 - HRM 考勤 WiFi 保存 Request VO")
@Data
public class HrmAttendanceWifiSaveReqVO {

    @Schema(description = "WiFi 编号", example = "1024")
    private Long id;

    @Schema(description = "考勤组编号", example = "1024")
    private Long groupId;

    @Schema(description = "WiFi 名称", example = "office_wifi")
    @NotBlank(message = "WiFi 名称不能为空")
    private String ssid;

    @Schema(description = "MAC 地址", example = "00:11:22:33:44:55")
    @NotBlank(message = "MAC 地址不能为空")
    @Pattern(regexp = "(?i)^((([0-9a-f]{2}:){5})|(([0-9a-f]{2}-){5}))[0-9a-f]{2}$",
            message = "MAC 地址格式不正确")
    private String mac;

}
