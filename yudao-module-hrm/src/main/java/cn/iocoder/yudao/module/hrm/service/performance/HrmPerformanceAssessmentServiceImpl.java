package cn.iocoder.yudao.module.hrm.service.performance;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.ObjUtil;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.common.util.object.BeanUtils;
import cn.iocoder.yudao.module.hrm.controller.admin.employee.vo.employee.HrmEmployeeListReqVO;
import cn.iocoder.yudao.module.hrm.controller.admin.employee.vo.employee.HrmEmployeePageReqVO;
import cn.iocoder.yudao.module.hrm.controller.admin.performance.vo.archive.HrmPerformanceArchiveEmployeePageReqVO;
import cn.iocoder.yudao.module.hrm.controller.admin.performance.vo.archive.HrmPerformanceArchivePageReqVO;
import cn.iocoder.yudao.module.hrm.controller.admin.performance.vo.assessment.HrmPerformanceAssessmentPageReqVO;
import cn.iocoder.yudao.module.hrm.controller.admin.performance.vo.plan.HrmPerformancePlanRespVO;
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
import cn.iocoder.yudao.module.hrm.enums.performance.HrmPerformanceAppealStatusEnum;
import cn.iocoder.yudao.module.hrm.enums.performance.HrmPerformanceAssessmentProcessStatusEnum;
import cn.iocoder.yudao.module.hrm.enums.performance.HrmPerformanceAssessmentStageStatusEnum;
import cn.iocoder.yudao.module.hrm.enums.performance.HrmPerformancePlanOperationTypeEnum;
import cn.iocoder.yudao.module.hrm.enums.performance.HrmPerformancePlanStatusEnum;
import cn.iocoder.yudao.module.hrm.enums.performance.HrmPerformanceQuotaSettingTypeEnum;
import cn.iocoder.yudao.module.hrm.enums.performance.HrmPerformanceResultAuditStatusEnum;
import cn.iocoder.yudao.module.hrm.enums.performance.HrmPerformanceStageTypeEnum;
import cn.iocoder.yudao.module.hrm.service.employee.HrmEmployeeService;
import jakarta.annotation.Resource;
import org.springframework.context.annotation.Lazy;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.StringUtils;
import org.springframework.validation.annotation.Validated;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.stream.Collectors;

import static cn.iocoder.yudao.framework.common.exception.util.ServiceExceptionUtil.exception;
import static cn.iocoder.yudao.module.hrm.enums.ErrorCodeConstants.PERFORMANCE_ARCHIVE_NOT_READY;
import static cn.iocoder.yudao.module.hrm.enums.ErrorCodeConstants.PERFORMANCE_ASSESSMENT_NOT_EXISTS;
import static cn.iocoder.yudao.module.hrm.enums.ErrorCodeConstants.PERFORMANCE_DATA_ILLEGAL;
import static cn.iocoder.yudao.module.hrm.enums.ErrorCodeConstants.PERFORMANCE_INTERVIEW_NOT_READY;
import static cn.iocoder.yudao.module.hrm.enums.ErrorCodeConstants.PERFORMANCE_SCORING_NOT_READY;

/**
 * HRM 员工绩效考核 Service 实现类
 *
 * @author 芋道源码
 */
@Service
@Validated
public class HrmPerformanceAssessmentServiceImpl implements HrmPerformanceAssessmentService {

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
    @Resource
    @Lazy // 延迟加载，避免循环依赖
    private HrmPerformanceAssessmentProcessService assessmentProcessService;
    @Resource
    @Lazy // 延迟加载，避免循环依赖
    private HrmPerformanceAssessmentReviewService assessmentReviewService;

    @Override
    public HrmPerformanceAssessmentDO getAssessment(Long id) {
        return assessmentMapper.selectById(id);
    }

    @Override
    public List<HrmPerformanceAssessmentDO> getAssessmentListByPlanId(Long planId) {
        return assessmentMapper.selectListByPlanId(planId);
    }

    @Override
    public HrmPerformanceAssessmentDO validateAssessmentExists(Long id) {
        HrmPerformanceAssessmentDO assessment = assessmentMapper.selectById(id);
        if (assessment == null) {
            throw exception(PERFORMANCE_ASSESSMENT_NOT_EXISTS);
        }
        return assessment;
    }

    @Override
    public List<HrmPerformanceAssessmentDO> getAssessmentListByEmployeeId(Long employeeId, int limit) {
        return assessmentMapper.selectListByEmployeeId(employeeId, limit);
    }

    @Override
    public HrmPerformanceAssessmentDO validateAssessmentByEmployeeId(Long id, Long employeeId) {
        HrmPerformanceAssessmentDO assessment = assessmentMapper.selectById(id);
        if (assessment == null || ObjUtil.notEqual(assessment.getEmployeeId(), employeeId)) {
            throw exception(PERFORMANCE_ASSESSMENT_NOT_EXISTS);
        }
        return assessment;
    }

    @Override
    public PageResult<HrmPerformanceAssessmentDO> getAssessmentPage(
            HrmPerformanceAssessmentPageReqVO reqVO) {
        if (StringUtils.hasText(reqVO.getSearch()) || reqVO.getDeptId() != null
                || reqVO.getEmployeeType() != null || reqVO.getEmployeeStatus() != null) {
            HrmEmployeeListReqVO employeeReqVO = new HrmEmployeeListReqVO()
                    .setSearch(reqVO.getSearch()).setDeptId(reqVO.getDeptId())
                    .setType(reqVO.getEmployeeType()).setStatus(reqVO.getEmployeeStatus());
            List<Long> employeeIds = employeeService.getEmployeeList(employeeReqVO).stream()
                    .map(HrmEmployeeDO::getId).collect(Collectors.toList());
            if (CollUtil.isEmpty(employeeIds)) {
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
        if (ObjUtil.notEqual(assessment.getStatus(), HrmPerformancePlanStatusEnum.ARCHIVED.getStatus())) {
            throw exception(PERFORMANCE_ASSESSMENT_NOT_EXISTS);
        }
        return assessment;
    }

    @Override
    public PageResult<HrmEmployeeDO> getArchiveEmployeePage(
            HrmPerformanceArchiveEmployeePageReqVO reqVO) {
        Set<Long> employeeIds = assessmentMapper.selectArchiveReferenceList().stream()
                .map(HrmPerformanceAssessmentDO::getEmployeeId).collect(Collectors.toSet());
        if (CollUtil.isEmpty(employeeIds)) {
            return PageResult.empty();
        }
        HrmEmployeePageReqVO employeeReqVO = BeanUtils.toBean(reqVO, HrmEmployeePageReqVO.class)
                .setIds(new ArrayList<>(employeeIds));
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

    @Override
    public List<Long> getArchivePlanIdList() {
        //  TODO @AI：是不是直接返回？list；然后 controller 去转换；然后搞个 convertLinkedSet？或者 convertDistinctList？
        return assessmentMapper.selectArchiveReferenceList().stream()
                .map(HrmPerformanceAssessmentDO::getPlanId).distinct().collect(Collectors.toList());
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void deleteArchiveRecords(Collection<Long> archiveIds) {
        if (CollUtil.isEmpty(archiveIds)) {
            return;
        }
        // TODO @AI：不用 distinct；直接开始删除基就 ok 了。为空直接跳过；
        // TODO @AI：搜索过滤下 ARCHIVED 方法；最后为 0；类似 deleteArchiveRecordsByEmployeeIds 他们的；然后 deleteAssessmentData 处理；这样 2 个方法就比较接近了。
        List<Long> ids = archiveIds.stream().distinct().collect(Collectors.toList());
        for (Long id : ids) {
            HrmPerformanceAssessmentDO assessment = validateAssessmentExists(id);
            if (ObjUtil.notEqual(assessment.getStatus(), HrmPerformancePlanStatusEnum.ARCHIVED.getStatus())) {
                throw exception(PERFORMANCE_DATA_ILLEGAL);
            }
        }
        // TODO @AI：是不是为空，return 下

        // TODO @AI：这里注释下
        deleteAssessmentData(ids);
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void deleteArchiveRecordsByEmployeeIds(Collection<Long> employeeIds) {
        if (CollUtil.isEmpty(employeeIds)) {
            return;
        }
        List<HrmPerformanceAssessmentDO> assessments = assessmentMapper.selectListByEmployeeIdsAndStatus(
                employeeIds, HrmPerformancePlanStatusEnum.ARCHIVED.getStatus());
        // TODO @AI：是不是为空，return 下

        // TODO @AI：这里注释下
        // TODO @AI：convertSet 呀；
        deleteAssessmentData(assessments.stream().map(HrmPerformanceAssessmentDO::getId)
                .collect(Collectors.toList()));
    }

    // TODO @AI：只有单测在调用呀。
    @Override
    public BigDecimal getCoefficient(Long assessmentId) {
        return ObjUtil.defaultIfNull(validateAssessmentExists(assessmentId).getCoefficient(), BigDecimal.ONE);
    }

    @Override
    public Map<Long, BigDecimal> getArchivedEmployeeCoefficientMap(
            Collection<Long> planIds, Collection<Long> employeeIds) {
        if (CollUtil.isEmpty(planIds) || CollUtil.isEmpty(employeeIds)) {
            return Collections.emptyMap();
        }
        List<HrmPerformanceAssessmentDO> assessments =
                assessmentMapper.selectListByPlanIdsAndEmployeeIdsAndStatus(
                        planIds, employeeIds, HrmPerformancePlanStatusEnum.ARCHIVED.getStatus());
        Map<Long, BigDecimal> coefficientMap = new LinkedHashMap<>();
        for (HrmPerformanceAssessmentDO assessment : assessments) {
            coefficientMap.putIfAbsent(assessment.getEmployeeId(),
                    ObjUtil.defaultIfNull(assessment.getCoefficient(), BigDecimal.ONE));
        }
        return coefficientMap;
    }

    // TODO @AI：是不是 controller 组合出这个结果？service 只返回 selectListByPlanId 的结果就行了。
    @Override
    public List<Long> getUnassignedEmployeeIdList(Long planId) {
        Set<Long> usedEmployeeIds = assessmentMapper.selectListByPlanId(planId).stream()
                .map(HrmPerformanceAssessmentDO::getEmployeeId).collect(Collectors.toSet());
        // TODO @AI：尽量不要这样去；连续 调用，还是 抽个变量出来；getEmployeeListByIds 这个方法查询是不是更合理；或者搞个 getEmployeeMap 出来（default）下；
        return employeeService.getEmployeeList(new HrmEmployeeListReqVO()).stream()
                .filter(employee -> !usedEmployeeIds.contains(employee.getId()))
                .map(HrmEmployeeDO::getId).collect(Collectors.toList());
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void addAssessmentList(HrmPerformancePlanDO plan, Collection<Long> employeeIds) {
        if (CollUtil.isEmpty(employeeIds)) {
            return;
        }
        // TODO @AI：convertSet 呀；
        Set<Long> existingEmployeeIds = assessmentMapper.selectListByPlanId(plan.getId()).stream()
                .map(HrmPerformanceAssessmentDO::getEmployeeId).collect(Collectors.toSet());
        for (Long employeeId : employeeIds) {
            if (!existingEmployeeIds.add(employeeId)) {
                continue;
            }
            // TODO @AI：方法内注释
            HrmPerformanceAssessmentDO assessment = new HrmPerformanceAssessmentDO()
                    .setPlanId(plan.getId()).setEmployeeId(employeeId)
                    // TODO @AI：status 不会为空吧。
                    .setStatus(ObjUtil.defaultIfNull(plan.getStatus(), HrmPerformancePlanStatusEnum.NOT_STARTED.getStatus()))
                    .setProcessStatus(HrmPerformanceAssessmentProcessStatusEnum.PROCESSING.getStatus())
                    // TODO @AI：getStageType 不会为空吧。类似这种过度判断的，看看还有没其他地方，可以清理下。。。
                    .setStageType(ObjUtil.defaultIfNull(plan.getStageType(),
                            HrmPerformanceStageTypeEnum.NOT_STARTED.getType()))
                    .setStageSort(0).setScore(BigDecimal.ZERO).setCoefficient(BigDecimal.ONE)
                    .setAppealStatus(HrmPerformanceAppealStatusEnum.NONE.getStatus());
            assessmentMapper.insert(assessment);
            // TODO @AI：方法内注释
            if (Objects.equals(plan.getStatus(), HrmPerformancePlanStatusEnum.RUNNING.getStatus())) {
                assessmentReviewService.ensureAssessmentQuotaList(plan, assessment);
            }
        }
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void syncAssessmentList(HrmPerformancePlanDO plan, Collection<Long> employeeIds) {
        // TODO @AI：1. 方法内注释，需要写下。
        Set<Long> addedEmployeeIds = CollUtil.isEmpty(employeeIds)
                ? new LinkedHashSet<>() : new LinkedHashSet<>(employeeIds);
        List<Long> deletedAssessmentIds = new ArrayList<>();
        for (HrmPerformanceAssessmentDO assessment : assessmentMapper.selectListByPlanId(plan.getId())) {
            if (addedEmployeeIds.remove(assessment.getEmployeeId())) {
                continue;
            }
            deletedAssessmentIds.add(assessment.getId());
        }
        deleteAssessmentData(deletedAssessmentIds);

        // TODO @AI：2. 方法内注释，需要写下。
        addAssessmentList(plan, addedEmployeeIds);
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void deleteAssessmentList(Long planId, Collection<Long> employeeIds) {
        // TODO @AI：1. 方法内注释，需要写下。
        if (CollUtil.isEmpty(employeeIds)) {
            return;
        }
        Set<Long> employeeIdSet = new LinkedHashSet<>(employeeIds);
        // TODO @AI：1. 方法内注释，需要写下。
        // TODO @AI：是不是 convertList？先查询出来；然后在 convertList 搞下；
        List<Long> assessmentIds = assessmentMapper.selectListByPlanId(planId).stream()
                .filter(assessment -> employeeIdSet.contains(assessment.getEmployeeId()))
                .map(HrmPerformanceAssessmentDO::getId).collect(Collectors.toList());

        // TODO @AI：2. 方法内注释，需要写下。
        deleteAssessmentData(assessmentIds);
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void deleteAssessmentListByPlanId(Long planId) {
        // TODO @AI：1. 方法内注释，需要写下。
        // TODO @AI：是不是 convertList？先查询出来；然后在 convertList 搞下；
        List<Long> assessmentIds = assessmentMapper.selectListByPlanId(planId).stream()
                .map(HrmPerformanceAssessmentDO::getId).collect(Collectors.toList());

        // TODO @AI：2. 方法内注释，需要写下。
        deleteAssessmentData(assessmentIds);
    }

    // TODO @AI：方法内注释；
    @Override
    @Transactional(rollbackFor = Exception.class)
    public Integer startAssessmentList(HrmPerformancePlanDO plan) {
        List<HrmPerformanceAssessmentDO> assessments = assessmentMapper.selectListByPlanId(plan.getId());
        if (CollUtil.isEmpty(assessments)) {
            throw exception(PERFORMANCE_DATA_ILLEGAL);
        }
        Integer initialStage = Objects.equals(plan.getQuotaSettingType(), HrmPerformanceQuotaSettingTypeEnum.EMPLOYEE.getType())
                ? HrmPerformanceStageTypeEnum.FILL_QUOTA.getType() : HrmPerformanceStageTypeEnum.EXECUTING.getType();
        for (HrmPerformanceAssessmentDO assessment : assessments) {
            assessmentReviewService.ensureAssessmentQuotaList(plan, assessment);
            assessmentProcessService.initializeAssessmentStages(plan, assessment);
            assessment.setStatus(HrmPerformancePlanStatusEnum.RUNNING.getStatus())
                    .setProcessStatus(HrmPerformanceAssessmentProcessStatusEnum.PROCESSING.getStatus())
                    .setStageType(initialStage).setStageSort(0);
            if (Objects.equals(initialStage, HrmPerformanceStageTypeEnum.FILL_QUOTA.getType())) {
                assessment.setStageSort(assessmentProcessService.activateAssessmentStage(assessment,
                        HrmPerformanceStageTypeEnum.FILL_QUOTA.getType()).getSort());
            }
            assessment.setTargetConfirmationResult(null).setTargetConfirmationComment(null).setTargetConfirmationTime(null);
            assessmentMapper.updateById(assessment);
        }
        return initialStage;
    }

    // TODO @AI：方法内注释；
    @Override
    @Transactional(rollbackFor = Exception.class)
    public Integer openAssessmentScoring(HrmPerformancePlanDO plan) {
        List<HrmPerformanceAssessmentDO> assessments = assessmentMapper.selectListByPlanId(plan.getId());
        if (!isScoringReady(plan, assessments)) {
            throw exception(PERFORMANCE_SCORING_NOT_READY);
        }
        Integer planStageType = null;
        for (HrmPerformanceAssessmentDO assessment : assessments) {
            assessmentReviewService.ensureAssessmentQuotaList(plan, assessment);
            assessmentProcessService.initializeAssessmentStages(plan, assessment);
            HrmPerformanceAssessmentStageDO firstReviewStage = assessmentProcessService.activateFirstReviewStage(assessment);
            assessment.setStatus(HrmPerformancePlanStatusEnum.RUNNING.getStatus());
            assessmentMapper.updateById(assessment);
            if (planStageType == null) {
                planStageType = firstReviewStage.getType();
            }
        }
        return planStageType;
    }

    // TODO @AI：方法内注释；
    @Override
    @Transactional(rollbackFor = Exception.class)
    public Integer startAssessmentInterview(HrmPerformancePlanDO plan) {
        // TODO @AI：方法内注释；
        List<HrmPerformanceAssessmentDO> assessments = assessmentMapper.selectListByPlanId(plan.getId());
        if (!isInterviewReady(plan, assessments)) {
            throw exception(PERFORMANCE_INTERVIEW_NOT_READY);
        }

        // TODO @AI：方法内注释；
        boolean resultConfirmationEnabled = Boolean.TRUE.equals(plan.getResultConfirmation());
        Integer nextStage = resultConfirmationEnabled
                ? HrmPerformanceStageTypeEnum.RESULT_CONFIRM.getType()
                : HrmPerformanceStageTypeEnum.END.getType();
        if (resultConfirmationEnabled) {
            for (HrmPerformanceAssessmentDO assessment : assessments) {
                // TODO @AI：最好 new 出来，只更新需要的字段；你看看这个类里其他地方，有没也有类问题的；
                HrmPerformanceAssessmentStageDO assessmentStage =
                        assessmentProcessService.activateAssessmentStage(
                                assessment, HrmPerformanceStageTypeEnum.RESULT_CONFIRM.getType());
                assessment.setProcessStatus(HrmPerformanceAssessmentProcessStatusEnum.PROCESSING.getStatus())
                        .setStageType(nextStage).setStageSort(assessmentStage.getSort());
                assessmentMapper.updateById(assessment);
            }
        }
        return nextStage;
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void archiveAssessmentList(HrmPerformancePlanDO plan) {
        // TODO @AI：方法内注释；
        List<HrmPerformanceAssessmentDO> assessments = assessmentMapper.selectListByPlanId(plan.getId());
        if (!isArchiveReady(plan, assessments)) {
            throw exception(PERFORMANCE_ARCHIVE_NOT_READY);
        }

        // TODO @AI：方法内注释；
        LocalDateTime archiveTime = LocalDateTime.now();
        for (HrmPerformanceAssessmentDO assessment : assessments) {
            // TODO @AI：最好 new 出来，只更新需要的字段；你看看这个类里其他地方，有没也有类问题的；
            assessment.setStatus(HrmPerformancePlanStatusEnum.ARCHIVED.getStatus())
                    .setProcessStatus(HrmPerformanceAssessmentProcessStatusEnum.FINISHED.getStatus())
                    .setStageType(HrmPerformanceStageTypeEnum.ARCHIVED.getType())
                    .setArchiveTime(archiveTime);
            assessmentMapper.updateById(assessment);
        }
    }

    // TODO @AI：是不是只返回 list？然后 controller 自己拼接噢？我们在返回个 assessmentMapper.selectListByPlanIds 就好了呀。
    @Override
    public Map<Long, HrmPerformancePlanRespVO> getPlanProgressRespVOMap(
            Collection<HrmPerformancePlanDO> plans) {
        if (CollUtil.isEmpty(plans)) {
            return Collections.emptyMap();
        }
        List<Long> planIds = plans.stream().map(HrmPerformancePlanDO::getId)
                .collect(Collectors.toList());
        Map<Long, List<HrmPerformanceAssessmentDO>> assessmentMap =
                assessmentMapper.selectListByPlanIds(planIds).stream()
                        .collect(Collectors.groupingBy(HrmPerformanceAssessmentDO::getPlanId));
        Map<Long, HrmPerformancePlanRespVO> progressMap = new LinkedHashMap<>();
        for (HrmPerformancePlanDO plan : plans) {
            progressMap.put(plan.getId(), buildPlanProgress(plan,
                    assessmentMap.getOrDefault(plan.getId(), Collections.emptyList())));
        }
        return progressMap;
    }

    private void deleteAssessmentData(Collection<Long> assessmentIds) {
        if (CollUtil.isEmpty(assessmentIds)) {
            return;
        }
        // TODO @AI：convertSet 呀；
        List<Long> stageIds = assessmentStageMapper.selectListByAssessmentIds(assessmentIds).stream()
                .map(HrmPerformanceAssessmentStageDO::getId).collect(Collectors.toList());
        // TODO @AI：方法内注释；
        if (CollUtil.isNotEmpty(stageIds)) {
            assessmentQuotaScoreMapper.deleteByAssessmentStageIds(stageIds);
        }
        // TODO @AI：方法内注释；
        assessmentAppealRecordMapper.deleteByAssessmentIds(assessmentIds);
        assessmentStageMapper.deleteByAssessmentIds(assessmentIds);
        assessmentQuotaMapper.deleteByAssessmentIds(assessmentIds);
        assessmentDimensionMapper.deleteByAssessmentIds(assessmentIds);
        assessmentMapper.deleteByIds(assessmentIds);
    }

    private boolean isScoringReady(HrmPerformancePlanDO plan,
                                   List<HrmPerformanceAssessmentDO> assessments) {
        return Objects.equals(plan.getStatus(), HrmPerformancePlanStatusEnum.RUNNING.getStatus())
                && CollUtil.isNotEmpty(assessments)
                // TODO @AI：是不是可以是会用 CollUtil allMatch，从而简化 CollUtil.isNotEmpty(assessments)
                && assessments.stream().allMatch(assessment -> Objects.equals(
                        assessment.getStageType(), HrmPerformanceStageTypeEnum.EXECUTING.getType()));
    }

    private boolean isInterviewReady(HrmPerformancePlanDO plan,
                                     List<HrmPerformanceAssessmentDO> assessments) {
        if (ObjUtil.notEqual(plan.getStatus(), HrmPerformancePlanStatusEnum.RUNNING.getStatus())
                || CollUtil.isEmpty(assessments)) {
            return false;
        }
        if (Boolean.FALSE.equals(plan.getResultConfirmation())) {
            return Objects.equals(plan.getOperationType(), HrmPerformancePlanOperationTypeEnum.START_INTERVIEW.getType())
                    // TODO @AI：是不是可以是会用 CollUtil allMatch，从而简化
                    && assessments.stream().allMatch(assessment -> Objects.equals(
                            assessment.getStageType(), HrmPerformanceStageTypeEnum.END.getType()));
        }
        // TODO @AI：是不是可以是会用 CollUtil allMatch，从而简化
        boolean resultAuditFinished = assessments.stream().allMatch(
                assessment -> Objects.equals(assessment.getStageType(), HrmPerformanceStageTypeEnum.RESULT_CONFIRM.getType())
                && (Boolean.FALSE.equals(plan.getResultAudit())
                        || Objects.equals(assessment.getResultAuditStatus(), HrmPerformanceResultAuditStatusEnum.PASS.getStatus())));
        if (!resultAuditFinished) {
            return false;
        }
        // TODO @AI：convertSet？
        Set<Long> assessmentIds = assessments.stream().map(HrmPerformanceAssessmentDO::getId)
                .collect(Collectors.toSet());
        // TODO @AI：先查询 list；然后在 convert + filter？这样看起来 清晰点；
        Set<Long> waitingAssessmentIds = assessmentStageMapper.selectListByAssessmentIds(assessmentIds).stream()
                .filter(stage -> Objects.equals(stage.getType(),
                        HrmPerformanceStageTypeEnum.RESULT_CONFIRM.getType())
                        && Objects.equals(stage.getStatus(),
                        HrmPerformanceAssessmentStageStatusEnum.NOT_PROCESSED.getStatus()))
                .map(HrmPerformanceAssessmentStageDO::getAssessmentId).collect(Collectors.toSet());
        return waitingAssessmentIds.containsAll(assessmentIds);
    }

    // TODO @AI：方法名要改么？
    private boolean isArchiveReady(HrmPerformancePlanDO plan,
                                   List<HrmPerformanceAssessmentDO> assessments) {
        return Objects.equals(plan.getStatus(), HrmPerformancePlanStatusEnum.RUNNING.getStatus())
                && CollUtil.isNotEmpty(assessments)
                && Objects.equals(plan.getOperationType(), HrmPerformancePlanOperationTypeEnum.ARCHIVE.getType())
                // TODO @AI：是不是可以是会用 CollUtil allMatch，从而简化 CollUtil.isNotEmpty(assessments)
                && assessments.stream().allMatch(assessment -> Objects.equals(
                        assessment.getStageType(), HrmPerformanceStageTypeEnum.END.getType()));
    }

    // TODO @AI：方法名要改么？
    // TODO @AI：一次性的，是不是不用抽方法？
    private HrmPerformancePlanRespVO buildPlanProgress(
            HrmPerformancePlanDO plan, List<HrmPerformanceAssessmentDO> assessments) {
        HrmPerformancePlanRespVO progress = new HrmPerformancePlanRespVO()
                .setEmployeeCount(assessments.size())
                .setFinishedCount((int) assessments.stream()
                        .filter(assessment -> Objects.equals(assessment.getProcessStatus(),
                                HrmPerformanceAssessmentProcessStatusEnum.FINISHED.getStatus()))
                        .count())
                .setStageCountMap(assessments.stream()
                        .filter(assessment -> assessment.getStageType() != null)
                        .collect(Collectors.groupingBy(HrmPerformanceAssessmentDO::getStageType,
                                LinkedHashMap::new, Collectors.counting())));
        return progress.setScoringReady(isScoringReady(plan, assessments))
                .setInterviewReady(isInterviewReady(plan, assessments))
                .setArchiveReady(isArchiveReady(plan, assessments));
    }

}
