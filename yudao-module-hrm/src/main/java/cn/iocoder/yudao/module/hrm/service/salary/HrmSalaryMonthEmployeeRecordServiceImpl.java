package cn.iocoder.yudao.module.hrm.service.salary;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.StrUtil;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.common.util.collection.CollectionUtils;
import cn.iocoder.yudao.framework.common.util.string.StrUtils;
import cn.iocoder.yudao.module.hrm.controller.admin.salary.vo.history.HrmSalaryEmployeeHistoryPageReqVO;
import cn.iocoder.yudao.module.hrm.controller.admin.salary.vo.monthrecord.HrmSalaryMonthEmployeeRecordListReqVO;
import cn.iocoder.yudao.module.hrm.controller.admin.salary.vo.monthrecord.HrmSalaryMonthEmployeeRecordPageReqVO;
import cn.iocoder.yudao.module.hrm.controller.admin.salary.vo.monthrecord.HrmSalaryMonthEmployeeRecordUpdateReqVO;
import cn.iocoder.yudao.module.hrm.controller.admin.salary.vo.monthrecord.HrmSalaryPerformanceCoefficientReqVO;
import cn.iocoder.yudao.module.hrm.dal.dataobject.employee.HrmEmployeeChangeRecordDO;
import cn.iocoder.yudao.module.hrm.dal.dataobject.employee.HrmEmployeeDO;
import cn.iocoder.yudao.module.hrm.dal.dataobject.salary.HrmSalaryMonthEmployeeRecordDO;
import cn.iocoder.yudao.module.hrm.dal.dataobject.salary.HrmSalaryMonthRecordDO;
import cn.iocoder.yudao.module.hrm.dal.mysql.salary.HrmSalaryMonthEmployeeRecordMapper;
import cn.iocoder.yudao.module.hrm.enums.employee.HrmEmployeeChangeTypeEnum;
import cn.iocoder.yudao.module.hrm.enums.salary.HrmSalaryEmployeeChangeTypeEnum;
import cn.iocoder.yudao.module.hrm.service.employee.HrmEmployeeChangeRecordService;
import cn.iocoder.yudao.module.hrm.service.employee.HrmEmployeeService;
import cn.iocoder.yudao.module.hrm.service.performance.HrmPerformanceAssessmentService;
import jakarta.annotation.Resource;
import org.springframework.context.annotation.Lazy;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.validation.annotation.Validated;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.stream.Collectors;

import static cn.iocoder.yudao.framework.common.exception.util.ServiceExceptionUtil.exception;
import static cn.iocoder.yudao.framework.common.util.collection.CollectionUtils.convertList;
import static cn.iocoder.yudao.framework.common.util.collection.CollectionUtils.convertSet;
import static cn.iocoder.yudao.framework.common.util.date.LocalDateTimeUtils.isBetween;
import static cn.iocoder.yudao.module.hrm.enums.ErrorCodeConstants.SALARY_MONTH_EMP_RECORD_NOT_EXISTS;
import static cn.iocoder.yudao.module.hrm.enums.salary.HrmSalaryMonthRecordStatusEnum.HISTORY;

/**
 * HRM 员工月度工资 Service 实现类
 *
 * @author 芋道源码
 */
@Service
@Validated
public class HrmSalaryMonthEmployeeRecordServiceImpl implements HrmSalaryMonthEmployeeRecordService {

    @Resource
    private HrmSalaryMonthEmployeeRecordMapper monthEmployeeRecordMapper;

    @Resource
    @Lazy // 延迟加载，避免循环依赖
    private HrmSalaryMonthRecordService monthRecordService;
    @Resource
    private HrmEmployeeService employeeService;
    @Resource
    private HrmEmployeeChangeRecordService employeeChangeRecordService;
    @Resource
    private HrmPerformanceAssessmentService performanceAssessmentService;

    @Override
    public void createMonthEmployeeRecordList(Collection<HrmSalaryMonthEmployeeRecordDO> employeeRecords) {
        if (CollUtil.isEmpty(employeeRecords)) {
            return;
        }
        monthEmployeeRecordMapper.insertBatch(employeeRecords);
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void updateMonthEmployeeRecord(HrmSalaryMonthEmployeeRecordUpdateReqVO reqVO) {
        // 1. 校验员工月度工资和工资表可编辑
        HrmSalaryMonthEmployeeRecordDO employeeRecord = validateMonthEmployeeRecordExists(reqVO.getId());
        monthRecordService.validateMonthRecordEditable(employeeRecord.getMonthRecordId());

        // 2. 重新计算并更新员工月度工资
        monthEmployeeRecordMapper.updateById(monthRecordService.calculateMonthEmployeeRecord(
                employeeRecord, reqVO.getOptionValues()));

        // 3. 更新月度工资表汇总
        monthRecordService.updateMonthRecordSummary(employeeRecord.getMonthRecordId());
    }

    @Override
    public void deleteMonthEmployeeRecordListByMonthRecordId(Long monthRecordId) {
        monthEmployeeRecordMapper.deleteByMonthRecordId(monthRecordId);
    }

    @Override
    public PageResult<HrmSalaryMonthEmployeeRecordDO> getMonthEmployeeRecordPage(
            HrmSalaryMonthEmployeeRecordPageReqVO reqVO) {
        // TODO DONE @AI：补充工资表存在性校验步骤说明。
        // 1. 校验月度工资表存在
        HrmSalaryMonthRecordDO monthRecord = monthRecordService
                .validateMonthRecordExists(reqVO.getMonthRecordId());
        // TODO DONE @AI：补充员工业务条件筛选步骤说明。
        // 2. 获得符合员工信息和异动条件的员工编号
        Set<Long> employeeIds = resolveMonthEmployeeRecordEmployeeIds(reqVO, monthRecord, true);
        if (CollUtil.isEmpty(employeeIds)) {
            return PageResult.empty();
        }
        reqVO.setEmployeeIds(new ArrayList<>(employeeIds));

        // TODO DONE @AI：补充员工月度工资分页查询步骤说明。
        // TODO DONE @AI：响应 VO 改由 Controller 拼接，Service 仅返回 DO 分页。
        // 3. 查询员工月度工资分页
        return monthEmployeeRecordMapper.selectPage(reqVO);
    }

    @Override
    public List<HrmSalaryMonthEmployeeRecordDO> getMonthEmployeeRecordList(
            HrmSalaryMonthEmployeeRecordListReqVO reqVO) {
        // TODO DONE @AI：补充工资表存在性校验步骤说明。
        // 1. 校验月度工资表存在
        HrmSalaryMonthRecordDO monthRecord = monthRecordService
                .validateMonthRecordExists(reqVO.getMonthRecordId());
        // TODO DONE @AI：补充员工业务条件筛选步骤说明。
        // 2. 获得符合员工信息和异动条件的员工编号
        Set<Long> employeeIds = resolveMonthEmployeeRecordEmployeeIds(reqVO, monthRecord, true);
        if (CollUtil.isEmpty(employeeIds)) {
            return Collections.emptyList();
        }

        // TODO DONE @AI：补充员工月度工资列表查询步骤说明。
        // TODO DONE @AI：响应 VO 改由 Controller 拼接，Service 仅返回 DO 列表。
        // 3. 查询员工月度工资列表
        return monthEmployeeRecordMapper.selectList(reqVO.getMonthRecordId(), employeeIds);
    }

    @Override
    public List<HrmSalaryMonthEmployeeRecordDO> getMonthEmployeeRecordListByMonthRecordId(Long monthRecordId) {
        return monthEmployeeRecordMapper.selectListByMonthRecordId(monthRecordId);
    }

    @Override
    public HrmSalaryMonthEmployeeRecordDO getMonthEmployeeRecordByEmployeeIdAndYearMonth(
            Long employeeId, Integer year, Integer month) {
        return monthEmployeeRecordMapper.selectByEmployeeIdAndYearMonth(employeeId, year, month);
    }

    @Override
    public Map<Integer, Long> getMonthEmployeeChangeCount(HrmSalaryMonthEmployeeRecordPageReqVO reqVO) {
        // TODO DONE @AI：补充工资表存在性校验步骤说明。
        // 1. 校验月度工资表存在
        HrmSalaryMonthRecordDO monthRecord = monthRecordService
                .validateMonthRecordExists(reqVO.getMonthRecordId());
        // TODO DONE @AI：补充异动分类统计步骤说明。
        // 2. 按其他查询条件筛选员工，并统计各异动分类数量
        Set<Long> employeeIds = resolveMonthEmployeeRecordEmployeeIds(reqVO, monthRecord, false);
        // TODO @AI：convertMap？
        Map<Integer, Long> countMap = new LinkedHashMap<>();
        for (HrmSalaryEmployeeChangeTypeEnum type : HrmSalaryEmployeeChangeTypeEnum.values()) {
            countMap.put(type.getType(), (long) filterEmployeeIdsByChangeType(
                    employeeIds, monthRecord, type).size());
        }
        return countMap;
    }

    @Override
    public Map<Long, BigDecimal> getPerformanceCoefficientMap(HrmSalaryPerformanceCoefficientReqVO reqVO) {
        return getPerformanceCoefficientMap(reqVO.getYear(), reqVO.getMonth(), reqVO.getEmployeeIds());
    }

    @Override
    public PageResult<HrmSalaryMonthEmployeeRecordDO> getEmployeeSalaryHistoryPage(
            HrmSalaryEmployeeHistoryPageReqVO reqVO) {
        // TODO @AI：monthRecordService.getMonthRecordListByStatus(HISTORY.getStatus()) 抽成变量；然后判空返回；
        List<Long> monthRecordIds = convertList(
                monthRecordService.getMonthRecordListByStatus(HISTORY.getStatus()),
                HrmSalaryMonthRecordDO::getId);
        if (CollUtil.isEmpty(monthRecordIds)) {
            return PageResult.empty();
        }

        // TODO @AI：注释？
        return monthEmployeeRecordMapper.selectPageByEmployeeId(reqVO, monthRecordIds);
    }

    @Override
    public PageResult<HrmSalaryMonthEmployeeRecordDO> getHistoryMonthEmployeeRecordPage(
            HrmSalaryMonthEmployeeRecordPageReqVO reqVO) {
        // TODO @AI：注释？
        monthRecordService.validateHistoryMonthRecord(reqVO.getMonthRecordId());

        // TODO @AI：这个方法和 getMonthEmployeeRecordPage 基本一直；是不是没必要抽成一个 getHistoryMonthEmployeeRecordPage 方法？？？
        return getMonthEmployeeRecordPage(reqVO);
    }

    private HrmSalaryMonthEmployeeRecordDO validateMonthEmployeeRecordExists(Long id) {
        HrmSalaryMonthEmployeeRecordDO employeeRecord = monthEmployeeRecordMapper.selectById(id);
        if (employeeRecord == null) {
            throw exception(SALARY_MONTH_EMP_RECORD_NOT_EXISTS);
        }
        return employeeRecord;
    }

    private Set<Long> resolveMonthEmployeeRecordEmployeeIds(
            HrmSalaryMonthEmployeeRecordPageReqVO reqVO, HrmSalaryMonthRecordDO monthRecord,
            boolean filterChangeType) {
        return resolveMonthEmployeeRecordEmployeeIds(reqVO.getMonthRecordId(), reqVO.getEmployeeId(),
                reqVO.getEmployeeName(), reqVO.getJobNumber(), reqVO.getDeptId(), reqVO.getEmployeeChangeType(),
                monthRecord, filterChangeType);
    }

    private Set<Long> resolveMonthEmployeeRecordEmployeeIds(
            HrmSalaryMonthEmployeeRecordListReqVO reqVO, HrmSalaryMonthRecordDO monthRecord,
            boolean filterChangeType) {
        // TODO @AI：filterChangeType 是否要作为一个变量？
        return resolveMonthEmployeeRecordEmployeeIds(reqVO.getMonthRecordId(), reqVO.getEmployeeId(),
                reqVO.getEmployeeName(), reqVO.getJobNumber(), reqVO.getDeptId(), reqVO.getEmployeeChangeType(),
                monthRecord, filterChangeType);
    }

    // TODO @AI：方法注释、内部的方法块注释；
    private Set<Long> resolveMonthEmployeeRecordEmployeeIds(
            Long monthRecordId, Long employeeId, String employeeName, String jobNumber, Long deptId,
            Integer employeeChangeType, HrmSalaryMonthRecordDO monthRecord, boolean filterChangeType) {
        // TODO @AI：是不是把 monthEmployeeRecordMapper.selectListByMonthRecordId(monthRecordId) 抽成 list？然后判空？
        Set<Long> employeeIds = convertSet(
                monthEmployeeRecordMapper.selectListByMonthRecordId(monthRecordId),
                HrmSalaryMonthEmployeeRecordDO::getEmployeeId);
        // TODO @AI：convertSet 已经过滤了呀。
        employeeIds.remove(null);
        // TODO @AI：直接 remove 不行么？
        if (employeeId != null) {
            employeeIds.retainAll(Collections.singleton(employeeId));
        }
        if (StrUtil.isNotBlank(employeeName) || StrUtil.isNotBlank(jobNumber) || deptId != null) {
            Map<Long, HrmEmployeeDO> employeeMap = employeeService.getEmployeeMap(employeeIds);
            employeeIds.removeIf(candidateEmployeeId -> {
                HrmEmployeeDO employee = employeeMap.get(candidateEmployeeId);
                return employee == null
                        || !contains(employee.getName(), employeeName)
                        || !contains(employee.getJobNumber(), jobNumber)
                        // TODO @AI：notEquals 可以包含掉 deptId + !Objects.equals 么？
                        || deptId != null && !Objects.equals(deptId, employee.getDeptId());
            });
        }
        if (!filterChangeType) {
            return employeeIds;
        }
        return filterEmployeeIdsByChangeType(employeeIds, monthRecord,
                HrmSalaryEmployeeChangeTypeEnum.valueOf(employeeChangeType));
    }

    // TODO @AI：方法注释、内部的方法块注释；
    private Set<Long> filterEmployeeIdsByChangeType(
            Set<Long> employeeIds, HrmSalaryMonthRecordDO monthRecord,
            HrmSalaryEmployeeChangeTypeEnum changeType) {
        if (CollUtil.isEmpty(employeeIds) || changeType == null
                || changeType == HrmSalaryEmployeeChangeTypeEnum.ALL) {
            return new HashSet<>(employeeIds);
        }
        LocalDate beginDate = monthRecord.getStartDate().toLocalDate();
        LocalDate endDate = monthRecord.getEndDate().toLocalDate();
        if (changeType == HrmSalaryEmployeeChangeTypeEnum.ENTRY
                || changeType == HrmSalaryEmployeeChangeTypeEnum.LEAVE) {
            Map<Long, HrmEmployeeDO> employeeMap = employeeService.getEmployeeMap(employeeIds);
            // TODO @AI：CollectionUtils 抽个 filterSet？
            return employeeIds.stream().filter(employeeId -> {
                HrmEmployeeDO employee = employeeMap.get(employeeId);
                LocalDate effectDate = employee == null ? null
                        : changeType == HrmSalaryEmployeeChangeTypeEnum.ENTRY
                        ? employee.getEntryDate() == null ? null : employee.getEntryDate().toLocalDate()
                        : employee.getLeaveDate() == null ? null : employee.getLeaveDate().toLocalDate();
                return isBetween(beginDate, endDate, effectDate);
            }).collect(Collectors.toSet());
        }
        Integer employeeChangeType = changeType == HrmSalaryEmployeeChangeTypeEnum.REGULAR
                ? HrmEmployeeChangeTypeEnum.REGULAR.getType() : HrmEmployeeChangeTypeEnum.TRANSFER.getType();
        // TODO @AI：先变量，在 convertet？
        return convertSet(employeeChangeRecordService.getChangeRecordListByEmployeeIdsAndEffectTimeBetween(
                        employeeIds, beginDate, endDate), HrmEmployeeChangeRecordDO::getEmployeeId,
                record -> Objects.equals(record.getType(), employeeChangeType));
    }

    private Map<Long, BigDecimal> getPerformanceCoefficientMap(
            Integer year, Integer month, Collection<Long> employeeIds) {
        if (year == null || month == null || CollUtil.isEmpty(employeeIds)) {
            return Collections.emptyMap();
        }
        // TODO @AI：相信 employeeIds 不存在 null；直接判空就够了；
        List<Long> distinctEmployeeIds = employeeIds.stream().filter(Objects::nonNull)
                .distinct().collect(Collectors.toList());
        if (CollUtil.isEmpty(distinctEmployeeIds)) {
            return Collections.emptyMap();
        }
        return performanceAssessmentService.getArchivedEmployeeCoefficientMap(
                String.format("%d-%02d", year, month), distinctEmployeeIds);
    }

    // TODO @AI：是不是在 StrUtils 抽个方法？
    private boolean contains(String value, String search) {
        return StrUtil.isBlank(search) || StrUtil.contains(value, search.trim());
    }

}
