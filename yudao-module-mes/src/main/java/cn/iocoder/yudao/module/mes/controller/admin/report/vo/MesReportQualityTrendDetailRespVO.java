package cn.iocoder.yudao.module.mes.controller.admin.report.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.math.BigDecimal;
import java.util.List;

@Schema(description = "管理后台 - MES 质量趋势详情 Response VO")
@Data
public class MesReportQualityTrendDetailRespVO {

    @Schema(description = "SPC 控制图数据")
    private SpcData spcData;

    @Schema(description = "缺陷 Pareto")
    private List<MesReportOeeDetailRespVO.ParetoItem> defectPareto;

    @Schema(description = "质量 KPI")
    private QualityKpi kpiData;

    @Schema(description = "工作站×缺陷类型热力矩阵")
    private List<WorkstationDefectItem> defectHeatmap;

    @Data
    @Schema(description = "SPC 数据")
    public static class SpcData {
        @Schema(description = "日期列表")
        private List<String> dates;
        @Schema(description = "每日合格率值")
        private List<BigDecimal> values;
        @Schema(description = "均值", example = "97.5")
        private BigDecimal mean;
        @Schema(description = "上控制限 UCL", example = "99.5")
        private BigDecimal ucl;
        @Schema(description = "下控制限 LCL", example = "95.5")
        private BigDecimal lcl;
    }

    @Data
    @Schema(description = "质量 KPI")
    public static class QualityKpi {
        @Schema(description = "一次合格率(%)", example = "97.5")
        private BigDecimal firstPassRate;
        @Schema(description = "一次合格率环比变化", example = "1.2")
        private BigDecimal firstPassRateChange;
        @Schema(description = "不良率(%)", example = "2.5")
        private BigDecimal defectRate;
        @Schema(description = "不良率环比变化", example = "-0.5")
        private BigDecimal defectRateChange;
        @Schema(description = "报废率(%)", example = "0.8")
        private BigDecimal scrapRate;
        @Schema(description = "报废率环比变化", example = "0.1")
        private BigDecimal scrapRateChange;
    }

    @Data
    @Schema(description = "工作站缺陷项")
    public static class WorkstationDefectItem {
        @Schema(description = "工作站名称", example = "CNC工作站")
        private String workstationName;
        @Schema(description = "缺陷类型", example = "尺寸超差")
        private String defectType;
        @Schema(description = "数量", example = "10")
        private Long count;
    }
}
