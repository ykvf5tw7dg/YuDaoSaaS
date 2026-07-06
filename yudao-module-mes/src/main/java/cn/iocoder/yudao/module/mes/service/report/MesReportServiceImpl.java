package cn.iocoder.yudao.module.mes.service.report;

import cn.iocoder.yudao.framework.common.util.date.LocalDateTimeUtils;
import cn.iocoder.yudao.module.mes.controller.admin.report.vo.*;
import cn.iocoder.yudao.module.mes.dal.mysql.report.MesReportMapper;
import cn.iocoder.yudao.module.mes.enums.dv.MesDvMachineryStatusEnum;
import cn.iocoder.yudao.module.mes.enums.pro.MesProWorkOrderStatusEnum;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.*;

/**
 * MES 报表 Service 实现类
 *
 * @author 芋道源码
 */
@Service
public class MesReportServiceImpl implements MesReportService {

    @Resource
    private MesReportMapper reportMapper;

    @Override
    public MesReportSummaryRespVO getSummary() {
        MesReportSummaryRespVO summary = new MesReportSummaryRespVO();

        List<Map<String, Object>> workOrderStats = reportMapper.selectWorkOrderCountGroupByStatus();
        long activeCount = 0L;
        long prepareCount = 0L;
        long finishedCount = 0L;
        for (Map<String, Object> stat : workOrderStats) {
            int status = ((Number) stat.get("status")).intValue();
            long count = ((Number) stat.get("count")).longValue();
            if (status == MesProWorkOrderStatusEnum.CONFIRMED.getStatus()) {
                activeCount = count;
            } else if (status == MesProWorkOrderStatusEnum.PREPARE.getStatus()) {
                prepareCount = count;
            } else if (status == MesProWorkOrderStatusEnum.FINISHED.getStatus()) {
                finishedCount = count;
            }
        }
        summary.setWorkOrderActiveCount(activeCount);
        summary.setWorkOrderPrepareCount(prepareCount);
        summary.setWorkOrderFinishedCount(finishedCount);

        LocalDateTime today = LocalDateTimeUtils.getToday();
        LocalDateTime yesterday = LocalDateTimeUtils.getYesterday();
        Map<String, BigDecimal> todayFeedback = reportMapper.selectFeedbackSummary(today, null);
        summary.setTodayOutput(getDecimal(todayFeedback, "feedbackQuantity"));
        summary.setTodayQualifiedQuantity(getDecimal(todayFeedback, "qualifiedQuantity"));
        summary.setTodayUnqualifiedQuantity(getDecimal(todayFeedback, "unqualifiedQuantity"));

        Map<String, BigDecimal> yesterdayFeedback = reportMapper.selectFeedbackSummary(yesterday, today);
        summary.setYesterdayOutput(getDecimal(yesterdayFeedback, "feedbackQuantity"));

        List<Map<String, Object>> machineryStats = reportMapper.selectMachineryCountGroupByStatus();
        long total = 0L;
        long producing = 0L;
        long stop = 0L;
        long maintenance = 0L;
        for (Map<String, Object> stat : machineryStats) {
            int status = ((Number) stat.get("status")).intValue();
            long count = ((Number) stat.get("count")).longValue();
            total += count;
            if (status == MesDvMachineryStatusEnum.PRODUCING.getStatus()) {
                producing = count;
            } else if (status == MesDvMachineryStatusEnum.STOP.getStatus()) {
                stop = count;
            } else if (status == MesDvMachineryStatusEnum.MAINTENANCE.getStatus()) {
                maintenance = count;
            }
        }
        summary.setMachineryTotal(total);
        summary.setMachineryProducing(producing);
        summary.setMachineryStop(stop);
        summary.setMachineryMaintenance(maintenance);

        MesReportOeeRespVO oee = getOee(7);
        summary.setTodayOee(oee.getOee());

        summary.setAndonActiveCount(reportMapper.selectAndonActiveCount());
        summary.setRepairActiveCount(reportMapper.selectRepairActiveCount());

        return summary;
    }

    @Override
    public List<MesReportWorkOrderStatusRespVO> getWorkOrderStatusDistribution() {
        List<Map<String, Object>> stats = reportMapper.selectWorkOrderCountGroupByStatus();
        List<MesReportWorkOrderStatusRespVO> result = new ArrayList<>();
        for (MesProWorkOrderStatusEnum statusEnum : MesProWorkOrderStatusEnum.values()) {
            long count = 0L;
            for (Map<String, Object> stat : stats) {
                if (((Number) stat.get("status")).intValue() == statusEnum.getStatus()) {
                    count = ((Number) stat.get("count")).longValue();
                    break;
                }
            }
            result.add(new MesReportWorkOrderStatusRespVO()
                    .setStatus(statusEnum.getStatus())
                    .setStatusName(statusEnum.getName())
                    .setCount(count));
        }
        return result;
    }

    @Override
    public List<MesReportProductionTrendRespVO> getProductionTrend(Integer days) {
        LocalDate endDate = LocalDate.now().plusDays(1);
        LocalDate startDate = endDate.minusDays(days);
        LocalDateTime beginTime = startDate.atStartOfDay();
        LocalDateTime endTime = endDate.atStartOfDay();

        List<Map<String, Object>> dbData = reportMapper.selectDailyFeedbackTrend(beginTime, endTime);
        Map<String, Map<String, Object>> dateMap = new LinkedHashMap<>();
        for (Map<String, Object> row : dbData) {
            dateMap.put((String) row.get("date"), row);
        }

        DateTimeFormatter fmt = DateTimeFormatter.ofPattern("yyyy-MM-dd");
        List<MesReportProductionTrendRespVO> result = new ArrayList<>();
        for (LocalDate d = startDate; d.isBefore(endDate); d = d.plusDays(1)) {
            String dateStr = d.format(fmt);
            Map<String, Object> row = dateMap.get(dateStr);
            MesReportProductionTrendRespVO vo = new MesReportProductionTrendRespVO();
            vo.setDate(dateStr);
            if (row != null) {
                vo.setQuantity(getDecimalFromObj(row.get("quantity")));
                vo.setQualifiedQuantity(getDecimalFromObj(row.get("qualifiedQuantity")));
                vo.setUnqualifiedQuantity(getDecimalFromObj(row.get("unqualifiedQuantity")));
            } else {
                vo.setQuantity(BigDecimal.ZERO);
                vo.setQualifiedQuantity(BigDecimal.ZERO);
                vo.setUnqualifiedQuantity(BigDecimal.ZERO);
            }
            result.add(vo);
        }
        return result;
    }

    @Override
    public List<MesReportQualityTrendRespVO> getQualityTrend(Integer days) {
        LocalDate endDate = LocalDate.now().plusDays(1);
        LocalDate startDate = endDate.minusDays(days);
        LocalDateTime beginTime = startDate.atStartOfDay();
        LocalDateTime endTime = endDate.atStartOfDay();

        List<Map<String, Object>> dbData = reportMapper.selectDailyQualityTrend(beginTime, endTime);
        Map<String, Map<String, Object>> dateMap = new LinkedHashMap<>();
        for (Map<String, Object> row : dbData) {
            dateMap.put((String) row.get("date"), row);
        }

        DateTimeFormatter fmt = DateTimeFormatter.ofPattern("yyyy-MM-dd");
        List<MesReportQualityTrendRespVO> result = new ArrayList<>();
        for (LocalDate d = startDate; d.isBefore(endDate); d = d.plusDays(1)) {
            String dateStr = d.format(fmt);
            Map<String, Object> row = dateMap.get(dateStr);
            MesReportQualityTrendRespVO vo = new MesReportQualityTrendRespVO();
            vo.setDate(dateStr);
            if (row != null) {
                BigDecimal qualified = getDecimalFromObj(row.get("qualifiedQuantity"));
                BigDecimal total = getDecimalFromObj(row.get("totalQuantity"));
                vo.setDefectQuantity(getDecimalFromObj(row.get("unqualifiedQuantity")));
                vo.setTotalQuantity(total);
                if (total.compareTo(BigDecimal.ZERO) > 0) {
                    vo.setFirstPassRate(qualified.divide(total, 4, RoundingMode.HALF_UP)
                            .multiply(BigDecimal.valueOf(100))
                            .setScale(1, RoundingMode.HALF_UP));
                } else {
                    vo.setFirstPassRate(BigDecimal.ZERO);
                }
            } else {
                vo.setFirstPassRate(BigDecimal.ZERO);
                vo.setDefectQuantity(BigDecimal.ZERO);
                vo.setTotalQuantity(BigDecimal.ZERO);
            }
            result.add(vo);
        }
        return result;
    }

    @Override
    public List<MesReportMachineryStatusRespVO> getMachineryStatusDistribution() {
        List<Map<String, Object>> stats = reportMapper.selectMachineryCountGroupByStatus();
        List<MesReportMachineryStatusRespVO> result = new ArrayList<>();
        for (MesDvMachineryStatusEnum statusEnum : MesDvMachineryStatusEnum.values()) {
            long count = 0L;
            for (Map<String, Object> stat : stats) {
                if (((Number) stat.get("status")).intValue() == statusEnum.getStatus()) {
                    count = ((Number) stat.get("count")).longValue();
                    break;
                }
            }
            result.add(new MesReportMachineryStatusRespVO()
                    .setStatus(statusEnum.getStatus())
                    .setStatusName(statusEnum.getName())
                    .setCount(count));
        }
        return result;
    }

    @Override
    public MesReportOeeRespVO getOee(Integer days) {
        LocalDate endDate = LocalDate.now().plusDays(1);
        LocalDate startDate = endDate.minusDays(days);
        LocalDateTime beginTime = startDate.atStartOfDay();
        LocalDateTime endTime = endDate.atStartOfDay();

        Map<String, BigDecimal> totals = reportMapper.selectFeedbackTotalQuantity(beginTime, endTime);
        BigDecimal totalQuantity = totals.get("totalQuantity") != null ? totals.get("totalQuantity") : BigDecimal.ZERO;
        BigDecimal qualifiedQuantity = totals.get("qualifiedQuantity") != null ? totals.get("qualifiedQuantity") : BigDecimal.ZERO;

        MesReportOeeRespVO oee = new MesReportOeeRespVO();

        List<Map<String, Object>> machineryStats = reportMapper.selectMachineryCountGroupByStatus();
        long totalMachinery = 0L;
        long producingMachinery = 0L;
        for (Map<String, Object> stat : machineryStats) {
            int status = ((Number) stat.get("status")).intValue();
            long count = ((Number) stat.get("count")).longValue();
            totalMachinery += count;
            if (status == MesDvMachineryStatusEnum.PRODUCING.getStatus()) {
                producingMachinery = count;
            }
        }
        if (totalMachinery > 0) {
            oee.setAvailability(BigDecimal.valueOf(producingMachinery)
                    .divide(BigDecimal.valueOf(totalMachinery), 4, RoundingMode.HALF_UP)
                    .multiply(BigDecimal.valueOf(100))
                    .setScale(1, RoundingMode.HALF_UP));
        } else {
            oee.setAvailability(BigDecimal.ZERO);
        }

        BigDecimal standardOutput = BigDecimal.valueOf(totalMachinery)
                .multiply(BigDecimal.valueOf(days))
                .multiply(BigDecimal.valueOf(1000));
        if (standardOutput.compareTo(BigDecimal.ZERO) > 0) {
            oee.setPerformance(totalQuantity.divide(standardOutput, 4, RoundingMode.HALF_UP)
                    .multiply(BigDecimal.valueOf(100))
                    .setScale(1, RoundingMode.HALF_UP));
        } else {
            oee.setPerformance(BigDecimal.ZERO);
        }

        if (totalQuantity.compareTo(BigDecimal.ZERO) > 0) {
            oee.setQuality(qualifiedQuantity.divide(totalQuantity, 4, RoundingMode.HALF_UP)
                    .multiply(BigDecimal.valueOf(100))
                    .setScale(1, RoundingMode.HALF_UP));
        } else {
            oee.setQuality(BigDecimal.ZERO);
        }

        oee.setOee(oee.getAvailability()
                .multiply(oee.getPerformance())
                .multiply(oee.getQuality())
                .divide(BigDecimal.valueOf(10000), 1, RoundingMode.HALF_UP));

        return oee;
    }

    @Override
    public MesReportOeeDetailRespVO getOeeDetail(Integer days) {
        MesReportOeeDetailRespVO vo = new MesReportOeeDetailRespVO();

        // 当前周期 OEE
        LocalDate endDate = LocalDate.now();
        LocalDate startDate = endDate.minusDays(days);
        LocalDateTime beginTime = startDate.atStartOfDay();
        LocalDateTime endTime = endDate.plusDays(1).atStartOfDay();

        MesReportOeeRespVO currentOee = getOee(days);
        vo.setOee(currentOee.getOee());
        vo.setAvailability(currentOee.getAvailability());
        vo.setPerformance(currentOee.getPerformance());
        vo.setQuality(currentOee.getQuality());

        // 上一周期 OEE（用于环比）
        LocalDateTime prevBegin = startDate.minusDays(days).atStartOfDay();
        MesReportOeeRespVO prevOee = calcOee(prevBegin, beginTime);
        vo.setOeeChange(calcChange(currentOee.getOee(), prevOee.getOee()));
        vo.setAvailabilityChange(calcChange(currentOee.getAvailability(), prevOee.getAvailability()));
        vo.setPerformanceChange(calcChange(currentOee.getPerformance(), prevOee.getPerformance()));
        vo.setQualityChange(calcChange(currentOee.getQuality(), prevOee.getQuality()));

        // OEE 趋势（每日）
        List<Map<String, Object>> trendRows = reportMapper.selectDailyOeeTrend(beginTime, endTime);
        DateTimeFormatter fmt = DateTimeFormatter.ofPattern("yyyy-MM-dd");
        List<MesReportOeeDetailRespVO.OeeTrendItem> trendList = new ArrayList<>();
        for (LocalDate d = startDate; d.isBefore(endDate.plusDays(1)); d = d.plusDays(1)) {
            String dateStr = d.format(fmt);
            MesReportOeeDetailRespVO.OeeTrendItem item = new MesReportOeeDetailRespVO.OeeTrendItem();
            item.setDate(dateStr);
            Map<String, Object> row = findRowByDate(trendRows, dateStr);
            if (row != null) {
                item.setAvailability(getDecimalFromObj(row.get("availability")));
                item.setPerformance(getDecimalFromObj(row.get("performance")));
                item.setQuality(getDecimalFromObj(row.get("quality")));
                item.setOee(getDecimalFromObj(row.get("oee")));
            } else {
                item.setAvailability(BigDecimal.ZERO);
                item.setPerformance(BigDecimal.ZERO);
                item.setQuality(BigDecimal.ZERO);
                item.setOee(BigDecimal.ZERO);
            }
            trendList.add(item);
        }
        vo.setTrendList(trendList);

        // 停机 Pareto
        List<Map<String, Object>> andonRows = reportMapper.selectAndonReasonGroupCount(beginTime, endTime);
        List<MesReportOeeDetailRespVO.ParetoItem> paretoList = new ArrayList<>();
        for (Map<String, Object> row : andonRows) {
            MesReportOeeDetailRespVO.ParetoItem item = new MesReportOeeDetailRespVO.ParetoItem();
            item.setName((String) row.get("name"));
            item.setCount(((Number) row.get("count")).longValue());
            paretoList.add(item);
        }
        vo.setDowntimePareto(paretoList);

        // 设备 OEE 排行
        List<Map<String, Object>> eqpRows = reportMapper.selectEquipmentOeeList(beginTime, endTime);
        List<MesReportOeeDetailRespVO.EquipmentOeeItem> eqpList = new ArrayList<>();
        for (Map<String, Object> row : eqpRows) {
            MesReportOeeDetailRespVO.EquipmentOeeItem item = new MesReportOeeDetailRespVO.EquipmentOeeItem();
            item.setMachineryId(toLong(row.get("machineryId")));
            item.setMachineryCode((String) row.get("machineryCode"));
            item.setMachineryName((String) row.get("machineryName"));
            item.setAvailability(getDecimalFromObj(row.get("availability")));
            item.setPerformance(getDecimalFromObj(row.get("performance")));
            item.setQuality(getDecimalFromObj(row.get("quality")));
            item.setOee(getDecimalFromObj(row.get("oee")));
            eqpList.add(item);
        }
        vo.setEquipmentList(eqpList);

        return vo;
    }

    @Override
    public MesReportSharedStatusRespVO getWorkOrderSharedStatus() {
        MesReportSharedStatusRespVO vo = new MesReportSharedStatusRespVO();

        // 车间状态分布
        List<Map<String, Object>> workshopRows = reportMapper.selectWorkOrderStatusByWorkshop();
        Map<String, MesReportSharedStatusRespVO.DeptStatusItem> deptMap = new LinkedHashMap<>();
        for (Map<String, Object> row : workshopRows) {
            String wsName = (String) row.get("workshopName");
            MesReportSharedStatusRespVO.DeptStatusItem item = deptMap.computeIfAbsent(wsName, k -> {
                MesReportSharedStatusRespVO.DeptStatusItem di = new MesReportSharedStatusRespVO.DeptStatusItem();
                di.setWorkshopName(k);
                return di;
            });
            int status = ((Number) row.get("status")).intValue();
            long count = ((Number) row.get("count")).longValue();
            if (status == MesProWorkOrderStatusEnum.CONFIRMED.getStatus()) {
                item.setRunning(count);
            } else if (status == MesProWorkOrderStatusEnum.PREPARE.getStatus()) {
                item.setStandby(count);
            } else if (status == MesProWorkOrderStatusEnum.FINISHED.getStatus()) {
                if (item.getFault() == null) item.setFault(0L);
            }
        }
        vo.setDeptStatusList(new ArrayList<>(deptMap.values()));

        // 全厂饼图
        List<Map<String, Object>> statusRows = reportMapper.selectWorkOrderCountGroupByStatus();
        List<MesReportSharedStatusRespVO.StatusRatioItem> ratioList = new ArrayList<>();
        for (MesProWorkOrderStatusEnum senum : MesProWorkOrderStatusEnum.values()) {
            long count = 0L;
            for (Map<String, Object> row : statusRows) {
                if (((Number) row.get("status")).intValue() == senum.getStatus()) {
                    count = ((Number) row.get("count")).longValue();
                    break;
                }
            }
            if (count > 0) {
                MesReportSharedStatusRespVO.StatusRatioItem item = new MesReportSharedStatusRespVO.StatusRatioItem();
                item.setName(senum.getName());
                item.setCount(count);
                ratioList.add(item);
            }
        }
        vo.setFactoryStatusRatio(ratioList);

        // 共担工单列表
        List<Map<String, Object>> sharedRows = reportMapper.selectSharedWorkOrderList();
        List<MesReportSharedStatusRespVO.SharedWorkOrderItem> woList = new ArrayList<>();
        for (Map<String, Object> row : sharedRows) {
            MesReportSharedStatusRespVO.SharedWorkOrderItem item = new MesReportSharedStatusRespVO.SharedWorkOrderItem();
            item.setId(toLong(row.get("id")));
            item.setCode((String) row.get("code"));
            item.setName((String) row.get("name"));
            item.setWorkstationCount(((Number) row.get("workstationCount")).intValue());
            int s = ((Number) row.get("status")).intValue();
            item.setStatus(s);
            for (MesProWorkOrderStatusEnum senum : MesProWorkOrderStatusEnum.values()) {
                if (senum.getStatus() == s) {
                    item.setStatusName(senum.getName());
                    break;
                }
            }
            woList.add(item);
        }
        vo.setWorkOrderList(woList);

        return vo;
    }

    @Override
    public MesReportProductionTrendDetailRespVO getProductionTrendDetail(Integer days) {
        MesReportProductionTrendDetailRespVO vo = new MesReportProductionTrendDetailRespVO();

        LocalDate endDate = LocalDate.now();
        LocalDate startDate = endDate.minusDays(days);
        LocalDateTime beginTime = startDate.atStartOfDay();
        LocalDateTime endTime = endDate.plusDays(1).atStartOfDay();

        // 计划/实际 KPI
        List<Map<String, Object>> paRows = reportMapper.selectPlanActualDaily(beginTime, endTime);
        BigDecimal totalPlan = BigDecimal.ZERO;
        BigDecimal totalActual = BigDecimal.ZERO;
        for (Map<String, Object> row : paRows) {
            totalPlan = totalPlan.add(getDecimalFromObj(row.get("planQuantity")));
            totalActual = totalActual.add(getDecimalFromObj(row.get("actualQuantity")));
        }
        List<MesReportProductionTrendDetailRespVO.PlanActualKpi> kpiList = new ArrayList<>();
        MesReportProductionTrendDetailRespVO.PlanActualKpi planKpi = new MesReportProductionTrendDetailRespVO.PlanActualKpi();
        planKpi.setName("计划产量");
        planKpi.setValue(totalPlan);
        kpiList.add(planKpi);
        MesReportProductionTrendDetailRespVO.PlanActualKpi actualKpi = new MesReportProductionTrendDetailRespVO.PlanActualKpi();
        actualKpi.setName("实际产量");
        actualKpi.setValue(totalActual);
        if (totalPlan.compareTo(BigDecimal.ZERO) > 0) {
            actualKpi.setRate(totalActual.divide(totalPlan, 4, RoundingMode.HALF_UP)
                    .multiply(BigDecimal.valueOf(100)).setScale(1, RoundingMode.HALF_UP));
        } else {
            actualKpi.setRate(BigDecimal.ZERO);
        }
        kpiList.add(actualKpi);
        vo.setKpiList(kpiList);

        // 每日叠加数据
        DateTimeFormatter fmt = DateTimeFormatter.ofPattern("yyyy-MM-dd");
        List<MesReportProductionTrendDetailRespVO.TrendOverlayItem> overlayList = new ArrayList<>();
        Map<String, Map<String, Object>> paMap = new LinkedHashMap<>();
        for (Map<String, Object> row : paRows) {
            paMap.put((String) row.get("date"), row);
        }
        // 获取 OEE 趋势辅助数据
        Map<String, BigDecimal> dailyRate = new LinkedHashMap<>();
        Map<String, BigDecimal> dailyOee = new LinkedHashMap<>();
        LocalDate oeeStart = startDate;
        LocalDate oeeEnd = endDate;
        LocalDateTime oeeBegin = oeeStart.atStartOfDay();
        LocalDateTime oeeEndTime = oeeEnd.plusDays(1).atStartOfDay();
        List<Map<String, Object>> oeeRows = reportMapper.selectDailyOeeTrend(oeeBegin, oeeEndTime);
        for (Map<String, Object> row : oeeRows) {
            String d = (String) row.get("date");
            dailyOee.put(d, getDecimalFromObj(row.get("oee")));
            // 达成率从 plan/actual 计算
        }
        for (LocalDate d = startDate; d.isBefore(endDate.plusDays(1)); d = d.plusDays(1)) {
            String dateStr = d.format(fmt);
            Map<String, Object> pa = paMap.get(dateStr);
            MesReportProductionTrendDetailRespVO.TrendOverlayItem item = new MesReportProductionTrendDetailRespVO.TrendOverlayItem();
            item.setDate(dateStr);
            BigDecimal plan = BigDecimal.ZERO;
            BigDecimal actual = BigDecimal.ZERO;
            if (pa != null) {
                plan = getDecimalFromObj(pa.get("planQuantity"));
                actual = getDecimalFromObj(pa.get("actualQuantity"));
            }
            item.setPlanQuantity(plan);
            item.setActualQuantity(actual);
            if (plan.compareTo(BigDecimal.ZERO) > 0) {
                item.setRate(actual.divide(plan, 4, RoundingMode.HALF_UP)
                        .multiply(BigDecimal.valueOf(100)).setScale(1, RoundingMode.HALF_UP));
            } else {
                item.setRate(BigDecimal.ZERO);
            }
            item.setOee(dailyOee.getOrDefault(dateStr, BigDecimal.ZERO));
            overlayList.add(item);
        }
        vo.setOverlayList(overlayList);

        // 工单甘特图
        List<Map<String, Object>> ganttRows = reportMapper.selectWorkOrderGanttData(beginTime, endTime);
        List<MesReportProductionTrendDetailRespVO.WorkOrderGanttItem> ganttList = new ArrayList<>();
        for (Map<String, Object> row : ganttRows) {
            MesReportProductionTrendDetailRespVO.WorkOrderGanttItem item = new MesReportProductionTrendDetailRespVO.WorkOrderGanttItem();
            item.setName((String) row.get("name"));
            item.setStartDate((String) row.get("startDate"));
            item.setEndDate((String) row.get("endDate"));
            int s = ((Number) row.get("status")).intValue();
            item.setStatus(s);
            for (MesProWorkOrderStatusEnum senum : MesProWorkOrderStatusEnum.values()) {
                if (senum.getStatus() == s) {
                    item.setStatusName(senum.getName());
                    break;
                }
            }
            ganttList.add(item);
        }
        vo.setGanttList(ganttList);

        // 瓶颈工序
        List<Map<String, Object>> botRows = reportMapper.selectBottleneckProcesses();
        List<MesReportProductionTrendDetailRespVO.BottleneckItem> botList = new ArrayList<>();
        for (Map<String, Object> row : botRows) {
            MesReportProductionTrendDetailRespVO.BottleneckItem item = new MesReportProductionTrendDetailRespVO.BottleneckItem();
            item.setProcessName((String) row.get("processName"));
            item.setWorkstationName((String) row.get("workstationName"));
            item.setScheduledCount(((Number) row.get("scheduledCount")).longValue());
            item.setBacklogCount(((Number) row.get("backlogCount")).longValue());
            item.setUtilization(getDecimalFromObj(row.get("utilization")));
            botList.add(item);
        }
        vo.setBottleneckList(botList);

        return vo;
    }

    @Override
    public MesReportQualityTrendDetailRespVO getQualityTrendDetail(Integer days) {
        MesReportQualityTrendDetailRespVO vo = new MesReportQualityTrendDetailRespVO();

        LocalDate endDate = LocalDate.now();
        LocalDate startDate = endDate.minusDays(days);
        LocalDateTime beginTime = startDate.atStartOfDay();
        LocalDateTime endTime = endDate.plusDays(1).atStartOfDay();

        // SPC 数据
        List<Map<String, Object>> statsRows = reportMapper.selectDailyQualityStats(beginTime, endTime);
        DateTimeFormatter fmt = DateTimeFormatter.ofPattern("yyyy-MM-dd");
        List<String> dates = new ArrayList<>();
        List<BigDecimal> values = new ArrayList<>();
        BigDecimal sum = BigDecimal.ZERO;
        int count = 0;
        for (LocalDate d = startDate; d.isBefore(endDate.plusDays(1)); d = d.plusDays(1)) {
            String dateStr = d.format(fmt);
            Map<String, Object> row = findRowByDate(statsRows, dateStr);
            dates.add(dateStr);
            if (row != null) {
                BigDecimal total = getDecimalFromObj(row.get("totalQuantity"));
                BigDecimal qualified = getDecimalFromObj(row.get("qualifiedQuantity"));
                BigDecimal rate = BigDecimal.ZERO;
                if (total.compareTo(BigDecimal.ZERO) > 0) {
                    rate = qualified.divide(total, 4, RoundingMode.HALF_UP)
                            .multiply(BigDecimal.valueOf(100)).setScale(1, RoundingMode.HALF_UP);
                }
                values.add(rate);
                sum = sum.add(rate);
                count++;
            } else {
                values.add(BigDecimal.ZERO);
            }
        }
        BigDecimal mean = count > 0 ? sum.divide(BigDecimal.valueOf(count), 2, RoundingMode.HALF_UP) : BigDecimal.ZERO;
        // 计算标准差和 UCL/LCL
        BigDecimal variance = BigDecimal.ZERO;
        for (BigDecimal v : values) {
            BigDecimal diff = v.subtract(mean);
            variance = variance.add(diff.multiply(diff));
        }
        BigDecimal stdDev = count > 1 ? BigDecimal.valueOf(Math.sqrt(
                variance.divide(BigDecimal.valueOf(count - 1), 4, RoundingMode.HALF_UP).doubleValue()))
                .setScale(2, RoundingMode.HALF_UP) : BigDecimal.ZERO;
        MesReportQualityTrendDetailRespVO.SpcData spcData = new MesReportQualityTrendDetailRespVO.SpcData();
        spcData.setDates(dates);
        spcData.setValues(values);
        spcData.setMean(mean);
        spcData.setUcl(mean.add(stdDev.multiply(BigDecimal.valueOf(3))).setScale(1, RoundingMode.HALF_UP));
        spcData.setLcl(BigDecimal.ZERO.max(mean.subtract(stdDev.multiply(BigDecimal.valueOf(3)))).setScale(1, RoundingMode.HALF_UP));
        vo.setSpcData(spcData);

        // 缺陷 Pareto
        List<Map<String, Object>> defectRows = reportMapper.selectDefectGroupCount(beginTime, endTime);
        List<MesReportOeeDetailRespVO.ParetoItem> paretoList = new ArrayList<>();
        for (Map<String, Object> row : defectRows) {
            MesReportOeeDetailRespVO.ParetoItem item = new MesReportOeeDetailRespVO.ParetoItem();
            item.setName((String) row.get("name"));
            item.setCount(((Number) row.get("count")).longValue());
            paretoList.add(item);
        }
        vo.setDefectPareto(paretoList);

        // 质量 KPI（当前 vs 上一周期）
        Map<String, BigDecimal> curTotals = reportMapper.selectFeedbackTotalQuantity(beginTime, endTime);
        BigDecimal curTotal = curTotals.getOrDefault("totalQuantity", BigDecimal.ZERO);
        BigDecimal curQualified = curTotals.getOrDefault("qualifiedQuantity", BigDecimal.ZERO);
        BigDecimal curScrap = BigDecimal.ZERO;
        BigDecimal curDefect = curTotals.getOrDefault("unqualifiedQuantity", BigDecimal.ZERO);

        LocalDateTime prevBegin = startDate.minusDays(days).atStartOfDay();
        Map<String, BigDecimal> prevTotals = reportMapper.selectFeedbackTotalQuantity(prevBegin, beginTime);
        BigDecimal prevTotal = prevTotals.getOrDefault("totalQuantity", BigDecimal.ZERO);
        BigDecimal prevQualified = prevTotals.getOrDefault("qualifiedQuantity", BigDecimal.ZERO);
        BigDecimal prevDefect = prevTotals.getOrDefault("unqualifiedQuantity", BigDecimal.ZERO);
        BigDecimal prevScrap = BigDecimal.ZERO;

        MesReportQualityTrendDetailRespVO.QualityKpi kpi = new MesReportQualityTrendDetailRespVO.QualityKpi();
        kpi.setFirstPassRate(calcRate(curQualified, curTotal));
        kpi.setFirstPassRateChange(calcRateChange(curQualified, curTotal, prevQualified, prevTotal));
        kpi.setDefectRate(calcRate(curDefect, curTotal));
        kpi.setDefectRateChange(calcRateChange(curDefect, curTotal, prevDefect, prevTotal));
        kpi.setScrapRate(calcRate(curScrap, curTotal));
        kpi.setScrapRateChange(calcRateChange(curScrap, curTotal, prevScrap, prevTotal));
        vo.setKpiData(kpi);

        // 工作站×缺陷矩阵
        List<Map<String, Object>> heatRows = reportMapper.selectDefectByWorkstation(beginTime, endTime);
        List<MesReportQualityTrendDetailRespVO.WorkstationDefectItem> heatList = new ArrayList<>();
        for (Map<String, Object> row : heatRows) {
            MesReportQualityTrendDetailRespVO.WorkstationDefectItem item = new MesReportQualityTrendDetailRespVO.WorkstationDefectItem();
            item.setWorkstationName((String) row.get("workstationName"));
            item.setDefectType((String) row.get("defectType"));
            item.setCount(((Number) row.get("count")).longValue());
            heatList.add(item);
        }
        vo.setDefectHeatmap(heatList);

        return vo;
    }

    @Override
    public MesReportMachineryDetailRespVO getMachineryDetail() {
        MesReportMachineryDetailRespVO vo = new MesReportMachineryDetailRespVO();

        // 设备卡片列表
        List<Map<String, Object>> rows = reportMapper.selectAllMachineryDetail();
        List<MesReportMachineryDetailRespVO.MachineryCardItem> cardList = new ArrayList<>();
        List<MesReportMachineryDetailRespVO.MachineryRealtimeItem> realtimeList = new ArrayList<>();
        Map<Integer, Long> statusCount = new HashMap<>();

        for (Map<String, Object> row : rows) {
            int status = ((Number) row.get("status")).intValue();
            statusCount.merge(status, 1L, Long::sum);

            // 卡片项
            MesReportMachineryDetailRespVO.MachineryCardItem card = new MesReportMachineryDetailRespVO.MachineryCardItem();
            card.setId(toLong(row.get("id")));
            card.setCode((String) row.get("code"));
            card.setName((String) row.get("name"));
            card.setWorkshopName((String) row.get("workshopName"));
            card.setStatus(status);
            card.setStatusName(getMachineryStatusName(status));
            cardList.add(card);

            // 实时详情项
            MesReportMachineryDetailRespVO.MachineryRealtimeItem rt = new MesReportMachineryDetailRespVO.MachineryRealtimeItem();
            rt.setId(toLong(row.get("id")));
            rt.setCode((String) row.get("code"));
            rt.setName((String) row.get("name"));
            rt.setStatus(status);
            rt.setStatusName(getMachineryStatusName(status));
            rt.setWorkshopName((String) row.get("workshopName"));
            rt.setWorkOrderCode((String) row.get("workOrderCode"));
            // 维保倒计时
            Object mDaysObj = row.get("maintenanceDays");
            if (mDaysObj != null) {
                rt.setMaintenanceDays(((Number) mDaysObj).intValue());
            }
            realtimeList.add(rt);
        }
        vo.setCardList(cardList);
        vo.setRealtimeList(realtimeList);

        // 状态饼图
        List<MesReportSharedStatusRespVO.StatusRatioItem> pieList = new ArrayList<>();
        for (MesDvMachineryStatusEnum senum : MesDvMachineryStatusEnum.values()) {
            Long cnt = statusCount.getOrDefault(senum.getStatus(), 0L);
            if (cnt > 0) {
                MesReportSharedStatusRespVO.StatusRatioItem item = new MesReportSharedStatusRespVO.StatusRatioItem();
                item.setName(senum.getName());
                item.setCount(cnt);
                pieList.add(item);
            }
        }
        vo.setStatusPieData(pieList);

        return vo;
    }

    @Override
    public MesReportMachineryDetailRespVO.MachineryTimelineRespVO getMachineryTimeline(Long machineryId, Integer days) {
        LocalDate endDate = LocalDate.now().plusDays(1);
        LocalDate startDate = endDate.minusDays(days);
        LocalDateTime beginTime = startDate.atStartOfDay();
        LocalDateTime endTime = endDate.atStartOfDay();

        MesReportMachineryDetailRespVO.MachineryTimelineRespVO vo = new MesReportMachineryDetailRespVO.MachineryTimelineRespVO();
        vo.setMachineryId(machineryId);

        // 设备 OEE
        MesReportOeeRespVO oeeData = calcEquipmentOee(machineryId, beginTime, endTime);
        vo.setOee(oeeData.getOee());
        vo.setAvailability(oeeData.getAvailability());
        vo.setPerformance(oeeData.getPerformance());
        vo.setQuality(oeeData.getQuality());

        // 每日产量趋势
        List<Map<String, Object>> rows = reportMapper.selectMachineryDailyOutput(machineryId, beginTime, endTime);
        DateTimeFormatter fmt = DateTimeFormatter.ofPattern("yyyy-MM-dd");
        List<MesReportMachineryDetailRespVO.TimelineItem> timeline = new ArrayList<>();
        Map<String, Map<String, Object>> dataMap = new LinkedHashMap<>();
        for (Map<String, Object> row : rows) {
            dataMap.put((String) row.get("date"), row);
        }
        for (LocalDate d = startDate; d.isBefore(endDate); d = d.plusDays(1)) {
            String dateStr = d.format(fmt);
            Map<String, Object> row = dataMap.get(dateStr);
            MesReportMachineryDetailRespVO.TimelineItem item = new MesReportMachineryDetailRespVO.TimelineItem();
            item.setDate(dateStr);
            if (row != null) {
                item.setQuantity(getDecimalFromObj(row.get("quantity")));
                item.setQualifiedQuantity(getDecimalFromObj(row.get("qualifiedQuantity")));
                item.setUnqualifiedQuantity(getDecimalFromObj(row.get("unqualifiedQuantity")));
            } else {
                item.setQuantity(BigDecimal.ZERO);
                item.setQualifiedQuantity(BigDecimal.ZERO);
                item.setUnqualifiedQuantity(BigDecimal.ZERO);
            }
            timeline.add(item);
        }
        vo.setTimelineList(timeline);

        return vo;
    }

    // ========== 私有辅助方法 ==========

    private MesReportOeeRespVO calcOee(LocalDateTime beginTime, LocalDateTime endTime) {
        MesReportOeeRespVO oee = new MesReportOeeRespVO();
        Map<String, BigDecimal> totals = reportMapper.selectFeedbackTotalQuantity(beginTime, endTime);
        BigDecimal totalQuantity = totals.getOrDefault("totalQuantity", BigDecimal.ZERO);
        BigDecimal qualifiedQuantity = totals.getOrDefault("qualifiedQuantity", BigDecimal.ZERO);

        List<Map<String, Object>> machineryStats = reportMapper.selectMachineryCountGroupByStatus();
        long totalMachinery = 0L;
        long producingMachinery = 0L;
        for (Map<String, Object> stat : machineryStats) {
            int status = ((Number) stat.get("status")).intValue();
            long cnt = ((Number) stat.get("count")).longValue();
            totalMachinery += cnt;
            if (status == MesDvMachineryStatusEnum.PRODUCING.getStatus()) {
                producingMachinery = cnt;
            }
        }
        if (totalMachinery > 0) {
            oee.setAvailability(BigDecimal.valueOf(producingMachinery)
                    .divide(BigDecimal.valueOf(totalMachinery), 4, RoundingMode.HALF_UP)
                    .multiply(BigDecimal.valueOf(100)).setScale(1, RoundingMode.HALF_UP));
        } else {
            oee.setAvailability(BigDecimal.ZERO);
        }
        BigDecimal standardOutput = BigDecimal.valueOf(totalMachinery)
                .multiply(BigDecimal.valueOf(Math.max(1, java.time.temporal.ChronoUnit.DAYS.between(beginTime.toLocalDate(), endTime.toLocalDate()))))
                .multiply(BigDecimal.valueOf(1000));
        if (standardOutput.compareTo(BigDecimal.ZERO) > 0) {
            oee.setPerformance(totalQuantity.divide(standardOutput, 4, RoundingMode.HALF_UP)
                    .multiply(BigDecimal.valueOf(100)).setScale(1, RoundingMode.HALF_UP));
        } else {
            oee.setPerformance(BigDecimal.ZERO);
        }
        if (totalQuantity.compareTo(BigDecimal.ZERO) > 0) {
            oee.setQuality(qualifiedQuantity.divide(totalQuantity, 4, RoundingMode.HALF_UP)
                    .multiply(BigDecimal.valueOf(100)).setScale(1, RoundingMode.HALF_UP));
        } else {
            oee.setQuality(BigDecimal.ZERO);
        }
        oee.setOee(oee.getAvailability().multiply(oee.getPerformance()).multiply(oee.getQuality())
                .divide(BigDecimal.valueOf(10000), 1, RoundingMode.HALF_UP));
        return oee;
    }

    private MesReportOeeRespVO calcEquipmentOee(Long machineryId, LocalDateTime beginTime, LocalDateTime endTime) {
        // 简化：基于下属工作站的反馈数据
        MesReportOeeRespVO oee = new MesReportOeeRespVO();
        List<Map<String, Object>> rows = reportMapper.selectMachineryDailyOutput(machineryId, beginTime, endTime);
        BigDecimal totalQuantity = BigDecimal.ZERO;
        BigDecimal qualifiedQuantity = BigDecimal.ZERO;
        for (Map<String, Object> row : rows) {
            totalQuantity = totalQuantity.add(getDecimalFromObj(row.get("quantity")));
            qualifiedQuantity = qualifiedQuantity.add(getDecimalFromObj(row.get("qualifiedQuantity")));
        }
        long days = Math.max(1, java.time.temporal.ChronoUnit.DAYS.between(beginTime.toLocalDate(), endTime.toLocalDate()));
        BigDecimal standardOutput = BigDecimal.valueOf(1000L * days);
        if (standardOutput.compareTo(BigDecimal.ZERO) > 0) {
            oee.setPerformance(totalQuantity.divide(standardOutput, 4, RoundingMode.HALF_UP)
                    .multiply(BigDecimal.valueOf(100)).setScale(1, RoundingMode.HALF_UP));
        } else {
            oee.setPerformance(BigDecimal.ZERO);
        }
        if (totalQuantity.compareTo(BigDecimal.ZERO) > 0) {
            oee.setQuality(qualifiedQuantity.divide(totalQuantity, 4, RoundingMode.HALF_UP)
                    .multiply(BigDecimal.valueOf(100)).setScale(1, RoundingMode.HALF_UP));
        } else {
            oee.setQuality(BigDecimal.ZERO);
        }
        // 可用率简化为 100（无法从现有数据准确计算单台设备）
        oee.setAvailability(BigDecimal.valueOf(100));
        oee.setOee(oee.getAvailability().multiply(oee.getPerformance()).multiply(oee.getQuality())
                .divide(BigDecimal.valueOf(10000), 1, RoundingMode.HALF_UP));
        return oee;
    }

    private BigDecimal calcChange(BigDecimal current, BigDecimal previous) {
        if (previous == null || previous.compareTo(BigDecimal.ZERO) == 0) {
            return BigDecimal.ZERO;
        }
        return current.subtract(previous)
                .divide(previous, 4, RoundingMode.HALF_UP)
                .multiply(BigDecimal.valueOf(100))
                .setScale(1, RoundingMode.HALF_UP);
    }

    private BigDecimal calcRate(BigDecimal part, BigDecimal total) {
        if (total == null || total.compareTo(BigDecimal.ZERO) == 0) {
            return BigDecimal.ZERO;
        }
        return part.divide(total, 4, RoundingMode.HALF_UP)
                .multiply(BigDecimal.valueOf(100)).setScale(1, RoundingMode.HALF_UP);
    }

    private BigDecimal calcRateChange(BigDecimal curPart, BigDecimal curTotal,
                                       BigDecimal prevPart, BigDecimal prevTotal) {
        BigDecimal cur = calcRate(curPart, curTotal);
        BigDecimal prev = calcRate(prevPart, prevTotal);
        return calcChange(cur, prev);
    }

    private Map<String, Object> findRowByDate(List<Map<String, Object>> rows, String date) {
        for (Map<String, Object> row : rows) {
            if (date.equals(row.get("date"))) {
                return row;
            }
        }
        return null;
    }

    private Long toLong(Object obj) {
        if (obj == null) return null;
        return ((Number) obj).longValue();
    }

    private String getMachineryStatusName(int status) {
        for (MesDvMachineryStatusEnum s : MesDvMachineryStatusEnum.values()) {
            if (s.getStatus() == status) return s.getName();
        }
        return "未知";
    }

    private BigDecimal getDecimal(Map<String, BigDecimal> map, String key) {
        if (map == null || map.get(key) == null) {
            return BigDecimal.ZERO;
        }
        return map.get(key);
    }

    private BigDecimal getDecimalFromObj(Object obj) {
        if (obj == null) {
            return BigDecimal.ZERO;
        }
        if (obj instanceof BigDecimal) {
            return (BigDecimal) obj;
        }
        return new BigDecimal(obj.toString());
    }

}
