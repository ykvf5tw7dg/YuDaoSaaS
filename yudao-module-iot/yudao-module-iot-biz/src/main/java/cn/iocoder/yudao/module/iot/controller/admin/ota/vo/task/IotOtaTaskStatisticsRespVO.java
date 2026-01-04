package cn.iocoder.yudao.module.iot.controller.admin.ota.vo.task;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.math.BigDecimal;

@Schema(description = "管理后台 - OTA 任务统计 Response VO")
@Data
public class IotOtaTaskStatisticsRespVO {

    // ========== PUSH 模式统计 ==========
    
    @Schema(description = "PUSH 在线推送总数", requiredMode = Schema.RequiredMode.REQUIRED, example = "100")
    private Long pushOnlineTotalCount;

    @Schema(description = "PUSH 在线推送成功数", requiredMode = Schema.RequiredMode.REQUIRED, example = "95")
    private Long pushOnlineSuccessCount;

    @Schema(description = "PUSH 成功率", requiredMode = Schema.RequiredMode.REQUIRED, example = "95.0")
    private BigDecimal pushSuccessRate;

    // ========== PULL 模式统计 ==========

    @Schema(description = "PULL 离线消息总数", requiredMode = Schema.RequiredMode.REQUIRED, example = "50")
    private Long pullOfflineCount;

    @Schema(description = "PULL 已送达数量（设备已拉取）", requiredMode = Schema.RequiredMode.REQUIRED, example = "30")
    private Long pullDeliveredCount;

    @Schema(description = "今日新增 PULL 消息数", requiredMode = Schema.RequiredMode.REQUIRED, example = "10")
    private Long pullTodayCount;

    // ========== 设备统计 ==========

    @Schema(description = "总设备数", requiredMode = Schema.RequiredMode.REQUIRED, example = "1000")
    private Long totalDeviceCount;

    @Schema(description = "在线设备数", requiredMode = Schema.RequiredMode.REQUIRED, example = "800")
    private Long onlineDeviceCount;

    @Schema(description = "离线设备数", requiredMode = Schema.RequiredMode.REQUIRED, example = "200")
    private Long offlineDeviceCount;

    @Schema(description = "离线设备比例", requiredMode = Schema.RequiredMode.REQUIRED, example = "20.0")
    private BigDecimal offlineRate;

    // ========== 任务完成率 ==========

    @Schema(description = "总任务数", requiredMode = Schema.RequiredMode.REQUIRED, example = "150")
    private Long totalTaskCount;

    @Schema(description = "已完成任务数（成功+失败）", requiredMode = Schema.RequiredMode.REQUIRED, example = "120")
    private Long completedTaskCount;

    @Schema(description = "任务完成率", requiredMode = Schema.RequiredMode.REQUIRED, example = "80.0")
    private BigDecimal completionRate;

}
