package cn.iocoder.yudao.module.hrm.service.attendance;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.NumberUtil;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.common.util.date.LocalDateTimeUtils;
import cn.iocoder.yudao.framework.common.util.date.LocalDateTimeUtils.TimeRange;
import cn.iocoder.yudao.framework.common.util.object.BeanUtils;
import cn.iocoder.yudao.framework.common.util.object.PageUtils;
import cn.iocoder.yudao.module.hrm.controller.admin.attendance.vo.clock.HrmAttendanceClockRespVO;
import cn.iocoder.yudao.module.hrm.controller.admin.attendance.vo.statistics.HrmAttendanceDailyDetailReqVO;
import cn.iocoder.yudao.module.hrm.controller.admin.attendance.vo.statistics.HrmAttendanceDailyDetailRespVO;
import cn.iocoder.yudao.module.hrm.controller.admin.attendance.vo.statistics.HrmAttendanceDailyOverviewRespVO;
import cn.iocoder.yudao.module.hrm.controller.admin.attendance.vo.statistics.HrmAttendanceMonthDailyOverviewRespVO;
import cn.iocoder.yudao.module.hrm.controller.admin.attendance.vo.statistics.HrmAttendanceMonthDetailRespVO;
import cn.iocoder.yudao.module.hrm.controller.admin.attendance.vo.statistics.HrmAttendanceMonthRecordPageReqVO;
import cn.iocoder.yudao.module.hrm.controller.admin.attendance.vo.statistics.HrmAttendanceMonthRecordRespVO;
import cn.iocoder.yudao.module.hrm.controller.admin.attendance.vo.leave.HrmAttendanceLeaveRespVO;
import cn.iocoder.yudao.module.hrm.controller.admin.employee.vo.employee.HrmEmployeeListReqVO;
import cn.iocoder.yudao.module.hrm.controller.admin.employee.vo.employee.HrmEmployeePageReqVO;
import cn.iocoder.yudao.module.hrm.dal.dataobject.attendance.HrmAttendanceClockDO;
import cn.iocoder.yudao.module.hrm.dal.dataobject.attendance.HrmAttendanceGroupDO;
import cn.iocoder.yudao.module.hrm.dal.dataobject.attendance.HrmAttendanceHolidayDO;
import cn.iocoder.yudao.module.hrm.dal.dataobject.attendance.HrmAttendanceLeaveDO;
import cn.iocoder.yudao.module.hrm.dal.dataobject.employee.HrmEmployeeDO;
import cn.iocoder.yudao.module.hrm.enums.attendance.HrmAttendanceClockStatusEnum;
import cn.iocoder.yudao.module.hrm.enums.attendance.HrmAttendanceClockTypeEnum;
import cn.iocoder.yudao.module.hrm.service.employee.HrmEmployeeService;
import com.google.common.annotations.VisibleForTesting;
import jakarta.annotation.Resource;
import lombok.AllArgsConstructor;
import lombok.Getter;
import org.springframework.stereotype.Service;
import org.springframework.validation.annotation.Validated;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.Duration;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.function.Function;

import static cn.iocoder.yudao.framework.common.util.collection.CollectionUtils.convertList;
import static cn.iocoder.yudao.framework.common.util.collection.CollectionUtils.convertMap;
import static cn.iocoder.yudao.framework.common.util.collection.CollectionUtils.convertMultiMap;
import static cn.iocoder.yudao.framework.common.util.collection.CollectionUtils.filterList;
import static cn.iocoder.yudao.framework.common.util.collection.CollectionUtils.getSumValue;

/**
 * HRM 考勤统计 Service 实现类
 *
 * @author 芋道源码
 */
@Service
@Validated
public class HrmAttendanceStatisticsServiceImpl implements HrmAttendanceStatisticsService {

    @Resource
    private HrmAttendanceClockService attendanceClockService;
    @Resource
    private HrmEmployeeService employeeService;
    @Resource
    private HrmAttendanceLeaveService attendanceLeaveService;
    @Resource
    private HrmAttendanceGroupService attendanceGroupService;
    @Resource
    private HrmAttendanceHolidayService attendanceHolidayService;

    @Override
    public HrmAttendanceDailyDetailRespVO getAttendanceDailyDetail(HrmAttendanceDailyDetailReqVO reqVO) {
        // 1.1 查询员工
        HrmEmployeeDO employee = employeeService.validateEmployeeExists(reqVO.getEmployeeId());
        LocalDate attendanceDate = reqVO.getAttendanceDate();
        // 1.2 查询打卡记录
        List<HrmAttendanceClockDO> clockList = getEmployeeClockListForAttendanceRange(
                employee.getId(), attendanceDate, attendanceDate);
        // 1.3 查询员工班次
        HrmAttendanceGroupDO.Shift shift = getEmployeeShift(employee.getId(), attendanceDate);
        // 1.4 查询有效请假记录
        List<HrmAttendanceLeaveDO> leaveList = attendanceLeaveService
                .getEffectiveAttendanceLeaveListByEmployeeIdsAndTimeRange(
                        Collections.singleton(employee.getId()), attendanceDate.atStartOfDay(),
                        attendanceDate.plusDays(2).atStartOfDay());

        // 2. 计算单日考勤明细
        return buildDailyDetail(employee, attendanceDate, clockList, shift, leaveList, LocalDateTime.now());
    }

    @Override
    public PageResult<HrmAttendanceMonthRecordRespVO> getAttendanceMonthRecordPage(
            HrmAttendanceMonthRecordPageReqVO reqVO) {
        // 1. 未筛选全勤时，分页查询员工并计算月度汇总
        if (reqVO.getFullAttendance() == null) {
            PageResult<HrmEmployeeDO> employeePage = employeeService.getEmployeePage(buildEmployeePageReqVO(reqVO));
            List<HrmAttendanceMonthRecordRespVO> monthSummaryList = buildMonthSummaryList(
                    reqVO.getYear(), reqVO.getMonth(), employeePage.getList());
            return new PageResult<>(monthSummaryList, employeePage.getTotal());
        }

        // 2. 筛选全勤时，计算全部员工的月度汇总并进行内存分页
        List<HrmEmployeeDO> employeeList = getAttendanceEmployeeList(reqVO);
        List<HrmAttendanceMonthRecordRespVO> monthSummaryList =
                buildMonthSummaryList(reqVO.getYear(), reqVO.getMonth(), employeeList);
        List<HrmAttendanceMonthRecordRespVO> filteredMonthSummaryList = filterList(monthSummaryList,
                record -> Objects.equals(record.getFullAttendance(), reqVO.getFullAttendance()));
        return PageUtils.buildPageResult(filteredMonthSummaryList, reqVO);
    }

    @Override
    public List<HrmAttendanceMonthRecordRespVO> getAttendanceMonthRecordList(HrmAttendanceMonthRecordPageReqVO reqVO) {
        // 1. 计算员工月度考勤汇总
        List<HrmEmployeeDO> employeeList = getAttendanceEmployeeList(reqVO);
        List<HrmAttendanceMonthRecordRespVO> monthSummaryList =
                buildMonthSummaryList(reqVO.getYear(), reqVO.getMonth(), employeeList);

        // 2. 按需过滤全勤条件
        if (reqVO.getFullAttendance() == null) {
            return monthSummaryList;
        }
        return filterList(monthSummaryList,
                record -> Objects.equals(record.getFullAttendance(), reqVO.getFullAttendance()));
    }

    @Override
    public List<HrmAttendanceMonthRecordRespVO> getAttendanceMonthRecordList(
            Integer year, Integer month, List<Long> employeeIds) {
        if (CollUtil.isEmpty(employeeIds)) {
            return Collections.emptyList();
        }
        // 1. 查询员工列表
        Map<Long, HrmEmployeeDO> employeeMap = employeeService.getEmployeeMap(employeeIds);
        List<HrmEmployeeDO> employeeList = convertList(employeeIds, employeeMap::get);

        // 2. 计算员工月度考勤汇总
        return buildMonthSummaryList(year, month, employeeList);
    }

    @Override
    public PageResult<HrmAttendanceMonthDailyOverviewRespVO> getAttendanceMonthDailyOverviewPage(
            HrmAttendanceMonthRecordPageReqVO reqVO) {
        // 1. 分页查询员工
        PageResult<HrmEmployeeDO> employeePage = employeeService.getEmployeePage(buildEmployeePageReqVO(reqVO));

        // 2. 计算员工月度打卡概况
        List<HrmAttendanceMonthDailyOverviewRespVO> monthDailyOverviewList = buildMonthDailyOverviewList(
                reqVO.getYear(), reqVO.getMonth(), employeePage.getList());
        return new PageResult<>(monthDailyOverviewList, employeePage.getTotal());
    }

    @Override
    public List<HrmAttendanceMonthDailyOverviewRespVO> getAttendanceMonthDailyOverviewList(
            HrmAttendanceMonthRecordPageReqVO reqVO) {
        // 1. 查询员工列表
        List<HrmEmployeeDO> employeeList = getAttendanceEmployeeList(reqVO);

        // 2. 计算员工月度打卡概况
        return buildMonthDailyOverviewList(reqVO.getYear(), reqVO.getMonth(), employeeList);
    }

    @Override
    public HrmAttendanceMonthDetailRespVO getAttendanceMonthDetail(
            Long employeeId, Integer year, Integer month) {
        // 1.1 查询员工
        HrmEmployeeDO employee = employeeService.validateEmployeeExists(employeeId);
        // 1.2 查询员工当月的考勤关联数据
        AttendanceMonthData monthData =
                getAttendanceMonthData(year, month, Collections.singletonList(employee));

        // 2. 拼接月度考勤详情
        LocalDateTime monthBeginTime = LocalDateTimeUtils.getMonthBeginTime(year, month);
        LocalDateTime nextMonthBeginTime = LocalDateTimeUtils.getNextMonthBeginTime(year, month);
        List<HrmAttendanceLeaveDO> monthLeaveList = filterList(
                monthData.getEmployeeLeaveList(employee.getId()),
                leave -> LocalDateTimeUtils.isOverlap(leave.getStartTime(), leave.getEndTime(),
                        monthBeginTime, nextMonthBeginTime));
        List<HrmAttendanceLeaveRespVO> leaveList = convertList(monthLeaveList, leave ->
                BeanUtils.toBean(leave, HrmAttendanceLeaveRespVO.class)
                        .setEmployeeName(employee.getName()).setJobNumber(employee.getJobNumber())
                        .setDeptId(employee.getDeptId()).setPostName(employee.getPostName()));
        return new HrmAttendanceMonthDetailRespVO()
                .setSummary(buildMonthSummary(employee, monthData))
                .setDailyDetails(buildMonthDailyDetails(employee, monthData))
                .setLeaves(leaveList);
    }

    // ==================== 排班解析 ====================

    /**
     * 获得员工指定日期的有效班次
     *
     * @param employeeId 员工编号
     * @param attendanceDate 考勤日期
     * @return 有效班次
     */
    private HrmAttendanceGroupDO.Shift getEmployeeShift(Long employeeId, LocalDate attendanceDate) {
        HrmAttendanceGroupDO attendanceGroup = attendanceGroupService.getMyAttendanceGroup(employeeId);
        Map<LocalDate, HrmAttendanceHolidayDO> holidayMap = attendanceHolidayService
                .getAttendanceHolidayMap(attendanceDate, attendanceDate);
        // TODO DONE @AI：班次 Map 使用局部变量承接，避免链式调用跨行后再取值。
        Map<LocalDate, HrmAttendanceGroupDO.Shift> shiftMap =
                attendanceGroupService.getAttendanceGroupShiftMap(
                        attendanceGroup, Collections.singletonList(attendanceDate), holidayMap);
        return shiftMap.get(attendanceDate);
    }

    private List<HrmAttendanceDailyDetailRespVO> buildMonthDailyDetails(
            HrmEmployeeDO employee, AttendanceMonthData monthData) {
        Map<LocalDate, List<HrmAttendanceClockDO>> dateClockListMap =
                getDateClockListMap(monthData.getEmployeeClockList(employee.getId()));
        Map<LocalDate, HrmAttendanceGroupDO.Shift> shiftMap =
                monthData.getEmployeeShiftMap(employee.getId());
        List<HrmAttendanceLeaveDO> leaveList = monthData.getEmployeeLeaveList(employee.getId());
        return convertList(monthData.getAttendanceDateList(),
                attendanceDate -> buildDailyDetail(employee, attendanceDate,
                        dateClockListMap.getOrDefault(attendanceDate, Collections.emptyList()),
                        shiftMap.get(attendanceDate), leaveList, monthData.getCalculationTime()));
    }

    /**
     * 构建员工单日考勤明细
     *
     * @param employee 员工
     * @param attendanceDate 考勤日期
     * @param clockList 打卡记录
     * @param shift 班次
     * @param leaveList 请假记录
     * @param calculationTime 统一计算时间
     * @return 单日考勤明细
     */
    // TODO @AI：有点长，下面是不是有个分块注释，会更好点？
    private HrmAttendanceDailyDetailRespVO buildDailyDetail(HrmEmployeeDO employee, LocalDate attendanceDate,
                                                            List<HrmAttendanceClockDO> clockList,
                                                            HrmAttendanceGroupDO.Shift shift,
                                                            List<HrmAttendanceLeaveDO> leaveList,
                                                            LocalDateTime calculationTime) {
        HrmAttendanceDailyDetailRespVO respVO = new HrmAttendanceDailyDetailRespVO();
        respVO.setEmployeeId(employee.getId()).setEmployeeName(employee.getName())
                .setJobNumber(employee.getJobNumber()).setDeptId(employee.getDeptId())
                .setPostName(employee.getPostName()).setAttendanceDate(attendanceDate);
        if (shift != null) {
            respVO.setShiftName(String.format("%s-%s", shift.getStartTime(), shift.getEndTime()));
        }
        boolean scheduledWorkday = isScheduledWorkday(employee, attendanceDate, shift);
        AttendanceDayCalculation calculation = scheduledWorkday
                ? calculateAttendanceDay(attendanceDate, shift, clockList, leaveList, calculationTime)
                : AttendanceDayCalculation.rest(getActualClockCount(clockList));
        respVO.setScheduled(scheduledWorkday)
                .setRequiredClockCount(scheduledWorkday ? 2 : 0)
                .setScheduledMinutes(calculation.getScheduledMinutes())
                .setMisscardCount(calculation.getMisscardCount());
        respVO.setAbsenteeism(calculation.getAbsenteeismMinutes() > 0)
                .setAbsenteeismMinutes(calculation.getAbsenteeismMinutes())
                .setAbsenteeismDays(calculation.getAbsenteeismDays());
        respVO.setLeaveStatus(calculation.getLeaveMinutes() > 0)
                .setLeaveMinutes(calculation.getLeaveMinutes())
                .setLeaveDays(calculation.getLeaveDays());
        respVO.setAttendanceResult(calculation.getAttendanceResult())
                .setClockCount(calculation.getActualClockCount());
        if (shift == null) {
            respVO.setAttendanceResult("未排班");
        }
        if (scheduledWorkday) {
            respVO.setLateCount(calculation.getLateCount()).setLateMinutes(calculation.getLateMinutes())
                    .setEarlyCount(calculation.getEarlyCount()).setEarlyMinutes(calculation.getEarlyMinutes());
        } else {
            respVO.setLateCount(countClockByStatus(clockList, HrmAttendanceClockStatusEnum.LATE.getStatus()))
                    .setLateMinutes(sumClockExceptionMinutesByStatus(
                            clockList, HrmAttendanceClockStatusEnum.LATE.getStatus()))
                    .setEarlyCount(countClockByStatus(clockList, HrmAttendanceClockStatusEnum.EARLY.getStatus()))
                    .setEarlyMinutes(sumClockExceptionMinutesByStatus(
                            clockList, HrmAttendanceClockStatusEnum.EARLY.getStatus()));
        }
        List<HrmAttendanceClockDO> sortedClockList = new ArrayList<>(CollUtil.emptyIfNull(clockList));
        sortedClockList.sort(Comparator.comparing(HrmAttendanceClockDO::getClockTime));
        respVO.setClockList(convertList(sortedClockList, clock -> {
            HrmAttendanceClockRespVO clockRespVO = BeanUtils.toBean(clock, HrmAttendanceClockRespVO.class);
            clockRespVO.setEmployeeName(employee.getName()).setJobNumber(employee.getJobNumber())
                    .setDeptId(employee.getDeptId()).setPostName(employee.getPostName());
            return clockRespVO;
        }));
        return respVO;
    }

    // ==================== 单日考勤计算 ====================

    /**
     * 计算员工单日考勤结果
     *
     * @param attendanceDate 考勤日期
     * @param shift 班次
     * @param clockList 打卡记录
     * @param leaveList 请假记录
     * @param calculationTime 计算时间
     * @return 单日考勤结果
     */
    @VisibleForTesting
    AttendanceDayCalculation calculateAttendanceDay(LocalDate attendanceDate,
                                                     HrmAttendanceGroupDO.Shift shift,
                                                     List<HrmAttendanceClockDO> clockList,
                                                     List<HrmAttendanceLeaveDO> leaveList,
                                                     LocalDateTime calculationTime) {
        clockList = CollUtil.emptyIfNull(clockList);
        calculationTime = calculationTime == null ? LocalDateTime.now() : calculationTime;
        if (shift == null) {
            return AttendanceDayCalculation.rest(getActualClockCount(clockList));
        }
        TimeRange shiftTimeRange = buildShiftTimeRange(attendanceDate, shift);
        if (shiftTimeRange == null) {
            return AttendanceDayCalculation.rest(getActualClockCount(clockList));
        }

        // 1.1 扣除班次休息时间，得到实际应工作范围
        List<TimeRange> workRanges = buildWorkTimeRanges(shiftTimeRange, shift);
        int scheduledMinutes = LocalDateTimeUtils.calculateDurationMinutes(workRanges);
        // 1.2 过滤无效请假记录，并计算请假覆盖的工作范围
        List<HrmAttendanceLeaveDO> validLeaveList = filterList(leaveList,
                // TODO @AI：是不是 LocalDateUtils 可以抽个方法哈？
                leave -> leave.getStartTime() != null && leave.getEndTime() != null
                        && leave.getEndTime().isAfter(leave.getStartTime()));
        List<TimeRange> leaveWorkRanges = buildLeaveWorkRanges(validLeaveList, workRanges);
        int leaveMinutes = LocalDateTimeUtils.calculateDurationMinutes(leaveWorkRanges);
        BigDecimal leaveDays = calculateDayRatio(leaveMinutes, scheduledMinutes);

        // 2.1 匹配上、下班有效打卡记录
        int lateCount = 0;
        int lateMinutes = 0;
        int earlyCount = 0;
        int earlyMinutes = 0;
        int misscardCount = 0;
        int absenteeismMinutes = 0;
        HrmAttendanceClockDO onDutyClock = findClockByType(
                clockList, HrmAttendanceClockTypeEnum.ON_DUTY.getType());
        HrmAttendanceClockDO offDutyClock = findClockByType(
                clockList, HrmAttendanceClockTypeEnum.OFF_DUTY.getType());
        int uncoveredMinutes = Math.max(scheduledMinutes - leaveMinutes, 0);
        // 2.2 班次已结束且全天无打卡时，未请假时长计为旷工
        if (onDutyClock == null && offDutyClock == null
                && (calculationTime.isAfter(shiftTimeRange.getEndTime())
                || calculationTime.isEqual(shiftTimeRange.getEndTime())) && uncoveredMinutes > 0) {
            absenteeismMinutes = uncoveredMinutes;
        } else {
            // 2.3 应打卡时间已到、没有对应打卡且未请假时，计为缺卡
            if (onDutyClock == null && (calculationTime.isAfter(shiftTimeRange.getStartTime())
                    || calculationTime.isEqual(shiftTimeRange.getStartTime()))
                    && !isCoveredByLeave(validLeaveList, shiftTimeRange.getStartTime())) {
                misscardCount++;
            }
            if (offDutyClock == null && (calculationTime.isAfter(shiftTimeRange.getEndTime())
                    || calculationTime.isEqual(shiftTimeRange.getEndTime()))
                    && !isCoveredByLeave(validLeaveList, shiftTimeRange.getEndTime())) {
                misscardCount++;
            }
            // 2.4 打卡晚于上班时间时，扣除休息及请假范围后计为迟到
            if (onDutyClock != null && onDutyClock.getClockTime() != null
                    && onDutyClock.getClockTime().isAfter(shiftTimeRange.getStartTime())) {
                int minutes = calculateEffectiveExceptionMinutes(
                        shiftTimeRange.getStartTime(), onDutyClock.getClockTime(), workRanges, leaveWorkRanges);
                if (minutes > 0) {
                    lateCount++;
                    lateMinutes += minutes;
                }
            }
            // 2.5 打卡早于下班时间时，扣除休息及请假范围后计为早退
            if (offDutyClock != null && offDutyClock.getClockTime() != null
                    && offDutyClock.getClockTime().isBefore(shiftTimeRange.getEndTime())) {
                int minutes = calculateEffectiveExceptionMinutes(
                        offDutyClock.getClockTime(), shiftTimeRange.getEndTime(), workRanges, leaveWorkRanges);
                if (minutes > 0) {
                    earlyCount++;
                    earlyMinutes += minutes;
                }
            }
        }

        // 3. 汇总单日考勤结果
        BigDecimal absenteeismDays = calculateDayRatio(absenteeismMinutes, scheduledMinutes);
        int actualClockCount = getActualClockCount(clockList);
        String attendanceResult = buildAttendanceResult(attendanceDate, calculationTime, scheduledMinutes,
                leaveMinutes, leaveDays, absenteeismMinutes, absenteeismDays, misscardCount,
                lateMinutes, earlyMinutes, actualClockCount);
        return new AttendanceDayCalculation(scheduledMinutes, leaveMinutes, leaveDays,
                lateCount, lateMinutes, earlyCount, earlyMinutes, misscardCount,
                absenteeismMinutes, absenteeismDays, actualClockCount, attendanceResult);
    }

    private TimeRange buildShiftTimeRange(LocalDate attendanceDate, HrmAttendanceGroupDO.Shift shift) {
        if (shift.getStartTime() == null || shift.getEndTime() == null) {
            return null;
        }
        LocalDateTime startTime = attendanceDate.atTime(shift.getStartTime());
        LocalDateTime endTime = attendanceDate.atTime(shift.getEndTime());
        // TODO DONE @AI：使用“早于或等于”正向条件判断跨日班次，避免对 isAfter 取反。
        // TODO @AI：是不是 LocalDateUtils 抽一个方法？gte 或者 lte 之类的 或者 beforeOrEquals
        if (endTime.isBefore(startTime) || endTime.isEqual(startTime)) {
            endTime = endTime.plusDays(1);
        }
        return new TimeRange(startTime, endTime);
    }

    /**
     * 构建班次的有效工作时间范围，并按配置扣除休息时间
     *
     * @param shiftTimeRange 班次时间范围
     * @param shift 班次配置
     * @return 有效工作时间范围
     */
    private List<TimeRange> buildWorkTimeRanges(TimeRange shiftTimeRange, HrmAttendanceGroupDO.Shift shift) {
        if (Boolean.FALSE.equals(shift.getExcludeRestTime())
                || shift.getRestStartTime() == null || shift.getRestEndTime() == null) {
            return Collections.singletonList(shiftTimeRange);
        }
        LocalDate firstDate = shiftTimeRange.getStartTime().toLocalDate().minusDays(1);
        LocalDate lastDate = shiftTimeRange.getEndTime().toLocalDate();
        List<TimeRange> restRanges = new ArrayList<>();
        for (LocalDate date = firstDate;
             // TODO @AI：这里是不是可以抽个小方法？到 LocalDateUtils？
             // TODO @AI：或者整个方法抽下？把 shift 的参数传入？
             date.isBefore(lastDate) || date.isEqual(lastDate); date = date.plusDays(1)) {
            LocalDateTime restStartTime = date.atTime(shift.getRestStartTime());
            LocalDateTime restEndTime = date.atTime(shift.getRestEndTime());
            if (restEndTime.isBefore(restStartTime)) {
                restEndTime = restEndTime.plusDays(1);
            }
            if (restEndTime.isAfter(restStartTime)) {
                restRanges.add(new TimeRange(restStartTime, restEndTime));
            }
        }
        List<TimeRange> workTimeRanges = new ArrayList<>(Collections.singletonList(shiftTimeRange));
        for (TimeRange restRange : restRanges) {
            workTimeRanges = LocalDateTimeUtils.subtractTimeRanges(workTimeRanges, restRange);
        }
        return LocalDateTimeUtils.mergeTimeRanges(workTimeRanges);
    }

    private List<TimeRange> buildLeaveWorkRanges(List<HrmAttendanceLeaveDO> leaveList,
                                                  List<TimeRange> workRanges) {
        List<TimeRange> ranges = new ArrayList<>();
        for (HrmAttendanceLeaveDO leave : leaveList) {
            TimeRange leaveRange = new TimeRange(leave.getStartTime(), leave.getEndTime());
            for (TimeRange workRange : workRanges) {
                TimeRange overlap = LocalDateTimeUtils.intersectTimeRange(leaveRange, workRange);
                if (overlap != null) {
                    ranges.add(overlap);
                }
            }
        }
        return LocalDateTimeUtils.mergeTimeRanges(ranges);
    }

    /**
     * 计算异常时段中实际属于工作且未被请假覆盖的分钟数
     *
     * @param startTime 异常开始时间
     * @param endTime 异常结束时间
     * @param workRanges 工作时间范围
     * @param leaveRanges 请假时间范围
     * @return 有效异常分钟数
     */
    private int calculateEffectiveExceptionMinutes(LocalDateTime startTime, LocalDateTime endTime,
                                                   List<TimeRange> workRanges, List<TimeRange> leaveRanges) {
        if (endTime.isBefore(startTime) || endTime.isEqual(startTime)) {
            return 0;
        }
        TimeRange exceptionRange = new TimeRange(startTime, endTime);
        int workMinutes = LocalDateTimeUtils.calculateDurationMinutes(LocalDateTimeUtils.intersectTimeRanges(
                workRanges, Collections.singletonList(exceptionRange)));
        int leaveMinutes = LocalDateTimeUtils.calculateDurationMinutes(LocalDateTimeUtils.intersectTimeRanges(
                leaveRanges, Collections.singletonList(exceptionRange)));
        return Math.max(workMinutes - leaveMinutes, 0);
    }

    private boolean isCoveredByLeave(List<HrmAttendanceLeaveDO> leaveList, LocalDateTime attendanceTime) {
        // TODO @AI：是不是 LocalDateUtils 抽个方法？isOverlap 或者 isCoveredBy
        return leaveList.stream().anyMatch(leave ->
                (leave.getStartTime().isBefore(attendanceTime) || leave.getStartTime().isEqual(attendanceTime))
                && (leave.getEndTime().isAfter(attendanceTime) || leave.getEndTime().isEqual(attendanceTime)));
    }

    private HrmAttendanceClockDO findClockByType(List<HrmAttendanceClockDO> clockList, Integer type) {
        Comparator<HrmAttendanceClockDO> comparator = Comparator.comparing(HrmAttendanceClockDO::getClockTime);
        return clockList.stream()
                .filter(clock -> clock.getClockTime() != null)
                .filter(clock -> Objects.equals(clock.getStage() == null ? 1 : clock.getStage(), 1))
                .filter(clock -> Objects.equals(clock.getType(), type))
                .min(Objects.equals(type, HrmAttendanceClockTypeEnum.ON_DUTY.getType())
                        ? comparator : comparator.reversed())
                .orElse(null);
    }

    private BigDecimal calculateDayRatio(int minutes, int scheduledMinutes) {
        if (minutes <= 0 || scheduledMinutes <= 0) {
            return BigDecimal.ZERO.setScale(2, RoundingMode.HALF_UP);
        }
        return BigDecimal.valueOf(minutes)
                .divide(BigDecimal.valueOf(scheduledMinutes), 2, RoundingMode.HALF_UP);
    }

    private String buildAttendanceResult(LocalDate attendanceDate, LocalDateTime now, int scheduledMinutes,
                                         int leaveMinutes, BigDecimal leaveDays, int absenteeismMinutes,
                                         BigDecimal absenteeismDays, int misscardCount, int lateMinutes,
                                         int earlyMinutes, int actualClockCount) {
        if (attendanceDate.isAfter(now.toLocalDate())) {
            return "未到日期";
        }
        boolean fullLeave = scheduledMinutes > 0 && leaveMinutes >= scheduledMinutes;
        if (fullLeave && absenteeismMinutes == 0 && misscardCount == 0
                && lateMinutes == 0 && earlyMinutes == 0) {
            return "请假";
        }
        List<String> results = new ArrayList<>();
        if (leaveMinutes > 0) {
            results.add("请假 " + NumberUtil.toStr(leaveDays) + " 天");
        }
        if (absenteeismMinutes > 0) {
            if (leaveMinutes == 0 && absenteeismDays.compareTo(BigDecimal.ONE) == 0) {
                results.add("旷工");
            } else {
                results.add("旷工 " + NumberUtil.toStr(absenteeismDays) + " 天");
            }
        }
        if (misscardCount > 0) {
            results.add("缺卡 " + misscardCount + " 次");
        }
        if (lateMinutes > 0) {
            results.add("迟到 " + lateMinutes + " 分钟");
        }
        if (earlyMinutes > 0) {
            results.add("早退 " + earlyMinutes + " 分钟");
        }
        if (CollUtil.isNotEmpty(results)) {
            return String.join(" / ", results);
        }
        return actualClockCount == 0 ? "待打卡" : "正常";
    }

    private List<HrmAttendanceMonthRecordRespVO> buildMonthSummaryList(
            Integer year, Integer month, List<HrmEmployeeDO> employeeList) {
        if (CollUtil.isEmpty(employeeList)) {
            return Collections.emptyList();
        }
        AttendanceMonthData monthData = getAttendanceMonthData(year, month, employeeList);
        return convertList(employeeList, employee -> buildMonthSummary(employee, monthData));
    }

    private List<HrmAttendanceMonthDailyOverviewRespVO> buildMonthDailyOverviewList(
            Integer year, Integer month, List<HrmEmployeeDO> employeeList) {
        if (CollUtil.isEmpty(employeeList)) {
            return Collections.emptyList();
        }
        AttendanceMonthData monthData = getAttendanceMonthData(year, month, employeeList);
        return convertList(employeeList, employee -> buildMonthDailyOverview(employee, monthData));
    }

    private HrmAttendanceMonthDailyOverviewRespVO buildMonthDailyOverview(
            HrmEmployeeDO employee, AttendanceMonthData monthData) {
        List<HrmAttendanceDailyDetailRespVO> dailyDetailList = buildMonthDailyDetails(employee, monthData);
        Map<LocalDate, HrmAttendanceDailyOverviewRespVO> dailyClockMap = new LinkedHashMap<>();
        for (HrmAttendanceDailyDetailRespVO dailyDetail : dailyDetailList) {
            dailyClockMap.put(dailyDetail.getAttendanceDate(), new HrmAttendanceDailyOverviewRespVO()
                    .setClockList(dailyDetail.getClockList())
                    .setAttendanceResult(dailyDetail.getAttendanceResult()));
        }
        HrmAttendanceMonthDailyOverviewRespVO respVO = new HrmAttendanceMonthDailyOverviewRespVO();
        respVO.setEmployeeId(employee.getId()).setEmployeeName(employee.getName())
                .setJobNumber(employee.getJobNumber()).setDeptId(employee.getDeptId())
                .setPostName(employee.getPostName())
                .setYear(monthData.getYear()).setMonth(monthData.getMonth()).setDailyClockMap(dailyClockMap);
        return respVO;
    }

    private HrmAttendanceMonthRecordRespVO buildMonthSummary(
            HrmEmployeeDO employee, AttendanceMonthData monthData) {
        // 1. 归集员工当月打卡、班次和请假数据，逐日计算应出勤日结果
        List<HrmAttendanceClockDO> clockList = monthData.getEmployeeClockList(employee.getId());
        Map<LocalDate, List<HrmAttendanceClockDO>> dateClockListMap = getDateClockListMap(clockList);
        Map<LocalDate, HrmAttendanceGroupDO.Shift> shiftMap = monthData.getEmployeeShiftMap(employee.getId());
        List<HrmAttendanceLeaveDO> leaveList = monthData.getEmployeeLeaveList(employee.getId());
        List<LocalDate> scheduledDateList = filterList(monthData.getAttendanceDateList(),
                attendanceDate -> !attendanceDate.isAfter(monthData.getCalculationTime().toLocalDate())
                        && isScheduledWorkday(employee, attendanceDate, shiftMap.get(attendanceDate)));
        List<AttendanceDayCalculation> dayCalculationList = convertList(scheduledDateList,
                attendanceDate -> calculateAttendanceDay(attendanceDate, shiftMap.get(attendanceDate),
                        dateClockListMap.getOrDefault(attendanceDate, Collections.emptyList()), leaveList,
                        monthData.getCalculationTime()));

        // 2. 拼接员工信息和基础出勤天数
        HrmAttendanceMonthRecordRespVO respVO = new HrmAttendanceMonthRecordRespVO();
        respVO.setEmployeeId(employee.getId()).setEmployeeName(employee.getName())
                .setJobNumber(employee.getJobNumber()).setDeptId(employee.getDeptId())
                .setPostName(employee.getPostName());
        respVO.setYear(monthData.getYear()).setMonth(monthData.getMonth());
        respVO.setAttendDays(scheduledDateList.size());
        respVO.setActualDays((int) dayCalculationList.stream()
                .filter(calculation -> calculation.getActualClockCount() > 0)
                .count());
        // 3. 汇总迟到、早退、缺卡、旷工和请假结果
        if (CollUtil.isEmpty(dayCalculationList)) {
            respVO.setLateCount(countClockByStatus(clockList, HrmAttendanceClockStatusEnum.LATE.getStatus()));
            respVO.setEarlyCount(countClockByStatus(clockList, HrmAttendanceClockStatusEnum.EARLY.getStatus()));
            respVO.setLateMinute(sumClockExceptionMinutesByStatus(
                    clockList, HrmAttendanceClockStatusEnum.LATE.getStatus()));
            respVO.setEarlyMinute(sumClockExceptionMinutesByStatus(
                    clockList, HrmAttendanceClockStatusEnum.EARLY.getStatus()));
        } else {
            respVO.setLateCount(getSumValue(
                    dayCalculationList, AttendanceDayCalculation::getLateCount, Integer::sum, 0));
            respVO.setEarlyCount(getSumValue(
                    dayCalculationList, AttendanceDayCalculation::getEarlyCount, Integer::sum, 0));
            respVO.setLateMinute(getSumValue(
                    dayCalculationList, AttendanceDayCalculation::getLateMinutes, Integer::sum, 0));
            respVO.setEarlyMinute(getSumValue(
                    dayCalculationList, AttendanceDayCalculation::getEarlyMinutes, Integer::sum, 0));
        }
        respVO.setMisscardCount(getSumValue(
                dayCalculationList, AttendanceDayCalculation::getMisscardCount, Integer::sum, 0));
        respVO.setAbsenteeismMinutes(getSumValue(
                dayCalculationList, AttendanceDayCalculation::getAbsenteeismMinutes, Integer::sum, 0));
        respVO.setAbsenteeismDays(sumDays(dayCalculationList, AttendanceDayCalculation::getAbsenteeismDays));
        respVO.setLeaveMinutes(getSumValue(
                dayCalculationList, AttendanceDayCalculation::getLeaveMinutes, Integer::sum, 0));
        respVO.setLeaveDays(sumDays(dayCalculationList, AttendanceDayCalculation::getLeaveDays));

        // 4. 计算计薪出勤、扣款占位值和全勤结果
        respVO.setActualWorkDays(BigDecimal.valueOf(respVO.getAttendDays())
                .subtract(respVO.getLeaveDays())
                .subtract(respVO.getAbsenteeismDays())
                .max(BigDecimal.ZERO)
                .setScale(2, RoundingMode.HALF_UP));
        respVO.setLateDeductAmount(BigDecimal.ZERO).setEarlyDeductAmount(BigDecimal.ZERO)
                .setMisscardDeductAmount(BigDecimal.ZERO).setAbsenteeismDeductAmount(BigDecimal.ZERO)
                .setAttendanceDeductAmount(BigDecimal.ZERO);
        respVO.setFullAttendance(respVO.getAttendDays() > 0
                && respVO.getActualDays() >= respVO.getAttendDays()
                && respVO.getLateCount() == 0 && respVO.getEarlyCount() == 0
                && respVO.getMisscardCount() == 0
                && respVO.getLeaveDays().compareTo(BigDecimal.ZERO) == 0
                && respVO.getAbsenteeismDays().compareTo(BigDecimal.ZERO) == 0);
        return respVO;
    }

    private AttendanceMonthData getAttendanceMonthData(
            Integer year, Integer month, List<HrmEmployeeDO> employeeList) {
        LocalDateTime calculationTime = LocalDateTime.now();
        LocalDateTime monthBeginTime = LocalDateTimeUtils.getMonthBeginTime(year, month);
        LocalDateTime nextMonthBeginTime = LocalDateTimeUtils.getNextMonthBeginTime(year, month);
        LocalDate monthBeginDate = monthBeginTime.toLocalDate();
        LocalDate monthEndDate = nextMonthBeginTime.toLocalDate().minusDays(1);
        List<LocalDate> attendanceDateList = LocalDateTimeUtils.getDateList(
                monthBeginDate, monthBeginDate.lengthOfMonth());
        List<Long> employeeIds = convertList(employeeList, HrmEmployeeDO::getId);

        // 1. 批量查询月度考勤关联数据
        List<HrmAttendanceClockDO> clockList =
                getEmployeeClockListForAttendanceRange(employeeIds, monthBeginDate, monthEndDate);
        Map<Long, HrmAttendanceGroupDO> employeeAttendanceGroupMap =
                attendanceGroupService.getAttendanceGroupMap(employeeIds);
        Map<LocalDate, HrmAttendanceHolidayDO> holidayMap =
                attendanceHolidayService.getAttendanceHolidayMap(monthBeginDate, monthEndDate);
        List<HrmAttendanceLeaveDO> leaveList = attendanceLeaveService
                .getEffectiveAttendanceLeaveListByEmployeeIdsAndTimeRange(
                        employeeIds, monthBeginTime, nextMonthBeginTime.plusDays(1));

        // 2.1 按考勤组解析班次，同一考勤组只计算一次
        Map<Long, HrmAttendanceGroupDO> attendanceGroupMap = convertMap(
                employeeAttendanceGroupMap.values(), HrmAttendanceGroupDO::getId);
        Map<Long, Map<LocalDate, HrmAttendanceGroupDO.Shift>> attendanceGroupShiftMap = convertMap(
                attendanceGroupMap.values(), HrmAttendanceGroupDO::getId,
                attendanceGroup -> attendanceGroupService.getAttendanceGroupShiftMap(
                        attendanceGroup, attendanceDateList, holidayMap));
        // 2.2 按员工归集打卡、班次和请假数据
        Map<Long, Map<LocalDate, HrmAttendanceGroupDO.Shift>> employeeShiftMap = convertMap(
                employeeList, HrmEmployeeDO::getId, employee -> {
                    HrmAttendanceGroupDO attendanceGroup = employeeAttendanceGroupMap.get(employee.getId());
                    return attendanceGroup == null ? Collections.emptyMap()
                            : attendanceGroupShiftMap.get(attendanceGroup.getId());
                });
        Map<Long, List<HrmAttendanceClockDO>> employeeClockListMap =
                convertMultiMap(clockList, HrmAttendanceClockDO::getEmployeeId);
        Map<Long, List<HrmAttendanceLeaveDO>> employeeLeaveListMap =
                convertMultiMap(leaveList, HrmAttendanceLeaveDO::getEmployeeId);
        return new AttendanceMonthData(year, month, calculationTime,
                attendanceDateList, employeeClockListMap, employeeShiftMap, employeeLeaveListMap);
    }

    private List<HrmEmployeeDO> getAttendanceEmployeeList(HrmAttendanceMonthRecordPageReqVO reqVO) {
        return employeeService.getEmployeeList(buildEmployeeListReqVO(reqVO));
    }

    private HrmEmployeePageReqVO buildEmployeePageReqVO(HrmAttendanceMonthRecordPageReqVO reqVO) {
        HrmEmployeePageReqVO employeeReqVO = new HrmEmployeePageReqVO();
        employeeReqVO.setIds(reqVO.getEmployeeId() == null
                ? null : Collections.singletonList(reqVO.getEmployeeId()));
        employeeReqVO.setSearch(reqVO.getSearch()).setDeptId(reqVO.getDeptId());
        employeeReqVO.setPageNo(reqVO.getPageNo()).setPageSize(reqVO.getPageSize());
        return employeeReqVO;
    }

    // TODO @AI：一次性，是不是不抽方法噢？
    private HrmEmployeeListReqVO buildEmployeeListReqVO(HrmAttendanceMonthRecordPageReqVO reqVO) {
        HrmEmployeeListReqVO employeeReqVO = new HrmEmployeeListReqVO();
        employeeReqVO.setIds(reqVO.getEmployeeId() == null
                ? null : Collections.singletonList(reqVO.getEmployeeId()));
        employeeReqVO.setSearch(reqVO.getSearch()).setDeptId(reqVO.getDeptId());
        return employeeReqVO;
    }

    private BigDecimal sumDays(List<AttendanceDayCalculation> dayCalculationList,
                               Function<AttendanceDayCalculation, BigDecimal> valueFunction) {
        return dayCalculationList.stream()
                .map(valueFunction)
                .reduce(BigDecimal.ZERO, BigDecimal::add)
                .setScale(2, RoundingMode.HALF_UP);
    }

    private List<HrmAttendanceClockDO> getEmployeeClockListForAttendanceRange(Long employeeId, LocalDate beginDate,
                                                                                LocalDate endDate) {
        List<HrmAttendanceClockDO> clockList =
                attendanceClockService.getAttendanceClockListByEmployeeIdAndClockTimeBetween(
                        employeeId, beginDate.minusDays(1).atStartOfDay(), endDate.plusDays(2).atStartOfDay());
        return filterList(clockList, clock -> isAttendanceDateInRange(clock, beginDate, endDate));
    }

    private List<HrmAttendanceClockDO> getEmployeeClockListForAttendanceRange(List<Long> employeeIds,
                                                                                LocalDate beginDate,
                                                                                LocalDate endDate) {
        List<HrmAttendanceClockDO> clockList =
                attendanceClockService.getAttendanceClockListByEmployeeIdsAndClockTimeBetween(
                        employeeIds, beginDate.minusDays(1).atStartOfDay(), endDate.plusDays(2).atStartOfDay());
        return filterList(clockList, clock -> isAttendanceDateInRange(clock, beginDate, endDate));
    }

    private Map<LocalDate, List<HrmAttendanceClockDO>> getDateClockListMap(
            List<HrmAttendanceClockDO> clockList) {
        List<HrmAttendanceClockDO> validClockList =
                filterList(clockList, clock -> getAttendanceDate(clock) != null);
        return convertMultiMap(validClockList, this::getAttendanceDate);
    }

    private boolean isAttendanceDateInRange(HrmAttendanceClockDO clock, LocalDate beginDate, LocalDate endDate) {
        LocalDate attendanceDate = getAttendanceDate(clock);
        return attendanceDate != null && !attendanceDate.isBefore(beginDate) && !attendanceDate.isAfter(endDate);
    }

    private LocalDate getAttendanceDate(HrmAttendanceClockDO clock) {
        if (clock.getAttendanceTime() != null) {
            return clock.getAttendanceTime().toLocalDate();
        }
        return clock.getClockTime() == null ? null : clock.getClockTime().toLocalDate();
    }

    private boolean isScheduledWorkday(HrmEmployeeDO employee, LocalDate attendanceDate,
                                       HrmAttendanceGroupDO.Shift shift) {
        // TODO @AI：这种，可以抽方法么？
        return shift != null
                && (employee.getEntryDate() == null || !employee.getEntryDate().isAfter(attendanceDate))
                && (employee.getLeaveDate() == null
                // TODO @AI：isAfter？减少取反？
                || !employee.getLeaveDate().toLocalDate().isBefore(attendanceDate));
    }

    private int getActualClockCount(List<HrmAttendanceClockDO> clockList) {
        return (int) clockList.stream()
                .filter(clock -> clock.getType() != null)
                .map(clock -> (clock.getStage() == null ? 1 : clock.getStage()) + ":" + clock.getType())
                .distinct()
                .count();
    }

    private int countClockByStatus(List<HrmAttendanceClockDO> clockList, Integer status) {
        return (int) clockList.stream().filter(clock -> Objects.equals(clock.getStatus(), status)).count();
    }

    private int sumClockExceptionMinutesByStatus(List<HrmAttendanceClockDO> clockList, Integer status) {
        return clockList.stream()
                .filter(clock -> Objects.equals(clock.getStatus(), status))
                .filter(clock -> clock.getAttendanceTime() != null && clock.getClockTime() != null)
                .mapToInt(clock -> Math.toIntExact(Math.abs(Duration.between(
                        clock.getAttendanceTime(), clock.getClockTime()).toMinutes())))
                .sum();
    }

    /**
     * 月度考勤计算所需的批量数据
     */
    @Getter
    @AllArgsConstructor
    @SuppressWarnings("ClassCanBeRecord")
    private static class AttendanceMonthData {

        /**
         * 年份
         */
        private final Integer year;
        /**
         * 月份
         */
        private final Integer month;
        /**
         * 统一计算时间
         */
        private final LocalDateTime calculationTime;
        /**
         * 考勤日期列表
         */
        private final List<LocalDate> attendanceDateList;
        /**
         * 员工打卡记录 Map
         */
        private final Map<Long, List<HrmAttendanceClockDO>> employeeClockListMap;
        /**
         * 员工班次 Map
         */
        private final Map<Long, Map<LocalDate, HrmAttendanceGroupDO.Shift>> employeeShiftMap;
        /**
         * 员工有效请假记录 Map
         */
        private final Map<Long, List<HrmAttendanceLeaveDO>> employeeLeaveListMap;

        private List<HrmAttendanceClockDO> getEmployeeClockList(Long employeeId) {
            return employeeClockListMap.getOrDefault(employeeId, Collections.emptyList());
        }

        private Map<LocalDate, HrmAttendanceGroupDO.Shift> getEmployeeShiftMap(Long employeeId) {
            return employeeShiftMap.getOrDefault(employeeId, Collections.emptyMap());
        }

        private List<HrmAttendanceLeaveDO> getEmployeeLeaveList(Long employeeId) {
            return employeeLeaveListMap.getOrDefault(employeeId, Collections.emptyList());
        }

    }

    /**
     * 员工单日考勤计算结果
     */
    @Getter
    @AllArgsConstructor
    @SuppressWarnings("ClassCanBeRecord")
    static class AttendanceDayCalculation {

        /**
         * 应出勤分钟数
         */
        private final int scheduledMinutes;
        /**
         * 请假分钟数
         */
        private final int leaveMinutes;
        /**
         * 请假天数
         */
        private final BigDecimal leaveDays;
        /**
         * 迟到次数
         */
        private final int lateCount;
        /**
         * 迟到分钟数
         */
        private final int lateMinutes;
        /**
         * 早退次数
         */
        private final int earlyCount;
        /**
         * 早退分钟数
         */
        private final int earlyMinutes;
        /**
         * 缺卡次数
         */
        private final int misscardCount;
        /**
         * 旷工分钟数
         */
        private final int absenteeismMinutes;
        /**
         * 旷工天数
         */
        private final BigDecimal absenteeismDays;
        /**
         * 实际打卡次数
         */
        private final int actualClockCount;
        /**
         * 考勤结果
         */
        private final String attendanceResult;

        private static AttendanceDayCalculation rest(int actualClockCount) {
            return new AttendanceDayCalculation(0, 0, BigDecimal.ZERO, 0, 0,
                    0, 0, 0, 0, BigDecimal.ZERO, actualClockCount, "休息");
        }

    }

}
