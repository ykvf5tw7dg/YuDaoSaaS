package cn.iocoder.yudao.module.mes.controller.admin.report.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.math.BigDecimal;
import java.util.List;

@Schema(description = "管理后台 - MES OEE 能效分析 Response VO")
@Data
public class MesReportOeeDetailRespVO {

    @Schema(description = "OEE 综合值", example = "85.5")
    private BigDecimal oee;

    @Schema(description = "可用率", example = "92.0")
    private BigDecimal availability;

    @Schema(description = "性能开动率", example = "95.0")
    private BigDecimal performance;

    @Schema(description = "合格品率", example = "97.5")
    private BigDecimal quality;

    @Schema(description = "OEE 环比变化", example = "2.3")
    private BigDecimal oeeChange;

    @Schema(description = "可用率环比变化", example = "1.0")
    private BigDecimal availabilityChange;

    @Schema(description = "性能环比变化", example = "-0.5")
    private BigDecimal performanceChange;

    @Schema(description = "质量环比变化", example = "1.8")
    private BigDecimal qualityChange;

    @Schema(description = "OEE 趋势（每日）")
    private List<OeeTrendItem> trendList;

    @Schema(description = "停机原因 Pareto")
    private List<ParetoItem> downtimePareto;

    @Schema(description = "设备 OEE 排行")
    private List<EquipmentOeeItem> equipmentList;

    @Data
    @Schema(description = "OEE 趋势项")
    public static class OeeTrendItem {
        @Schema(description = "日期", example = "2026-07-01")
        private String date;
        @Schema(description = "设备运行率(%)", example = "92.0")
        private BigDecimal availability;
        @Schema(description = "性能开动率(%)", example = "95.0")
        private BigDecimal performance;
        @Schema(description = "合格率(%)", example = "97.5")
        private BigDecimal quality;
        @Schema(description = "OEE(%)", example = "85.0")
        private BigDecimal oee;
    }

    @Data
    @Schema(description = "Pareto 项")
    public static class ParetoItem {
        @Schema(description = "名称", example = "设备故障")
        private String name;
        @Schema(description = "数量", example = "15")
        private Long count;
    }

    @Data
    @Schema(description = "设备 OEE 排行项")
    public static class EquipmentOeeItem {
        @Schema(description = "设备ID", example = "1")
        private Long machineryId;
        @Schema(description = "设备编码", example = "MC-001")
        private String machineryCode;
        @Schema(description = "设备名称", example = "CNC加工中心")
        private String machineryName;
        @Schema(description = "可用率(%)", example = "92.0")
        private BigDecimal availability;
        @Schema(description = "性能(%)", example = "95.0")
        private BigDecimal performance;
        @Schema(description = "质量(%)", example = "97.5")
        private BigDecimal quality;
        @Schema(description = "OEE(%)", example = "85.0")
        private BigDecimal oee;
    }
}
