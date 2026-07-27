package cn.iocoder.yudao.module.hrm.service.salary;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.StrUtil;
import cn.iocoder.yudao.module.bpm.api.task.BpmProcessInstanceApi;
import cn.iocoder.yudao.module.bpm.api.task.dto.BpmProcessInstanceCreateReqDTO;
import cn.iocoder.yudao.module.bpm.enums.task.BpmProcessInstanceStatusEnum;
import cn.iocoder.yudao.framework.common.exception.ServiceException;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.common.util.collection.SetUtils;
import cn.iocoder.yudao.framework.common.util.object.BeanUtils;
import cn.iocoder.yudao.module.hrm.controller.admin.attendance.vo.statistics.HrmAttendanceMonthRecordRespVO;
import cn.iocoder.yudao.module.hrm.controller.admin.employee.vo.employee.HrmEmployeeListReqVO;
import cn.iocoder.yudao.module.hrm.controller.admin.salary.vo.archive.HrmSalaryOptionValueVO;
import cn.iocoder.yudao.module.hrm.controller.admin.salary.vo.history.HrmSalaryHistoryRecordPageReqVO;
import cn.iocoder.yudao.module.hrm.controller.admin.salary.vo.monthrecord.HrmSalaryInitializationRespVO;
import cn.iocoder.yudao.module.hrm.controller.admin.salary.vo.monthrecord.HrmSalaryMonthRecordCreateReqVO;
import cn.iocoder.yudao.module.hrm.controller.admin.salary.vo.monthrecord.HrmSalaryMonthRecordPageReqVO;
import cn.iocoder.yudao.module.hrm.controller.admin.salary.vo.monthrecord.HrmSalaryMonthRecordRespVO;
import cn.iocoder.yudao.module.hrm.controller.admin.salary.vo.monthrecord.HrmSalaryPayrollReadinessEmployeeVO;
import cn.iocoder.yudao.module.hrm.controller.admin.salary.vo.monthrecord.HrmSalaryPayrollReadinessRespVO;
import cn.iocoder.yudao.module.hrm.controller.admin.salary.vo.option.HrmSalaryOptionNodeRespVO;
import cn.iocoder.yudao.module.hrm.dal.dataobject.employee.HrmEmployeeChangeRecordDO;
import cn.iocoder.yudao.module.hrm.dal.dataobject.employee.HrmEmployeeDO;
import cn.iocoder.yudao.module.hrm.dal.dataobject.insurance.HrmInsuranceMonthEmployeeRecordDO;
import cn.iocoder.yudao.module.hrm.dal.dataobject.salary.HrmSalaryChangeRecordDO;
import cn.iocoder.yudao.module.hrm.dal.dataobject.salary.HrmSalaryConfigDO;
import cn.iocoder.yudao.module.hrm.dal.dataobject.salary.HrmSalaryGroupDO;
import cn.iocoder.yudao.module.hrm.dal.dataobject.salary.HrmSalaryMonthEmployeeRecordDO;
import cn.iocoder.yudao.module.hrm.dal.dataobject.salary.HrmSalaryMonthRecordDO;
import cn.iocoder.yudao.module.hrm.dal.dataobject.salary.HrmSalaryOptionDO;
import cn.iocoder.yudao.module.hrm.dal.dataobject.salary.HrmSalaryTaxRuleDO;
import cn.iocoder.yudao.module.hrm.dal.mysql.salary.HrmSalaryChangeRecordMapper;
import cn.iocoder.yudao.module.hrm.dal.mysql.salary.HrmSalaryMonthRecordMapper;
import cn.iocoder.yudao.module.hrm.dal.mysql.salary.HrmSalaryOptionMapper;
import cn.iocoder.yudao.module.hrm.enums.employee.HrmEmployeeChangeTypeEnum;
import cn.iocoder.yudao.module.hrm.enums.employee.HrmEmployeeEntryStatusEnum;
import cn.iocoder.yudao.module.hrm.enums.employee.HrmEmployeeStatusEnum;
import cn.iocoder.yudao.module.hrm.enums.salary.HrmSalaryBatchAdjustTypeEnum;
import cn.iocoder.yudao.module.hrm.service.attendance.HrmAttendanceStatisticsService;
import cn.iocoder.yudao.module.hrm.service.employee.HrmEmployeeChangeRecordService;
import cn.iocoder.yudao.module.hrm.service.employee.HrmEmployeeService;
import cn.iocoder.yudao.module.hrm.service.insurance.HrmInsuranceMonthEmployeeRecordService;
import cn.iocoder.yudao.module.system.api.user.AdminUserApi;
import cn.iocoder.yudao.module.system.api.user.dto.AdminUserRespDTO;
import com.mzt.logapi.context.LogRecordContext;
import com.mzt.logapi.starter.annotation.LogRecord;
import jakarta.annotation.Resource;
import lombok.AllArgsConstructor;
import lombok.Getter;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.validation.annotation.Validated;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.YearMonth;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.function.Function;
import java.util.stream.Collectors;

import static cn.iocoder.yudao.framework.common.util.date.LocalDateTimeUtils.isAfterOrEqual;
import static cn.iocoder.yudao.framework.common.util.date.LocalDateTimeUtils.isBeforeOrEqual;
import static cn.iocoder.yudao.framework.common.util.number.MoneyUtils.priceScale;
import static cn.iocoder.yudao.framework.common.exception.util.ServiceExceptionUtil.exception;
import static cn.iocoder.yudao.module.hrm.enums.ErrorCodeConstants.SALARY_ARCHIVES_NOT_EXISTS;
import static cn.iocoder.yudao.module.hrm.enums.ErrorCodeConstants.SALARY_CHANGE_RECORD_NOT_EXISTS;
import static cn.iocoder.yudao.module.hrm.enums.ErrorCodeConstants.SALARY_CHANGE_RECORD_STATUS_INVALID;
import static cn.iocoder.yudao.module.hrm.enums.ErrorCodeConstants.SALARY_DATA_ILLEGAL;
import static cn.iocoder.yudao.module.hrm.enums.ErrorCodeConstants.SALARY_IMPORT_LIST_IS_EMPTY;
import static cn.iocoder.yudao.module.hrm.enums.ErrorCodeConstants.SALARY_MONTH_RECORD_EXISTS;
import static cn.iocoder.yudao.module.hrm.enums.ErrorCodeConstants.SALARY_MONTH_RECORD_APPROVAL_RUNNING;
import static cn.iocoder.yudao.module.hrm.enums.ErrorCodeConstants.SALARY_MONTH_RECORD_NOT_READY;
import static cn.iocoder.yudao.module.hrm.enums.ErrorCodeConstants.SALARY_MONTH_RECORD_NOT_EXISTS;
import static cn.iocoder.yudao.module.hrm.enums.ErrorCodeConstants.SALARY_MONTH_RECORD_STATUS_INVALID;
import static cn.iocoder.yudao.module.hrm.enums.ErrorCodeConstants.SALARY_PENDING_CHANGE_RECORD_EXISTS;
import static cn.iocoder.yudao.module.hrm.enums.LogRecordConstants.*;
import static cn.iocoder.yudao.module.hrm.enums.salary.HrmSalaryChangeRecordStatusEnum.CANCELLED;
import static cn.iocoder.yudao.module.hrm.enums.salary.HrmSalaryChangeRecordStatusEnum.EFFECTIVE;
import static cn.iocoder.yudao.module.hrm.enums.salary.HrmSalaryChangeRecordStatusEnum.PENDING;
import static cn.iocoder.yudao.module.hrm.enums.salary.HrmSalaryArchiveChangeTypeEnum.ADJUSTED;
import static cn.iocoder.yudao.module.hrm.enums.salary.HrmSalaryArchiveChangeTypeEnum.SET;
import static cn.iocoder.yudao.module.hrm.enums.salary.HrmSalaryMonthRecordStatusEnum.COMPUTED;
import static cn.iocoder.yudao.module.hrm.enums.salary.HrmSalaryMonthRecordStatusEnum.HISTORY;
import static cn.iocoder.yudao.module.hrm.enums.salary.HrmSalaryMonthRecordStatusEnum.UNCOMPUTED;
import static cn.iocoder.yudao.module.hrm.enums.salary.HrmSalaryOptionCodeEnum.ABSENTEEISM_DEDUCTION;
import static cn.iocoder.yudao.module.hrm.enums.salary.HrmSalaryOptionCodeEnum.ATTENDANCE_DEDUCTION_TOTAL;
import static cn.iocoder.yudao.module.hrm.enums.salary.HrmSalaryOptionCodeEnum.CHILD_EDUCATION_DEDUCTION;
import static cn.iocoder.yudao.module.hrm.enums.salary.HrmSalaryOptionCodeEnum.COMPREHENSIVE_DEDUCTION;
import static cn.iocoder.yudao.module.hrm.enums.salary.HrmSalaryOptionCodeEnum.CONTINUING_EDUCATION_DEDUCTION;
import static cn.iocoder.yudao.module.hrm.enums.salary.HrmSalaryOptionCodeEnum.CORPORATE_INSURANCE;
import static cn.iocoder.yudao.module.hrm.enums.salary.HrmSalaryOptionCodeEnum.CORPORATE_PROVIDENT_FUND;
import static cn.iocoder.yudao.module.hrm.enums.salary.HrmSalaryOptionCodeEnum.CURRENT_CUMULATIVE_ADDITIONAL_DEDUCTION;
import static cn.iocoder.yudao.module.hrm.enums.salary.HrmSalaryOptionCodeEnum.CURRENT_CUMULATIVE_DEDUCT_EXPENSE;
import static cn.iocoder.yudao.module.hrm.enums.salary.HrmSalaryOptionCodeEnum.CURRENT_CUMULATIVE_INCOME;
import static cn.iocoder.yudao.module.hrm.enums.salary.HrmSalaryOptionCodeEnum.CURRENT_CUMULATIVE_SPECIAL_DEDUCTION;
import static cn.iocoder.yudao.module.hrm.enums.salary.HrmSalaryOptionCodeEnum.CURRENT_CUMULATIVE_TAX;
import static cn.iocoder.yudao.module.hrm.enums.salary.HrmSalaryOptionCodeEnum.CURRENT_CUMULATIVE_TAXABLE;
import static cn.iocoder.yudao.module.hrm.enums.salary.HrmSalaryOptionCodeEnum.EARLY_DEDUCTION;
import static cn.iocoder.yudao.module.hrm.enums.salary.HrmSalaryOptionCodeEnum.ELDERLY_SUPPORT_DEDUCTION;
import static cn.iocoder.yudao.module.hrm.enums.salary.HrmSalaryOptionCodeEnum.EXPECTED_PAY;
import static cn.iocoder.yudao.module.hrm.enums.salary.HrmSalaryOptionCodeEnum.HOUSE_LOAN_DEDUCTION;
import static cn.iocoder.yudao.module.hrm.enums.salary.HrmSalaryOptionCodeEnum.HOUSE_RENT_DEDUCTION;
import static cn.iocoder.yudao.module.hrm.enums.salary.HrmSalaryOptionCodeEnum.LAST_MONTH_CUMULATIVE_DEDUCT_EXPENSE;
import static cn.iocoder.yudao.module.hrm.enums.salary.HrmSalaryOptionCodeEnum.LAST_MONTH_CUMULATIVE_INCOME;
import static cn.iocoder.yudao.module.hrm.enums.salary.HrmSalaryOptionCodeEnum.LAST_MONTH_CUMULATIVE_SPECIAL_DEDUCTION;
import static cn.iocoder.yudao.module.hrm.enums.salary.HrmSalaryOptionCodeEnum.LAST_MONTH_PREPAID_TAX;
import static cn.iocoder.yudao.module.hrm.enums.salary.HrmSalaryOptionCodeEnum.LATE_DEDUCTION;
import static cn.iocoder.yudao.module.hrm.enums.salary.HrmSalaryOptionCodeEnum.LEAVE_DEDUCTION;
import static cn.iocoder.yudao.module.hrm.enums.salary.HrmSalaryOptionCodeEnum.MISSING_CARD_DEDUCTION;
import static cn.iocoder.yudao.module.hrm.enums.salary.HrmSalaryOptionCodeEnum.OVERTIME_PAY;
import static cn.iocoder.yudao.module.hrm.enums.salary.HrmSalaryOptionCodeEnum.PERSONAL_INSURANCE;
import static cn.iocoder.yudao.module.hrm.enums.salary.HrmSalaryOptionCodeEnum.PERSONAL_PROVIDENT_FUND;
import static cn.iocoder.yudao.module.hrm.enums.salary.HrmSalaryOptionCodeEnum.PERSONAL_TAX;
import static cn.iocoder.yudao.module.hrm.enums.salary.HrmSalaryOptionCodeEnum.REAL_PAY;
import static cn.iocoder.yudao.module.hrm.enums.salary.HrmSalaryOptionCodeEnum.TAXABLE;
import static cn.iocoder.yudao.module.hrm.enums.salary.HrmSalaryOptionTypeEnum.ADD;
import static cn.iocoder.yudao.module.hrm.enums.salary.HrmSalaryOptionTypeEnum.MINUS;
import static cn.iocoder.yudao.module.hrm.enums.salary.HrmSalaryChangeRecordTypeEnum.SALARY_ADJUSTMENT;
import static cn.iocoder.yudao.module.hrm.enums.salary.HrmSalaryChangeRecordTypeEnum.SALARY_SET;
import static cn.iocoder.yudao.module.hrm.enums.salary.HrmSalaryTaxCycleTypeEnum.DECEMBER_TO_NOVEMBER;
import static cn.iocoder.yudao.module.hrm.enums.salary.HrmSalarySocialSecurityMonthTypeEnum.NEXT_MONTH;
import static cn.iocoder.yudao.module.hrm.enums.salary.HrmSalarySocialSecurityMonthTypeEnum.PREVIOUS_MONTH;
import static cn.iocoder.yudao.module.hrm.enums.salary.HrmSalaryTaxTypeEnum.NONE;
import static cn.iocoder.yudao.module.hrm.enums.salary.HrmSalaryTaxTypeEnum.REMUNERATION;
import static cn.iocoder.yudao.module.hrm.enums.salary.HrmSalaryTaxTypeEnum.SALARY;

/**
 * HRM 月度工资 Service 实现类
 *
 * @author 芋道源码
 */
@Service
@Validated
public class HrmSalaryMonthRecordServiceImpl implements HrmSalaryMonthRecordService {

    public static final String APPROVAL_PROCESS_KEY = "hrm_salary_month_record_approval";

    // TODO @AI：是不是应该抽到对应的枚举类里？
    private static final Set<Integer> COMPUTED_OPTION_CODES = SetUtils.asSet(
            EXPECTED_PAY.getCode(), TAXABLE.getCode(), PERSONAL_TAX.getCode(), REAL_PAY.getCode(),
            CURRENT_CUMULATIVE_INCOME.getCode(), CURRENT_CUMULATIVE_DEDUCT_EXPENSE.getCode(),
            CURRENT_CUMULATIVE_SPECIAL_DEDUCTION.getCode(), CURRENT_CUMULATIVE_ADDITIONAL_DEDUCTION.getCode(),
            CURRENT_CUMULATIVE_TAXABLE.getCode(), CURRENT_CUMULATIVE_TAX.getCode());

    // TODO @AI：是不是应该抽到对应的枚举类里？
    private static final List<Integer> LAST_MONTH_CUMULATIVE_OPTION_CODES = Arrays.asList(
            LAST_MONTH_CUMULATIVE_INCOME.getCode(), LAST_MONTH_CUMULATIVE_DEDUCT_EXPENSE.getCode(),
            LAST_MONTH_CUMULATIVE_SPECIAL_DEDUCTION.getCode(), LAST_MONTH_PREPAID_TAX.getCode());

    // TODO @AI：不用调用对方的 mapper；需要封装方法噢；
    @Resource
    private HrmSalaryOptionMapper salaryOptionMapper;
    @Resource
    private HrmSalaryOptionService salaryOptionService;
    @Resource
    private HrmSalaryConfigService salaryConfigService;
    @Resource
    private HrmSalaryMonthRecordMapper monthRecordMapper;
    @Resource
    private HrmEmployeeService employeeService;
    @Resource
    private HrmEmployeeChangeRecordService employeeChangeRecordService;
    @Resource
    private HrmAttendanceStatisticsService attendanceStatisticsService;
    @Resource
    private HrmInsuranceMonthEmployeeRecordService insuranceMonthEmployeeRecordService;
    @Resource
    private HrmSalaryMonthEmployeeRecordService monthEmployeeRecordService;
    @Resource
    private HrmSalaryArchiveService salaryArchiveService;
    @Resource
    private HrmSalaryGroupService salaryGroupService;
    @Resource
    private HrmSalaryTaxRuleService salaryTaxRuleService;

    @Resource
    private BpmProcessInstanceApi processInstanceApi;
    @Resource
    private AdminUserApi adminUserApi;

    @Override
    @Transactional(rollbackFor = Exception.class)
    @LogRecord(type = HRM_SALARY_MONTH_TYPE, subType = HRM_SALARY_MONTH_CREATE_SUB_TYPE,
            bizNo = "{{#salaryMonthRecord.id}}", success = HRM_SALARY_MONTH_CREATE_SUCCESS)
    public Long createMonthRecord(HrmSalaryMonthRecordCreateReqVO reqVO) {
        if (monthRecordMapper.selectByYearMonth(reqVO.getYear(), reqVO.getMonth()) != null) {
            throw exception(SALARY_MONTH_RECORD_EXISTS);
        }
        YearMonth yearMonth = YearMonth.of(reqVO.getYear(), reqVO.getMonth());
        HrmSalaryConfigDO salaryConfig = salaryConfigService.getSalaryConfig();
        LocalDate defaultStartDate = resolveMonthDay(yearMonth,
                salaryConfig == null ? null : salaryConfig.getCycleStartDay(), 1);
        YearMonth endYearMonth = salaryConfig != null && salaryConfig.getCycleStartDay() != null
                && salaryConfig.getCycleStartDay() > 1 ? yearMonth.plusMonths(1) : yearMonth;
        LocalDate defaultEndDate = resolveMonthDay(endYearMonth,
                salaryConfig == null ? null : salaryConfig.getCycleEndDay(), endYearMonth.lengthOfMonth());
        HrmSalaryMonthRecordDO monthRecord = BeanUtils.toBean(reqVO, HrmSalaryMonthRecordDO.class);
        monthRecord.setTitle(reqVO.getTitle() == null
                ? String.format("%d年%d月工资表", reqVO.getYear(), reqVO.getMonth()) : reqVO.getTitle());
        monthRecord.setStartDate(reqVO.getStartDate() == null ? defaultStartDate.atStartOfDay() : reqVO.getStartDate());
        monthRecord.setEndDate(reqVO.getEndDate() == null ? defaultEndDate.atStartOfDay() : reqVO.getEndDate());
        monthRecord.setEmployeeCount(0);
        monthRecord.setExpectedPaySalary(BigDecimal.ZERO);
        monthRecord.setPersonalTax(BigDecimal.ZERO);
        monthRecord.setRealPaySalary(BigDecimal.ZERO);
        monthRecord.setStatus(UNCOMPUTED.getStatus());
        monthRecord.setOptionHeaders(buildOptionHeaderList(salaryOptionService.getSalaryOptionTree()));
        monthRecordMapper.insert(monthRecord);
        LogRecordContext.putVariable("salaryMonthRecord", monthRecord);
        return monthRecord.getId();
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    @LogRecord(type = HRM_SALARY_MONTH_TYPE, subType = HRM_SALARY_MONTH_CREATE_SUB_TYPE,
            bizNo = "{{#salaryMonthRecord.id}}", success = HRM_SALARY_MONTH_CREATE_SUCCESS)
    public Long createNextMonthRecord() {
        HrmSalaryMonthRecordDO lastRecord = monthRecordMapper.selectLast();
        YearMonth nextMonth;
        if (lastRecord == null) {
            HrmSalaryConfigDO salaryConfig = salaryConfigService.getSalaryConfig();
            nextMonth = salaryConfig == null || salaryConfig.getStartYear() == null
                    || salaryConfig.getStartMonth() == null ? YearMonth.now()
                    : YearMonth.of(salaryConfig.getStartYear(), salaryConfig.getStartMonth());
        } else {
            boolean archived = Objects.equals(lastRecord.getStatus(), HISTORY.getStatus());
            boolean approved = Objects.equals(lastRecord.getStatus(), COMPUTED.getStatus())
                    && Objects.equals(lastRecord.getApprovalStatus(),
                    BpmProcessInstanceStatusEnum.APPROVE.getStatus());
            if (!archived && !approved) {
                throw exception(SALARY_MONTH_RECORD_STATUS_INVALID);
            }
            if (!archived) {
                lastRecord.setStatus(HISTORY.getStatus());
                monthRecordMapper.updateById(lastRecord);
            }
            nextMonth = YearMonth.of(lastRecord.getYear(), lastRecord.getMonth()).plusMonths(1);
        }
        HrmSalaryMonthRecordCreateReqVO reqVO = new HrmSalaryMonthRecordCreateReqVO();
        reqVO.setYear(nextMonth.getYear());
        reqVO.setMonth(nextMonth.getMonthValue());
        return createMonthRecord(reqVO);
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    @LogRecord(type = HRM_SALARY_MONTH_TYPE, subType = HRM_SALARY_MONTH_COMPUTE_SUB_TYPE,
            bizNo = "{{#salaryMonthRecord.id}}", success = HRM_SALARY_MONTH_COMPUTE_SUCCESS)
    public void computeMonthRecord(Long id) {
        computeMonthRecord(id, false, false,
                Collections.emptyList(), Collections.emptyList(), Collections.emptyList());
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void computeMonthRecord(Long id, List<Map<Integer, String>> attendanceRows,
                                   List<Map<Integer, String>> additionalDeductionRows,
                                   List<Map<Integer, String>> cumulativeTaxRows) {
        computeMonthRecord(id, false, false, attendanceRows, additionalDeductionRows, cumulativeTaxRows);
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    @LogRecord(type = HRM_SALARY_MONTH_TYPE, subType = HRM_SALARY_MONTH_COMPUTE_SUB_TYPE,
            bizNo = "{{#salaryMonthRecord.id}}", success = HRM_SALARY_MONTH_COMPUTE_SUCCESS)
    public void computeMonthRecord(Long id, boolean syncInsuranceData, boolean syncAttendanceData,
                                   List<Map<Integer, String>> attendanceRows,
                                   List<Map<Integer, String>> additionalDeductionRows,
                                   List<Map<Integer, String>> cumulativeTaxRows) {
        // 1. 校验工资表并获得计薪员工、薪资组
        HrmSalaryMonthRecordDO monthRecord = validateMonthRecordEditable(id);
        salaryArchiveService.applyDueSalaryChanges(LocalDate.now());
        List<HrmEmployeeDO> payrollEmployees = getPayrollEmployeeList(monthRecord);
        Map<Long, HrmSalaryGroupDO> salaryGroupMap =
                salaryGroupService.getEmployeeSalaryGroupMap(payrollEmployees);
        payrollEmployees = payrollEmployees.stream()
                .filter(employee -> salaryGroupMap.containsKey(employee.getId()))
                .collect(Collectors.toList());

        // 2. 加载工资项、考勤、社保和导入数据
        List<HrmSalaryOptionDO> optionList = salaryOptionMapper.selectListByEnabledAndVisible(true, null);
        Map<Integer, HrmSalaryOptionDO> optionMap = optionList.stream()
                .collect(Collectors.toMap(HrmSalaryOptionDO::getCode, Function.identity(), (first, second) -> first));
        Map<String, AttendanceImportData> attendanceImportMap = syncAttendanceData
                ? Collections.emptyMap() : parseAttendanceImportData(attendanceRows, optionMap);
        Map<Long, HrmAttendanceMonthRecordRespVO> attendanceMap = syncAttendanceData
                ? attendanceStatisticsService.getAttendanceMonthRecordList(
                        monthRecord.getYear(), monthRecord.getMonth(),
                        payrollEmployees.stream().map(HrmEmployeeDO::getId).collect(Collectors.toList()))
                        .stream().collect(Collectors.toMap(HrmAttendanceMonthRecordRespVO::getEmployeeId,
                                Function.identity(), (first, second) -> first))
                : Collections.emptyMap();
        HrmSalaryConfigDO salaryConfig = salaryConfigService.getSalaryConfig();
        YearMonth socialSecurityYearMonth = resolveSocialSecurityYearMonth(
                YearMonth.of(monthRecord.getYear(), monthRecord.getMonth()), salaryConfig);
        Map<Long, HrmInsuranceMonthEmployeeRecordDO> insuranceMap = syncInsuranceData
                ? insuranceMonthEmployeeRecordService.getNormalMonthEmployeeRecordMap(
                        socialSecurityYearMonth.getYear(), socialSecurityYearMonth.getMonthValue())
                : Collections.emptyMap();
        Map<String, List<HrmSalaryOptionValueVO>> additionalDeductionImportMap =
                parseOptionImportData(additionalDeductionRows, getAdditionalDeductionImportColumns(), optionMap);
        Map<String, List<HrmSalaryOptionValueVO>> cumulativeTaxImportMap =
                parseOptionImportData(cumulativeTaxRows, getCumulativeTaxImportColumns(), optionMap);
        Map<Long, HrmSalaryTaxRuleDO> taxRuleMap = salaryTaxRuleService.getSalaryTaxRuleMap(
                salaryGroupMap.values().stream().map(HrmSalaryGroupDO::getTaxRuleId)
                        .filter(Objects::nonNull).collect(Collectors.toSet()));
        HrmSalaryTaxRuleDO defaultTaxRule = getDefaultTaxRule();

        // 3. 清理旧核算结果
        monthEmployeeRecordService.deleteMonthEmployeeRecordListByMonthRecordId(id);

        // 4. 逐个员工核算工资
        List<HrmSalaryMonthEmployeeRecordDO> employeeRecords = new ArrayList<>();
        for (HrmEmployeeDO employee : payrollEmployees) {
            String jobNumber = employee.getJobNumber();
            List<HrmSalaryOptionValueVO> values = salaryArchiveService.getEffectiveSalaryOptionValueList(
                    employee, monthRecord.getStartDate().toLocalDate(), monthRecord.getEndDate().toLocalDate());
            AttendanceImportData attendanceData = syncAttendanceData
                    ? buildAttendanceData(attendanceMap.get(employee.getId()), optionMap)
                    : jobNumber == null ? null : attendanceImportMap.get(jobNumber);
            if (attendanceData != null) {
                values = mergeOptionValues(values, attendanceData.getOptionValues());
            }
            if (syncInsuranceData) {
                values = mergeOptionValues(values,
                        buildInsuranceOptionValues(insuranceMap.get(employee.getId()), optionMap));
            }
            if (jobNumber != null) {
                values = mergeOptionValues(values,
                        additionalDeductionImportMap.getOrDefault(jobNumber, Collections.emptyList()));
                values = mergeOptionValues(values,
                        cumulativeTaxImportMap.getOrDefault(jobNumber, Collections.emptyList()));
            }
            HrmSalaryGroupDO salaryGroup = salaryGroupMap.get(employee.getId());
            HrmSalaryTaxRuleDO taxRule = salaryGroup.getTaxRuleId() == null
                    ? defaultTaxRule : taxRuleMap.get(salaryGroup.getTaxRuleId());
            if (taxRule == null) {
                taxRule = defaultTaxRule;
            }
            values = fillLastMonthCumulativeValues(values, employee.getId(), monthRecord.getYear(),
                    monthRecord.getMonth(), taxRule, optionMap);
            SalaryComputeResult result = computeSalary(values, optionMap, taxRule);
            BigDecimal salaryStandard = salaryGroup.getSalaryStandard() == null
                    ? HrmSalaryGroupDO.DEFAULT_SALARY_STANDARD : salaryGroup.getSalaryStandard();
            HrmSalaryMonthEmployeeRecordDO empRecord = HrmSalaryMonthEmployeeRecordDO.builder()
                    .monthRecordId(id)
                    .employeeId(employee.getId())
                    .actualWorkDay(attendanceData == null ? salaryStandard : attendanceData.getActualWorkDay())
                    .needWorkDay(salaryStandard)
                    .year(monthRecord.getYear())
                    .month(monthRecord.getMonth())
                    .expectedPaySalary(result.getExpectedPaySalary())
                    .taxableSalary(result.getTaxableSalary())
                    .personalTax(result.getPersonalTax())
                    .realPaySalary(result.getRealPaySalary())
                    .optionValues(buildMonthOptionValues(result.getOptionValues()))
                    .build();
            employeeRecords.add(empRecord);
        }
        monthEmployeeRecordService.createMonthEmployeeRecordList(employeeRecords);

        // 5. 更新工资表汇总，并清理历史审批结果
        monthRecord.setStatus(COMPUTED.getStatus());
        monthRecord.setProcessInstanceId(null);
        monthRecord.setApprovalStatus(null);
        monthRecord.setApprovalTime(null);
        monthRecord.setApprovalReason(null);
        monthRecord.setOptionHeaders(buildOptionHeaderList(salaryOptionService.getSalaryOptionTree()));
        updateMonthRecordSummary(monthRecord);
        LogRecordContext.putVariable("salaryMonthRecord", monthRecord);
    }

    @Override
    public HrmSalaryMonthEmployeeRecordDO calculateMonthEmployeeRecord(
            HrmSalaryMonthEmployeeRecordDO employeeRecord, List<HrmSalaryOptionValueVO> optionValues) {
        Map<Integer, HrmSalaryOptionDO> optionMap = salaryOptionMapper
                .selectListByEnabledAndVisible(true, null).stream()
                .collect(Collectors.toMap(HrmSalaryOptionDO::getCode, Function.identity(), (first, second) -> first));
        HrmSalaryTaxRuleDO taxRule = resolveEmployeeTaxRule(
                employeeService.getEmployee(employeeRecord.getEmployeeId()));
        List<HrmSalaryOptionValueVO> values = fillLastMonthCumulativeValues(
                normalizeOptionValues(optionValues), employeeRecord.getEmployeeId(), employeeRecord.getYear(),
                employeeRecord.getMonth(), taxRule, optionMap);
        SalaryComputeResult result = computeSalary(values, optionMap, taxRule);
        return employeeRecord.setExpectedPaySalary(result.getExpectedPaySalary())
                .setTaxableSalary(result.getTaxableSalary()).setPersonalTax(result.getPersonalTax())
                .setRealPaySalary(result.getRealPaySalary())
                .setOptionValues(buildMonthOptionValues(result.getOptionValues()));
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public String submitMonthRecordApproval(Long userId, Long id) {
        // 1. 校验工资表已完成核算，且当前不在审批中
        HrmSalaryMonthRecordDO monthRecord = validateMonthRecordExists(id);
        if (!Objects.equals(monthRecord.getStatus(), COMPUTED.getStatus())
                || nvl(monthRecord.getExpectedPaySalary()).signum() < 0
                || monthRecord.getEmployeeCount() == null || monthRecord.getEmployeeCount() <= 0) {
            throw exception(SALARY_MONTH_RECORD_NOT_READY);
        }
        if (Objects.equals(monthRecord.getApprovalStatus(),
                BpmProcessInstanceStatusEnum.RUNNING.getStatus())) {
            throw exception(SALARY_MONTH_RECORD_APPROVAL_RUNNING);
        }
        if (Objects.equals(monthRecord.getApprovalStatus(),
                BpmProcessInstanceStatusEnum.APPROVE.getStatus())) {
            throw exception(SALARY_MONTH_RECORD_STATUS_INVALID);
        }

        // 2. 创建并发起工资表审批流程
        AdminUserRespDTO operator = adminUserApi.getUser(userId);
        Long operatorDeptId = operator == null ? null : operator.getDeptId();
        // TODO DONE @AI：审批模型由 BPM 管理后台手动创建、修改和发布，此处仅按流程标识发起审批。
        Map<String, Object> variables = new HashMap<>();
        variables.put("operatorDeptId", operatorDeptId);
        variables.put("title", monthRecord.getTitle());
        variables.put("year", monthRecord.getYear());
        variables.put("month", monthRecord.getMonth());
        variables.put("employeeCount", monthRecord.getEmployeeCount());
        variables.put("expectedPaySalary", monthRecord.getExpectedPaySalary());
        monthRecord.setApprovalStatus(BpmProcessInstanceStatusEnum.RUNNING.getStatus());
        monthRecord.setApprovalTime(null);
        monthRecord.setApprovalReason(null);
        monthRecord.setProcessInstanceId(null);
        monthRecordMapper.updateById(monthRecord);
        String processInstanceId = processInstanceApi.createProcessInstance(userId,
                new BpmProcessInstanceCreateReqDTO()
                        .setProcessDefinitionKey(APPROVAL_PROCESS_KEY)
                        .setBusinessKey(String.valueOf(monthRecord.getId()))
                        .setVariables(variables));
        monthRecordMapper.updateById(new HrmSalaryMonthRecordDO().setId(monthRecord.getId())
                .setProcessInstanceId(processInstanceId));
        return processInstanceId;
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void cancelMonthRecordApproval(Long userId, Long id, String reason) {
        // 1. 校验工资表处于审批中
        HrmSalaryMonthRecordDO monthRecord = validateMonthRecordExists(id);
        if (!Objects.equals(monthRecord.getApprovalStatus(),
                BpmProcessInstanceStatusEnum.RUNNING.getStatus())
                || StrUtil.isBlank(monthRecord.getProcessInstanceId())) {
            throw exception(SALARY_MONTH_RECORD_STATUS_INVALID);
        }

        // 2. 取消审批流程并更新工资表审批状态
        processInstanceApi.cancelProcessInstanceByStartUser(
                userId, monthRecord.getProcessInstanceId(), reason);
        updateMonthRecordApprovalStatus(id, monthRecord.getProcessInstanceId(),
                BpmProcessInstanceStatusEnum.CANCEL.getStatus(), reason);
    }

    @Override
    public void updateMonthRecordApprovalStatus(
            Long id, String processInstanceId, Integer status, String reason) {
        if (!BpmProcessInstanceStatusEnum.isProcessEndStatus(status)) {
            return;
        }
        HrmSalaryMonthRecordDO monthRecord = validateMonthRecordExists(id);
        if ((monthRecord.getProcessInstanceId() != null
                && !Objects.equals(monthRecord.getProcessInstanceId(), processInstanceId))
                || !Objects.equals(monthRecord.getApprovalStatus(),
                BpmProcessInstanceStatusEnum.RUNNING.getStatus())) {
            return;
        }
        monthRecord.setProcessInstanceId(processInstanceId);
        monthRecord.setApprovalStatus(status);
        monthRecord.setApprovalTime(LocalDateTime.now());
        monthRecord.setApprovalReason(reason);
        monthRecordMapper.updateById(monthRecord);
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    @LogRecord(type = HRM_SALARY_MONTH_TYPE, subType = HRM_SALARY_MONTH_DELETE_SUB_TYPE,
            bizNo = "{{#salaryMonthRecord.id}}", success = HRM_SALARY_MONTH_DELETE_SUCCESS)
    public void deleteMonthRecord(Long id) {
        HrmSalaryMonthRecordDO salaryMonthRecord = validateMonthRecordEditable(id);
        monthEmployeeRecordService.deleteMonthEmployeeRecordListByMonthRecordId(id);
        monthRecordMapper.deleteById(id);
        LogRecordContext.putVariable("salaryMonthRecord", salaryMonthRecord);
    }

    @Override
    public HrmSalaryMonthRecordRespVO getMonthRecord(Long id) {
        HrmSalaryMonthRecordDO monthRecord = monthRecordMapper.selectById(id);
        return monthRecord == null ? null : buildMonthRecordRespVO(monthRecord);
    }

    @Override
    public HrmSalaryMonthRecordRespVO getLastMonthRecord() {
        HrmSalaryMonthRecordDO monthRecord = monthRecordMapper.selectLast();
        return monthRecord == null ? null : buildMonthRecordRespVO(monthRecord);
    }

    @Override
    public HrmSalaryPayrollReadinessRespVO getPayrollReadiness(Long monthRecordId) {
        HrmSalaryMonthRecordDO monthRecord = monthRecordId == null ? monthRecordMapper.selectLast()
                : validateMonthRecordExists(monthRecordId);
        if (monthRecord == null) {
            throw exception(SALARY_MONTH_RECORD_NOT_EXISTS);
        }

        List<HrmEmployeeDO> validEmployees = getPayrollEmployeeList(monthRecord);
        Map<Long, HrmSalaryGroupDO> salaryGroupMap =
                salaryGroupService.getEmployeeSalaryGroupMap(validEmployees);
        List<HrmEmployeeDO> payrollCandidates = validEmployees.stream()
                .filter(employee -> salaryGroupMap.containsKey(employee.getId()))
                .collect(Collectors.toList());
        List<HrmSalaryPayrollReadinessEmployeeVO> noSalaryGroupEmployees = validEmployees.stream()
                .filter(employee -> !salaryGroupMap.containsKey(employee.getId()))
                .map(this::buildPayrollReadinessEmployeeVO)
                .collect(Collectors.toList());
        Set<Long> candidateIds = payrollCandidates.stream()
                .map(HrmEmployeeDO::getId)
                .filter(Objects::nonNull)
                .collect(Collectors.toSet());
        Set<Long> salaryArchiveEmployeeIds = new HashSet<>(
                salaryArchiveService.getArchiveMap(candidateIds).keySet());

        List<HrmSalaryMonthEmployeeRecordDO> empRecords = monthEmployeeRecordService
                .getMonthEmployeeRecordListByMonthRecordId(monthRecord.getId());
        Set<Long> payrollEmployeeIds = empRecords.isEmpty() ? new HashSet<>(salaryArchiveEmployeeIds)
                : empRecords.stream()
                        .map(HrmSalaryMonthEmployeeRecordDO::getEmployeeId)
                        .filter(Objects::nonNull)
                        .collect(Collectors.toCollection(HashSet::new));

        List<HrmSalaryPayrollReadinessEmployeeVO> noSalaryEmployees = payrollCandidates.stream()
                .filter(employee -> employee.getId() != null && !salaryArchiveEmployeeIds.contains(employee.getId()))
                .map(this::buildPayrollReadinessEmployeeVO)
                .collect(Collectors.toList());
        List<HrmEmployeeChangeRecordDO> changeRecords = employeeChangeRecordService
                .getChangeRecordListByEmployeeIdsAndEffectTimeBetween(payrollEmployeeIds,
                        monthRecord.getStartDate().toLocalDate(), monthRecord.getEndDate().toLocalDate());

        HrmSalaryPayrollReadinessRespVO respVO = new HrmSalaryPayrollReadinessRespVO();
        respVO.setMonthRecordId(monthRecord.getId());
        respVO.setTitle(monthRecord.getTitle());
        respVO.setYear(monthRecord.getYear());
        respVO.setMonth(monthRecord.getMonth());
        respVO.setStartDate(monthRecord.getStartDate());
        respVO.setEndDate(monthRecord.getEndDate());
        HrmSalaryConfigDO salaryConfig = salaryConfigService.getSalaryConfig();
        YearMonth salaryYearMonth = YearMonth.of(monthRecord.getYear(), monthRecord.getMonth());
        respVO.setSocialSecurityYearMonth(resolveSocialSecurityYearMonth(salaryYearMonth, salaryConfig).toString());
        respVO.setPayrollEmployeeCount((long) payrollEmployeeIds.size());
        respVO.setSalaryArchiveEmployeeCount((long) salaryArchiveEmployeeIds.size());
        respVO.setNoSalaryEmployeeCount((long) noSalaryEmployees.size());
        respVO.setNoSalaryGroupEmployeeCount((long) noSalaryGroupEmployees.size());
        respVO.setChangeEmployeeCount((long) changeRecords.size());
        respVO.setChangeTypeCountMap(buildPayrollReadinessChangeTypeCountMap(changeRecords));
        respVO.setNoSalaryEmployees(noSalaryEmployees);
        respVO.setNoSalaryGroupEmployees(noSalaryGroupEmployees);
        return respVO;
    }

    @Override
    public HrmSalaryInitializationRespVO getInitialization() {
        HrmSalaryConfigDO salaryConfig = salaryConfigService.getSalaryConfig();
        boolean salaryConfigConfigured = salaryConfig != null
                && salaryConfig.getCycleStartDay() != null
                && salaryConfig.getCycleEndDay() != null
                && salaryConfig.getStartYear() != null
                && salaryConfig.getStartMonth() != null;
        boolean salaryOptionConfigured = CollUtil.isNotEmpty(salaryOptionService.getSalaryOptionList(false));
        boolean salaryTaxRuleConfigured = CollUtil.isNotEmpty(salaryTaxRuleService.getSalaryTaxRuleList());
        boolean salaryGroupConfigured = CollUtil.isNotEmpty(salaryGroupService.getSalaryGroupList());
        HrmSalaryInitializationRespVO respVO = new HrmSalaryInitializationRespVO();
        respVO.setSalaryConfigConfigured(salaryConfigConfigured);
        respVO.setSalaryOptionConfigured(salaryOptionConfigured);
        respVO.setSalaryTaxRuleConfigured(salaryTaxRuleConfigured);
        respVO.setSalaryGroupConfigured(salaryGroupConfigured);
        respVO.setCompleted(salaryConfigConfigured && salaryOptionConfigured && salaryTaxRuleConfigured
                && salaryGroupConfigured);
        return respVO;
    }

    @Override
    public List<List<String>> getAttendanceImportHead() {
        return buildImportHead(Arrays.asList("加班工资", "迟到扣款", "早退扣款", "旷工扣款", "假期扣款",
                "缺卡扣款", "综合扣款", "实际计薪天数"));
    }

    @Override
    public List<List<Object>> getAttendanceImportTemplateData(Long monthRecordId) {
        if (monthRecordId == null) {
            return buildImportTemplateData(null, 8);
        }
        HrmSalaryMonthRecordDO monthRecord = validateMonthRecordExists(monthRecordId);
        List<PayrollImportEmployee> employees = getPayrollImportEmployees(monthRecordId);
        List<Long> employeeIds = employees.stream().map(PayrollImportEmployee::getEmployeeId)
                .collect(Collectors.toList());
        Map<Long, HrmAttendanceMonthRecordRespVO> attendanceMap = attendanceStatisticsService
                .getAttendanceMonthRecordList(monthRecord.getYear(), monthRecord.getMonth(), employeeIds)
                .stream()
                .collect(Collectors.toMap(HrmAttendanceMonthRecordRespVO::getEmployeeId, Function.identity()));
        return employees.stream()
                .map(employee -> buildAttendanceImportTemplateRow(employee,
                        attendanceMap.get(employee.getEmployeeId())))
                .collect(Collectors.toList());
    }

    @Override
    public List<List<String>> getCumulativeTaxImportHead() {
        return buildImportHead(Arrays.asList("累计收入额（截至上月）", "累计减除费用（截至上月）",
                "累计专项扣除（截至上月）", "累计已预缴税额"));
    }

    @Override
    public List<List<Object>> getCumulativeTaxImportTemplateData(Long monthRecordId) {
        return buildImportTemplateData(monthRecordId, 4);
    }

    @Override
    public List<List<String>> getAdditionalDeductionImportHead() {
        return buildImportHead(Arrays.asList("累计子女教育", "累计住房租金", "累计住房贷款利息",
                "累计赡养老人", "累计继续教育"));
    }

    @Override
    public List<List<Object>> getAdditionalDeductionImportTemplateData(Long monthRecordId) {
        return buildImportTemplateData(monthRecordId, 5);
    }

    @Override
    public List<HrmSalaryOptionValueVO> getMonthOptionSummary(Long monthRecordId) {
        return getMonthOptionSummary(
                monthEmployeeRecordService.getMonthEmployeeRecordListByMonthRecordId(monthRecordId));
    }

    @Override
    public PageResult<HrmSalaryMonthRecordRespVO> getHistoryMonthRecordPage(
            HrmSalaryHistoryRecordPageReqVO reqVO) {
        HrmSalaryMonthRecordPageReqVO pageReqVO = new HrmSalaryMonthRecordPageReqVO();
        pageReqVO.setPageNo(reqVO.getPageNo());
        pageReqVO.setPageSize(reqVO.getPageSize());
        pageReqVO.setYear(reqVO.getYear());
        pageReqVO.setStatuses(Arrays.asList(HISTORY.getStatus()));
        PageResult<HrmSalaryMonthRecordDO> pageResult = monthRecordMapper.selectPage(pageReqVO);
        return new PageResult<>(pageResult.getList().stream().map(this::buildMonthRecordRespVO).collect(Collectors.toList()),
                pageResult.getTotal());
    }

    @Override
    public HrmSalaryMonthRecordRespVO getHistoryMonthRecord(Long id) {
        return buildMonthRecordRespVO(validateHistoryMonthRecord(id));
    }

    @Override
    public List<HrmSalaryOptionValueVO> getHistoryMonthOptionSummary(Long monthRecordId) {
        validateHistoryMonthRecord(monthRecordId);
        return getMonthOptionSummary(monthRecordId);
    }

    @Override
    public List<HrmSalaryMonthRecordDO> getMonthRecordListByStatus(Integer status) {
        return monthRecordMapper.selectListByStatus(status);
    }

    @Override
    public HrmSalaryMonthRecordDO validateMonthRecordExists(Long id) {
        HrmSalaryMonthRecordDO monthRecord = monthRecordMapper.selectById(id);
        if (monthRecord == null) {
            throw exception(SALARY_MONTH_RECORD_NOT_EXISTS);
        }
        return monthRecord;
    }

    @Override
    public HrmSalaryMonthRecordDO validateMonthRecordEditable(Long id) {
        HrmSalaryMonthRecordDO monthRecord = validateMonthRecordExists(id);
        if (Objects.equals(monthRecord.getStatus(), HISTORY.getStatus())) {
            throw exception(SALARY_MONTH_RECORD_STATUS_INVALID);
        }
        if (Objects.equals(monthRecord.getApprovalStatus(),
                BpmProcessInstanceStatusEnum.RUNNING.getStatus())) {
            throw exception(SALARY_MONTH_RECORD_APPROVAL_RUNNING);
        }
        if (Objects.equals(monthRecord.getApprovalStatus(),
                BpmProcessInstanceStatusEnum.APPROVE.getStatus())) {
            throw exception(SALARY_MONTH_RECORD_STATUS_INVALID);
        }
        return monthRecord;
    }

    @Override
    public HrmSalaryMonthRecordDO validateHistoryMonthRecord(Long id) {
        HrmSalaryMonthRecordDO monthRecord = validateMonthRecordExists(id);
        if (!Objects.equals(monthRecord.getStatus(), HISTORY.getStatus())) {
            throw exception(SALARY_MONTH_RECORD_STATUS_INVALID);
        }
        return monthRecord;
    }

    @Override
    public void updateMonthRecordSummary(Long id) {
        HrmSalaryMonthRecordDO monthRecord = validateMonthRecordEditable(id);
        monthRecord.setProcessInstanceId(null).setApprovalStatus(null)
                .setApprovalTime(null).setApprovalReason(null);
        updateMonthRecordSummary(monthRecord);
    }

    private void updateMonthRecordSummary(HrmSalaryMonthRecordDO monthRecord) {
        List<HrmSalaryMonthEmployeeRecordDO> empRecords = monthEmployeeRecordService
                .getMonthEmployeeRecordListByMonthRecordId(monthRecord.getId());
        Map<Integer, BigDecimal> optionSummary = getMonthOptionSummary(empRecords).stream()
                .collect(Collectors.toMap(HrmSalaryOptionValueVO::getCode,
                        option -> nvl(option.getValue()), BigDecimal::add));
        monthRecord.setEmployeeCount(empRecords.size());
        monthRecord.setExpectedPaySalary(empRecords.stream().map(HrmSalaryMonthEmployeeRecordDO::getExpectedPaySalary)
                .map(HrmSalaryMonthRecordServiceImpl::nvl).reduce(BigDecimal.ZERO, BigDecimal::add));
        monthRecord.setPersonalInsuranceAmount(optionSummary.getOrDefault(PERSONAL_INSURANCE.getCode(), BigDecimal.ZERO));
        monthRecord.setPersonalProvidentFundAmount(optionSummary.getOrDefault(PERSONAL_PROVIDENT_FUND.getCode(), BigDecimal.ZERO));
        monthRecord.setPersonalTax(empRecords.stream().map(HrmSalaryMonthEmployeeRecordDO::getPersonalTax)
                .map(HrmSalaryMonthRecordServiceImpl::nvl).reduce(BigDecimal.ZERO, BigDecimal::add));
        monthRecord.setRealPaySalary(empRecords.stream().map(HrmSalaryMonthEmployeeRecordDO::getRealPaySalary)
                .map(HrmSalaryMonthRecordServiceImpl::nvl).reduce(BigDecimal.ZERO, BigDecimal::add));
        monthRecord.setCorporateInsuranceAmount(optionSummary.getOrDefault(CORPORATE_INSURANCE.getCode(), BigDecimal.ZERO));
        monthRecord.setCorporateProvidentFundAmount(optionSummary.getOrDefault(CORPORATE_PROVIDENT_FUND.getCode(), BigDecimal.ZERO));
        monthRecordMapper.updateById(monthRecord);
    }

    private List<HrmSalaryMonthEmployeeRecordDO.OptionValue> buildMonthOptionValues(
            List<HrmSalaryOptionValueVO> optionValues) {
        return CollUtil.emptyIfNull(optionValues).stream()
                .map(optionValue -> HrmSalaryMonthEmployeeRecordDO.OptionValue.builder()
                        .code(optionValue.getCode()).name(optionValue.getName()).value(nvl(optionValue.getValue()))
                        .build())
                .collect(Collectors.toList());
    }

    private List<HrmSalaryOptionValueVO> getMonthOptionSummary(
            List<HrmSalaryMonthEmployeeRecordDO> empRecords) {
        Map<Integer, HrmSalaryOptionValueVO> summaryMap = new HashMap<>();
        for (HrmSalaryMonthEmployeeRecordDO empRecord : empRecords) {
            for (HrmSalaryMonthEmployeeRecordDO.OptionValue optionValue : CollUtil.emptyIfNull(empRecord.getOptionValues())) {
                HrmSalaryOptionValueVO summary = summaryMap.computeIfAbsent(optionValue.getCode(), code -> {
                    HrmSalaryOptionValueVO item = new HrmSalaryOptionValueVO();
                    item.setCode(code);
                    item.setName(optionValue.getName());
                    item.setValue(BigDecimal.ZERO);
                    return item;
                });
                summary.setValue(summary.getValue().add(nvl(optionValue.getValue())));
            }
        }
        return summaryMap.values().stream()
                .sorted(Comparator.comparing(HrmSalaryOptionValueVO::getCode))
                .collect(Collectors.toList());
    }

    private List<List<String>> buildImportHead(List<String> businessHeaders) {
        List<List<String>> head = new ArrayList<>();
        Arrays.asList("员工名称", "岗位", "工号", "部门编号").forEach(name -> head.add(Arrays.asList(name)));
        businessHeaders.forEach(name -> head.add(Arrays.asList(name)));
        return head;
    }

    private List<List<Object>> buildImportTemplateData(Long monthRecordId, int blankColumnSize) {
        return getPayrollImportEmployees(monthRecordId).stream()
                .map(employee -> {
                    List<Object> row = new ArrayList<>();
                    row.add(employee.getEmployeeName());
                    row.add(employee.getPostName());
                    row.add(employee.getJobNumber());
                    row.add(employee.getDeptId());
                    for (int i = 0; i < blankColumnSize; i++) {
                        row.add("");
                    }
                    return row;
                })
                .collect(Collectors.toList());
    }

    private List<Object> buildAttendanceImportTemplateRow(PayrollImportEmployee employee,
                                                           HrmAttendanceMonthRecordRespVO attendance) {
        List<Object> row = new ArrayList<>();
        row.add(employee.getEmployeeName());
        row.add(employee.getPostName());
        row.add(employee.getJobNumber());
        row.add(employee.getDeptId());
        row.add(BigDecimal.ZERO);
        row.add(attendance == null ? BigDecimal.ZERO : attendance.getLateDeductAmount());
        row.add(attendance == null ? BigDecimal.ZERO : attendance.getEarlyDeductAmount());
        row.add(attendance == null ? BigDecimal.ZERO : attendance.getAbsenteeismDeductAmount());
        row.add(BigDecimal.ZERO);
        row.add(attendance == null ? BigDecimal.ZERO : attendance.getMisscardDeductAmount());
        row.add(BigDecimal.ZERO);
        row.add(attendance == null ? BigDecimal.ZERO : attendance.getActualWorkDays());
        return row;
    }

    private List<PayrollImportEmployee> getPayrollImportEmployees(Long monthRecordId) {
        if (monthRecordId != null) {
            HrmSalaryMonthRecordDO monthRecord = validateMonthRecordExists(monthRecordId);
            List<HrmSalaryMonthEmployeeRecordDO> empRecords = monthEmployeeRecordService
                    .getMonthEmployeeRecordListByMonthRecordId(monthRecordId);
            if (!empRecords.isEmpty()) {
                Map<Long, HrmEmployeeDO> employeeMap = employeeService.getEmployeeMap(empRecords.stream()
                        .map(HrmSalaryMonthEmployeeRecordDO::getEmployeeId).collect(Collectors.toSet()));
                return empRecords.stream()
                        .map(record -> employeeMap.get(record.getEmployeeId()))
                        .filter(Objects::nonNull)
                        .map(this::buildPayrollImportEmployee)
                        .collect(Collectors.toList());
            }
            List<HrmEmployeeDO> payrollEmployees = getPayrollEmployeeList(monthRecord);
            Map<Long, HrmSalaryGroupDO> salaryGroupMap =
                    salaryGroupService.getEmployeeSalaryGroupMap(payrollEmployees);
            return payrollEmployees.stream()
                    .filter(employee -> salaryGroupMap.containsKey(employee.getId()))
                    .map(this::buildPayrollImportEmployee).collect(Collectors.toList());
        }
        HrmSalaryMonthRecordDO lastRecord = monthRecordMapper.selectLast();
        if (lastRecord == null) {
            return Collections.emptyList();
        }
        List<HrmEmployeeDO> payrollEmployees = getPayrollEmployeeList(lastRecord);
        Map<Long, HrmSalaryGroupDO> salaryGroupMap =
                salaryGroupService.getEmployeeSalaryGroupMap(payrollEmployees);
        return payrollEmployees.stream()
                .filter(employee -> salaryGroupMap.containsKey(employee.getId()))
                .map(this::buildPayrollImportEmployee)
                .collect(Collectors.toList());
    }

    private PayrollImportEmployee buildPayrollImportEmployee(HrmEmployeeDO employee) {
        return new PayrollImportEmployee(employee.getId(), employee.getName(), employee.getJobNumber(),
                employee.getDeptId(), employee.getPostName());
    }

    private List<HrmEmployeeDO> getPayrollEmployeeList(HrmSalaryMonthRecordDO monthRecord) {
        HrmEmployeeListReqVO employeeReqVO = new HrmEmployeeListReqVO();
        return employeeService.getEmployeeList(employeeReqVO).stream()
                .filter(employee -> employee.getEntryDate() == null
                        || isBeforeOrEqual(employee.getEntryDate().toLocalDate(),
                        monthRecord.getEndDate().toLocalDate()))
                .filter(employee -> !Objects.equals(employee.getEntryStatus(),
                        HrmEmployeeEntryStatusEnum.LEFT.getStatus())
                        || employee.getLeaveDate() != null
                        && isAfterOrEqual(employee.getLeaveDate().toLocalDate(),
                        monthRecord.getStartDate().toLocalDate()))
                .sorted(Comparator.comparing(HrmEmployeeDO::getId))
                .collect(Collectors.toList());
    }

    private AttendanceImportData buildAttendanceData(
            HrmAttendanceMonthRecordRespVO attendance, Map<Integer, HrmSalaryOptionDO> optionMap) {
        if (attendance == null) {
            return null;
        }
        List<HrmSalaryOptionValueVO> optionValues = new ArrayList<>();
        optionValues.add(importOptionValue(OVERTIME_PAY.getCode(), optionMap, BigDecimal.ZERO));
        optionValues.add(importOptionValue(LATE_DEDUCTION.getCode(), optionMap,
                nvl(attendance.getLateDeductAmount())));
        optionValues.add(importOptionValue(EARLY_DEDUCTION.getCode(), optionMap,
                nvl(attendance.getEarlyDeductAmount())));
        optionValues.add(importOptionValue(ABSENTEEISM_DEDUCTION.getCode(), optionMap,
                nvl(attendance.getAbsenteeismDeductAmount())));
        optionValues.add(importOptionValue(LEAVE_DEDUCTION.getCode(), optionMap, BigDecimal.ZERO));
        optionValues.add(importOptionValue(MISSING_CARD_DEDUCTION.getCode(), optionMap,
                nvl(attendance.getMisscardDeductAmount())));
        optionValues.add(importOptionValue(COMPREHENSIVE_DEDUCTION.getCode(), optionMap, BigDecimal.ZERO));
        optionValues.add(importOptionValue(ATTENDANCE_DEDUCTION_TOTAL.getCode(), optionMap,
                nvl(attendance.getAttendanceDeductAmount())));
        return new AttendanceImportData(nvl(attendance.getActualWorkDays()), optionValues);
    }

    private List<HrmSalaryOptionValueVO> buildInsuranceOptionValues(
            HrmInsuranceMonthEmployeeRecordDO insurance, Map<Integer, HrmSalaryOptionDO> optionMap) {
        if (insurance == null) {
            return Arrays.asList(
                    importOptionValue(PERSONAL_INSURANCE.getCode(), optionMap, BigDecimal.ZERO),
                    importOptionValue(PERSONAL_PROVIDENT_FUND.getCode(), optionMap, BigDecimal.ZERO),
                    importOptionValue(CORPORATE_INSURANCE.getCode(), optionMap, BigDecimal.ZERO),
                    importOptionValue(CORPORATE_PROVIDENT_FUND.getCode(), optionMap, BigDecimal.ZERO));
        }
        return Arrays.asList(
                importOptionValue(PERSONAL_INSURANCE.getCode(), optionMap,
                        nvl(insurance.getPersonalInsuranceAmount())),
                importOptionValue(PERSONAL_PROVIDENT_FUND.getCode(), optionMap,
                        nvl(insurance.getPersonalProvidentFundAmount())),
                importOptionValue(CORPORATE_INSURANCE.getCode(), optionMap,
                        nvl(insurance.getCorporateInsuranceAmount())),
                importOptionValue(CORPORATE_PROVIDENT_FUND.getCode(), optionMap,
                        nvl(insurance.getCorporateProvidentFundAmount())));
    }

    private Map<String, AttendanceImportData> parseAttendanceImportData(List<Map<Integer, String>> rows,
                                                                        Map<Integer, HrmSalaryOptionDO> optionMap) {
        if (rows == null || rows.isEmpty()) {
            return Collections.emptyMap();
        }
        List<ImportColumn> columns = getAttendanceImportColumns();
        Map<String, AttendanceImportData> dataMap = new HashMap<>();
        for (Map<Integer, String> row : rows) {
            String jobNumber = getCell(row, 2);
            if (isBlank(jobNumber)) {
                continue;
            }
            List<HrmSalaryOptionValueVO> values = new ArrayList<>();
            BigDecimal attendanceDeductionTotal = BigDecimal.ZERO;
            for (ImportColumn column : columns) {
                BigDecimal amount = parseAmount(getCell(row, column.getIndex()), BigDecimal.ZERO);
                values.add(importOptionValue(column.getCode(), optionMap, amount));
                if (column.getCode() != OVERTIME_PAY.getCode()) {
                    attendanceDeductionTotal = attendanceDeductionTotal.add(amount);
                }
            }
            values.add(importOptionValue(ATTENDANCE_DEDUCTION_TOTAL.getCode(), optionMap, attendanceDeductionTotal));
            dataMap.put(jobNumber, new AttendanceImportData(parseAmount(getCell(row, 11), BigDecimal.ZERO), values));
        }
        return dataMap;
    }

    private Map<String, List<HrmSalaryOptionValueVO>> parseOptionImportData(
            List<Map<Integer, String>> rows, List<ImportColumn> columns, Map<Integer, HrmSalaryOptionDO> optionMap) {
        if (rows == null || rows.isEmpty()) {
            return Collections.emptyMap();
        }
        Map<String, List<HrmSalaryOptionValueVO>> dataMap = new HashMap<>();
        for (Map<Integer, String> row : rows) {
            String jobNumber = getCell(row, 2);
            if (isBlank(jobNumber)) {
                continue;
            }
            List<HrmSalaryOptionValueVO> values = new ArrayList<>();
            for (ImportColumn column : columns) {
                values.add(importOptionValue(column.getCode(), optionMap,
                        parseAmount(getCell(row, column.getIndex()), BigDecimal.ZERO)));
            }
            dataMap.put(jobNumber, values);
        }
        return dataMap;
    }

    private List<ImportColumn> getAttendanceImportColumns() {
        return Arrays.asList(
                new ImportColumn(4, OVERTIME_PAY.getCode()),
                new ImportColumn(5, LATE_DEDUCTION.getCode()),
                new ImportColumn(6, EARLY_DEDUCTION.getCode()),
                new ImportColumn(7, ABSENTEEISM_DEDUCTION.getCode()),
                new ImportColumn(8, LEAVE_DEDUCTION.getCode()),
                new ImportColumn(9, MISSING_CARD_DEDUCTION.getCode()),
                new ImportColumn(10, COMPREHENSIVE_DEDUCTION.getCode())
        );
    }

    private List<ImportColumn> getCumulativeTaxImportColumns() {
        return Arrays.asList(
                new ImportColumn(4, LAST_MONTH_CUMULATIVE_INCOME.getCode()),
                new ImportColumn(5, LAST_MONTH_CUMULATIVE_DEDUCT_EXPENSE.getCode()),
                new ImportColumn(6, LAST_MONTH_CUMULATIVE_SPECIAL_DEDUCTION.getCode()),
                new ImportColumn(7, LAST_MONTH_PREPAID_TAX.getCode())
        );
    }

    private List<ImportColumn> getAdditionalDeductionImportColumns() {
        return Arrays.asList(
                new ImportColumn(4, CHILD_EDUCATION_DEDUCTION.getCode()),
                new ImportColumn(5, HOUSE_RENT_DEDUCTION.getCode()),
                new ImportColumn(6, HOUSE_LOAN_DEDUCTION.getCode()),
                new ImportColumn(7, ELDERLY_SUPPORT_DEDUCTION.getCode()),
                new ImportColumn(8, CONTINUING_EDUCATION_DEDUCTION.getCode())
        );
    }

    private HrmSalaryOptionValueVO importOptionValue(Integer code, Map<Integer, HrmSalaryOptionDO> optionMap,
                                                             BigDecimal amount) {
        HrmSalaryOptionDO option = optionMap.get(code);
        HrmSalaryOptionValueVO value = new HrmSalaryOptionValueVO();
        value.setCode(code);
        value.setName(option == null ? getImportOptionName(code) : option.getName());
        value.setValue(amount);
        return value;
    }

    private String getImportOptionName(Integer code) {
        if (Objects.equals(code, OVERTIME_PAY.getCode())) {
            return "加班工资";
        }
        if (Objects.equals(code, LATE_DEDUCTION.getCode())) {
            return "迟到扣款";
        }
        if (Objects.equals(code, EARLY_DEDUCTION.getCode())) {
            return "早退扣款";
        }
        if (Objects.equals(code, ABSENTEEISM_DEDUCTION.getCode())) {
            return "旷工扣款";
        }
        if (Objects.equals(code, LEAVE_DEDUCTION.getCode())) {
            return "假期扣款";
        }
        if (Objects.equals(code, MISSING_CARD_DEDUCTION.getCode())) {
            return "缺卡扣款";
        }
        if (Objects.equals(code, COMPREHENSIVE_DEDUCTION.getCode())) {
            return "综合扣款";
        }
        if (Objects.equals(code, ATTENDANCE_DEDUCTION_TOTAL.getCode())) {
            return "考勤扣款合计";
        }
        if (Objects.equals(code, LAST_MONTH_CUMULATIVE_INCOME.getCode())) {
            return "累计收入额（截至上月）";
        }
        if (Objects.equals(code, LAST_MONTH_CUMULATIVE_DEDUCT_EXPENSE.getCode())) {
            return "累计减除费用（截至上月）";
        }
        if (Objects.equals(code, LAST_MONTH_CUMULATIVE_SPECIAL_DEDUCTION.getCode())) {
            return "累计专项扣除（截至上月）";
        }
        if (Objects.equals(code, LAST_MONTH_PREPAID_TAX.getCode())) {
            return "累计已预缴税额";
        }
        if (Objects.equals(code, CHILD_EDUCATION_DEDUCTION.getCode())) {
            return "累计子女教育";
        }
        if (Objects.equals(code, HOUSE_RENT_DEDUCTION.getCode())) {
            return "累计住房租金";
        }
        if (Objects.equals(code, HOUSE_LOAN_DEDUCTION.getCode())) {
            return "累计住房贷款利息";
        }
        if (Objects.equals(code, ELDERLY_SUPPORT_DEDUCTION.getCode())) {
            return "累计赡养老人";
        }
        if (Objects.equals(code, CONTINUING_EDUCATION_DEDUCTION.getCode())) {
            return "累计继续教育";
        }
        return "薪资项" + code;
    }

    private List<HrmSalaryOptionValueVO> mergeOptionValues(
            List<HrmSalaryOptionValueVO> baseValues,
            List<HrmSalaryOptionValueVO> importValues) {
        if (importValues == null || importValues.isEmpty()) {
            return baseValues;
        }
        Map<Integer, HrmSalaryOptionValueVO> valueMap = new LinkedHashMap<>();
        for (HrmSalaryOptionValueVO value : baseValues) {
            if (value.getCode() != null) {
                valueMap.put(value.getCode(), value);
            }
        }
        for (HrmSalaryOptionValueVO value : importValues) {
            if (value.getCode() != null) {
                valueMap.put(value.getCode(), value);
            }
        }
        return new ArrayList<>(valueMap.values());
    }

    private SalaryComputeResult computeSalary(List<HrmSalaryOptionValueVO> sourceValues,
                                              Map<Integer, HrmSalaryOptionDO> optionMap,
                                              HrmSalaryTaxRuleDO taxRule) {
        List<HrmSalaryOptionValueVO> values = normalizeComputeSourceValues(sourceValues);
        SalaryBaseAmounts baseAmounts = calculateSalaryBaseAmounts(values, optionMap);
        BigDecimal expected = baseAmounts.getExpectedPaySalary();
        BigDecimal taxable;
        BigDecimal personalTax;
        if (taxRule == null || Boolean.FALSE.equals(taxRule.getTaxEnabled())
                || Objects.equals(taxRule.getType(), NONE.getType())) {
            taxable = BigDecimal.ZERO;
            personalTax = BigDecimal.ZERO;
        } else if (Objects.equals(taxRule.getType(), REMUNERATION.getType())) {
            taxable = calculateRemunerationTaxable(expected);
            personalTax = calculateRemunerationTax(taxable, taxRule.getDecimalScale());
        } else {
            BigDecimal threshold = nvl(taxRule.getThreshold());
            taxable = baseAmounts.getTaxableBeforeThreshold().subtract(threshold).max(BigDecimal.ZERO);
            personalTax = appendCumulativeSalaryTaxValues(values, optionMap, baseAmounts, threshold,
                    taxRule.getDecimalScale());
        }
        BigDecimal realPay = expected.subtract(baseAmounts.getCurrentSpecialDeduction()).subtract(personalTax);
        appendComputedValue(values, EXPECTED_PAY.getCode(), "应发工资", expected);
        appendComputedValue(values, TAXABLE.getCode(), "应税工资", taxable);
        appendComputedValue(values, PERSONAL_TAX.getCode(), "个人所得税", personalTax);
        appendComputedValue(values, REAL_PAY.getCode(), "实发工资", realPay);
        return new SalaryComputeResult(expected, taxable, personalTax, realPay, values);
    }

    private SalaryBaseAmounts calculateSalaryBaseAmounts(List<HrmSalaryOptionValueVO> values,
                                                         Map<Integer, HrmSalaryOptionDO> optionMap) {
        BigDecimal expected = BigDecimal.ZERO;
        BigDecimal taxableBeforeThreshold = BigDecimal.ZERO;
        BigDecimal currentSpecialDeduction = BigDecimal.ZERO;
        for (HrmSalaryOptionValueVO value : values) {
            HrmSalaryOptionDO option = optionMap.get(value.getCode());
            if (option == null || !Boolean.TRUE.equals(option.getCalculateEnabled())) {
                continue;
            }
            BigDecimal amount = nvl(value.getValue());
            if (Objects.equals(option.getParentCode(), 100)
                    && Objects.equals(option.getType(), MINUS.getType())) {
                currentSpecialDeduction = currentSpecialDeduction.add(amount.max(BigDecimal.ZERO));
                continue;
            }
            int sign = Objects.equals(option.getType(), MINUS.getType()) ? -1 : 1;
            BigDecimal signedAmount = amount.multiply(BigDecimal.valueOf(sign));
            expected = expected.add(signedAmount);
            if (Boolean.TRUE.equals(option.getTaxEnabled())) {
                taxableBeforeThreshold = taxableBeforeThreshold.add(signedAmount);
            }
        }
        taxableBeforeThreshold = taxableBeforeThreshold.subtract(currentSpecialDeduction);
        return new SalaryBaseAmounts(expected, taxableBeforeThreshold, currentSpecialDeduction);
    }

    private List<HrmSalaryOptionValueVO> normalizeComputeSourceValues(
            List<HrmSalaryOptionValueVO> sourceValues) {
        Map<Integer, HrmSalaryOptionValueVO> valueMap = new LinkedHashMap<>();
        for (HrmSalaryOptionValueVO sourceValue : sourceValues) {
            if (sourceValue.getCode() == null || COMPUTED_OPTION_CODES.contains(sourceValue.getCode())) {
                continue;
            }
            valueMap.put(sourceValue.getCode(), sourceValue);
        }
        return new ArrayList<>(valueMap.values());
    }

    private BigDecimal appendCumulativeSalaryTaxValues(List<HrmSalaryOptionValueVO> values,
                                                       Map<Integer, HrmSalaryOptionDO> optionMap,
                                                       SalaryBaseAmounts baseAmounts, BigDecimal threshold,
                                                       Integer decimalScale) {
        BigDecimal cumulativeIncome = getOptionValue(values, LAST_MONTH_CUMULATIVE_INCOME.getCode())
                .add(baseAmounts.getExpectedPaySalary());
        BigDecimal cumulativeDeductExpense = getOptionValue(values, LAST_MONTH_CUMULATIVE_DEDUCT_EXPENSE.getCode())
                .add(threshold);
        BigDecimal cumulativeSpecialDeduction = getOptionValue(values, LAST_MONTH_CUMULATIVE_SPECIAL_DEDUCTION.getCode())
                .add(baseAmounts.getCurrentSpecialDeduction());
        BigDecimal cumulativeAdditionalDeduction = calculateCumulativeAdditionalDeduction(values, optionMap);
        BigDecimal cumulativeTaxable = cumulativeIncome.subtract(cumulativeDeductExpense)
                .subtract(cumulativeSpecialDeduction).subtract(cumulativeAdditionalDeduction).max(BigDecimal.ZERO);
        BigDecimal cumulativeTax = calculateCumulativeSalaryTax(cumulativeTaxable, decimalScale);
        BigDecimal personalTax = cumulativeTax.subtract(
                getOptionValue(values, LAST_MONTH_PREPAID_TAX.getCode())).max(BigDecimal.ZERO);

        appendComputedValue(values, CURRENT_CUMULATIVE_INCOME.getCode(), "累计收入额", cumulativeIncome);
        appendComputedValue(values, CURRENT_CUMULATIVE_DEDUCT_EXPENSE.getCode(), "累计减除费用", cumulativeDeductExpense);
        appendComputedValue(values, CURRENT_CUMULATIVE_SPECIAL_DEDUCTION.getCode(), "累计专项扣除", cumulativeSpecialDeduction);
        appendComputedValue(values, CURRENT_CUMULATIVE_ADDITIONAL_DEDUCTION.getCode(),
                "累计专项附加扣除", cumulativeAdditionalDeduction);
        appendComputedValue(values, CURRENT_CUMULATIVE_TAXABLE.getCode(), "累计应纳税所得额", cumulativeTaxable);
        appendComputedValue(values, CURRENT_CUMULATIVE_TAX.getCode(), "累计应纳税额", cumulativeTax);
        return personalTax.setScale(decimalScale == null ? 2 : decimalScale, RoundingMode.HALF_UP);
    }

    private BigDecimal calculateCumulativeAdditionalDeduction(List<HrmSalaryOptionValueVO> values,
                                                               Map<Integer, HrmSalaryOptionDO> optionMap) {
        return values.stream()
                .filter(value -> {
                    HrmSalaryOptionDO option = optionMap.get(value.getCode());
                    return option != null && Objects.equals(option.getParentCode(), 260);
                })
                .map(value -> nvl(value.getValue()).max(BigDecimal.ZERO))
                .reduce(BigDecimal.ZERO, BigDecimal::add);
    }

    private BigDecimal getOptionValue(List<HrmSalaryOptionValueVO> values, Integer code) {
        return values.stream().filter(value -> Objects.equals(value.getCode(), code)).findFirst()
                .map(HrmSalaryOptionValueVO::getValue).map(HrmSalaryMonthRecordServiceImpl::nvl)
                .orElse(BigDecimal.ZERO).max(BigDecimal.ZERO);
    }

    private void appendComputedValue(List<HrmSalaryOptionValueVO> values, Integer code, String name, BigDecimal value) {
        values.removeIf(item -> Objects.equals(item.getCode(), code));
        HrmSalaryOptionValueVO optionValue = new HrmSalaryOptionValueVO();
        optionValue.setCode(code);
        optionValue.setName(name);
        optionValue.setValue(priceScale(value));
        values.add(optionValue);
    }

    private BigDecimal calculateCumulativeSalaryTax(BigDecimal taxable, Integer decimalScale) {
        BigDecimal tax;
        if (taxable.compareTo(BigDecimal.valueOf(36000)) <= 0) {
            tax = taxable.multiply(BigDecimal.valueOf(0.03));
        } else if (taxable.compareTo(BigDecimal.valueOf(144000)) <= 0) {
            tax = taxable.multiply(BigDecimal.valueOf(0.10)).subtract(BigDecimal.valueOf(2520));
        } else if (taxable.compareTo(BigDecimal.valueOf(300000)) <= 0) {
            tax = taxable.multiply(BigDecimal.valueOf(0.20)).subtract(BigDecimal.valueOf(16920));
        } else if (taxable.compareTo(BigDecimal.valueOf(420000)) <= 0) {
            tax = taxable.multiply(BigDecimal.valueOf(0.25)).subtract(BigDecimal.valueOf(31920));
        } else if (taxable.compareTo(BigDecimal.valueOf(660000)) <= 0) {
            tax = taxable.multiply(BigDecimal.valueOf(0.30)).subtract(BigDecimal.valueOf(52920));
        } else if (taxable.compareTo(BigDecimal.valueOf(960000)) <= 0) {
            tax = taxable.multiply(BigDecimal.valueOf(0.35)).subtract(BigDecimal.valueOf(85920));
        } else {
            tax = taxable.multiply(BigDecimal.valueOf(0.45)).subtract(BigDecimal.valueOf(181920));
        }
        return tax.max(BigDecimal.ZERO).setScale(decimalScale == null ? 2 : decimalScale, RoundingMode.HALF_UP);
    }

    private BigDecimal calculateRemunerationTaxable(BigDecimal expected) {
        if (expected.compareTo(BigDecimal.valueOf(4000)) <= 0) {
            return expected.subtract(BigDecimal.valueOf(800)).max(BigDecimal.ZERO);
        }
        return expected.multiply(BigDecimal.valueOf(0.8)).max(BigDecimal.ZERO);
    }

    private BigDecimal calculateRemunerationTax(BigDecimal taxable, Integer decimalScale) {
        BigDecimal tax;
        if (taxable.compareTo(BigDecimal.valueOf(20000)) <= 0) {
            tax = taxable.multiply(BigDecimal.valueOf(0.20));
        } else if (taxable.compareTo(BigDecimal.valueOf(50000)) <= 0) {
            tax = taxable.multiply(BigDecimal.valueOf(0.30)).subtract(BigDecimal.valueOf(2000));
        } else {
            tax = taxable.multiply(BigDecimal.valueOf(0.40)).subtract(BigDecimal.valueOf(7000));
        }
        return tax.max(BigDecimal.ZERO).setScale(decimalScale == null ? 2 : decimalScale, RoundingMode.HALF_UP);
    }

    private String getCell(Map<Integer, String> row, int index) {
        Object value = row == null ? null : row.get(index);
        return value == null ? "" : String.valueOf(value).trim();
    }

    private boolean isBlank(String value) {
        return value == null || value.trim().isEmpty();
    }

    private BigDecimal parseAmount(String value, BigDecimal defaultValue) {
        if (isBlank(value)) {
            return defaultValue == null ? BigDecimal.ZERO : defaultValue;
        }
        try {
            BigDecimal amount = new BigDecimal(value.replace(",", ""));
            if (amount.abs().compareTo(BigDecimal.valueOf(9999999.99)) > 0) {
                throw new IllegalArgumentException("工资数据格式不正确");
            }
            return priceScale(amount);
        } catch (NumberFormatException ex) {
            throw new IllegalArgumentException("工资数据格式不正确");
        }
    }

    private List<HrmSalaryOptionValueVO> fillLastMonthCumulativeValues(
            List<HrmSalaryOptionValueVO> sourceValues, Long employeeId, Integer year, Integer month,
            HrmSalaryTaxRuleDO taxRule, Map<Integer, HrmSalaryOptionDO> optionMap) {
        if (!isSalaryTaxRule(taxRule)) {
            return sourceValues;
        }
        Set<Integer> existingCodes = sourceValues.stream().map(HrmSalaryOptionValueVO::getCode)
                .filter(Objects::nonNull).collect(Collectors.toSet());
        Map<Integer, BigDecimal> lastMonthValues = getLastMonthCumulativeValues(
                employeeId, year, month, taxRule, optionMap);
        List<HrmSalaryOptionValueVO> missingValues = LAST_MONTH_CUMULATIVE_OPTION_CODES.stream()
                .filter(code -> !existingCodes.contains(code))
                .map(code -> importOptionValue(code, optionMap, lastMonthValues.getOrDefault(code, BigDecimal.ZERO)))
                .collect(Collectors.toList());
        return mergeOptionValues(sourceValues, missingValues);
    }

    private boolean isSalaryTaxRule(HrmSalaryTaxRuleDO taxRule) {
        return taxRule != null && !Boolean.FALSE.equals(taxRule.getTaxEnabled())
                && (taxRule.getType() == null || Objects.equals(taxRule.getType(), SALARY.getType()));
    }

    private Map<Integer, BigDecimal> getLastMonthCumulativeValues(Long employeeId, Integer year, Integer month,
                                                                  HrmSalaryTaxRuleDO taxRule,
                                                                  Map<Integer, HrmSalaryOptionDO> optionMap) {
        Map<Integer, BigDecimal> result = LAST_MONTH_CUMULATIVE_OPTION_CODES.stream()
                .collect(Collectors.toMap(Function.identity(), ignored -> BigDecimal.ZERO,
                        (first, second) -> first, LinkedHashMap::new));
        if (employeeId == null || year == null || month == null) {
            return result;
        }
        int cycleStartMonth = Objects.equals(taxRule.getCycleType(), DECEMBER_TO_NOVEMBER.getType())
                ? 12 : 1;
        if (month == cycleStartMonth) {
            return result;
        }
        YearMonth lastYearMonth = YearMonth.of(year, month).minusMonths(1);
        HrmSalaryMonthEmployeeRecordDO lastRecord = monthEmployeeRecordService
                .getMonthEmployeeRecordByEmployeeIdAndYearMonth(employeeId, lastYearMonth.getYear(),
                        lastYearMonth.getMonthValue());
        if (lastRecord == null) {
            return result;
        }
        List<HrmSalaryOptionValueVO> lastOptionValues = BeanUtils.toBean(
                CollUtil.emptyIfNull(lastRecord.getOptionValues()), HrmSalaryOptionValueVO.class);
        Map<Integer, BigDecimal> lastOptionMap = lastOptionValues.stream()
                .filter(value -> value.getCode() != null)
                .collect(Collectors.toMap(HrmSalaryOptionValueVO::getCode,
                        value -> nvl(value.getValue()), (first, second) -> second));

        SalaryBaseAmounts lastBaseAmounts = calculateSalaryBaseAmounts(lastOptionValues, optionMap);
        BigDecimal currentSpecialDeduction = lastBaseAmounts.getCurrentSpecialDeduction();
        BigDecimal legacyIncome = lastOptionMap.getOrDefault(LAST_MONTH_CUMULATIVE_INCOME.getCode(), BigDecimal.ZERO)
                .add(lastBaseAmounts.getExpectedPaySalary());
        BigDecimal legacyDeductExpense = lastOptionMap
                .getOrDefault(LAST_MONTH_CUMULATIVE_DEDUCT_EXPENSE.getCode(), BigDecimal.ZERO)
                .add(nvl(taxRule.getThreshold()));
        BigDecimal legacySpecialDeduction = lastOptionMap
                .getOrDefault(LAST_MONTH_CUMULATIVE_SPECIAL_DEDUCTION.getCode(), BigDecimal.ZERO)
                .add(currentSpecialDeduction);
        BigDecimal legacyPrepaidTax = lastOptionMap
                .getOrDefault(LAST_MONTH_PREPAID_TAX.getCode(), BigDecimal.ZERO)
                .add(nvl(lastRecord.getPersonalTax()));

        result.put(LAST_MONTH_CUMULATIVE_INCOME.getCode(),
                lastOptionMap.getOrDefault(CURRENT_CUMULATIVE_INCOME.getCode(), legacyIncome));
        result.put(LAST_MONTH_CUMULATIVE_DEDUCT_EXPENSE.getCode(),
                lastOptionMap.getOrDefault(CURRENT_CUMULATIVE_DEDUCT_EXPENSE.getCode(), legacyDeductExpense));
        result.put(LAST_MONTH_CUMULATIVE_SPECIAL_DEDUCTION.getCode(),
                lastOptionMap.getOrDefault(CURRENT_CUMULATIVE_SPECIAL_DEDUCTION.getCode(), legacySpecialDeduction));
        result.put(LAST_MONTH_PREPAID_TAX.getCode(),
                lastOptionMap.getOrDefault(CURRENT_CUMULATIVE_TAX.getCode(), legacyPrepaidTax));
        return result;
    }

    private List<HrmSalaryOptionValueVO> normalizeOptionValues(List<HrmSalaryOptionValueVO> options) {
        if (options == null) {
            return Collections.emptyList();
        }
        return options.stream()
                .filter(option -> option.getCode() != null)
                .map(option -> {
                    HrmSalaryOptionDO optionDO = salaryOptionMapper.selectByCode(option.getCode());
                    HrmSalaryOptionValueVO value = new HrmSalaryOptionValueVO();
                    value.setCode(option.getCode());
                    value.setName(option.getName() == null && optionDO != null ? optionDO.getName() : option.getName());
                    value.setValue(nvl(option.getValue()));
                    return value;
                })
                .collect(Collectors.toList());
    }

    private HrmSalaryTaxRuleDO resolveEmployeeTaxRule(HrmEmployeeDO employee) {
        if (employee != null) {
            HrmSalaryGroupDO salaryGroup = salaryGroupService.getEmployeeSalaryGroupMap(
                    Collections.singletonList(employee)).get(employee.getId());
            if (salaryGroup != null && salaryGroup.getTaxRuleId() != null) {
                return salaryTaxRuleService.getSalaryTaxRuleMap(
                        Collections.singleton(salaryGroup.getTaxRuleId())).get(salaryGroup.getTaxRuleId());
            }
        }
        return getDefaultTaxRule();
    }

    private HrmSalaryTaxRuleDO getDefaultTaxRule() {
        List<HrmSalaryTaxRuleDO> taxRules = salaryTaxRuleService.getSalaryTaxRuleList();
        return taxRules.isEmpty() ? null : taxRules.get(0);
    }

    private HrmSalaryMonthRecordRespVO buildMonthRecordRespVO(HrmSalaryMonthRecordDO monthRecord) {
        HrmSalaryMonthRecordRespVO respVO = new HrmSalaryMonthRecordRespVO();
        respVO.setId(monthRecord.getId());
        respVO.setTitle(monthRecord.getTitle());
        respVO.setYear(monthRecord.getYear());
        respVO.setMonth(monthRecord.getMonth());
        respVO.setEmployeeCount(monthRecord.getEmployeeCount());
        respVO.setStartDate(monthRecord.getStartDate());
        respVO.setEndDate(monthRecord.getEndDate());
        respVO.setExpectedPaySalary(monthRecord.getExpectedPaySalary());
        respVO.setPersonalInsuranceAmount(monthRecord.getPersonalInsuranceAmount());
        respVO.setPersonalProvidentFundAmount(monthRecord.getPersonalProvidentFundAmount());
        respVO.setPersonalTax(monthRecord.getPersonalTax());
        respVO.setRealPaySalary(monthRecord.getRealPaySalary());
        respVO.setCorporateInsuranceAmount(monthRecord.getCorporateInsuranceAmount());
        respVO.setCorporateProvidentFundAmount(monthRecord.getCorporateProvidentFundAmount());
        respVO.setStatus(monthRecord.getStatus());
        respVO.setProcessInstanceId(monthRecord.getProcessInstanceId());
        respVO.setApprovalStatus(monthRecord.getApprovalStatus());
        respVO.setApprovalTime(monthRecord.getApprovalTime());
        respVO.setApprovalReason(monthRecord.getApprovalReason());
        respVO.setCreateTime(monthRecord.getCreateTime());
        respVO.setOptionHeaders(buildOptionHeaderRespVOList(monthRecord.getOptionHeaders()));
        return respVO;
    }

    private HrmSalaryPayrollReadinessEmployeeVO buildPayrollReadinessEmployeeVO(HrmEmployeeDO employee) {
        HrmSalaryPayrollReadinessEmployeeVO respVO = new HrmSalaryPayrollReadinessEmployeeVO();
        respVO.setEmployeeId(employee.getId());
        respVO.setEmployeeName(employee.getName());
        respVO.setJobNumber(employee.getJobNumber());
        respVO.setDeptId(employee.getDeptId());
        respVO.setPostName(employee.getPostName());
        respVO.setEntryStatus(employee.getEntryStatus());
        respVO.setStatus(employee.getStatus());
        respVO.setEntryDate(employee.getEntryDate());
        return respVO;
    }

    private Map<Integer, Long> buildPayrollReadinessChangeTypeCountMap(List<HrmEmployeeChangeRecordDO> changeRecords) {
        Map<Integer, Long> changeTypeCountMap = new LinkedHashMap<>();
        changeTypeCountMap.put(HrmEmployeeChangeTypeEnum.REGULAR.getType(), 0L);
        changeTypeCountMap.put(HrmEmployeeChangeTypeEnum.TRANSFER.getType(), 0L);
        changeTypeCountMap.put(HrmEmployeeChangeTypeEnum.PROMOTION.getType(), 0L);
        changeTypeCountMap.put(HrmEmployeeChangeTypeEnum.DEMOTION.getType(), 0L);
        changeTypeCountMap.put(HrmEmployeeChangeTypeEnum.FULL_TIME.getType(), 0L);
        for (HrmEmployeeChangeRecordDO changeRecord : changeRecords) {
            if (changeRecord.getType() == null) {
                continue;
            }
            changeTypeCountMap.merge(changeRecord.getType(), 1L, Long::sum);
        }
        return changeTypeCountMap;
    }

    private LocalDate resolveMonthDay(YearMonth yearMonth, Integer configuredDay, int defaultDay) {
        int day = configuredDay == null ? defaultDay : configuredDay;
        return yearMonth.atDay(Math.max(1, Math.min(day, yearMonth.lengthOfMonth())));
    }

    private YearMonth resolveSocialSecurityYearMonth(YearMonth salaryYearMonth, HrmSalaryConfigDO salaryConfig) {
        if (salaryConfig == null || salaryConfig.getSocialSecurityMonthType() == null) {
            return salaryYearMonth;
        }
        if (PREVIOUS_MONTH.getType().equals(salaryConfig.getSocialSecurityMonthType())) {
            return salaryYearMonth.minusMonths(1);
        }
        if (NEXT_MONTH.getType().equals(salaryConfig.getSocialSecurityMonthType())) {
            return salaryYearMonth.plusMonths(1);
        }
        return salaryYearMonth;
    }

    private List<HrmSalaryMonthRecordDO.OptionHeader> buildOptionHeaderList(
            List<HrmSalaryOptionNodeRespVO> options) {
        return CollUtil.emptyIfNull(options).stream()
                .map(option -> HrmSalaryMonthRecordDO.OptionHeader.builder()
                        .code(option.getCode()).name(option.getName())
                        .children(buildOptionHeaderList(option.getChildren())).build())
                .collect(Collectors.toList());
    }

    private List<HrmSalaryOptionNodeRespVO> buildOptionHeaderRespVOList(
            List<HrmSalaryMonthRecordDO.OptionHeader> options) {
        return CollUtil.emptyIfNull(options).stream().map(option -> {
            HrmSalaryOptionNodeRespVO respVO = new HrmSalaryOptionNodeRespVO();
            respVO.setCode(option.getCode());
            respVO.setName(option.getName());
            respVO.setChildren(buildOptionHeaderRespVOList(option.getChildren()));
            return respVO;
        }).collect(Collectors.toList());
    }

    private static BigDecimal nvl(BigDecimal value) {
        return value == null ? BigDecimal.ZERO : value;
    }

    @Getter
    @AllArgsConstructor
    private static class PayrollImportEmployee {

        private final Long employeeId;
        private final String employeeName;
        private final String jobNumber;
        private final Long deptId;
        private final String postName;

    }

    @Getter
    @AllArgsConstructor
    private static class ImportColumn {

        private final int index;
        private final int code;

    }

    @Getter
    @AllArgsConstructor
    private static class AttendanceImportData {

        private final BigDecimal actualWorkDay;
        private final List<HrmSalaryOptionValueVO> optionValues;

    }

    @Getter
    @AllArgsConstructor
    private static class SalaryBaseAmounts {

        private final BigDecimal expectedPaySalary;
        private final BigDecimal taxableBeforeThreshold;
        private final BigDecimal currentSpecialDeduction;

    }

    @Getter
    @AllArgsConstructor
    private static class SalaryComputeResult {

        private final BigDecimal expectedPaySalary;
        private final BigDecimal taxableSalary;
        private final BigDecimal personalTax;
        private final BigDecimal realPaySalary;
        private final List<HrmSalaryOptionValueVO> optionValues;

    }

}
