package cn.iocoder.yudao.module.hrm.service.insurance;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.StrUtil;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.common.util.object.BeanUtils;
import cn.iocoder.yudao.module.hrm.controller.admin.employee.vo.employee.HrmEmployeeListReqVO;
import cn.iocoder.yudao.module.hrm.controller.admin.insurance.vo.monthrecord.employee.HrmInsuranceMonthEmployeeProjectUpdateReqVO;
import cn.iocoder.yudao.module.hrm.controller.admin.insurance.vo.monthrecord.employee.HrmInsuranceMonthEmployeeRecordCreateListReqVO;
import cn.iocoder.yudao.module.hrm.controller.admin.insurance.vo.monthrecord.employee.HrmInsuranceMonthEmployeeRecordPageReqVO;
import cn.iocoder.yudao.module.hrm.controller.admin.insurance.vo.monthrecord.employee.HrmInsuranceMonthEmployeeRecordUpdateListReqVO;
import cn.iocoder.yudao.module.hrm.controller.admin.insurance.vo.monthrecord.employee.HrmInsuranceMonthEmployeeRecordUpdateReqVO;
import cn.iocoder.yudao.module.hrm.dal.dataobject.employee.HrmEmployeeDO;
import cn.iocoder.yudao.module.hrm.dal.dataobject.employee.HrmEmployeeSocialSecurityInfoDO;
import cn.iocoder.yudao.module.hrm.dal.dataobject.insurance.HrmInsuranceMonthEmployeeRecordDO;
import cn.iocoder.yudao.module.hrm.dal.dataobject.insurance.HrmInsuranceMonthEmployeeRecordDO.Project;
import cn.iocoder.yudao.module.hrm.dal.dataobject.insurance.HrmInsuranceMonthRecordDO;
import cn.iocoder.yudao.module.hrm.dal.dataobject.insurance.HrmInsuranceSchemeDO;
import cn.iocoder.yudao.module.hrm.dal.dataobject.insurance.HrmInsuranceSchemeProjectDO;
import cn.iocoder.yudao.module.hrm.dal.mysql.insurance.HrmInsuranceMonthEmployeeRecordMapper;
import cn.iocoder.yudao.module.hrm.enums.insurance.HrmInsuranceEmployeeStatusEnum;
import cn.iocoder.yudao.module.hrm.enums.insurance.HrmInsuranceProjectTypeEnum;
import cn.iocoder.yudao.module.hrm.enums.insurance.HrmInsuranceSchemeTypeEnum;
import cn.iocoder.yudao.module.hrm.service.employee.HrmEmployeeService;
import cn.iocoder.yudao.module.hrm.service.employee.HrmEmployeeSocialSecurityService;
import jakarta.annotation.Resource;
import org.springframework.context.annotation.Lazy;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.validation.annotation.Validated;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.YearMonth;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;

import static cn.iocoder.yudao.framework.common.exception.util.ServiceExceptionUtil.exception;
import static cn.iocoder.yudao.framework.common.util.collection.CollectionUtils.convertList;
import static cn.iocoder.yudao.framework.common.util.collection.CollectionUtils.convertMap;
import static cn.iocoder.yudao.framework.common.util.collection.CollectionUtils.convertSet;
import static cn.iocoder.yudao.framework.common.util.date.LocalDateTimeUtils.isBeforeOrEqual;
import static cn.iocoder.yudao.module.hrm.enums.ErrorCodeConstants.INSURANCE_DATA_ILLEGAL;
import static cn.iocoder.yudao.module.hrm.enums.ErrorCodeConstants.INSURANCE_MONTH_EMP_RECORD_NOT_EXISTS;
import static cn.iocoder.yudao.module.hrm.enums.employee.HrmEmployeeEntryStatusEnum.LEFT;
import static cn.iocoder.yudao.module.hrm.enums.employee.HrmEmployeeEntryStatusEnum.PENDING_ENTRY;

/**
 * HRM 员工月度社保 Service 实现类
 *
 * @author 芋道源码
 */
@Service
@Validated
public class HrmInsuranceMonthEmployeeRecordServiceImpl implements HrmInsuranceMonthEmployeeRecordService {

    @Resource
    private HrmInsuranceMonthEmployeeRecordMapper monthEmployeeRecordMapper;

    @Resource
    @Lazy // 延迟加载，避免循环依赖
    private HrmInsuranceMonthRecordService monthRecordService;
    @Resource
    private HrmInsuranceSchemeService insuranceSchemeService;
    @Resource
    private HrmEmployeeSocialSecurityService employeeSocialSecurityService;
    @Resource
    private HrmEmployeeService employeeService;

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void createMonthEmployeeRecordList(HrmInsuranceMonthRecordDO monthRecord) {
        // 1. 批量加载符合起缴月份的员工社保资料
        LocalDate monthStartDate = YearMonth.of(monthRecord.getYear(), monthRecord.getMonth()).atDay(1);
        List<HrmEmployeeSocialSecurityInfoDO> socialSecurityInfos = convertList(
                employeeSocialSecurityService.getSocialSecurityList(), info -> info,
                info -> isEligibleForMonth(info, monthStartDate));
        Set<Long> schemeIds = convertSet(socialSecurityInfos, HrmEmployeeSocialSecurityInfoDO::getSchemeId);
        Map<Long, HrmInsuranceSchemeDO> schemeMap = convertMap(
                insuranceSchemeService.getSchemeListByIds(schemeIds), HrmInsuranceSchemeDO::getId);
        Map<Long, List<HrmInsuranceSchemeProjectDO>> schemeProjectMap =
                insuranceSchemeService.getSchemeProjectListMap(schemeIds);
        Map<Long, HrmEmployeeDO> employeeMap = employeeService.getEmployeeMap(
                convertSet(socialSecurityInfos, HrmEmployeeSocialSecurityInfoDO::getEmployeeId));

        // 2. 生成员工月记录
        List<HrmInsuranceMonthEmployeeRecordDO> employeeRecords = new ArrayList<>();
        for (HrmEmployeeSocialSecurityInfoDO socialSecurityInfo : socialSecurityInfos) {
            HrmInsuranceSchemeDO scheme = schemeMap.get(socialSecurityInfo.getSchemeId());
            HrmEmployeeDO employee = employeeMap.get(socialSecurityInfo.getEmployeeId());
            if (scheme == null || employee == null
                    || Objects.equals(employee.getEntryStatus(), LEFT.getStatus())) {
                continue;
            }
            // TODO @AI：是不是最好多个仓鼠，不要这么多层调用！
            employeeRecords.add(buildMonthEmployeeRecord(monthRecord, employee.getId(), scheme,
                    buildProjectsFromScheme(
                            schemeProjectMap.getOrDefault(scheme.getId(), Collections.emptyList()), scheme.getType()),
                    HrmInsuranceEmployeeStatusEnum.NORMAL.getStatus()));
        }
        if (CollUtil.isNotEmpty(employeeRecords)) {
            monthEmployeeRecordMapper.insertBatch(employeeRecords);
        }

        // 3. 回填员工社保起缴月份
        LocalDateTime startMonthTime = monthStartDate.atStartOfDay();
        for (HrmInsuranceMonthEmployeeRecordDO employeeRecord : employeeRecords) {
            employeeSocialSecurityService.updateSocialSecurityStartMonthIfAbsent(
                    employeeRecord.getEmployeeId(), startMonthTime);
        }
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void createMonthEmployeeRecordList(HrmInsuranceMonthEmployeeRecordCreateListReqVO reqVO) {
        // 1. 校验月表和员工
        HrmInsuranceMonthRecordDO monthRecord = monthRecordService.validateMonthRecordEditable(
                reqVO.getMonthRecordId());
        employeeService.validateEmployeeListExists(reqVO.getEmployeeIds());

        // 2. 批量加载员工社保资料、方案和项目
        Map<Long, HrmEmployeeSocialSecurityInfoDO> socialSecurityInfoMap =
                employeeSocialSecurityService.getSocialSecurityMap(reqVO.getEmployeeIds());
        Set<Long> schemeIds = convertSet(socialSecurityInfoMap.values(),
                HrmEmployeeSocialSecurityInfoDO::getSchemeId);
        Map<Long, HrmInsuranceSchemeDO> schemeMap = convertMap(
                insuranceSchemeService.getSchemeListByIds(schemeIds), HrmInsuranceSchemeDO::getId);
        Map<Long, List<HrmInsuranceSchemeProjectDO>> schemeProjectMap =
                insuranceSchemeService.getSchemeProjectListMap(schemeIds);

        // 3. 创建或恢复员工月记录
        for (Long employeeId : reqVO.getEmployeeIds()) {
            HrmEmployeeSocialSecurityInfoDO socialSecurityInfo = socialSecurityInfoMap.get(employeeId);
            HrmInsuranceSchemeDO scheme = socialSecurityInfo == null
                    ? null : schemeMap.get(socialSecurityInfo.getSchemeId());
            List<Project> projects = scheme == null ? Collections.emptyList()
                    : buildProjectsFromScheme(
                            schemeProjectMap.getOrDefault(scheme.getId(), Collections.emptyList()), scheme.getType());
            createOrUpdateMonthEmployeeRecord(monthRecord, employeeId, scheme, projects,
                    HrmInsuranceEmployeeStatusEnum.NORMAL.getStatus());
        }

        // 4. 更新月表汇总
        monthRecordService.updateMonthRecordSummary(monthRecord.getId());
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void updateMonthEmployeeRecord(HrmInsuranceMonthEmployeeRecordUpdateReqVO reqVO) {
        // 1. 校验员工月记录和社保方案
        HrmInsuranceMonthEmployeeRecordDO employeeRecord = validateMonthEmployeeRecordEditable(reqVO.getId());
        HrmInsuranceSchemeDO scheme = insuranceSchemeService.validateSchemeExists(reqVO.getSchemeId());

        // 2. 更新员工月记录和当前参保方案
        updateSingleMonthEmployeeRecord(employeeRecord, scheme,
                buildProjectsFromUpdateReqVO(scheme, reqVO.getProjects()));

        // 3. 更新月表汇总
        monthRecordService.updateMonthRecordSummary(employeeRecord.getMonthRecordId());
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void updateMonthEmployeeRecordList(HrmInsuranceMonthEmployeeRecordUpdateListReqVO reqVO) {
        // 1. 校验员工月记录和社保方案
        List<HrmInsuranceMonthEmployeeRecordDO> employeeRecords =
                convertList(reqVO.getIds(), this::validateMonthEmployeeRecordEditable);
        HrmInsuranceSchemeDO scheme = insuranceSchemeService.validateSchemeExists(reqVO.getSchemeId());
        List<Project> projects = buildProjectsFromUpdateReqVO(scheme, reqVO.getProjects());

        // 2. 批量更新员工月记录和当前参保方案
        for (HrmInsuranceMonthEmployeeRecordDO employeeRecord : employeeRecords) {
            updateSingleMonthEmployeeRecord(employeeRecord, scheme,
                    BeanUtils.toBean(projects, Project.class));
        }

        // 3. 更新涉及的月表汇总
        for (Long monthRecordId : convertSet(employeeRecords,
                HrmInsuranceMonthEmployeeRecordDO::getMonthRecordId)) {
            monthRecordService.updateMonthRecordSummary(monthRecordId);
        }
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void stopMonthEmployeeRecordList(Collection<Long> ids) {
        // 1. 校验员工月记录
        List<HrmInsuranceMonthEmployeeRecordDO> employeeRecords =
                convertList(ids, this::validateMonthEmployeeRecordEditable);

        // 2. 批量停止参保
        for (HrmInsuranceMonthEmployeeRecordDO employeeRecord : employeeRecords) {
            monthEmployeeRecordMapper.updateById(new HrmInsuranceMonthEmployeeRecordDO()
                    .setId(employeeRecord.getId())
                    .setStatus(HrmInsuranceEmployeeStatusEnum.STOPPED.getStatus()));
        }

        // 3. 更新涉及的月表汇总
        for (Long monthRecordId : convertSet(employeeRecords,
                HrmInsuranceMonthEmployeeRecordDO::getMonthRecordId)) {
            monthRecordService.updateMonthRecordSummary(monthRecordId);
        }
    }

    @Override
    public void deleteMonthEmployeeRecordListByMonthRecordId(Long monthRecordId) {
        monthEmployeeRecordMapper.deleteByMonthRecordId(monthRecordId);
    }

    @Override
    public PageResult<HrmInsuranceMonthEmployeeRecordDO> getMonthEmployeeRecordPage(
            HrmInsuranceMonthEmployeeRecordPageReqVO reqVO) {
        // 1.1 获得员工姓名关联的员工编号
        Collection<Long> employeeIds = null;
        if (StrUtil.isNotBlank(reqVO.getEmployeeName())) {
            employeeIds = convertList(employeeService.getEmployeeList(
                    new HrmEmployeeListReqVO().setName(reqVO.getEmployeeName())), HrmEmployeeDO::getId);
            if (CollUtil.isEmpty(employeeIds)) {
                return PageResult.empty();
            }
        }
        // 1.2 获得参保地区关联的方案编号
        Collection<Long> schemeIds = null;
        if (reqVO.getAreaId() != null) {
            schemeIds = convertList(insuranceSchemeService.getSchemeListByAreaId(reqVO.getAreaId()),
                    HrmInsuranceSchemeDO::getId);
            if (CollUtil.isEmpty(schemeIds)) {
                return PageResult.empty();
            }
        }

        // 2. 查询员工月记录
        return monthEmployeeRecordMapper.selectPage(reqVO, employeeIds, schemeIds);
    }

    @Override
    public HrmInsuranceMonthEmployeeRecordDO getMonthEmployeeRecord(Long id) {
        return monthEmployeeRecordMapper.selectById(id);
    }

    @Override
    public List<HrmInsuranceMonthEmployeeRecordDO> getMonthEmployeeRecordListByMonthRecordId(Long monthRecordId) {
        return monthEmployeeRecordMapper.selectListByMonthRecordId(monthRecordId);
    }

    @Override
    public long getMonthEmployeeRecordCountByMonthRecordId(Long monthRecordId) {
        return monthEmployeeRecordMapper.selectCountByMonthRecordId(monthRecordId);
    }

    @Override
    public long getMonthEmployeeRecordCountBySchemeId(Long schemeId) {
        return monthEmployeeRecordMapper.selectCountBySchemeId(schemeId);
    }

    @Override
    public List<HrmEmployeeDO> getUninsuredEmployeeList(Long monthRecordId) {
        // 1. 获得月表和当前正常参保员工
        HrmInsuranceMonthRecordDO monthRecord = monthRecordService.validateMonthRecordExists(monthRecordId);
        Set<Long> insuredEmployeeIds = convertSet(
                monthEmployeeRecordMapper.selectListByMonthRecordIdAndStatus(
                        monthRecordId, HrmInsuranceEmployeeStatusEnum.NORMAL.getStatus()),
                HrmInsuranceMonthEmployeeRecordDO::getEmployeeId);

        // 2. 筛选本月可参保员工
        LocalDateTime monthEndTime = YearMonth.of(monthRecord.getYear(), monthRecord.getMonth())
                .atEndOfMonth().atTime(LocalTime.MAX);
        return convertList(employeeService.getEmployeeList(new HrmEmployeeListReqVO()), employee -> employee,
                employee -> !insuredEmployeeIds.contains(employee.getId())
                        && isAvailableForInsuranceMonth(employee, monthEndTime));
    }

    @Override
    public Map<Long, HrmInsuranceMonthEmployeeRecordDO> getNormalMonthEmployeeRecordMap(Integer year, Integer month) {
        List<HrmInsuranceMonthEmployeeRecordDO> list = monthEmployeeRecordMapper.selectListByYearAndMonthAndStatus(
                year, month, HrmInsuranceEmployeeStatusEnum.NORMAL.getStatus());
        return convertMap(list, HrmInsuranceMonthEmployeeRecordDO::getEmployeeId);
    }

    private HrmInsuranceMonthEmployeeRecordDO validateMonthEmployeeRecordExists(Long id) {
        HrmInsuranceMonthEmployeeRecordDO employeeRecord = monthEmployeeRecordMapper.selectById(id);
        if (employeeRecord == null) {
            throw exception(INSURANCE_MONTH_EMP_RECORD_NOT_EXISTS);
        }
        return employeeRecord;
    }

    private HrmInsuranceMonthEmployeeRecordDO validateMonthEmployeeRecordEditable(Long id) {
        // 1. 校验员工月记录存在
        HrmInsuranceMonthEmployeeRecordDO employeeRecord = validateMonthEmployeeRecordExists(id);
        // 2. 校验月表可编辑
        monthRecordService.validateMonthRecordEditable(employeeRecord.getMonthRecordId());
        return employeeRecord;
    }

    private boolean isAvailableForInsuranceMonth(HrmEmployeeDO employee, LocalDateTime monthEndTime) {
        if (Objects.equals(employee.getEntryStatus(), PENDING_ENTRY.getStatus())) {
            return false;
        }
        // TODO @AI：notequals
        if (!Objects.equals(employee.getEntryStatus(), LEFT.getStatus())) {
            return true;
        }
        return employee.getLeaveDate() != null && employee.getLeaveDate().plusMonths(6).isAfter(monthEndTime);
    }

    /**
     * 判断员工社保资料是否在指定月份生效
     *
     * @param info 员工社保资料
     * @param monthStartDate 月份开始日期
     * @return 是否生效
     */
    private boolean isEligibleForMonth(HrmEmployeeSocialSecurityInfoDO info, LocalDate monthStartDate) {
        return info.getSchemeId() != null
                && (info.getSocialSecurityStartMonth() == null
                || isBeforeOrEqual(info.getSocialSecurityStartMonth().toLocalDate(), monthStartDate));
    }

    private List<Project> buildProjectsFromScheme(List<HrmInsuranceSchemeProjectDO> schemeProjects, Integer schemeType) {
        return convertList(schemeProjects, schemeProject -> buildProject(schemeProject, schemeType));
    }

    private Project buildProject(HrmInsuranceSchemeProjectDO schemeProject, Integer schemeType) {
        Project project = Project.builder()
                .schemeProjectId(schemeProject.getId())
                .type(schemeProject.getType()).name(schemeProject.getName())
                .baseAmount(schemeProject.getBaseAmount())
                .corporateRate(schemeProject.getCorporateRate()).personalRate(schemeProject.getPersonalRate())
                .corporateAmount(schemeProject.getCorporateAmount()).personalAmount(schemeProject.getPersonalAmount())
                .build();
        calculateProjectAmount(schemeType, project);
        return project;
    }

    private List<Project> buildProjectsFromUpdateReqVO(
            HrmInsuranceSchemeDO scheme, List<HrmInsuranceMonthEmployeeProjectUpdateReqVO> projectUpdates) {
        // TODO @AI：方法内的方法注释写下；
        Map<Long, HrmInsuranceMonthEmployeeProjectUpdateReqVO> updateMap = new LinkedHashMap<>();
        for (HrmInsuranceMonthEmployeeProjectUpdateReqVO projectUpdate : projectUpdates) {
            if (updateMap.put(projectUpdate.getSchemeProjectId(), projectUpdate) != null) {
                throw exception(INSURANCE_DATA_ILLEGAL);
            }
        }
        List<Project> projects = buildProjectsFromScheme(
                insuranceSchemeService.getSchemeProjectList(scheme.getId()), scheme.getType());
        if (!convertSet(projects, Project::getSchemeProjectId).containsAll(updateMap.keySet())) {
            throw exception(INSURANCE_DATA_ILLEGAL);
        }
        for (Project project : projects) {
            HrmInsuranceMonthEmployeeProjectUpdateReqVO projectUpdate =
                    updateMap.get(project.getSchemeProjectId());
            if (projectUpdate == null) {
                continue;
            }
            if (Objects.equals(scheme.getType(), HrmInsuranceSchemeTypeEnum.PROPORTION.getType())) {
                project.setBaseAmount(projectUpdate.getBaseAmount());
            } else {
                project.setCorporateAmount(projectUpdate.getCorporateAmount())
                        .setPersonalAmount(projectUpdate.getPersonalAmount());
            }
            calculateProjectAmount(scheme.getType(), project);
        }
        return projects;
    }

    private HrmInsuranceMonthEmployeeRecordDO buildMonthEmployeeRecord(
            HrmInsuranceMonthRecordDO monthRecord, Long employeeId, HrmInsuranceSchemeDO scheme,
            List<Project> projects, Integer status) {
        HrmInsuranceMonthEmployeeRecordDO employeeRecord = new HrmInsuranceMonthEmployeeRecordDO()
                .setMonthRecordId(monthRecord.getId()).setEmployeeId(employeeId)
                .setSchemeId(scheme == null ? null : scheme.getId())
                .setYear(monthRecord.getYear()).setMonth(monthRecord.getMonth())
                .setStatus(status).setProjects(projects);
        fillEmployeeRecordAmounts(employeeRecord, projects);
        return employeeRecord;
    }

    @SuppressWarnings("UnusedReturnValue")
    private Long createOrUpdateMonthEmployeeRecord(
            HrmInsuranceMonthRecordDO monthRecord, Long employeeId, HrmInsuranceSchemeDO scheme,
            List<Project> projects, Integer status) {
        HrmInsuranceMonthEmployeeRecordDO employeeRecord = monthEmployeeRecordMapper
                .selectByMonthRecordIdAndEmployeeId(monthRecord.getId(), employeeId);
        if (employeeRecord == null) {
            employeeRecord = buildMonthEmployeeRecord(monthRecord, employeeId, scheme, projects, status);
            monthEmployeeRecordMapper.insert(employeeRecord);
        } else {
            employeeRecord.setSchemeId(scheme == null ? null : scheme.getId())
                    .setStatus(status).setProjects(projects);
            fillEmployeeRecordAmounts(employeeRecord, projects);
            monthEmployeeRecordMapper.updateById(employeeRecord);
        }
        employeeSocialSecurityService.updateSocialSecurityStartMonthIfAbsent(employeeId,
                YearMonth.of(monthRecord.getYear(), monthRecord.getMonth()).atDay(1).atStartOfDay());
        return employeeRecord.getId();
    }

    // TODO @AI：方法注释；方法内的注释；
    private void updateSingleMonthEmployeeRecord(HrmInsuranceMonthEmployeeRecordDO employeeRecord,
                                                 HrmInsuranceSchemeDO scheme, List<Project> projects) {
        employeeRecord.setSchemeId(scheme.getId()).setProjects(projects);
        fillEmployeeRecordAmounts(employeeRecord, projects);
        monthEmployeeRecordMapper.updateById(employeeRecord);
        employeeSocialSecurityService.updateEmployeeScheme(employeeRecord.getEmployeeId(), scheme.getId());
    }

    private void fillEmployeeRecordAmounts(HrmInsuranceMonthEmployeeRecordDO employeeRecord,
                                           List<Project> projects) {
        BigDecimal personalInsuranceAmount = BigDecimal.ZERO;
        BigDecimal personalProvidentFundAmount = BigDecimal.ZERO;
        BigDecimal corporateInsuranceAmount = BigDecimal.ZERO;
        BigDecimal corporateProvidentFundAmount = BigDecimal.ZERO;
        for (Project project : projects) {
            if (isProvidentFund(project.getType())) {
                personalProvidentFundAmount = personalProvidentFundAmount.add(nvl(project.getPersonalAmount()));
                corporateProvidentFundAmount = corporateProvidentFundAmount.add(nvl(project.getCorporateAmount()));
            } else {
                personalInsuranceAmount = personalInsuranceAmount.add(nvl(project.getPersonalAmount()));
                corporateInsuranceAmount = corporateInsuranceAmount.add(nvl(project.getCorporateAmount()));
            }
        }
        employeeRecord.setPersonalInsuranceAmount(scale(personalInsuranceAmount))
                .setPersonalProvidentFundAmount(scale(personalProvidentFundAmount))
                .setCorporateInsuranceAmount(scale(corporateInsuranceAmount))
                .setCorporateProvidentFundAmount(scale(corporateProvidentFundAmount));
    }

    private void calculateProjectAmount(Integer type, Project project) {
        project.setBaseAmount(scale(nvl(project.getBaseAmount())))
                .setCorporateRate(scale(nvl(project.getCorporateRate())))
                .setPersonalRate(scale(nvl(project.getPersonalRate())));
        if (Objects.equals(type, HrmInsuranceSchemeTypeEnum.PROPORTION.getType())) {
            project.setCorporateAmount(scale(project.getBaseAmount()
                    .multiply(project.getCorporateRate()).divide(BigDecimal.valueOf(100), 4, RoundingMode.HALF_UP)));
            project.setPersonalAmount(scale(project.getBaseAmount()
                    .multiply(project.getPersonalRate()).divide(BigDecimal.valueOf(100), 4, RoundingMode.HALF_UP)));
        } else {
            project.setCorporateAmount(scale(nvl(project.getCorporateAmount())))
                    .setPersonalAmount(scale(nvl(project.getPersonalAmount())));
        }
    }

    // TODO @AI：一次性，别抽取
    private boolean isProvidentFund(Integer type) {
        HrmInsuranceProjectTypeEnum projectType = HrmInsuranceProjectTypeEnum.valueOf(type);
        return projectType != null && projectType.isProvidentFund();
    }

    // TODO @AI：使用 ObjUtil 默认的方法；
    private BigDecimal nvl(BigDecimal value) {
        return value == null ? BigDecimal.ZERO : value;
    }

    // TODO @AI：：可以考虑在 Numberutils 搞一个；
    private BigDecimal scale(BigDecimal value) {
        return nvl(value).setScale(2, RoundingMode.HALF_UP);
    }

}
