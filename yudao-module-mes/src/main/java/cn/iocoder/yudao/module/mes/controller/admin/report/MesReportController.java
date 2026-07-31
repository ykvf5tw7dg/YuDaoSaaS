package cn.iocoder.yudao.module.mes.controller.admin.report;

import cn.iocoder.yudao.framework.common.pojo.CommonResult;
import cn.iocoder.yudao.module.mes.controller.admin.report.vo.*;
import cn.iocoder.yudao.module.mes.service.report.MesReportService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.annotation.Resource;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

import static cn.iocoder.yudao.framework.common.pojo.CommonResult.success;

@Tag(name = "管理后台 - MES 报表")
@RestController
@RequestMapping("/mes/report")
@Validated
public class MesReportController {

    @Resource
    private MesReportService reportService;

    @GetMapping("/summary")
    @Operation(summary = "获得报表汇总统计")
    @PreAuthorize("@ss.hasPermission('mes:report:query')")
    public CommonResult<MesReportSummaryRespVO> getSummary() {
        return success(reportService.getSummary());
    }

    @GetMapping("/work-order-status")
    @Operation(summary = "获得工单状态分布")
    @PreAuthorize("@ss.hasPermission('mes:report:query')")
    public CommonResult<List<MesReportWorkOrderStatusRespVO>> getWorkOrderStatusDistribution() {
        return success(reportService.getWorkOrderStatusDistribution());
    }

    @GetMapping("/production-trend")
    @Operation(summary = "获得生产趋势")
    @Parameter(name = "days", description = "天数", example = "7")
    @PreAuthorize("@ss.hasPermission('mes:report:query')")
    public CommonResult<List<MesReportProductionTrendRespVO>> getProductionTrend(
            @RequestParam(value = "days", defaultValue = "7") @Min(1) @Max(90) Integer days) {
        return success(reportService.getProductionTrend(days));
    }

    @GetMapping("/quality-trend")
    @Operation(summary = "获得质量趋势")
    @Parameter(name = "days", description = "天数", example = "7")
    @PreAuthorize("@ss.hasPermission('mes:report:query')")
    public CommonResult<List<MesReportQualityTrendRespVO>> getQualityTrend(
            @RequestParam(value = "days", defaultValue = "7") @Min(1) @Max(90) Integer days) {
        return success(reportService.getQualityTrend(days));
    }

    @GetMapping("/machinery-status")
    @Operation(summary = "获得设备状态分布")
    @PreAuthorize("@ss.hasPermission('mes:report:query')")
    public CommonResult<List<MesReportMachineryStatusRespVO>> getMachineryStatusDistribution() {
        return success(reportService.getMachineryStatusDistribution());
    }

    @GetMapping("/oee")
    @Operation(summary = "获得 OEE 统计")
    @Parameter(name = "days", description = "天数", example = "7")
    @PreAuthorize("@ss.hasPermission('mes:report:query')")
    public CommonResult<MesReportOeeRespVO> getOee(
            @RequestParam(value = "days", defaultValue = "7") @Min(1) @Max(90) Integer days) {
        return success(reportService.getOee(days));
    }

    @GetMapping("/oee-detail")
    @Operation(summary = "获得 OEE 能效分析详情（含环比、趋势、Pareto、设备排行）")
    @Parameter(name = "days", description = "天数", example = "7")
    @PreAuthorize("@ss.hasPermission('mes:report:query')")
    public CommonResult<MesReportOeeDetailRespVO> getOeeDetail(
            @RequestParam(value = "days", defaultValue = "7") @Min(1) @Max(90) Integer days) {
        return success(reportService.getOeeDetail(days));
    }

    @GetMapping("/work-order-shared-status")
    @Operation(summary = "获得共担状态分布（车间堆叠图、全厂饼图、共担工单表）")
    @PreAuthorize("@ss.hasPermission('mes:report:query')")
    public CommonResult<MesReportSharedStatusRespVO> getWorkOrderSharedStatus() {
        return success(reportService.getWorkOrderSharedStatus());
    }

    @GetMapping("/production-trend-detail")
    @Operation(summary = "获得生产趋势详情（计划/实际KPI、双Y轴叠加、甘特图、瓶颈）")
    @Parameter(name = "days", description = "天数", example = "7")
    @PreAuthorize("@ss.hasPermission('mes:report:query')")
    public CommonResult<MesReportProductionTrendDetailRespVO> getProductionTrendDetail(
            @RequestParam(value = "days", defaultValue = "7") @Min(1) @Max(90) Integer days) {
        return success(reportService.getProductionTrendDetail(days));
    }

    @GetMapping("/quality-trend-detail")
    @Operation(summary = "获得质量趋势详情（SPC控制图、缺陷Pareto、质量KPI、热力图）")
    @Parameter(name = "days", description = "天数", example = "7")
    @PreAuthorize("@ss.hasPermission('mes:report:query')")
    public CommonResult<MesReportQualityTrendDetailRespVO> getQualityTrendDetail(
            @RequestParam(value = "days", defaultValue = "7") @Min(1) @Max(90) Integer days) {
        return success(reportService.getQualityTrendDetail(days));
    }

    @GetMapping("/machinery-detail")
    @Operation(summary = "获得设备状态分布详情（设备卡片、饼图、实时列表）")
    @PreAuthorize("@ss.hasPermission('mes:report:query')")
    public CommonResult<MesReportMachineryDetailRespVO> getMachineryDetail() {
        return success(reportService.getMachineryDetail());
    }

    @GetMapping("/machinery-timeline")
    @Operation(summary = "获得设备单机 24h 时间线（含 OEE 卡片、每日产量趋势）")
    @Parameter(name = "machineryId", description = "设备编号", required = true, example = "1")
    @Parameter(name = "days", description = "天数", example = "7")
    @PreAuthorize("@ss.hasPermission('mes:report:query')")
    public CommonResult<MesReportMachineryDetailRespVO.MachineryTimelineRespVO> getMachineryTimeline(
            @RequestParam("machineryId") Long machineryId,
            @RequestParam(value = "days", defaultValue = "7") @Min(1) @Max(90) Integer days) {
        return success(reportService.getMachineryTimeline(machineryId, days));
    }

}
