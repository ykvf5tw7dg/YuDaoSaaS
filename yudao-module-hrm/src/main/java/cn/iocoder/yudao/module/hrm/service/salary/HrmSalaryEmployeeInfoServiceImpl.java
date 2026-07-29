package cn.iocoder.yudao.module.hrm.service.salary;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.extra.spring.SpringUtil;
import cn.iocoder.yudao.framework.common.exception.ServiceException;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.common.util.object.BeanUtils;
import cn.iocoder.yudao.module.hrm.controller.admin.employee.vo.employee.HrmEmployeePageReqVO;
import cn.iocoder.yudao.module.hrm.controller.admin.salary.vo.employee.HrmSalaryBatchSetReqVO;
import cn.iocoder.yudao.module.hrm.controller.admin.salary.vo.employee.HrmSalaryBatchSetRespVO;
import cn.iocoder.yudao.module.hrm.controller.admin.salary.vo.employee.HrmSalaryEmployeePageReqVO;
import cn.iocoder.yudao.module.hrm.controller.admin.salary.vo.employee.HrmSalaryImportRespVO;
import cn.iocoder.yudao.module.hrm.controller.admin.salary.vo.employee.HrmSalaryOptionValueVO;
import cn.iocoder.yudao.module.hrm.controller.admin.salary.vo.employee.HrmSalarySetReqVO;
import cn.iocoder.yudao.module.hrm.dal.dataobject.employee.HrmEmployeeDO;
import cn.iocoder.yudao.module.hrm.dal.dataobject.salary.HrmSalaryChangeRecordDO;
import cn.iocoder.yudao.module.hrm.dal.dataobject.salary.HrmSalaryEmployeeInfoDO;
import cn.iocoder.yudao.module.hrm.dal.dataobject.salary.HrmSalaryOptionDO;
import cn.iocoder.yudao.module.hrm.dal.mysql.salary.HrmSalaryEmployeeInfoMapper;
import cn.iocoder.yudao.module.hrm.enums.employee.HrmEmployeeStatusEnum;
import cn.iocoder.yudao.module.hrm.enums.employee.HrmEmployeeStatusTabEnum;
import cn.iocoder.yudao.module.hrm.enums.salary.HrmSalaryBatchAdjustTypeEnum;
import cn.iocoder.yudao.module.hrm.enums.salary.HrmSalaryChangeReasonEnum;
import cn.iocoder.yudao.module.hrm.service.employee.HrmEmployeeService;
import com.mzt.logapi.context.LogRecordContext;
import com.mzt.logapi.starter.annotation.LogRecord;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.validation.annotation.Validated;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.time.temporal.ChronoUnit;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.function.Function;
import java.util.stream.Collectors;

import static cn.iocoder.yudao.framework.common.exception.util.ServiceExceptionUtil.exception;
import static cn.iocoder.yudao.framework.common.util.date.LocalDateTimeUtils.isBeforeOrEqual;
import static cn.iocoder.yudao.framework.common.util.number.MoneyUtils.priceScale;
import static cn.iocoder.yudao.module.hrm.enums.ErrorCodeConstants.SALARY_CHANGE_RECORD_STATUS_INVALID;
import static cn.iocoder.yudao.module.hrm.enums.ErrorCodeConstants.SALARY_DATA_ILLEGAL;
import static cn.iocoder.yudao.module.hrm.enums.ErrorCodeConstants.SALARY_EMPLOYEE_INFO_NOT_EXISTS;
import static cn.iocoder.yudao.module.hrm.enums.ErrorCodeConstants.SALARY_IMPORT_LIST_IS_EMPTY;
import static cn.iocoder.yudao.module.hrm.enums.ErrorCodeConstants.SALARY_PENDING_CHANGE_RECORD_EXISTS;
import static cn.iocoder.yudao.module.hrm.enums.LogRecordConstants.*;
import static cn.iocoder.yudao.module.hrm.enums.employee.HrmEmployeeStatusEnum.PROBATION;
import static cn.iocoder.yudao.module.hrm.enums.salary.HrmSalaryChangeRecordTypeEnum.SALARY_ADJUSTMENT;
import static cn.iocoder.yudao.module.hrm.enums.salary.HrmSalaryChangeRecordTypeEnum.SALARY_SET;
import static cn.iocoder.yudao.module.hrm.enums.salary.HrmSalaryChangeRecordStatusEnum.CANCELLED;
import static cn.iocoder.yudao.module.hrm.enums.salary.HrmSalaryChangeRecordStatusEnum.EFFECTIVE;
import static cn.iocoder.yudao.module.hrm.enums.salary.HrmSalaryChangeRecordStatusEnum.PENDING;
import static cn.iocoder.yudao.module.hrm.enums.salary.HrmSalaryEmployeeInfoChangeTypeEnum.ADJUSTED;
import static cn.iocoder.yudao.module.hrm.enums.salary.HrmSalaryEmployeeInfoChangeTypeEnum.SET;
import static cn.iocoder.yudao.module.hrm.enums.salary.HrmSalaryOptionTypeEnum.MINUS;

/**
 * HRM 员工薪资信息 Service 实现类
 *
 * @author 芋道源码
 */
@Service
@Validated
public class HrmSalaryEmployeeInfoServiceImpl implements HrmSalaryEmployeeInfoService {

    @Resource
    private HrmSalaryOptionService salaryOptionService;
    @Resource
    private HrmSalaryEmployeeInfoMapper salaryEmployeeInfoMapper;
    @Resource
    private HrmSalaryChangeRecordService salaryChangeRecordService;
    @Resource
    private HrmEmployeeService employeeService;

    @Override
    public PageResult<HrmEmployeeDO> getSalaryEmployeeInfoPage(HrmSalaryEmployeePageReqVO reqVO) {
        // TODO @AI：能不能参考别的模块，先解析条件，设置到 HrmEmployeePageReqVO 也 ok；然后在判断什么条件，返回空；getSalaryEmployeeInfoStatusCount 也同理。
        HrmEmployeePageReqVO employeeReqVO = buildSalaryEmployeePageReqVO(reqVO, false);
        if (!appendSalaryEmployeeIdCondition(reqVO, employeeReqVO)) {
            return PageResult.empty();
        }
        return employeeService.getEmployeePage(employeeReqVO);
    }

    // TODO @AI：countmap？会不会更符合项目的习惯哈。
    @Override
    public Map<Integer, Long> getSalaryEmployeeInfoStatusCount(HrmSalaryEmployeePageReqVO reqVO) {
        HrmEmployeePageReqVO employeeReqVO = buildSalaryEmployeePageReqVO(reqVO, true);
        // TODO @AI：查询不到的情况，是不是 controller 自己转换。这样它也不一定要关注 Arrays.stream(HrmEmp
        if (!appendSalaryEmployeeIdCondition(reqVO, employeeReqVO)) {
            return Arrays.stream(HrmEmployeeStatusTabEnum.values()).collect(Collectors.toMap(
                    HrmEmployeeStatusTabEnum::getStatus, status -> 0L,
                    (first, second) -> first, LinkedHashMap::new));
        }
        return employeeService.getEmployeeStatusCount(employeeReqVO);
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    @LogRecord(type = HRM_SALARY_EMPLOYEE_TYPE, subType = HRM_SALARY_EMPLOYEE_SET_SUB_TYPE,
            bizNo = "{{#reqVO.employeeId}}", success = HRM_SALARY_EMPLOYEE_SET_SUCCESS)
    public Long saveSalaryEmployeeInfo(HrmSalarySetReqVO reqVO) {
        // TODO @AI：方法内注释；1.1 1.2 1.3 这种。
        HrmEmployeeDO employee = validateEmployeeExists(reqVO.getEmployeeId());
        HrmSalaryChangeRecordDO oldRecord = validateEditableChangeRecord(reqVO);
        HrmSalaryEmployeeInfoDO salaryEmployeeInfo =
                getSalaryEmployeeInfoByEmployeeId(reqVO.getEmployeeId());
        if (Objects.equals(reqVO.getRecordType(), SALARY_ADJUSTMENT.getType()) && salaryEmployeeInfo == null) {
            throw exception(SALARY_EMPLOYEE_INFO_NOT_EXISTS);
        }
        if (salaryChangeRecordService.hasPendingSalaryChangeRecord(
                reqVO.getEmployeeId(), reqVO.getId())) {
            throw exception(SALARY_PENDING_CHANGE_RECORD_EXISTS);
        }

        // TODO @AI：方法内注释；
        Map<Integer, HrmSalaryOptionDO> optionMap = getSalaryOptionMap();
        List<HrmSalaryOptionValueVO> salaryOptions = normalizeOptionValues(reqVO.getSalaryOptions(), optionMap);
        List<HrmSalaryOptionValueVO> probationSalaryOptions = normalizeOptionValues(reqVO.getProbationSalaryOptions(), optionMap);
        if (Objects.equals(reqVO.getRecordType(), SALARY_ADJUSTMENT.getType())) {
            salaryOptions = mergeSalaryEmployeeInfoOptionValues(reqVO.getEmployeeId(), 0, salaryOptions);
            probationSalaryOptions = mergeSalaryEmployeeInfoOptionValues(reqVO.getEmployeeId(), 1, probationSalaryOptions);
        }
        BigDecimal regularSalary = sumOptionValues(salaryOptions, optionMap);
        BigDecimal probationSalary = sumOptionValues(probationSalaryOptions, optionMap);
        LocalDate today = LocalDate.now();
        LocalDateTime effectDate = reqVO.getEffectDate() == null ? today.atStartOfDay() : reqVO.getEffectDate();
        boolean pending = effectDate.toLocalDate().isAfter(today);
        BigDecimal beforeTotal = salaryEmployeeInfo == null ? BigDecimal.ZERO : nvl(salaryEmployeeInfo.getRegularSalary());
        BigDecimal probationBeforeTotal = salaryEmployeeInfo == null ? BigDecimal.ZERO : nvl(salaryEmployeeInfo.getProbationSalary());

        // TODO @AI：方法内注释；
        if (!pending) {
            saveEffectiveSalaryEmployeeInfo(salaryEmployeeInfo, reqVO.getEmployeeId(), reqVO.getRecordType(), reqVO.getChangeReason(),
                    effectDate, reqVO.getRemark(), salaryOptions, probationSalaryOptions, optionMap);
        }

        // TODO @AI：方法内注释；然后，想通放在一行，避免过长；
        HrmSalaryChangeRecordDO changeRecord = HrmSalaryChangeRecordDO.builder()
                .id(oldRecord == null ? null : oldRecord.getId())
                .employeeId(reqVO.getEmployeeId())
                .type(reqVO.getRecordType())
                .reason(reqVO.getChangeReason())
                .effectDate(effectDate)
                .beforeTotal(beforeTotal)
                .afterTotal(regularSalary)
                .probationBeforeTotal(probationBeforeTotal)
                .probationAfterTotal(probationSalary)
                .salaryOptions(buildSalaryChangeRecordOptionList(salaryOptions))
                .probationSalaryOptions(buildSalaryChangeRecordOptionList(probationSalaryOptions))
                .status(pending ? PENDING.getStatus() : EFFECTIVE.getStatus())
                .remark(reqVO.getRemark())
                .build();
        salaryChangeRecordService.saveSalaryChangeRecord(changeRecord);

        // TODO @AI：注释；
        LogRecordContext.putVariable("employee", employee);
        return changeRecord.getId();
    }

    // TODO @AI：批量更新的方法，对齐下别的地方，一般是 update lit 你看看？或者 save list
    @Override
    @LogRecord(type = HRM_SALARY_EMPLOYEE_TYPE, subType = HRM_SALARY_EMPLOYEE_BATCH_SET_SUB_TYPE,
            bizNo = "{{#employeeIds.iterator().next()}}", success = HRM_SALARY_EMPLOYEE_BATCH_SET_SUCCESS)
    public HrmSalaryBatchSetRespVO batchUpdateSalaryEmployeeInfo(HrmSalaryBatchSetReqVO reqVO) {
        // 1. 合并部门和指定员工范围
        Set<Long> employeeIds = new LinkedHashSet<>(CollUtil.emptyIfNull(reqVO.getEmployeeIds()));
        // TODO @AI：还是先读取，然后在 convert；好理解点。
        employeeIds.addAll(employeeService.getEmployeeListByDeptIds(reqVO.getDeptIds()).stream()
                .map(HrmEmployeeDO::getId).collect(Collectors.toList()));
        if (CollUtil.isEmpty(employeeIds)) {
            throw exception(SALARY_DATA_ILLEGAL);
        }

        // 2. 逐个调薪，单个员工失败不影响其他员工
        HrmSalaryBatchSetRespVO result = new HrmSalaryBatchSetRespVO();
        for (Long employeeId : employeeIds) {
            try {
                // 2.1 校验员工已定薪
                HrmEmployeeDO employee = validateEmployeeExists(employeeId);
                if (getSalaryEmployeeInfoByEmployeeId(employeeId) == null) {
                    throw exception(SALARY_EMPLOYEE_INFO_NOT_EXISTS);
                }

                // 2.2 根据员工当前工资计算调整后的薪资项
                List<HrmSalaryOptionValueVO> salaryOptions = adjustSalaryOptions(
                        employeeId, 0, reqVO.getSalaryOptions(), reqVO.getType());
                List<HrmSalaryOptionValueVO> probationSalaryOptions =
                        Objects.equals(employee.getStatus(), HrmEmployeeStatusEnum.PROBATION.getStatus())
                                ? adjustSalaryOptions(employeeId, 1, reqVO.getSalaryOptions(), reqVO.getType())
                                : Collections.emptyList();

                // 2.3 创建调薪记录
                // TODO @AILI按时调用；相同在 1 行；
                HrmSalarySetReqVO salarySetReqVO = new HrmSalarySetReqVO();
                salarySetReqVO.setEmployeeId(employeeId);
                salarySetReqVO.setRecordType(SALARY_ADJUSTMENT.getType());
                salarySetReqVO.setChangeReason(reqVO.getChangeReason());
                salarySetReqVO.setEffectDate(reqVO.getEffectDate());
                salarySetReqVO.setRemark(reqVO.getRemark());
                salarySetReqVO.setSalaryOptions(salaryOptions);
                salarySetReqVO.setProbationSalaryOptions(probationSalaryOptions);
                getSelf().saveSalaryEmployeeInfo(salarySetReqVO);
                result.getSuccessEmployeeIds().add(employeeId);
            } catch (ServiceException ex) {
                result.getFailureEmployeeReasons().put(employeeId, ex.getMessage());
            }
        }

        // TODO @AI：注释；
        LogRecordContext.putVariable("employeeIds", employeeIds);
        LogRecordContext.putVariable("batchResult", result);
        return result;
    }

    @Override
    public HrmSalaryImportRespVO importFixSalaryList(List<Map<Integer, String>> rows) {
        // TODO @AI：方法内注释；
        // TODO @AI：按照上面的注释，看看优化下
        validateImportRows(rows);
        List<HrmSalaryOptionDO> options = getSalaryImportOptionList();
        HrmSalaryImportRespVO respVO = buildSalaryImportRespVO();
        for (int i = 0; i < rows.size(); i++) {
            Map<Integer, String> row = rows.get(i);
            String jobNumber = getCell(row, 1);
            String key = getSalaryImportKey(jobNumber, i + 1);
            try {
                HrmEmployeeDO employee = validateImportEmployee(jobNumber);
                HrmSalaryEmployeeInfoDO salaryEmployeeInfo =
                        getSalaryEmployeeInfoByEmployeeId(employee.getId());
                int probationStartIndex = 6;
                int regularStartIndex = probationStartIndex + options.size();
                HrmSalarySetReqVO reqVO = new HrmSalarySetReqVO();
                reqVO.setEmployeeId(employee.getId());
                reqVO.setRecordType(SALARY_SET.getType());
                reqVO.setChangeReason(parseSalaryChangeReason(getCell(row, 5),
                        HrmSalaryChangeReasonEnum.ENTRY_SALARY.getReason()));
                reqVO.setEffectDate(parseImportDate(getCell(row, 4), LocalDate.now(), false).atStartOfDay());
                reqVO.setBeforeTotal(salaryEmployeeInfo == null ? BigDecimal.ZERO : nvl(salaryEmployeeInfo.getRegularSalary()));
                reqVO.setProbationBeforeTotal(salaryEmployeeInfo == null ? BigDecimal.ZERO : nvl(salaryEmployeeInfo.getProbationSalary()));
                reqVO.setSalaryOptions(readOptionValues(row, regularStartIndex, options, false, Collections.emptyMap()));
                reqVO.setProbationSalaryOptions(readOptionValues(row, probationStartIndex, options, false, Collections.emptyMap()));
                reqVO.setRemark(getCell(row, regularStartIndex + options.size()));
                getSelf().saveSalaryEmployeeInfo(reqVO);
                respVO.getSuccessJobNumbers().add(key);
            } catch (Exception ex) {
                respVO.getFailureJobNumbers().put(key, ex.getMessage());
            }
        }
        return respVO;
    }

    @Override
    public HrmSalaryImportRespVO importChangeSalaryList(List<Map<Integer, String>> rows) {
        // TODO @AI：方法内注释；
        // TODO @AI：按照上面的注释，看看优化下
        validateImportRows(rows);
        List<HrmSalaryOptionDO> options = getSalaryImportOptionList();
        Map<Integer, HrmSalaryOptionDO> optionMap = getSalaryOptionMap();
        HrmSalaryImportRespVO respVO = buildSalaryImportRespVO();
        for (int i = 0; i < rows.size(); i++) {
            Map<Integer, String> row = rows.get(i);
            String jobNumber = getCell(row, 1);
            String key = getSalaryImportKey(jobNumber, i + 1);
            try {
                HrmEmployeeDO employee = validateImportEmployee(jobNumber);
                HrmSalaryEmployeeInfoDO salaryEmployeeInfo =
                        getSalaryEmployeeInfoByEmployeeId(employee.getId());
                if (salaryEmployeeInfo == null) {
                    throw exception(SALARY_EMPLOYEE_INFO_NOT_EXISTS);
                }
                int probationStartIndex = 6;
                int regularStartIndex = probationStartIndex + options.size() * 2;
                Map<Integer, BigDecimal> probationBeforeValueMap = getSalaryEmployeeInfoOptionValueMap(employee.getId(), 1);
                Map<Integer, BigDecimal> regularBeforeValueMap = getSalaryEmployeeInfoOptionValueMap(employee.getId(), 0);
                List<HrmSalaryOptionValueVO> probationSalaryOptions = readOptionValues(
                        row, probationStartIndex, options, true, probationBeforeValueMap);
                List<HrmSalaryOptionValueVO> salaryOptions = readOptionValues(
                        row, regularStartIndex, options, true, regularBeforeValueMap);
                HrmSalarySetReqVO reqVO = new HrmSalarySetReqVO();
                reqVO.setEmployeeId(employee.getId());
                reqVO.setRecordType(SALARY_ADJUSTMENT.getType());
                reqVO.setChangeReason(parseSalaryChangeReason(getCell(row, 5), null));
                reqVO.setEffectDate(parseImportDate(getCell(row, 4), null, true).atStartOfDay());
                reqVO.setBeforeTotal(sumOptionValues(readBeforeOptionValues(row, regularStartIndex, options,
                        regularBeforeValueMap), optionMap));
                reqVO.setProbationBeforeTotal(sumOptionValues(readBeforeOptionValues(row, probationStartIndex, options,
                        probationBeforeValueMap), optionMap));
                reqVO.setSalaryOptions(salaryOptions);
                reqVO.setProbationSalaryOptions(probationSalaryOptions);
                reqVO.setRemark(getCell(row, regularStartIndex + options.size() * 2));
                getSelf().saveSalaryEmployeeInfo(reqVO);
                respVO.getSuccessJobNumbers().add(key);
            } catch (Exception ex) {
                respVO.getFailureJobNumbers().put(key, ex.getMessage());
            }
        }
        return respVO;
    }

    @Override
    public HrmSalaryEmployeeInfoDO getSalaryEmployeeInfoByEmployeeId(Long employeeId) {
        return salaryEmployeeInfoMapper.selectByEmployeeId(employeeId);
    }

    @Override
    public List<HrmSalaryEmployeeInfoDO> getSalaryEmployeeInfoList(Collection<Long> employeeIds) {
        if (CollUtil.isEmpty(employeeIds)) {
            return Collections.emptyList();
        }
        return salaryEmployeeInfoMapper.selectListByEmployeeIds(new ArrayList<>(employeeIds));
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public List<Long> applyDueSalaryChanges(LocalDate targetDate) {
        // TODO @AI：方法内注释；
        // TODO @AI：按照上面的注释，看看优化下
        List<Long> employeeIds = new ArrayList<>();
        Map<Integer, HrmSalaryOptionDO> optionMap = getSalaryOptionMap();
        for (HrmSalaryChangeRecordDO changeRecord :
                salaryChangeRecordService.getDueSalaryChangeRecordList(targetDate)) {
            List<HrmSalaryOptionValueVO> salaryOptions = buildSalaryChangeRecordOptionValueVOList(
                    changeRecord.getSalaryOptions());
            List<HrmSalaryOptionValueVO> probationSalaryOptions =
                    buildSalaryChangeRecordOptionValueVOList(changeRecord.getProbationSalaryOptions());
            HrmSalaryEmployeeInfoDO salaryEmployeeInfo =
                    getSalaryEmployeeInfoByEmployeeId(changeRecord.getEmployeeId());
            saveEffectiveSalaryEmployeeInfo(salaryEmployeeInfo, changeRecord.getEmployeeId(), changeRecord.getType(),
                    changeRecord.getReason(), changeRecord.getEffectDate(), changeRecord.getRemark(),
                    salaryOptions, probationSalaryOptions, optionMap);
            changeRecord.setStatus(EFFECTIVE.getStatus());
            salaryChangeRecordService.saveSalaryChangeRecord(changeRecord);
            employeeIds.add(changeRecord.getEmployeeId());
        }
        return employeeIds;
    }

    @Override
    public List<HrmSalaryOptionDO> getSalaryImportOptionList() {
        // TODO @AI：方法内注释；
        // TODO @AI：按照上面的注释，看看优化下
        return salaryOptionService.getSalaryOptionList(false).stream()
                // TODO @AI：notequals；
                .filter(option -> !Objects.equals(option.getParentCode(), 0))
                .filter(option -> Boolean.TRUE.equals(option.getCalculateEnabled()))
                .filter(this::isSalaryEmployeeInfoImportOption)
                .collect(Collectors.toList());
    }

    @Override
    public List<HrmSalaryEmployeeInfoDO.SalaryOption> getEffectiveSalaryOptionList(
            HrmEmployeeDO employee, LocalDate beginDate, LocalDate endDate) {
        // TODO @AI：方法内注释；
        // TODO @AI：按照上面的注释，看看优化下
        if (employee == null || beginDate == null || endDate == null || endDate.isBefore(beginDate)) {
            return Collections.emptyList();
        }
        // 1. 查询员工全部未取消的定薪、调薪记录
        List<HrmSalaryChangeRecordDO> changeRecords = salaryChangeRecordService
                .getChangeRecordList(employee.getId()).stream()
                .filter(record -> !Objects.equals(record.getStatus(), CANCELLED.getStatus()))
                .sorted(Comparator.comparing(HrmSalaryChangeRecordDO::getEffectDate,
                                Comparator.nullsLast(Comparator.naturalOrder()))
                        .thenComparing(HrmSalaryChangeRecordDO::getId))
                .collect(Collectors.toList());
        HrmSalaryEmployeeInfoDO salaryEmployeeInfo =
                getSalaryEmployeeInfoByEmployeeId(employee.getId());

        // 2. 按周期内每天适用的试用期、正式工资及调薪记录进行加权
        long periodDays = ChronoUnit.DAYS.between(beginDate, endDate) + 1;
        Map<Integer, HrmSalaryEmployeeInfoDO.SalaryOption> optionMap = new LinkedHashMap<>();
        Map<Integer, BigDecimal> amountMap = new LinkedHashMap<>();
        for (LocalDate date = beginDate; isBeforeOrEqual(date, endDate); date = date.plusDays(1)) {
            for (HrmSalaryEmployeeInfoDO.SalaryOption option :
                    getEffectiveSalaryOptions(employee, date, changeRecords, salaryEmployeeInfo)) {
                if (option.getCode() == null) {
                    continue;
                }
                optionMap.putIfAbsent(option.getCode(), option);
                amountMap.merge(option.getCode(), nvl(option.getValue()), BigDecimal::add);
            }
        }
        return amountMap.entrySet().stream().map(entry -> {
            HrmSalaryEmployeeInfoDO.SalaryOption source = optionMap.get(entry.getKey());
            return HrmSalaryEmployeeInfoDO.SalaryOption.builder().code(entry.getKey())
                    .name(source == null ? null : source.getName())
                    .value(entry.getValue().divide(
                            BigDecimal.valueOf(periodDays), 2, RoundingMode.HALF_UP))
                    .build();
        }).sorted(Comparator.comparing(HrmSalaryEmployeeInfoDO.SalaryOption::getCode)).collect(Collectors.toList());
    }

    private List<HrmSalaryEmployeeInfoDO.SalaryOption> getEffectiveSalaryOptions(
            HrmEmployeeDO employee, LocalDate date, List<HrmSalaryChangeRecordDO> changeRecords,
            HrmSalaryEmployeeInfoDO salaryEmployeeInfo) {
        // TODO @AI：方法内注释；
        // TODO @AI：按照上面的注释，看看优化下
        HrmSalaryChangeRecordDO effectiveRecord = null;
        for (HrmSalaryChangeRecordDO changeRecord : changeRecords) {
            if (changeRecord.getEffectDate() == null || changeRecord.getEffectDate().toLocalDate().isAfter(date)) {
                break;
            }
            effectiveRecord = changeRecord;
        }
        if (effectiveRecord != null) {
            return convertSalaryChangeRecordOptionList(isProbation(employee, date)
                    ? effectiveRecord.getProbationSalaryOptions() : effectiveRecord.getSalaryOptions());
        }
        if (salaryEmployeeInfo == null || salaryEmployeeInfo.getEffectDate() == null
                || salaryEmployeeInfo.getEffectDate().toLocalDate().isAfter(date)) {
            return Collections.emptyList();
        }
        return CollUtil.emptyIfNull(isProbation(employee, date)
                ? salaryEmployeeInfo.getProbationSalaryOptions() : salaryEmployeeInfo.getSalaryOptions());
    }

    private boolean isProbation(HrmEmployeeDO employee, LocalDate date) {
        // TODO @AI：方法内注释；
        // TODO @AI：按照上面的注释，看看优化下
        if (employee.getRegularDate() != null) {
            return date.isBefore(employee.getRegularDate().toLocalDate());
        }
        return Objects.equals(employee.getStatus(), PROBATION.getStatus());
    }

    private HrmEmployeePageReqVO buildSalaryEmployeePageReqVO(
            HrmSalaryEmployeePageReqVO reqVO, boolean ignoreStatusCategory) {
        return BeanUtils.toBean(reqVO, HrmEmployeePageReqVO.class)
                .setStatusCategory(ignoreStatusCategory ? null : reqVO.getStatusCategory());
    }

    /**
     * 追加薪资状态对应的员工编号条件
     *
     * @param reqVO 薪资信息查询条件
     * @param employeeReqVO 员工查询条件
     * @return 是否存在可继续查询的员工范围
     */
    private boolean appendSalaryEmployeeIdCondition(
            HrmSalaryEmployeePageReqVO reqVO, HrmEmployeePageReqVO employeeReqVO) {
        // TODO @AI：方法内注释；
        // TODO @AI：按照上面的注释，看看优化下
        Set<Long> requestedEmployeeIds = new LinkedHashSet<>(CollUtil.emptyIfNull(reqVO.getEmployeeIds()));
        if (reqVO.getEmployeeId() != null) {
            requestedEmployeeIds.add(reqVO.getEmployeeId());
        }
        if (reqVO.getChangeType() == null) {
            employeeReqVO.setIds(new ArrayList<>(requestedEmployeeIds));
            return true;
        }

        List<Long> salaryEmployeeIds = salaryEmployeeInfoMapper.selectEmployeeIdListByChangeType(
                Objects.equals(reqVO.getChangeType(), 0) ? null : reqVO.getChangeType());
        if (Objects.equals(reqVO.getChangeType(), 0)) {
            employeeReqVO.setIds(new ArrayList<>(requestedEmployeeIds));
            employeeReqVO.setExcludeIds(salaryEmployeeIds);
            return true;
        }
        Set<Long> matchedEmployeeIds = new LinkedHashSet<>(salaryEmployeeIds);
        if (CollUtil.isNotEmpty(requestedEmployeeIds)) {
            matchedEmployeeIds.retainAll(requestedEmployeeIds);
        }
        if (CollUtil.isEmpty(matchedEmployeeIds)) {
            return false;
        }
        employeeReqVO.setIds(new ArrayList<>(matchedEmployeeIds));
        return true;
    }

    private HrmEmployeeDO validateEmployeeExists(Long employeeId) {
        return employeeService.validateEmployeeExists(employeeId);
    }

    private HrmSalaryChangeRecordDO validateEditableChangeRecord(HrmSalarySetReqVO reqVO) {
        if (reqVO.getId() == null) {
            return null;
        }
        HrmSalaryChangeRecordDO changeRecord =
                salaryChangeRecordService.validateSalaryChangeRecordExists(reqVO.getId());
        // TODO @AI：方法内注释；
        // TODO @AI：按照上面的注释，看看优化下
        if (Objects.equals(changeRecord.getStatus(), EFFECTIVE.getStatus())
                || !Objects.equals(changeRecord.getEmployeeId(), reqVO.getEmployeeId())
                || !Objects.equals(changeRecord.getType(), reqVO.getRecordType())) {
            throw exception(SALARY_CHANGE_RECORD_STATUS_INVALID);
        }
        return changeRecord;
    }

    // TODO @AI：方法内注释；
    // TODO @AI：按照上面的注释，看看优化下
    private void saveEffectiveSalaryEmployeeInfo(HrmSalaryEmployeeInfoDO salaryEmployeeInfo, Long employeeId, Integer recordType,
                                                 Integer changeReason, LocalDateTime effectDate, String remark,
                                                 List<HrmSalaryOptionValueVO> salaryOptions,
                                                 List<HrmSalaryOptionValueVO> probationSalaryOptions,
                                                 Map<Integer, HrmSalaryOptionDO> optionMap) {
        boolean create = salaryEmployeeInfo == null;
        if (create) {
            salaryEmployeeInfo = HrmSalaryEmployeeInfoDO.builder().employeeId(employeeId).build();
        }
        salaryEmployeeInfo.setChangeReason(changeReason);
        salaryEmployeeInfo.setEffectDate(effectDate);
        salaryEmployeeInfo.setChangeType(Objects.equals(recordType, SALARY_SET.getType()) ? SET.getType() : ADJUSTED.getType());
        salaryEmployeeInfo.setProbationSalary(sumOptionValues(probationSalaryOptions, optionMap));
        salaryEmployeeInfo.setRegularSalary(sumOptionValues(salaryOptions, optionMap));
        salaryEmployeeInfo.setRemark(remark);
        salaryEmployeeInfo.setSalaryOptions(buildSalaryOptionList(salaryOptions));
        salaryEmployeeInfo.setProbationSalaryOptions(buildSalaryOptionList(probationSalaryOptions));
        salaryEmployeeInfoMapper.insertOrUpdate(salaryEmployeeInfo);
    }

    // TODO @AI：方法内注释；
    // TODO @AI：按照上面的注释，看看优化下
    private List<HrmSalaryOptionValueVO> mergeSalaryEmployeeInfoOptionValues(
            // TODO @AI：probationFlag 哪里传入的？是不是对应的所有相关，都要改成 Boolean？包括
            Long employeeId, Integer probationFlag, List<HrmSalaryOptionValueVO> changedOptions) {
        Map<Integer, HrmSalaryOptionValueVO> optionMap = new LinkedHashMap<>();
        getSalaryEmployeeOptions(employeeId, probationFlag).stream()
                .map(this::buildSalaryOptionValueVO)
                .forEach(option -> optionMap.put(option.getCode(), option));
        changedOptions.forEach(option -> optionMap.put(option.getCode(), option));
        return optionMap.values().stream()
                .sorted(Comparator.comparing(HrmSalaryOptionValueVO::getCode))
                .collect(Collectors.toList());
    }

    // TODO @AI：方法内注释；
    // TODO @AI：按照上面的注释，看看优化下
    private List<HrmSalaryOptionValueVO> adjustSalaryOptions(
            Long employeeId, Integer probationFlag, List<HrmSalaryOptionValueVO> adjustmentOptions,
            Integer adjustmentType) {
        Map<Integer, HrmSalaryOptionValueVO> optionMap = new LinkedHashMap<>();
        getSalaryEmployeeOptions(employeeId, probationFlag).stream()
                .map(this::buildSalaryOptionValueVO)
                .forEach(option -> optionMap.put(option.getCode(), option));
        for (HrmSalaryOptionValueVO adjustmentOption : adjustmentOptions) {
            if (adjustmentOption.getCode() == null) {
                continue;
            }
            HrmSalaryOptionValueVO oldOption = optionMap.get(adjustmentOption.getCode());
            BigDecimal oldValue = oldOption == null ? BigDecimal.ZERO : nvl(oldOption.getValue());
            BigDecimal adjustmentValue = nvl(adjustmentOption.getValue());
            BigDecimal newValue = Objects.equals(adjustmentType,
                    HrmSalaryBatchAdjustTypeEnum.PERCENT.getType())
                    ? oldValue.add(oldValue.multiply(adjustmentValue.divide(
                            BigDecimal.valueOf(100), 2, RoundingMode.UP)))
                    : oldValue.add(adjustmentValue);
            HrmSalaryOptionValueVO newOption = new HrmSalaryOptionValueVO();
            newOption.setCode(adjustmentOption.getCode());
            newOption.setName(adjustmentOption.getName() != null ? adjustmentOption.getName()
                    : oldOption == null ? null : oldOption.getName());
            newOption.setValue(newValue);
            optionMap.put(newOption.getCode(), newOption);
        }
        return new ArrayList<>(optionMap.values());
    }

    // TODO @AI：180 190 这种，嫩不能枚举到 code enum 那；
    private boolean isSalaryEmployeeInfoImportOption(HrmSalaryOptionDO option) {
        return !Arrays.asList(180, 190, 200, 210, 220, 230, 240, 250, 260).contains(option.getParentCode());
    }

    private HrmSalaryImportRespVO buildSalaryImportRespVO() {
        return HrmSalaryImportRespVO.builder()
                .successJobNumbers(new ArrayList<>())
                .failureJobNumbers(new LinkedHashMap<>())
                .build();
    }

    private void validateImportRows(List<Map<Integer, String>> rows) {
        // TODO @AI：CollUtil isempty；
        if (rows == null || rows.isEmpty()) {
            throw exception(SALARY_IMPORT_LIST_IS_EMPTY);
        }
    }

    private HrmEmployeeDO validateImportEmployee(String jobNumber) {
        if (isBlank(jobNumber)) {
            throw new IllegalArgumentException("请填写工号");
        }
        HrmEmployeeDO employee = employeeService.getEmployeeByJobNumber(jobNumber);
        if (employee == null) {
            throw new IllegalArgumentException("工号对应的员工不存在");
        }
        return employee;
    }

    private String getSalaryImportKey(String jobNumber, int rowIndex) {
        return isBlank(jobNumber) ? "第 " + rowIndex + " 行" : jobNumber;
    }

    // TODO @AI：参考下别的模块的 getCell，已经有更简化的。
    private String getCell(Map<Integer, String> row, int index) {
        Object value = row == null ? null : row.get(index);
        return value == null ? "" : String.valueOf(value).trim();
    }

    // TODO @AI：全局有可能的替代方法哈。
    private boolean isBlank(String value) {
        return value == null || value.trim().isEmpty();
    }

    private LocalDate parseImportDate(String value, LocalDate defaultValue, boolean required) {
        if (isBlank(value)) {
            if (required) {
                throw new IllegalArgumentException("请填写生效日期");
            }
            return defaultValue;
        }
        // TODO @AI：是不是使用 hutool 的时间解析。
        String text = value.trim();
        List<DateTimeFormatter> formatters = Arrays.asList(
                DateTimeFormatter.ISO_LOCAL_DATE,
                DateTimeFormatter.ofPattern("yyyy/M/d"),
                DateTimeFormatter.ofPattern("yyyy.M.d"),
                DateTimeFormatter.BASIC_ISO_DATE
        );
        for (DateTimeFormatter formatter : formatters) {
            try {
                return LocalDate.parse(text, formatter);
            } catch (DateTimeParseException ignored) {
                // 尝试下一个支持的日期格式
            }
        }
        throw new IllegalArgumentException("生效日期格式不正确，请使用 2026-07-01");
    }

    private Integer parseSalaryChangeReason(String value, Integer defaultValue) {
        if (isBlank(value)) {
            if (defaultValue == null) {
                throw new IllegalArgumentException("请填写调薪原因");
            }
            return defaultValue;
        }
        String text = value.trim();
        if (text.matches("\\d+")) {
            HrmSalaryChangeReasonEnum reason = HrmSalaryChangeReasonEnum.valueOf(Integer.parseInt(text));
            if (reason != null) {
                return reason.getReason();
            }
        }
        HrmSalaryChangeReasonEnum reason = HrmSalaryChangeReasonEnum.valueOfName(text);
        if (reason == null) {
            throw new IllegalArgumentException("调薪原因填写不正确");
        }
        return reason.getReason();
    }

    // TODO @AI：convertList？
    private List<HrmSalaryOptionValueVO> readOptionValues(Map<Integer, String> row, int startIndex,
                                                                   List<HrmSalaryOptionDO> options,
                                                                   boolean changeImport,
                                                                   Map<Integer, BigDecimal> defaultValueMap) {
        List<HrmSalaryOptionValueVO> values = new ArrayList<>();
        for (int i = 0; i < options.size(); i++) {
            HrmSalaryOptionDO option = options.get(i);
            int index = changeImport ? startIndex + i * 2 + 1 : startIndex + i;
            BigDecimal defaultValue = defaultValueMap.getOrDefault(option.getCode(), BigDecimal.ZERO);
            values.add(optionValue(option, parseAmount(getCell(row, index), defaultValue)));
        }
        return values;
    }

    // TODO @AI：convertList？
    private List<HrmSalaryOptionValueVO> readBeforeOptionValues(Map<Integer, String> row, int startIndex,
                                                                         List<HrmSalaryOptionDO> options,
                                                                         Map<Integer, BigDecimal> defaultValueMap) {
        List<HrmSalaryOptionValueVO> values = new ArrayList<>();
        for (int i = 0; i < options.size(); i++) {
            HrmSalaryOptionDO option = options.get(i);
            BigDecimal defaultValue = defaultValueMap.getOrDefault(option.getCode(), BigDecimal.ZERO);
            values.add(optionValue(option, parseAmount(getCell(row, startIndex + i * 2), defaultValue)));
        }
        return values;
    }

    // TODO @AI：链式调用
    private HrmSalaryOptionValueVO optionValue(HrmSalaryOptionDO option, BigDecimal value) {
        HrmSalaryOptionValueVO optionValue = new HrmSalaryOptionValueVO();
        optionValue.setCode(option.getCode());
        optionValue.setName(option.getName());
        optionValue.setValue(value);
        return optionValue;
    }

    // TODO @AI：全局有个 parseFirstBigDecimal？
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

    // TODO @AI：convertMap？
    private Map<Integer, BigDecimal> getSalaryEmployeeInfoOptionValueMap(Long employeeId, Integer probationFlag) {
        return getSalaryEmployeeOptions(employeeId, probationFlag).stream()
                .collect(Collectors.toMap(HrmSalaryEmployeeInfoDO.SalaryOption::getCode,
                        option -> nvl(option.getValue()),
                        (first, second) -> first));
    }

    private List<HrmSalaryOptionValueVO> normalizeOptionValues(
            List<HrmSalaryOptionValueVO> options, Map<Integer, HrmSalaryOptionDO> optionMap) {
        if (options == null) {
            return Collections.emptyList();
        }
        // TODO @AI：convertList？
        return options.stream()
                .filter(option -> option.getCode() != null)
                .map(option -> {
                    // TODO @AI：链式调用？
                    HrmSalaryOptionDO optionDO = optionMap.get(option.getCode());
                    HrmSalaryOptionValueVO value = new HrmSalaryOptionValueVO();
                    value.setCode(option.getCode());
                    value.setName(option.getName() == null && optionDO != null ? optionDO.getName() : option.getName());
                    value.setValue(nvl(option.getValue()));
                    return value;
                })
                .collect(Collectors.toList());
    }

    private BigDecimal sumOptionValues(
            List<HrmSalaryOptionValueVO> options, Map<Integer, HrmSalaryOptionDO> optionMap) {
        // TODO @AI：CollectionUtils 有个 sum 方法？是不是可以简化哈？
        return options.stream()
                .filter(option -> {
                    HrmSalaryOptionDO optionDO = optionMap.get(option.getCode());
                    return optionDO != null && Boolean.TRUE.equals(optionDO.getCalculateEnabled());
                })
                .map(option -> {
                    HrmSalaryOptionDO optionDO = optionMap.get(option.getCode());
                    BigDecimal amount = nvl(option.getValue());
                    return Objects.equals(optionDO.getType(), MINUS.getType()) ? amount.negate() : amount;
                })
                .reduce(BigDecimal.ZERO, BigDecimal::add);
    }

    // TODO @AI：convertMap？要不 getSalaryOptionMap 默认就提供了？这样调用方更简单哈。
    private Map<Integer, HrmSalaryOptionDO> getSalaryOptionMap() {
        return salaryOptionService.getSalaryOptionList(false).stream()
                .collect(Collectors.toMap(HrmSalaryOptionDO::getCode, Function.identity(),
                        (first, second) -> first));
    }

    // TODO @AI：链式调用？
    private HrmSalaryOptionValueVO buildSalaryOptionValueVO(HrmSalaryEmployeeInfoDO.SalaryOption optionDO) {
        HrmSalaryOptionValueVO value = new HrmSalaryOptionValueVO();
        value.setCode(optionDO.getCode());
        value.setName(optionDO.getName());
        value.setValue(optionDO.getValue());
        return value;
    }

    private List<HrmSalaryEmployeeInfoDO.SalaryOption> buildSalaryOptionList(
            List<HrmSalaryOptionValueVO> options) {
        // TODO @AI：convertList
        return CollUtil.emptyIfNull(options).stream()
                .map(option -> HrmSalaryEmployeeInfoDO.SalaryOption.builder()
                        .code(option.getCode()).name(option.getName()).value(nvl(option.getValue())).build())
                .collect(Collectors.toList());
    }

    private List<HrmSalaryChangeRecordDO.SalaryOption> buildSalaryChangeRecordOptionList(
            List<HrmSalaryOptionValueVO> options) {
        // TODO @AI：convertList
        return CollUtil.emptyIfNull(options).stream()
                .map(option -> HrmSalaryChangeRecordDO.SalaryOption.builder()
                        .code(option.getCode()).name(option.getName()).value(nvl(option.getValue())).build())
                .collect(Collectors.toList());
    }

    private List<HrmSalaryOptionValueVO> buildSalaryChangeRecordOptionValueVOList(
            List<HrmSalaryChangeRecordDO.SalaryOption> options) {
        // TODO @AI：convertList
        return CollUtil.emptyIfNull(options).stream().map(option -> {
            HrmSalaryOptionValueVO value = new HrmSalaryOptionValueVO();
            value.setCode(option.getCode());
            value.setName(option.getName());
            value.setValue(option.getValue());
            return value;
        }).collect(Collectors.toList());
    }

    private List<HrmSalaryEmployeeInfoDO.SalaryOption> convertSalaryChangeRecordOptionList(
            List<HrmSalaryChangeRecordDO.SalaryOption> options) {
        // TODO @AI：convertList
        return CollUtil.emptyIfNull(options).stream()
                .map(option -> HrmSalaryEmployeeInfoDO.SalaryOption.builder()
                        .code(option.getCode()).name(option.getName()).value(option.getValue()).build())
                .collect(Collectors.toList());
    }

    // TODO @AI：方法名
    private List<HrmSalaryEmployeeInfoDO.SalaryOption> getSalaryEmployeeOptions(
            Long employeeId, Integer probationFlag) {
        HrmSalaryEmployeeInfoDO salaryEmployeeInfo =
                getSalaryEmployeeInfoByEmployeeId(employeeId);
        if (salaryEmployeeInfo == null) {
            return Collections.emptyList();
        }
        // TODO @AI：方法注释？
        return CollUtil.emptyIfNull(Objects.equals(probationFlag, 1)
                ? salaryEmployeeInfo.getProbationSalaryOptions() : salaryEmployeeInfo.getSalaryOptions());
    }

    // TODO @AI：是不是去掉，全局有的哈。
    private static BigDecimal nvl(BigDecimal value) {
        return value == null ? BigDecimal.ZERO : value;
    }

    /**
     * 获得自身的代理对象，解决 AOP 生效问题
     *
     * @return 自己
     */
    private HrmSalaryEmployeeInfoServiceImpl getSelf() {
        return SpringUtil.getBean(getClass());
    }

}
