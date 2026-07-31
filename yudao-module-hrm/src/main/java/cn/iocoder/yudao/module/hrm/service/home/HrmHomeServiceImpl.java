package cn.iocoder.yudao.module.hrm.service.home;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.date.ChineseDate;
import cn.hutool.core.date.DatePattern;
import cn.iocoder.yudao.framework.common.util.date.LocalDateTimeUtils;
import cn.iocoder.yudao.module.hrm.controller.admin.employee.vo.employee.HrmEmployeePageReqVO;
import cn.iocoder.yudao.module.hrm.controller.admin.employee.vo.employee.HrmEmployeeListReqVO;
import cn.iocoder.yudao.module.hrm.controller.admin.home.vo.HrmHomeCalendarItemRespVO;
import cn.iocoder.yudao.module.hrm.controller.admin.home.vo.HrmHomeStatisticsRespVO;
import cn.iocoder.yudao.module.hrm.controller.admin.home.vo.HrmHomeStatisticsRespVO.EmployeeSurvey;
import cn.iocoder.yudao.module.hrm.controller.admin.home.vo.HrmHomeStatisticsRespVO.RecruitSurvey;
import cn.iocoder.yudao.module.hrm.controller.admin.home.vo.HrmHomeStatisticsRespVO.SalaryDept;
import cn.iocoder.yudao.module.hrm.controller.admin.home.vo.HrmHomeStatisticsRespVO.SalarySurvey;
import cn.iocoder.yudao.module.hrm.controller.admin.home.vo.HrmHomeStatisticsRespVO.TodoSurvey;
import cn.iocoder.yudao.module.hrm.controller.admin.recruit.vo.candidate.HrmRecruitCandidatePageReqVO;
import cn.iocoder.yudao.module.hrm.controller.admin.recruit.vo.post.HrmRecruitPostPageReqVO;
import cn.iocoder.yudao.module.hrm.dal.dataobject.attendance.HrmAttendanceClockDO;
import cn.iocoder.yudao.module.hrm.dal.dataobject.employee.HrmEmployeeDO;
import cn.iocoder.yudao.module.hrm.dal.dataobject.employee.HrmEmployeePersonalNoteDO;
import cn.iocoder.yudao.module.hrm.dal.dataobject.recruit.HrmRecruitCandidateDO;
import cn.iocoder.yudao.module.hrm.dal.dataobject.recruit.HrmRecruitInterviewDO;
import cn.iocoder.yudao.module.hrm.dal.dataobject.salary.HrmSalaryMonthEmployeeRecordDO;
import cn.iocoder.yudao.module.hrm.dal.dataobject.salary.HrmSalaryMonthRecordDO;
import cn.iocoder.yudao.module.hrm.enums.employee.HrmEmployeeBirthdayTypeEnum;
import cn.iocoder.yudao.module.hrm.enums.employee.HrmEmployeeStatusTabEnum;
import cn.iocoder.yudao.module.hrm.enums.employee.HrmEmployeeSurveyTypeEnum;
import cn.iocoder.yudao.module.hrm.enums.employee.HrmEmployeeTodoTypeEnum;
import cn.iocoder.yudao.module.hrm.enums.home.HrmHomeCalendarItemTypeEnum;
import cn.iocoder.yudao.module.hrm.enums.recruit.HrmRecruitCandidateStatusEnum;
import cn.iocoder.yudao.module.hrm.enums.recruit.HrmRecruitPostStatusEnum;
import cn.iocoder.yudao.module.hrm.enums.salary.HrmSalaryMonthRecordStatusEnum;
import cn.iocoder.yudao.module.hrm.service.attendance.HrmAttendanceClockService;
import cn.iocoder.yudao.module.hrm.service.employee.HrmEmployeeContractService;
import cn.iocoder.yudao.module.hrm.service.employee.HrmEmployeePersonalNoteService;
import cn.iocoder.yudao.module.hrm.service.employee.HrmEmployeeService;
import cn.iocoder.yudao.module.hrm.service.recruit.HrmRecruitCandidateService;
import cn.iocoder.yudao.module.hrm.service.recruit.HrmRecruitInterviewService;
import cn.iocoder.yudao.module.hrm.service.recruit.HrmRecruitPostService;
import cn.iocoder.yudao.module.hrm.service.salary.HrmSalaryMonthEmployeeRecordService;
import cn.iocoder.yudao.module.hrm.service.salary.HrmSalaryMonthRecordService;
import cn.iocoder.yudao.module.system.api.dept.DeptApi;
import cn.iocoder.yudao.module.system.api.dept.dto.DeptRespDTO;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Service;
import org.springframework.validation.annotation.Validated;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;
import java.time.temporal.ChronoUnit;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.Date;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.TreeSet;
import java.util.stream.Collectors;

import static cn.iocoder.yudao.framework.common.exception.util.ServiceExceptionUtil.exception;
import static cn.iocoder.yudao.framework.common.util.collection.CollectionUtils.convertMap;
import static cn.iocoder.yudao.module.hrm.enums.ErrorCodeConstants.HOME_CALENDAR_DATE_RANGE_ILLEGAL;
import static cn.iocoder.yudao.module.hrm.enums.home.HrmHomeCalendarItemTypeEnum.ATTENDANCE;
import static cn.iocoder.yudao.module.hrm.enums.home.HrmHomeCalendarItemTypeEnum.BIRTHDAY;
import static cn.iocoder.yudao.module.hrm.enums.home.HrmHomeCalendarItemTypeEnum.ENTRY;
import static cn.iocoder.yudao.module.hrm.enums.home.HrmHomeCalendarItemTypeEnum.LEAVE;
import static cn.iocoder.yudao.module.hrm.enums.home.HrmHomeCalendarItemTypeEnum.NOTE;
import static cn.iocoder.yudao.module.hrm.enums.home.HrmHomeCalendarItemTypeEnum.RECRUIT;
import static cn.iocoder.yudao.module.hrm.enums.home.HrmHomeCalendarItemTypeEnum.REGULAR;
import static cn.iocoder.yudao.module.hrm.enums.recruit.HrmRecruitCandidateStatusEnum.CALENDAR_STATUSES;

/**
 * HRM 首页 Service 实现类
 *
 * @author 芋道源码
 */
@Service
@Validated
public class HrmHomeServiceImpl implements HrmHomeService {

    // TODO DONE @AI：Hutool 没有独立的 HH:mm 格式化器，使用 DatePattern 工厂统一创建。
    // TODO @AI：使用 hutool 里的，你找下。。。已经有的枚举；
    private static final DateTimeFormatter INTERVIEW_TIME_FORMATTER = DatePattern.createFormatter("HH:mm");

    @Resource
    private HrmEmployeeContractService employeeContractService;
    @Resource
    private HrmEmployeeService employeeService;
    @Resource
    private HrmEmployeePersonalNoteService personalNoteService;
    @Resource
    private HrmRecruitPostService recruitPostService;
    @Resource
    private HrmRecruitCandidateService recruitCandidateService;
    @Resource
    private HrmRecruitInterviewService recruitInterviewService;
    @Resource
    private HrmAttendanceClockService attendanceClockService;
    @Resource
    private HrmSalaryMonthRecordService salaryMonthRecordService;
    @Resource
    private HrmSalaryMonthEmployeeRecordService salaryMonthEmployeeRecordService;

    @Resource
    private DeptApi deptApi;

    @Override
    public HrmHomeStatisticsRespVO getSummary() {
        HrmHomeStatisticsRespVO summary = new HrmHomeStatisticsRespVO();
        // TODO DONE @AI：员工概览同时用于待办统计，避免重复查询员工数量。（单独写一行注释；写完可以把这个 TODO 删除）
        EmployeeSurvey employeeSurvey = buildEmployeeSurvey();
        summary.setEmployeeSurvey(employeeSurvey);
        // TODO DONE @AI：首页统计按员工、招聘、薪资和待办四个业务区块组装。（单独写一行注释；写完可以把这个 TODO 删除）
        summary.setRecruitSurvey(buildRecruitSurvey());
        summary.setSalarySurvey(buildSalarySurvey());
        summary.setTodoSurvey(buildTodoSurvey(employeeSurvey));
        return summary;
    }

    @Override
    public List<HrmHomeCalendarItemRespVO> getCalendar(
            Long loginUserId, LocalDate startDate, LocalDate endDate) {
        validateDateRange(startDate, endDate);
        return getCalendarItemList(loginUserId, startDate, endDate);
    }

    @Override
    public List<HrmHomeCalendarItemRespVO> getEmployeeCalendar(
            Long loginUserId, LocalDate startDate, LocalDate endDate) {
        validateDateRange(startDate, endDate);
        HrmEmployeeDO loginEmployee = employeeService.getEmployeeByUserId(loginUserId);
        List<HrmHomeCalendarItemRespVO> items = new ArrayList<>();
        addPersonalNoteItems(items, loginEmployee, startDate, endDate);
        addAttendanceItems(items, loginEmployee, startDate, endDate);
        sortCalendarItems(items);
        return items;
    }

    // ==================== 管理端首页统计 ====================

    private EmployeeSurvey buildEmployeeSurvey() {
        EmployeeSurvey survey = new EmployeeSurvey();
        survey.setActiveCount(employeeService.getEmployeeStatusCount(new HrmEmployeePageReqVO())
                .getOrDefault(HrmEmployeeStatusTabEnum.ACTIVE.getStatus(), 0L));
        // TODO @AI：这种可以一次性查询，然后 set 么？简化下计算成本；
        survey.setEntryThisMonthCount(employeeService.getEmployeeCountBySurveyType(HrmEmployeeSurveyTypeEnum.ENTRY.getType()));
        survey.setPendingEntryThisMonthCount(employeeService.getEmployeeCountBySurveyType(HrmEmployeeSurveyTypeEnum.PENDING_ENTRY.getType()));
        survey.setLeaveThisMonthCount(employeeService.getEmployeeCountBySurveyType(HrmEmployeeSurveyTypeEnum.LEAVE.getType()));
        survey.setPendingLeaveThisMonthCount(employeeService.getEmployeeCountBySurveyType(HrmEmployeeSurveyTypeEnum.PENDING_LEAVE.getType()));
        survey.setRegularThisMonthCount(employeeService.getEmployeeCountBySurveyType(HrmEmployeeSurveyTypeEnum.REGULAR.getType()));
        survey.setTransferThisMonthCount(employeeService.getEmployeeCountBySurveyType(HrmEmployeeSurveyTypeEnum.TRANSFER.getType()));
        return survey;
    }

    private RecruitSurvey buildRecruitSurvey() {
        // TODO @AI：方法内注释？
        LocalDateTime now = LocalDateTime.now();
        LocalDateTime sixMonthAgo = now.minusMonths(6);
        RecruitSurvey survey = new RecruitSurvey();
        survey.setRecruitingPostCount(recruitPostService.getRecruitPostStatusCount(new HrmRecruitPostPageReqVO())
                .getOrDefault(HrmRecruitPostStatusEnum.RECRUITING.getStatus(), 0L));
        Map<Integer, Long> candidateStatusCount = recruitCandidateService.getRecruitCandidateStatusCount(new HrmRecruitCandidatePageReqVO());
        // TODO @AI：CollectionUtils sum 方法？
        survey.setCandidateInProcessCount(candidateStatusCount.entrySet().stream()
                .filter(entry -> !HrmRecruitCandidateStatusEnum.PENDING_ENTRY.getStatus().equals(entry.getKey())
                        && !HrmRecruitCandidateStatusEnum.ELIMINATED.getStatus().equals(entry.getKey())
                        && !HrmRecruitCandidateStatusEnum.JOINED.getStatus().equals(entry.getKey()))
                .mapToLong(Map.Entry::getValue).sum());
        survey.setPendingEntryCount(recruitCandidateService.getRecruitCandidateCountByStatusAndStatusUpdateTime(
                HrmRecruitCandidateStatusEnum.PENDING_ENTRY.getStatus(), sixMonthAgo, now));
        survey.setJoinedCount(recruitCandidateService.getRecruitCandidateCountByStatusAndEntryTime(
                HrmRecruitCandidateStatusEnum.JOINED.getStatus(), sixMonthAgo, now));
        return survey;
    }

    private SalarySurvey buildSalarySurvey() {
        SalarySurvey survey = new SalarySurvey();
        LocalDate lastMonth = LocalDate.now().minusMonths(1);
        HrmSalaryMonthRecordDO record = salaryMonthRecordService.getMonthRecordByYearMonth(
                lastMonth.getYear(), lastMonth.getMonthValue());
        if (record == null || !HrmSalaryMonthRecordStatusEnum.HISTORY.getStatus().equals(record.getStatus())) {
            fillSalaryDefaults(survey);
            return survey;
        }
        survey.setMonthRecordId(record.getId());
        fillSalaryDeptProportion(survey, record);
        return survey;
    }

    /**
     * 拼接上月工资表的计薪人数、实发工资和部门薪资占比
     *
     * @param survey 薪资概况
     * @param record 月度工资表
     */
    private void fillSalaryDeptProportion(SalarySurvey survey,
                                          HrmSalaryMonthRecordDO record) {
        // 1. 查询员工工资明细和员工部门
        List<HrmSalaryMonthEmployeeRecordDO> employeeRecords = salaryMonthEmployeeRecordService
                .getMonthEmployeeRecordListByMonthRecordId(record.getId());
        if (CollUtil.isEmpty(employeeRecords)) {
            fillSalaryDefaults(survey);
            return;
        }
        Map<Long, HrmEmployeeDO> employeeMap = employeeService.getEmployeeMap(employeeRecords.stream()
                .map(HrmSalaryMonthEmployeeRecordDO::getEmployeeId).collect(Collectors.toSet()));

        // 2. 按员工当前部门汇总实发工资
        Map<Long, BigDecimal> deptSalaryMap = new LinkedHashMap<>();
        BigDecimal totalSalary = BigDecimal.ZERO;
        for (HrmSalaryMonthEmployeeRecordDO employeeRecord : employeeRecords) {
            BigDecimal realPaySalary = defaultAmount(employeeRecord.getRealPaySalary());
            HrmEmployeeDO employee = employeeMap.get(employeeRecord.getEmployeeId());
            Long deptId = employee == null || employee.getDeptId() == null ? 0L : employee.getDeptId();
            deptSalaryMap.merge(deptId, realPaySalary, BigDecimal::add);
            totalSalary = totalSalary.add(realPaySalary);
        }
        Map<Long, DeptRespDTO> deptMap = deptApi.getDeptMap(deptSalaryMap.keySet().stream()
                .filter(deptId -> !Objects.equals(deptId, 0L)).collect(Collectors.toSet()));

        // 3. 计算部门薪资占比
        List<SalaryDept> deptProportions = new ArrayList<>();
        for (Map.Entry<Long, BigDecimal> entry : deptSalaryMap.entrySet()) {
            SalaryDept deptProportion = new SalaryDept();
            deptProportion.setDeptId(entry.getKey());
            DeptRespDTO dept = deptMap.get(entry.getKey());
            deptProportion.setDeptName(Objects.equals(entry.getKey(), 0L)
                    ? "无部门" : dept == null ? "部门已删除" : dept.getName());
            deptProportion.setTotalSalary(entry.getValue());
            deptProportion.setProportion(totalSalary.signum() == 0 ? BigDecimal.ZERO
                    : entry.getValue().divide(totalSalary, 4, RoundingMode.UP));
            deptProportions.add(deptProportion);
        }
        deptProportions.sort((first, second) ->
                second.getTotalSalary().compareTo(first.getTotalSalary()));
        survey.setEmployeeCount(employeeRecords.size());
        survey.setRealPaySalary(totalSalary);
        survey.setDeptProportions(deptProportions);
    }

    private TodoSurvey buildTodoSurvey(EmployeeSurvey employeeSurvey) {
        LocalDate monthStartDate = LocalDate.now().withDayOfMonth(1);
        TodoSurvey survey = new TodoSurvey();
        survey.setToEntryCount(employeeSurvey.getPendingEntryThisMonthCount());
        survey.setToLeaveCount(employeeSurvey.getPendingLeaveThisMonthCount());
        survey.setToExpireContractCount(employeeContractService.getExpireEmployeeCountInMonth(
                monthStartDate, monthStartDate.plusMonths(1)));
        survey.setToRegularCount(getEmployeeTodoCount(
                HrmEmployeeTodoTypeEnum.REGULAR, HrmEmployeeStatusTabEnum.ACTIVE));
        survey.setToSalaryComputeCount((long) salaryMonthRecordService.getMonthRecordListByStatus(
                HrmSalaryMonthRecordStatusEnum.UNCOMPUTED.getStatus()).size());
        survey.setToBirthdayCount(getEmployeeTodoCount(
                HrmEmployeeTodoTypeEnum.BIRTHDAY, HrmEmployeeStatusTabEnum.ACTIVE));
        return survey;
    }

    private Long getEmployeeTodoCount(
            HrmEmployeeTodoTypeEnum todoType, HrmEmployeeStatusTabEnum statusTab) {
        HrmEmployeePageReqVO reqVO = new HrmEmployeePageReqVO();
        reqVO.setTodoType(todoType.getType());
        reqVO.setStatusCategory(statusTab.getStatus());
        return employeeService.getEmployeeStatusCount(reqVO)
                .getOrDefault(statusTab.getStatus(), 0L);
    }

    private BigDecimal defaultAmount(BigDecimal amount) {
        return amount == null ? BigDecimal.ZERO : amount;
    }

    private void fillSalaryDefaults(SalarySurvey survey) {
        survey.setEmployeeCount(0).setRealPaySalary(BigDecimal.ZERO).setDeptProportions(Collections.emptyList());
    }

    // ==================== 首页日历 ====================

    private List<HrmHomeCalendarItemRespVO> getCalendarItemList(
            Long loginUserId, LocalDate startDate, LocalDate endDate) {
        // TODO AI：方法内注释下；
        List<HrmHomeCalendarItemRespVO> items = new ArrayList<>();
        addPersonalNoteItems(items, employeeService.getEmployeeByUserId(loginUserId), startDate, endDate);
        addEmployeeItems(items, startDate, endDate);
        addRecruitItems(items, startDate, endDate);
        sortCalendarItems(items);
        return items;
    }

    private void addPersonalNoteItems(
            List<HrmHomeCalendarItemRespVO> items, HrmEmployeeDO loginEmployee,
            LocalDate startDate, LocalDate endDate) {
        if (loginEmployee == null) {
            return;
        }
        // TODO @AI：先查询？然后在 foreach 噢；
        personalNoteService.getPersonalNoteList(loginEmployee.getId(),
                        startDate.atStartOfDay(), endDate.plusDays(1).atStartOfDay())
                .forEach(note -> items.add(buildPersonalNoteItem(note)));
    }

    private void addEmployeeItems(List<HrmHomeCalendarItemRespVO> items, LocalDate startDate, LocalDate endDate) {
        for (HrmEmployeeDO employee : employeeService.getEmployeeList(new HrmEmployeeListReqVO())) {
            addBirthdayItems(items, employee, startDate, endDate);
            addEmployeeDateItem(items, ENTRY, employee, employee.getEntryDate(), startDate, endDate);
            addEmployeeDateItem(items, REGULAR, employee, employee.getRegularDate(), startDate, endDate);
            addEmployeeDateItem(items, LEAVE, employee, employee.getLeaveDate(), startDate, endDate);
        }
    }

    private void addBirthdayItems(
            List<HrmHomeCalendarItemRespVO> items, HrmEmployeeDO employee,
            LocalDate startDate, LocalDate endDate) {
        if (employee.getBirthday() == null) {
            return;
        }
        // TODO @AI：for 循环，最大 i < short；不要死循环；
        for (LocalDate birthdayDate = startDate; LocalDateTimeUtils.isBeforeOrEqual(birthdayDate, endDate);
                birthdayDate = birthdayDate.plusDays(1)) {
            if (employee.getBirthday().equals(getBirthdayValue(birthdayDate, employee.getBirthdayType()))) {
                String content = employee.getName() + (employee.getAge() == null ? "生日" : employee.getAge() + "岁生日");
                items.add(buildCalendarItem(BIRTHDAY, content, employee.getId(), birthdayDate, birthdayDate.atStartOfDay()));
            }
        }
    }

    private String getBirthdayValue(LocalDate date, Integer birthdayType) {
        if (HrmEmployeeBirthdayTypeEnum.LUNAR.getType().equals(birthdayType)) {
            ChineseDate chineseDate = new ChineseDate(Date.from(
                    date.atStartOfDay(ZoneId.systemDefault()).toInstant()));
            return String.format("%02d%02d", chineseDate.getMonth(), chineseDate.getDay());
        }
        return String.format("%02d%02d", date.getMonthValue(), date.getDayOfMonth());
    }

    private void addEmployeeDateItem(
            List<HrmHomeCalendarItemRespVO> items, HrmHomeCalendarItemTypeEnum type,
            HrmEmployeeDO employee, LocalDateTime eventTime,
            LocalDate startDate, LocalDate endDate) {
        if (eventTime == null || eventTime.toLocalDate().isBefore(startDate)
                || eventTime.toLocalDate().isAfter(endDate)) {
            return;
        }
        items.add(buildCalendarItem(type, employee.getName() + type.getName() + "日",
                employee.getId(), eventTime.toLocalDate(), eventTime));
    }

    private void addRecruitItems(
            List<HrmHomeCalendarItemRespVO> items, LocalDate startDate, LocalDate endDate) {
        List<HrmRecruitInterviewDO> interviews =
                recruitInterviewService.getRecruitInterviewListByInterviewTimeBetween(
                        startDate.atStartOfDay(), endDate.plusDays(1).atStartOfDay());
        Map<Long, HrmRecruitCandidateDO> candidateMap = convertMap(
                // TODO @AI：getRecruitCandidateListByIds 增加一个 map 方法，default 里？recruitCandidateService。这样这里简化点。
                recruitCandidateService.getRecruitCandidateListByIds(interviews.stream()
                        .map(HrmRecruitInterviewDO::getCandidateId).collect(Collectors.toSet())),
                HrmRecruitCandidateDO::getId);
        // TODO @AI：注释？
        for (HrmRecruitInterviewDO interview : interviews) {
            HrmRecruitCandidateDO candidate = candidateMap.get(interview.getCandidateId());
            if (candidate == null || !CALENDAR_STATUSES.contains(candidate.getStatus())) {
                continue;
            }
            LocalDateTime interviewTime = interview.getInterviewTime();
            String period = interviewTime.getHour() < 12 ? "上午" : "下午";
            String content = candidate.getName() + period + interviewTime.format(INTERVIEW_TIME_FORMATTER) + "面试";
            items.add(buildCalendarItem(RECRUIT, content, candidate.getId(), interviewTime.toLocalDate(), interviewTime));
        }
    }

    private void addAttendanceItems(
            List<HrmHomeCalendarItemRespVO> items, HrmEmployeeDO loginEmployee,
            LocalDate startDate, LocalDate endDate) {
        if (loginEmployee == null) {
            return;
        }
        // TODO DONE @AI：结果需要稳定排序，考勤标记日期直接收集为 TreeSet。
        // TODO @AI：先查询；然后在 convertSet（？）可以考虑在 CollectionUtils 增加一个 convertTreeSet？
        Set<LocalDate> attendanceDates = attendanceClockService
                .getAttendanceClockListByEmployeeIdAndClockTimeBetween(
                        loginEmployee.getId(), startDate.atStartOfDay(),
                        endDate.plusDays(1).atStartOfDay())
                .stream()
                .map(HrmAttendanceClockDO::getClockTime)
                .filter(Objects::nonNull)
                .map(LocalDateTime::toLocalDate)
                .collect(Collectors.toCollection(TreeSet::new));
        // TODO @AI：注释；
        attendanceDates.forEach(date -> items.add(buildCalendarItem(
                ATTENDANCE, "考勤打卡", loginEmployee.getId(), date, date.atStartOfDay())));
    }

    private HrmHomeCalendarItemRespVO buildPersonalNoteItem(
            HrmEmployeePersonalNoteDO personalNote) {
        return buildCalendarItem(
                NOTE, personalNote.getContent(), null,
                personalNote.getReminderTime().toLocalDate(), personalNote.getReminderTime())
                .setPersonalNoteId(personalNote.getId());
    }

    private HrmHomeCalendarItemRespVO buildCalendarItem(
            HrmHomeCalendarItemTypeEnum type, String content, Long typeId,
            LocalDate date, LocalDateTime eventTime) {
        return new HrmHomeCalendarItemRespVO().setType(type.getType()).setTypeName(type.getName())
                .setContent(content).setTypeId(typeId).setDate(date).setEventTime(eventTime);
    }

    /**
     * 按事项时间、类型和内容稳定排序
     *
     * @param items 日历事项
     */
    // TODO DONE @AI：补充日历事项排序规则说明。
    private void sortCalendarItems(List<HrmHomeCalendarItemRespVO> items) {
        items.sort(Comparator
                .comparing(HrmHomeCalendarItemRespVO::getEventTime,
                        Comparator.nullsLast(Comparator.naturalOrder()))
                .thenComparing(HrmHomeCalendarItemRespVO::getType)
                .thenComparing(HrmHomeCalendarItemRespVO::getContent));
    }

    private void validateDateRange(LocalDate startDate, LocalDate endDate) {
        if (startDate == null || endDate == null || endDate.isBefore(startDate)
                || ChronoUnit.DAYS.between(startDate, endDate) > 370) {
            throw exception(HOME_CALENDAR_DATE_RANGE_ILLEGAL);
        }
    }

}
