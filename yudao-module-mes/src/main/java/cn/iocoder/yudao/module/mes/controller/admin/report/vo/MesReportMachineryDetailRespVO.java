package cn.iocoder.yudao.module.mes.controller.admin.report.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

@Schema(description = "管理后台 - MES 设备状态分布详情 Response VO")
@Data
public class MesReportMachineryDetailRespVO {

    @Schema(description = "设备卡片列表（按车间分组）")
    private List<MachineryCardItem> cardList;

    @Schema(description = "状态占比（饼图）")
    private List<MesReportSharedStatusRespVO.StatusRatioItem> statusPieData;

    @Schema(description = "实时设备列表")
    private List<MachineryRealtimeItem> realtimeList;

    @Data
    @Schema(description = "设备卡片项")
    public static class MachineryCardItem {
        @Schema(description = "设备ID", example = "1")
        private Long id;
        @Schema(description = "设备编码", example = "MC-001")
        private String code;
        @Schema(description = "设备名称", example = "CNC加工中心")
        private String name;
        @Schema(description = "车间名称", example = "一车间")
        private String workshopName;
        @Schema(description = "设备状态", example = "2")
        private Integer status;
        @Schema(description = "设备状态名", example = "生产中")
        private String statusName;
    }

    @Data
    @Schema(description = "设备实时详情项")
    public static class MachineryRealtimeItem {
        @Schema(description = "设备ID", example = "1")
        private Long id;
        @Schema(description = "设备编码", example = "MC-001")
        private String code;
        @Schema(description = "设备名称", example = "CNC加工中心")
        private String name;
        @Schema(description = "设备状态", example = "2")
        private Integer status;
        @Schema(description = "设备状态名", example = "生产中")
        private String statusName;
        @Schema(description = "当前加工工单号", example = "WO-001")
        private String workOrderCode;
        @Schema(description = "累计运行时长(小时)", example = "120.5")
        private BigDecimal runningHours;
        @Schema(description = "距下次维保(天)", example = "15")
        private Integer maintenanceDays;
        @Schema(description = "车间名称", example = "一车间")
        private String workshopName;
    }

    @Data
    @Schema(description = "设备24h时间线响应")
    public static class MachineryTimelineRespVO {
        @Schema(description = "设备ID", example = "1")
        private Long machineryId;
        @Schema(description = "设备名称", example = "CNC加工中心")
        private String machineryName;
        @Schema(description = "OEE(%)", example = "85.3")
        private BigDecimal oee;
        @Schema(description = "可用率(%)", example = "92.0")
        private BigDecimal availability;
        @Schema(description = "性能(%)", example = "95.0")
        private BigDecimal performance;
        @Schema(description = "质量(%)", example = "97.5")
        private BigDecimal quality;
        @Schema(description = "每日产量趋势")
        private List<TimelineItem> timelineList;
    }

    @Data
    @Schema(description = "时间线项")
    public static class TimelineItem {
        @Schema(description = "日期", example = "2026-07-01")
        private String date;
        @Schema(description = "产量", example = "100.0")
        private BigDecimal quantity;
        @Schema(description = "合格品数量", example = "97.0")
        private BigDecimal qualifiedQuantity;
        @Schema(description = "不良品数量", example = "3.0")
        private BigDecimal unqualifiedQuantity;
    }
}
