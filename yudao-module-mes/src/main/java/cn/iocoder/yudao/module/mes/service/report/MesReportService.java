package cn.iocoder.yudao.module.mes.service.report;

import cn.iocoder.yudao.module.mes.controller.admin.report.vo.*;

import java.util.List;

/**
 * MES 报表 Service 接口
 *
 * @author 芋道源码
 */
public interface MesReportService {

    /**
     * 获得报表汇总统计
     */
    MesReportSummaryRespVO getSummary();

    /**
     * 获得工单状态分布
     */
    List<MesReportWorkOrderStatusRespVO> getWorkOrderStatusDistribution();

    /**
     * 获得生产趋势（近 N 天）
     */
    List<MesReportProductionTrendRespVO> getProductionTrend(Integer days);

    /**
     * 获得质量趋势（近 N 天）
     */
    List<MesReportQualityTrendRespVO> getQualityTrend(Integer days);

    /**
     * 获得设备状态分布
     */
    List<MesReportMachineryStatusRespVO> getMachineryStatusDistribution();

    /**
     * 获得 OEE 统计
     */
    MesReportOeeRespVO getOee(Integer days);

    /**
     * 获得 OEE 能效分析详情
     */
    MesReportOeeDetailRespVO getOeeDetail(Integer days);

    /**
     * 获得共担状态分布
     */
    MesReportSharedStatusRespVO getWorkOrderSharedStatus();

    /**
     * 获得生产趋势详情
     */
    MesReportProductionTrendDetailRespVO getProductionTrendDetail(Integer days);

    /**
     * 获得质量趋势详情
     */
    MesReportQualityTrendDetailRespVO getQualityTrendDetail(Integer days);

    /**
     * 获得设备状态分布详情
     */
    MesReportMachineryDetailRespVO getMachineryDetail();

    /**
     * 获得设备单机 24h 时间线
     */
    MesReportMachineryDetailRespVO.MachineryTimelineRespVO getMachineryTimeline(Long machineryId, Integer days);

}
