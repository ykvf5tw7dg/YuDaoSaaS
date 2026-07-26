package cn.iocoder.yudao.module.fire.controller.admin.device.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;

@Schema(description = "管理后台 - 消防设备统计 Response VO")
@Data
public class DeviceStatisticsRespVO {

    @Schema(description = "设备总数", example = "12")
    private Integer total;

    @Schema(description = "正常设备数", example = "9")
    private Integer normalCount;

    @Schema(description = "故障设备数", example = "1")
    private Integer faultCount;

    @Schema(description = "在线设备数", example = "4")
    private Integer onlineCount;

    @Schema(description = "离线设备数", example = "6")
    private Integer offlineCount;

}
