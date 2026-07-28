package cn.iocoder.yudao.module.hrm.service.performance;

import cn.hutool.core.collection.CollUtil;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.common.util.object.BeanUtils;
import cn.iocoder.yudao.module.hrm.controller.admin.employee.vo.employee.HrmEmployeeListReqVO;
import cn.iocoder.yudao.module.hrm.controller.admin.employee.vo.employee.HrmEmployeePageReqVO;
import cn.iocoder.yudao.module.hrm.controller.admin.performance.vo.archive.HrmPerformanceArchiveEmployeePageReqVO;
import cn.iocoder.yudao.module.hrm.controller.admin.performance.vo.archive.HrmPerformanceArchivePageReqVO;
import cn.iocoder.yudao.module.hrm.controller.admin.performance.vo.assessment.HrmPerformanceAssessmentPageReqVO;
import cn.iocoder.yudao.module.hrm.dal.dataobject.employee.HrmEmployeeDO;
import cn.iocoder.yudao.module.hrm.dal.dataobject.performance.HrmPerformanceAssessmentAppealRecordDO;
import cn.iocoder.yudao.module.hrm.dal.dataobject.performance.HrmPerformanceAssessmentDO;
import cn.iocoder.yudao.module.hrm.dal.dataobject.performance.HrmPerformanceAssessmentDimensionDO;
import cn.iocoder.yudao.module.hrm.dal.dataobject.performance.HrmPerformanceAssessmentQuotaDO;
import cn.iocoder.yudao.module.hrm.dal.dataobject.performance.HrmPerformanceAssessmentQuotaScoreDO;
import cn.iocoder.yudao.module.hrm.dal.dataobject.performance.HrmPerformanceAssessmentStageDO;
import cn.iocoder.yudao.module.hrm.dal.dataobject.performance.HrmPerformancePlanDO;
import cn.iocoder.yudao.module.hrm.dal.mysql.performance.HrmPerformanceAssessmentAppealRecordMapper;
import cn.iocoder.yudao.module.hrm.dal.mysql.performance.HrmPerformanceAssessmentDimensionMapper;
import cn.iocoder.yudao.module.hrm.dal.mysql.performance.HrmPerformanceAssessmentMapper;
import cn.iocoder.yudao.module.hrm.dal.mysql.performance.HrmPerformanceAssessmentQuotaMapper;
import cn.iocoder.yudao.module.hrm.dal.mysql.performance.HrmPerformanceAssessmentQuotaScoreMapper;
import cn.iocoder.yudao.module.hrm.dal.mysql.performance.HrmPerformanceAssessmentStageMapper;
import cn.iocoder.yudao.module.hrm.dal.mysql.performance.HrmPerformancePlanMapper;
import cn.iocoder.yudao.module.hrm.enums.performance.HrmPerformancePlanStatusEnum;
import cn.iocoder.yudao.module.hrm.service.employee.HrmEmployeeService;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.validation.annotation.Validated;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.stream.Collectors;

import static cn.iocoder.yudao.framework.common.exception.util.ServiceExceptionUtil.exception;
import static cn.iocoder.yudao.module.hrm.enums.ErrorCodeConstants.PERFORMANCE_DATA_ILLEGAL;
import static cn.iocoder.yudao.module.hrm.enums.ErrorCodeConstants.PERFORMANCE_ASSESSMENT_NOT_EXISTS;
import static cn.iocoder.yudao.module.hrm.enums.ErrorCodeConstants.PERFORMANCE_PLAN_NOT_EXISTS;

/**
 * HRM 员工绩效考核 Service 实现类
 *
 * @author 芋道源码
 */
@Service
@Validated
public class HrmPerformanceAssessmentServiceImpl implements HrmPerformanceAssessmentService {

    // TODO @AI：只 调用对方的 service，不要 mapper；
    @Resource
    private HrmPerformancePlanMapper planMapper;
    @Resource
    private HrmPerformanceAssessmentMapper assessmentMapper;
    @Resource
    private HrmPerformanceAssessmentQuotaMapper assessmentQuotaMapper;
    @Resource
    private HrmPerformanceAssessmentDimensionMapper assessmentDimensionMapper;
    @Resource
    private HrmPerformanceAssessmentStageMapper assessmentStageMapper;
    @Resource
    private HrmPerformanceAssessmentQuotaScoreMapper assessmentQuotaScoreMapper;
    @Resource
    private HrmPerformanceAssessmentAppealRecordMapper assessmentAppealRecordMapper;

    @Resource
    private HrmEmployeeService employeeService;

    @Override
    public HrmPerformanceAssessmentDO getAssessment(Long id) {
        return assessmentMapper.selectById(id);
    }

    @Override
    public List<HrmPerformanceAssessmentDO> getAssessmentListByEmployeeId(Long employeeId, int limit) {
        return assessmentMapper.selectListByEmployeeId(employeeId, limit);
    }

    // TODO @AI：notequals；
    @Override
    public HrmPerformanceAssessmentDO validateAssessmentByEmployeeId(Long id, Long employeeId) {
        HrmPerformanceAssessmentDO assessment = id == null ? null : assessmentMapper.selectById(id);
        if (assessment == null || !Objects.equals(assessment.getEmployeeId(), employeeId)) {
            throw exception(PERFORMANCE_ASSESSMENT_NOT_EXISTS);
        }
        return assessment;
    }

    @Override
    public PageResult<HrmPerformanceAssessmentDO> getAssessmentPage(
            HrmPerformanceAssessmentPageReqVO reqVO) {
        // TODO @AI：一次性，是不是没必要抽方法，hasEmployeeFilter
        if (hasEmployeeFilter(reqVO)) {
            // TODO @AI：链式调用；
            HrmEmployeeListReqVO employeeReqVO = new HrmEmployeeListReqVO();
            employeeReqVO.setSearch(reqVO.getSearch());
            employeeReqVO.setDeptId(reqVO.getDeptId());
            employeeReqVO.setType(reqVO.getEmployeeType());
            employeeReqVO.setStatus(reqVO.getEmployeeStatus());
            // TODO @AI：convertList；
            // TODO @芋艿：是否有必要，getEmployeeList 提供一个方便的传参方法，不用直接使用 HrmEmployeeListReqVO；
            List<Long> employeeIds = employeeService.getEmployeeList(employeeReqVO).stream()
                    .map(HrmEmployeeDO::getId).collect(Collectors.toList());
            // TODO @AI：CollUtil isempty；
            if (employeeIds.isEmpty()) {
                return PageResult.empty();
            }
            reqVO.setEmployeeIds(employeeIds);
        }
        return assessmentMapper.selectPage(reqVO);
    }

    @Override
    public PageResult<HrmPerformanceAssessmentDO> getArchivePage(
            HrmPerformanceArchivePageReqVO reqVO) {
        return assessmentMapper.selectArchivePage(reqVO);
    }

    @Override
    public HrmPerformanceAssessmentDO getArchiveAssessment(Long id) {
        HrmPerformanceAssessmentDO assessment = validateAssessmentExists(id);
        // TODO @AI：是不是不应该在 get 里这么校验；真的查询，应该也没问题把。
        if (!Objects.equals(assessment.getStatus(), HrmPerformancePlanStatusEnum.ARCHIVED.getStatus())) {
            throw exception(PERFORMANCE_ASSESSMENT_NOT_EXISTS);
        }
        return assessment;
    }

    @Override
    public PageResult<HrmEmployeeDO> getArchiveEmployeePage(
            HrmPerformanceArchiveEmployeePageReqVO reqVO) {
        // TODO @AI：convertet；
        Set<Long> employeeIds = assessmentMapper.selectArchiveReferenceList().stream()
                .map(HrmPerformanceAssessmentDO::getEmployeeId).collect(Collectors.toSet());
        if (CollUtil.isEmpty(employeeIds)) {
            return PageResult.empty();
        }
        // TODO @AI：链式调用；
        HrmEmployeePageReqVO employeeReqVO = BeanUtils.toBean(reqVO, HrmEmployeePageReqVO.class);
        employeeReqVO.setIds(new ArrayList<>(employeeIds));
        return employeeService.getEmployeePage(employeeReqVO);
    }

    @Override
    public List<HrmPerformanceAssessmentDO> getAssessmentListByEmployeeIdsAndStatus(
            Collection<Long> employeeIds, Integer status) {
        if (CollUtil.isEmpty(employeeIds)) {
            return Collections.emptyList();
        }
        return assessmentMapper.selectListByEmployeeIdsAndStatus(employeeIds, status);
    }

    @Override
    public List<HrmPerformanceAssessmentDimensionDO> getAssessmentDimensionList(
            Collection<Long> assessmentIds) {
        if (CollUtil.isEmpty(assessmentIds)) {
            return Collections.emptyList();
        }
        return assessmentDimensionMapper.selectListByAssessmentIds(assessmentIds);
    }

    @Override
    public List<HrmPerformanceAssessmentQuotaDO> getAssessmentQuotaList(
            Collection<Long> assessmentIds) {
        if (CollUtil.isEmpty(assessmentIds)) {
            return Collections.emptyList();
        }
        return assessmentQuotaMapper.selectListByAssessmentIds(assessmentIds);
    }

    @Override
    public List<HrmPerformanceAssessmentStageDO> getAssessmentStageList(
            Collection<Long> assessmentIds) {
        if (CollUtil.isEmpty(assessmentIds)) {
            return Collections.emptyList();
        }
        return assessmentStageMapper.selectListByAssessmentIds(assessmentIds);
    }

    @Override
    public List<HrmPerformanceAssessmentQuotaScoreDO> getAssessmentQuotaScoreList(
            Collection<Long> assessmentStageIds) {
        if (CollUtil.isEmpty(assessmentStageIds)) {
            return Collections.emptyList();
        }
        return assessmentQuotaScoreMapper.selectListByAssessmentStageIds(assessmentStageIds);
    }

    @Override
    public List<HrmPerformanceAssessmentAppealRecordDO> getAssessmentAppealRecordList(
            Collection<Long> assessmentIds, Integer status) {
        if (CollUtil.isEmpty(assessmentIds)) {
            return Collections.emptyList();
        }
        return assessmentAppealRecordMapper.selectListByAssessmentIdsAndStatus(assessmentIds, status);
    }

    // TODO @AI：getXXXListByArchive 更符合我们现在的风格？
    @Override
    public List<HrmPerformancePlanDO> getArchivePlanList() {
        // TODO @AI：convertSet；
        Set<Long> planIds = assessmentMapper.selectArchiveReferenceList().stream()
                .map(HrmPerformanceAssessmentDO::getPlanId)
                .collect(Collectors.toSet());
        if (planIds.isEmpty()) {
            return Collections.emptyList();
        }
        return planMapper.selectByIds(planIds);
    }

    // TODO @AI：deleteXXXByArchiveIds 更符合我们现在的风格？
    // TODO @AI：方法注释；方法内注释；
    @Override
    @Transactional(rollbackFor = Exception.class)
    public void deleteArchiveRecords(Collection<Long> archiveIds) {
        if (CollUtil.isEmpty(archiveIds)) {
            return;
        }
        // TODO @AI：只考虑 isEmpty，不用过度判断；
        if (archiveIds.stream().anyMatch(Objects::isNull)) {
            throw exception(PERFORMANCE_ASSESSMENT_NOT_EXISTS);
        }
        List<Long> ids = archiveIds.stream().distinct().collect(Collectors.toList());
        for (Long id : ids) {
            HrmPerformanceAssessmentDO assessment = validateAssessmentExists(id);
            // TODO @AI：减少取反；
            if (!Objects.equals(assessment.getStatus(), HrmPerformancePlanStatusEnum.ARCHIVED.getStatus())) {
                throw exception(PERFORMANCE_DATA_ILLEGAL);
            }
        }

        // TODO @AI：convertList 把；简化下；
        List<Long> reviewStageIds = assessmentStageMapper.selectListByAssessmentIds(ids).stream()
                .map(HrmPerformanceAssessmentStageDO::getId)
                .collect(Collectors.toList());
        if (CollUtil.isNotEmpty(reviewStageIds)) {
            assessmentQuotaScoreMapper.deleteByAssessmentStageIds(reviewStageIds);
        }
        assessmentAppealRecordMapper.deleteByAssessmentIds(ids);
        assessmentStageMapper.deleteByAssessmentIds(ids);
        assessmentQuotaMapper.deleteByAssessmentIds(ids);
        assessmentDimensionMapper.deleteByAssessmentIds(ids);
        ids.forEach(assessmentMapper::deleteById);
    }

    // TODO @AI：deleteXXX 类似上面的想法；
    @Override
    @Transactional(rollbackFor = Exception.class)
    public void deleteArchiveRecordsByEmployeeIds(Collection<Long> employeeIds) {
        if (CollUtil.isEmpty(employeeIds)) {
            return;
        }

        // TODO @AI：先查询噢；不要这样链式调用；
        deleteArchiveRecords(assessmentMapper.selectListByEmployeeIdsAndStatus(employeeIds,
                        HrmPerformancePlanStatusEnum.ARCHIVED.getStatus()).stream()
                .map(HrmPerformanceAssessmentDO::getId).collect(Collectors.toList()));
    }

    // TODO @AI：这个是不是不用抽方法？检查下，是不是已经不需要这个方法了。
    @Override
    public BigDecimal getCoefficient(Long assessmentId) {
        return defaultIfNull(validateAssessmentExists(assessmentId).getCoefficient(), BigDecimal.ONE);
    }

    @Override
    public Map<Long, BigDecimal> getArchivedEmployeeCoefficientMap(
            String paidForMonth, Collection<Long> employeeIds) {
        // TODO @AI：CollUtil isEmpty；
        if (employeeIds == null || employeeIds.isEmpty()) {
            return Collections.emptyMap();
        }
        // TODO @AI：先查询；在 if 判空；接着 convert
        List<Long> planIds = planMapper.selectListByPaidForMonth(paidForMonth).stream()
                .map(HrmPerformancePlanDO::getId)
                .collect(Collectors.toList());
        if (planIds.isEmpty()) {
            return Collections.emptyMap();
        }
        Map<Long, BigDecimal> coefficientMap = new LinkedHashMap<>();
        // TODO @AI：先查询，然后 convert；
        for (HrmPerformanceAssessmentDO assessment : assessmentMapper
                .selectListByPlanIdsAndEmployeeIdsAndStatus(planIds, employeeIds, HrmPerformancePlanStatusEnum.ARCHIVED.getStatus())) {
            coefficientMap.putIfAbsent(assessment.getEmployeeId(),
                    defaultIfNull(assessment.getCoefficient(), BigDecimal.ONE));
        }
        return coefficientMap;
    }

    @Override
    public List<Long> getUnassignedEmployeeIdList(Long planId) {
        validatePlanExists(planId);
        // TODO @AI：convertSet？
        // TODO @AI：是不是只查询；分析的逻辑，交给 controller？简化 service 逻辑；
        Set<Long> usedEmployeeIds = assessmentMapper.selectListByPlanId(planId).stream()
                .map(HrmPerformanceAssessmentDO::getEmployeeId)
                .collect(Collectors.toSet());
        return employeeService.getEmployeeList(new HrmEmployeeListReqVO()).stream()
                .filter(employee -> !usedEmployeeIds.contains(employee.getId()))
                .map(HrmEmployeeDO::getId)
                .collect(Collectors.toList());
    }

    private boolean hasEmployeeFilter(HrmPerformanceAssessmentPageReqVO reqVO) {
        return org.springframework.util.StringUtils.hasText(reqVO.getSearch())
                || reqVO.getDeptId() != null || reqVO.getEmployeeType() != null
                || reqVO.getEmployeeStatus() != null;
    }

    private HrmPerformancePlanDO validatePlanExists(Long id) {
        HrmPerformancePlanDO plan = planMapper.selectById(id);
        if (plan == null) {
            throw exception(PERFORMANCE_PLAN_NOT_EXISTS);
        }
        return plan;
    }

    private HrmPerformanceAssessmentDO validateAssessmentExists(Long id) {
        HrmPerformanceAssessmentDO assessment = assessmentMapper.selectById(id);
        if (assessment == null) {
            throw exception(PERFORMANCE_ASSESSMENT_NOT_EXISTS);
        }
        return assessment;
    }

    // TODO @AI：不要有这个放阿飞，全局已经有了。
    private static <T> T defaultIfNull(T value, T defaultValue) {
        return value == null ? defaultValue : value;
    }

}
