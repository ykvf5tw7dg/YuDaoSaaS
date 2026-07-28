package cn.iocoder.yudao.module.hrm.service.salary;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.ObjectUtil;
import cn.hutool.core.util.StrUtil;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.common.util.object.ObjectUtils;
import cn.iocoder.yudao.module.hrm.controller.admin.salary.vo.history.HrmSalaryEmployeeHistoryPageReqVO;
import cn.iocoder.yudao.module.hrm.controller.admin.salary.vo.monthrecord.employee.HrmSalaryMonthEmployeeRecordListReqVO;
import cn.iocoder.yudao.module.hrm.controller.admin.salary.vo.monthrecord.employee.HrmSalaryMonthEmployeeRecordPageReqVO;
import cn.iocoder.yudao.module.hrm.controller.admin.salary.vo.monthrecord.employee.HrmSalaryMonthEmployeeRecordUpdateReqVO;
import cn.iocoder.yudao.module.hrm.controller.admin.salary.vo.monthrecord.employee.HrmSalaryPerformanceCoefficientReqVO;
import cn.iocoder.yudao.module.hrm.dal.dataobject.employee.HrmEmployeeChangeRecordDO;
import cn.iocoder.yudao.module.hrm.dal.dataobject.employee.HrmEmployeeDO;
import cn.iocoder.yudao.module.hrm.dal.dataobject.performance.HrmPerformancePlanDO;
import cn.iocoder.yudao.module.hrm.dal.dataobject.salary.HrmSalaryMonthEmployeeRecordDO;
import cn.iocoder.yudao.module.hrm.dal.dataobject.salary.HrmSalaryMonthRecordDO;
import cn.iocoder.yudao.module.hrm.dal.mysql.salary.HrmSalaryMonthEmployeeRecordMapper;
import cn.iocoder.yudao.module.hrm.enums.employee.HrmEmployeeChangeTypeEnum;
import cn.iocoder.yudao.module.hrm.enums.salary.HrmSalaryEmployeeChangeTypeEnum;
import cn.iocoder.yudao.module.hrm.service.employee.HrmEmployeeChangeRecordService;
import cn.iocoder.yudao.module.hrm.service.employee.HrmEmployeeService;
import cn.iocoder.yudao.module.hrm.service.performance.HrmPerformanceAssessmentService;
import cn.iocoder.yudao.module.hrm.service.performance.HrmPerformancePlanService;
import jakarta.annotation.Resource;
import org.springframework.context.annotation.Lazy;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.validation.annotation.Validated;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.function.Function;
import java.util.stream.Collectors;

import static cn.iocoder.yudao.framework.common.exception.util.ServiceExceptionUtil.exception;
import static cn.iocoder.yudao.framework.common.util.collection.CollectionUtils.convertList;
import static cn.iocoder.yudao.framework.common.util.collection.CollectionUtils.convertMap;
import static cn.iocoder.yudao.framework.common.util.collection.CollectionUtils.convertSet;
import static cn.iocoder.yudao.framework.common.util.date.LocalDateTimeUtils.isBetween;
import static cn.iocoder.yudao.module.hrm.enums.ErrorCodeConstants.SALARY_DATA_ILLEGAL;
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
    @Resource
    private HrmPerformancePlanService performancePlanService;

    @Override
    public void createMonthEmployeeRecordList(Collection<HrmSalaryMonthEmployeeRecordDO> employeeRecords) {
        if (CollUtil.isEmpty(employeeRecords)) {
            return;
        }
        monthEmployeeRecordMapper.insertBatch(employeeRecords);
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void updateMonthEmployeeRecordList(List<HrmSalaryMonthEmployeeRecordUpdateReqVO> reqVOs) {
        // 1. 校验员工月度工资记录属于同一张可编辑工资表
        if (CollUtil.isEmpty(reqVOs)) {
            return;
        }
        Set<Long> employeeRecordIds = convertSet(reqVOs, HrmSalaryMonthEmployeeRecordUpdateReqVO::getId);
        if (employeeRecordIds.size() != reqVOs.size()) {
            throw exception(SALARY_DATA_ILLEGAL);
        }
        List<HrmSalaryMonthEmployeeRecordDO> employeeRecords =
                monthEmployeeRecordMapper.selectByIds(employeeRecordIds);
        if (employeeRecords.size() != employeeRecordIds.size()) {
            throw exception(SALARY_MONTH_EMP_RECORD_NOT_EXISTS);
        }
        Set<Long> monthRecordIds = convertSet(
                employeeRecords, HrmSalaryMonthEmployeeRecordDO::getMonthRecordId);
        if (monthRecordIds.size() != 1) {
            throw exception(SALARY_DATA_ILLEGAL);
        }
        Long monthRecordId = CollUtil.getFirst(monthRecordIds);
        monthRecordService.validateMonthRecordEditable(monthRecordId);

        // 2. 重新计算并批量更新员工月度工资
        Map<Long, HrmSalaryMonthEmployeeRecordDO> employeeRecordMap = employeeRecords.stream()
                .collect(Collectors.toMap(HrmSalaryMonthEmployeeRecordDO::getId, Function.identity()));
        for (HrmSalaryMonthEmployeeRecordUpdateReqVO reqVO : reqVOs) {
            HrmSalaryMonthEmployeeRecordDO employeeRecord = employeeRecordMap.get(reqVO.getId());
            // TODO @AI：这个是在 updateMonthEmployeeRecordList 里计算，是不是更合理哈？不应该依赖 monthRecordService 返回 一个 DO 把？
            monthEmployeeRecordMapper.updateById(monthRecordService.calculateMonthEmployeeRecord(
                    employeeRecord, reqVO.getOptionValues()));
        }

        // 3. 统一更新月度工资表汇总
        monthRecordService.updateMonthRecordSummary(monthRecordId);
    }

    @Override
    public void deleteMonthEmployeeRecordListByMonthRecordId(Long monthRecordId) {
        monthEmployeeRecordMapper.deleteByMonthRecordId(monthRecordId);
    }

    @Override
    public PageResult<HrmSalaryMonthEmployeeRecordDO> getMonthEmployeeRecordPage(
            HrmSalaryMonthEmployeeRecordPageReqVO reqVO) {
        // 1.1 校验月度工资表存在
        HrmSalaryMonthRecordDO monthRecord = monthRecordService
                .validateMonthRecordExists(reqVO.getMonthRecordId());
        // 1.2 获得符合员工信息和异动条件的员工编号
        Set<Long> employeeIds = resolveMonthEmployeeRecordEmployeeIds(reqVO, monthRecord, true);
        if (CollUtil.isEmpty(employeeIds)) {
            return PageResult.empty();
        }
        reqVO.setEmployeeIds(new ArrayList<>(employeeIds));

        // 2. 查询员工月度工资分页
        return monthEmployeeRecordMapper.selectPage(reqVO);
    }

    @Override
    public List<HrmSalaryMonthEmployeeRecordDO> getMonthEmployeeRecordList(
            HrmSalaryMonthEmployeeRecordListReqVO reqVO) {
        // 1.1 校验月度工资表存在
        HrmSalaryMonthRecordDO monthRecord = monthRecordService
                .validateMonthRecordExists(reqVO.getMonthRecordId());
        // 1.2 获得符合员工信息和异动条件的员工编号
        Set<Long> employeeIds = resolveMonthEmployeeRecordEmployeeIds(reqVO, monthRecord);
        if (CollUtil.isEmpty(employeeIds)) {
            return Collections.emptyList();
        }

        // 2. 查询员工月度工资列表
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
        // 1.1 校验月度工资表存在
        HrmSalaryMonthRecordDO monthRecord = monthRecordService
                .validateMonthRecordExists(reqVO.getMonthRecordId());
        // 1.2 按其他查询条件筛选员工
        Set<Long> employeeIds = resolveMonthEmployeeRecordEmployeeIds(reqVO, monthRecord, false);

        // 2. 统计各异动分类数量
        return convertMap(Arrays.asList(HrmSalaryEmployeeChangeTypeEnum.values()),
                HrmSalaryEmployeeChangeTypeEnum::getType,
                type -> (long) filterEmployeeIdsByChangeType(employeeIds, monthRecord, type).size(),
                (first, second) -> first, LinkedHashMap::new);
    }

    @Override
    public Map<Long, BigDecimal> getPerformanceCoefficientMap(HrmSalaryPerformanceCoefficientReqVO reqVO) {
        return getPerformanceCoefficientMap(reqVO.getYear(), reqVO.getMonth(), reqVO.getEmployeeIds());
    }

    @Override
    public PageResult<HrmSalaryMonthEmployeeRecordDO> getEmployeeSalaryHistoryPage(
            HrmSalaryEmployeeHistoryPageReqVO reqVO) {
        // 1. 获得历史工资表编号
        List<HrmSalaryMonthRecordDO> monthRecords = monthRecordService.getMonthRecordListByStatus(
                HISTORY.getStatus());
        if (CollUtil.isEmpty(monthRecords)) {
            return PageResult.empty();
        }
        List<Long> monthRecordIds = convertList(monthRecords, HrmSalaryMonthRecordDO::getId);

        // 2. 查询指定员工的历史工资分页
        return monthEmployeeRecordMapper.selectPageByEmployeeId(reqVO, monthRecordIds);
    }

    @Override
    public PageResult<HrmSalaryMonthEmployeeRecordDO> getHistoryMonthEmployeeRecordPage(
            HrmSalaryMonthEmployeeRecordPageReqVO reqVO) {
        // 1. 校验工资表处于历史状态
        monthRecordService.validateHistoryMonthRecord(reqVO.getMonthRecordId());

        // 2. 查询历史工资员工明细分页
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
            HrmSalaryMonthEmployeeRecordListReqVO reqVO, HrmSalaryMonthRecordDO monthRecord) {
        return resolveMonthEmployeeRecordEmployeeIds(reqVO.getMonthRecordId(), reqVO.getEmployeeId(),
                reqVO.getEmployeeName(), reqVO.getJobNumber(), reqVO.getDeptId(), reqVO.getEmployeeChangeType(),
                monthRecord, true);
    }

    /**
     * 获得符合工资表、员工信息和异动类型条件的员工编号
     *
     * @param monthRecordId 月度工资表编号
     * @param employeeId 员工编号
     * @param employeeName 员工姓名
     * @param jobNumber 工号
     * @param deptId 部门编号
     * @param employeeChangeType 员工异动类型
     * @param monthRecord 月度工资表
     * @param filterChangeType 是否筛选员工异动类型
     * @return 员工编号集合
     */
    private Set<Long> resolveMonthEmployeeRecordEmployeeIds(
            Long monthRecordId, Long employeeId, String employeeName, String jobNumber, Long deptId,
            Integer employeeChangeType, HrmSalaryMonthRecordDO monthRecord, boolean filterChangeType) {
        // 1.1 获得工资表员工编号
        List<HrmSalaryMonthEmployeeRecordDO> employeeRecords =
                monthEmployeeRecordMapper.selectListByMonthRecordId(monthRecordId);
        if (CollUtil.isEmpty(employeeRecords)) {
            return Collections.emptySet();
        }
        Set<Long> employeeIds = convertSet(employeeRecords, HrmSalaryMonthEmployeeRecordDO::getEmployeeId);
        // 1.2 按指定员工编号筛选
        if (employeeId != null) {
            employeeIds.removeIf(id -> ObjectUtil.notEqual(id, employeeId));
        }

        // 2. 按员工档案信息筛选
        if (StrUtil.isNotBlank(employeeName) || StrUtil.isNotBlank(jobNumber) || deptId != null) {
            Map<Long, HrmEmployeeDO> employeeMap = employeeService.getEmployeeMap(employeeIds);
            employeeIds.removeIf(candidateEmployeeId -> {
                HrmEmployeeDO employee = employeeMap.get(candidateEmployeeId);
                return employee == null
                        || (StrUtil.isNotBlank(employeeName)
                            && !StrUtil.contains(employee.getName(), employeeName.trim()))
                        || (StrUtil.isNotBlank(jobNumber)
                            && !StrUtil.contains(employee.getJobNumber(), jobNumber.trim()))
                        || (deptId != null && ObjectUtil.notEqual(deptId, employee.getDeptId()));
            });
        }

        // 3. 按员工异动类型筛选
        if (!filterChangeType) {
            return employeeIds;
        }
        return filterEmployeeIdsByChangeType(employeeIds, monthRecord,
                HrmSalaryEmployeeChangeTypeEnum.valueOf(employeeChangeType));
    }

    /**
     * 按工资周期内的员工异动类型筛选员工编号
     *
     * @param employeeIds 员工编号集合
     * @param monthRecord 月度工资表
     * @param changeType 员工异动类型
     * @return 员工编号集合
     */
    private Set<Long> filterEmployeeIdsByChangeType(
            Set<Long> employeeIds, HrmSalaryMonthRecordDO monthRecord,
            HrmSalaryEmployeeChangeTypeEnum changeType) {
        // 1. 未指定异动类型时返回全部员工
        if (CollUtil.isEmpty(employeeIds) || changeType == null
                || changeType == HrmSalaryEmployeeChangeTypeEnum.ALL) {
            return new HashSet<>(employeeIds);
        }

        // 2. 按员工入职、离职时间筛选
        LocalDate beginDate = monthRecord.getStartDate().toLocalDate();
        LocalDate endDate = monthRecord.getEndDate().toLocalDate();
        // TODO DONE @AI：使用项目 ObjectUtils.equalsAny 判断入职、离职异动类型。
        if (ObjectUtils.equalsAny(changeType, HrmSalaryEmployeeChangeTypeEnum.ENTRY,
                HrmSalaryEmployeeChangeTypeEnum.LEAVE)) {
            Map<Long, HrmEmployeeDO> employeeMap = employeeService.getEmployeeMap(employeeIds);
            return convertSet(employeeIds, employeeId -> employeeId, employeeId -> {
                HrmEmployeeDO employee = employeeMap.get(employeeId);
                if (employee == null) {
                    return false;
                }
                LocalDate effectDate = changeType == HrmSalaryEmployeeChangeTypeEnum.ENTRY
                        ? employee.getEntryDate() == null ? null : employee.getEntryDate().toLocalDate()
                        : employee.getLeaveDate() == null ? null : employee.getLeaveDate().toLocalDate();
                return isBetween(beginDate, endDate, effectDate);
            });
        }

        // 3. 按员工转正、调岗记录筛选
        Integer employeeChangeType = changeType == HrmSalaryEmployeeChangeTypeEnum.REGULAR
                ? HrmEmployeeChangeTypeEnum.REGULAR.getType() : HrmEmployeeChangeTypeEnum.TRANSFER.getType();
        List<HrmEmployeeChangeRecordDO> changeRecords = employeeChangeRecordService
                .getChangeRecordListByEmployeeIdsAndEffectTimeBetween(employeeIds, beginDate, endDate);
        return convertSet(changeRecords, HrmEmployeeChangeRecordDO::getEmployeeId,
                record -> ObjectUtil.equal(record.getType(), employeeChangeType));
    }

    private Map<Long, BigDecimal> getPerformanceCoefficientMap(
            Integer year, Integer month, Collection<Long> employeeIds) {
        if (year == null || month == null || CollUtil.isEmpty(employeeIds)) {
            return Collections.emptyMap();
        }
        List<HrmPerformancePlanDO> performancePlans = performancePlanService.getPlanListByPaidForMonth(
                String.format("%d-%02d", year, month));
        return performanceAssessmentService.getArchivedEmployeeCoefficientMap(
                convertSet(performancePlans, HrmPerformancePlanDO::getId), employeeIds);
    }

}
