package cn.iocoder.yudao.module.mes.controller.admin.report.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.math.BigDecimal;
import java.util.List;

@Schema(description = "管理后台 - MES 生产趋势详情 Response VO")
@Data
public class MesReportProductionTrendDetailRespVO {

    @Schema(description = "计划/实际 KPI 列表")
    private List<PlanActualKpi> kpiList;

    @Schema(description = "每日趋势数据（双Y轴混合图）")
    private List<TrendOverlayItem> overlayList;

    @Schema(description = "工单甘特图数据")
    private List<WorkOrderGanttItem> ganttList;

    @Schema(description = "瓶颈工序汇总")
    private List<BottleneckItem> bottleneckList;

    @Data
    @Schema(description = "计划/实际 KPI")
    public static class PlanActualKpi {
        @Schema(description = "KPI 名称", example = "计划产量")
        private String name;
        @Schema(description = "数值", example = "1000.0")
        private BigDecimal value;
        @Schema(description = "达成率(%)，仅实际产量有值", example = "95.5")
        private BigDecimal rate;
    }

    @Data
    @Schema(description = "趋势叠加项")
    public static class TrendOverlayItem {
        @Schema(description = "日期", example = "2026-07-01")
        private String date;
        @Schema(description = "计划产量", example = "100.0")
        private BigDecimal planQuantity;
        @Schema(description = "实际产量", example = "95.0")
        private BigDecimal actualQuantity;
        @Schema(description = "达成率(%)", example = "95.0")
        private BigDecimal rate;
        @Schema(description = "OEE(%)", example = "85.3")
        private BigDecimal oee;
    }

    @Data
    @Schema(description = "工单甘特图项")
    public static class WorkOrderGanttItem {
        @Schema(description = "工单名称", example = "WO-001")
        private String name;
        @Schema(description = "开始日期", example = "2026-07-01")
        private String startDate;
        @Schema(description = "结束日期", example = "2026-07-05")
        private String endDate;
        @Schema(description = "状态", example = "1")
        private Integer status;
        @Schema(description = "状态名", example = "已确认")
        private String statusName;
    }

    @Data
    @Schema(description = "瓶颈工序项")
    public static class BottleneckItem {
        @Schema(description = "工序名称", example = "CNC精加工")
        private String processName;
        @Schema(description = "工作站名称", example = "CNC工作站")
        private String workstationName;
        @Schema(description = "排产任务数", example = "50")
        private Long scheduledCount;
        @Schema(description = "积压数", example = "15")
        private Long backlogCount;
        @Schema(description = "利用率(%)", example = "120.5")
        private BigDecimal utilization;
    }
}
