package cn.iocoder.yudao.module.hrm.service.performance;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.ObjUtil;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.common.util.object.BeanUtils;
import cn.iocoder.yudao.module.hrm.controller.admin.performance.vo.archive.HrmPerformanceArchiveEmployeeRespVO;
import cn.iocoder.yudao.module.hrm.controller.admin.performance.vo.assessment.HrmPerformanceAssessmentDimensionRespVO;
import cn.iocoder.yudao.module.hrm.controller.admin.performance.vo.assessment.HrmPerformanceAssessmentQuotaRespVO;
import cn.iocoder.yudao.module.hrm.controller.admin.performance.vo.assessment.HrmPerformanceAssessmentQuotaScoreRespVO;
import cn.iocoder.yudao.module.hrm.controller.admin.performance.vo.assessment.HrmPerformanceAssessmentRespVO;
import cn.iocoder.yudao.module.hrm.controller.admin.performance.vo.assessment.HrmPerformanceAssessmentStageRespVO;
import cn.iocoder.yudao.module.hrm.dal.dataobject.employee.HrmEmployeeDO;
import cn.iocoder.yudao.module.hrm.dal.dataobject.performance.HrmPerformanceAssessmentAppealRecordDO;
import cn.iocoder.yudao.module.hrm.dal.dataobject.performance.HrmPerformanceAssessmentDimensionDO;
import cn.iocoder.yudao.module.hrm.dal.dataobject.performance.HrmPerformanceAssessmentDO;
import cn.iocoder.yudao.module.hrm.dal.dataobject.performance.HrmPerformanceAssessmentQuotaDO;
import cn.iocoder.yudao.module.hrm.dal.dataobject.performance.HrmPerformanceAssessmentQuotaScoreDO;
import cn.iocoder.yudao.module.hrm.dal.dataobject.performance.HrmPerformanceAssessmentStageDO;
import cn.iocoder.yudao.module.hrm.dal.dataobject.performance.HrmPerformancePlanDO;
import cn.iocoder.yudao.module.hrm.enums.performance.HrmPerformanceAppealRecordStatusEnum;
import cn.iocoder.yudao.module.hrm.enums.performance.HrmPerformanceAssessmentStageStatusEnum;
import cn.iocoder.yudao.module.hrm.enums.performance.HrmPerformancePlanStatusEnum;
import cn.iocoder.yudao.module.hrm.enums.performance.HrmPerformanceReviewVisibleContentEnum;
import cn.iocoder.yudao.module.hrm.enums.performance.HrmPerformanceStageTypeEnum;
import cn.iocoder.yudao.module.hrm.service.employee.HrmEmployeeService;
import cn.iocoder.yudao.module.system.api.dept.DeptApi;
import cn.iocoder.yudao.module.system.api.dept.dto.DeptRespDTO;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.function.Function;
import java.util.stream.Collectors;

import static cn.iocoder.yudao.framework.common.util.collection.CollectionUtils.convertList;
import static cn.iocoder.yudao.framework.common.util.collection.CollectionUtils.convertSet;

/**
 * HRM 员工绩效考核查询 Service 实现类
 *
 * @author 芋道源码
 */
@Service
public class HrmPerformanceAssessmentQueryServiceImpl
        implements HrmPerformanceAssessmentQueryService {

    // TODO @AI：放在 HrmPerformanceStageTypeEnum；
    private static final List<Integer> REVIEW_STAGE_TYPES = Arrays.asList(
            HrmPerformanceStageTypeEnum.SELF_SCORE.getType(),
            HrmPerformanceStageTypeEnum.OTHER_SCORE.getType());

    @Resource
    private HrmPerformanceAssessmentService assessmentService;
    @Resource
    private HrmPerformancePlanService planService;
    @Resource
    private HrmEmployeeService employeeService;

    @Resource
    private DeptApi deptApi;

    @Override
    public HrmPerformanceAssessmentRespVO getAssessmentRespVO(HrmPerformanceAssessmentDO assessment) {
        return assessment == null ? null : CollUtil.getFirst(
                getAssessmentRespVOList(Collections.singletonList(assessment)));
    }

    @Override
    public PageResult<HrmPerformanceAssessmentRespVO> getAssessmentRespVOPage(
            PageResult<HrmPerformanceAssessmentDO> pageResult) {
        return new PageResult<>(getAssessmentRespVOList(pageResult.getList()), pageResult.getTotal());
    }

    @Override
    public List<HrmPerformanceAssessmentRespVO> getAssessmentRespVOList(
            List<HrmPerformanceAssessmentDO> assessments) {
        if (CollUtil.isEmpty(assessments)) {
            return Collections.emptyList();
        }

        // 1.1 绩效计划信息
        Set<Long> planIds = convertSet(assessments, HrmPerformanceAssessmentDO::getPlanId);
        Map<Long, HrmPerformancePlanDO> planMap = planService.getPlanMap(planIds);
        // 1.2 维度和指标信息
        Set<Long> assessmentIds = convertSet(assessments, HrmPerformanceAssessmentDO::getId);
        List<HrmPerformanceAssessmentDimensionDO> dimensions =
                assessmentService.getAssessmentDimensionList(assessmentIds);
        Map<Long, List<HrmPerformanceAssessmentDimensionDO>> dimensionMap = dimensions.stream()
                .collect(Collectors.groupingBy(HrmPerformanceAssessmentDimensionDO::getAssessmentId,
                        LinkedHashMap::new, Collectors.toList()));
        Map<Long, HrmPerformanceAssessmentDimensionDO> dimensionDetailMap = dimensions.stream()
                .collect(Collectors.toMap(HrmPerformanceAssessmentDimensionDO::getId, Function.identity()));
        List<HrmPerformanceAssessmentQuotaDO> quotas =
                assessmentService.getAssessmentQuotaList(assessmentIds);
        Map<Long, List<HrmPerformanceAssessmentQuotaDO>> quotaMap = quotas.stream()
                .collect(Collectors.groupingBy(HrmPerformanceAssessmentQuotaDO::getAssessmentId,
                        LinkedHashMap::new, Collectors.toList()));
        // 1.3 流程阶段和评分信息
        List<HrmPerformanceAssessmentStageDO> assessmentStages =
                assessmentService.getAssessmentStageList(assessmentIds);
        Map<Long, List<HrmPerformanceAssessmentStageDO>> assessmentStageMap = assessmentStages.stream()
                .collect(Collectors.groupingBy(HrmPerformanceAssessmentStageDO::getAssessmentId,
                        LinkedHashMap::new, Collectors.toList()));
        List<HrmPerformanceAssessmentQuotaScoreDO> quotaScores =
                assessmentService.getAssessmentQuotaScoreList(
                        convertSet(assessmentStages, HrmPerformanceAssessmentStageDO::getId));
        // TODO @AI：convertMultimap；（其他地方也检查下；）
        Map<Long, List<HrmPerformanceAssessmentQuotaScoreDO>> quotaScoreMap = quotaScores.stream()
                .collect(Collectors.groupingBy(
                        HrmPerformanceAssessmentQuotaScoreDO::getAssessmentStageId));
        // 1.4 员工和部门信息
        Set<Long> employeeIds = new HashSet<>(convertSet(assessments, HrmPerformanceAssessmentDO::getEmployeeId));
        employeeIds.addAll(convertSet(assessmentStages, HrmPerformanceAssessmentStageDO::getHandlerEmployeeId));
        Map<Long, HrmEmployeeDO> employeeMap = employeeService.getEmployeeMap(employeeIds);
        Map<Long, DeptRespDTO> deptMap = deptApi.getDeptMap(
                convertSet(employeeMap.values(), HrmEmployeeDO::getDeptId));

        // 2. 拼接响应
        return convertList(assessments, assessment -> {
            HrmPerformanceAssessmentRespVO respVO = BeanUtils.toBean(assessment, HrmPerformanceAssessmentRespVO.class);
            buildPlanInfo(respVO, planMap.get(assessment.getPlanId()));
            buildEmployeeInfo(respVO, employeeMap.get(assessment.getEmployeeId()), deptMap);
            respVO.setCanConfirmTarget(false);
            // TODO @AI：findandthen
            respVO.setDimensions(BeanUtils.toBean(dimensionMap.getOrDefault(
                    assessment.getId(), Collections.emptyList()),
                    HrmPerformanceAssessmentDimensionRespVO.class));
            respVO.setQuotas(BeanUtils.toBean(quotaMap.getOrDefault(
                    assessment.getId(), Collections.emptyList()),
                    HrmPerformanceAssessmentQuotaRespVO.class, quotaRespVO -> {
                        // TODO @AI：findandthen
                        HrmPerformanceAssessmentDimensionDO dimension =
                                dimensionDetailMap.get(quotaRespVO.getDimensionId());
                        if (dimension != null) {
                            quotaRespVO.setDimensionName(dimension.getName())
                                    .setDimensionWeight(dimension.getWeight())
                                    .setAllowEdit(dimension.getAllowEdit());
                        }
                    }));
            buildStageInfo(respVO, assessment, assessmentStageMap.getOrDefault(
                    assessment.getId(), Collections.emptyList()), quotaScoreMap, employeeMap);
            return respVO;
        });
    }

    @Override
    public HrmPerformanceAssessmentRespVO getProcessAssessmentRespVO(
            HrmPerformanceAssessmentDO assessment, Long userId) {
        // TODO @AI：分成多次调用；
        return CollUtil.getFirst(getProcessAssessmentRespVOList(Collections.singletonList(assessment), userId));
    }

    @Override
    public List<HrmPerformanceAssessmentRespVO> getProcessAssessmentRespVOList(
            List<HrmPerformanceAssessmentDO> assessments, Long userId) {
        List<HrmPerformanceAssessmentRespVO> result = getAssessmentRespVOList(assessments);
        if (CollUtil.isEmpty(result)) {
            return result;
        }
        // TODO @AI：分成多次调用；
        List<HrmPerformanceAssessmentAppealRecordDO> appealRecords =
                assessmentService.getAssessmentAppealRecordList(
                        convertSet(assessments, HrmPerformanceAssessmentDO::getId),
                        HrmPerformanceAppealRecordStatusEnum.NOT_PROCESSED.getStatus());
        // TODO @AI：分成多次调用；
        Map<Long, List<HrmPerformanceAssessmentAppealRecordDO>> appealRecordMap = appealRecords.stream()
                .collect(Collectors.groupingBy(HrmPerformanceAssessmentAppealRecordDO::getAssessmentId));
        for (HrmPerformanceAssessmentRespVO respVO : result) {
            // TODO @AI：findandthen
            markStageAccess(respVO, userId, appealRecordMap.getOrDefault(respVO.getId(), Collections.emptyList()));
        }
        return result;
    }

    @Override
    public HrmPerformanceAssessmentRespVO getReviewTaskRespVO(
            HrmPerformanceAssessmentDO assessment, Long stageId, Long userId) {
        return CollUtil.getFirst(getReviewTaskRespVOList(
                Collections.singletonList(assessment), Collections.singletonList(stageId), userId));
    }

    @Override
    public List<HrmPerformanceAssessmentRespVO> getReviewTaskRespVOList(
            List<HrmPerformanceAssessmentDO> assessments, List<Long> stageIds, Long userId) {
        List<HrmPerformanceAssessmentRespVO> result = getAssessmentRespVOList(assessments);
        for (int i = 0; i < result.size(); i++) {
            markReviewAccess(result.get(i), userId, stageIds.get(i));
        }
        return result;
    }

    @Override
    public PageResult<HrmPerformanceArchiveEmployeeRespVO> getArchiveEmployeeRespVOPage(
            PageResult<HrmEmployeeDO> pageResult) {
        return new PageResult<>(buildArchiveEmployeeRespVOList(pageResult.getList()), pageResult.getTotal());
    }

    private List<HrmPerformanceArchiveEmployeeRespVO> buildArchiveEmployeeRespVOList(
            List<HrmEmployeeDO> employees) {
        if (CollUtil.isEmpty(employees)) {
            return Collections.emptyList();
        }
        // 1.1 归档考核信息
        List<HrmPerformanceAssessmentDO> assessments =
                assessmentService.getAssessmentListByEmployeeIdsAndStatus(
                        convertSet(employees, HrmEmployeeDO::getId),
                        HrmPerformancePlanStatusEnum.ARCHIVED.getStatus());
        Map<Long, List<HrmPerformanceAssessmentDO>> assessmentMap = assessments.stream()
                .collect(Collectors.groupingBy(HrmPerformanceAssessmentDO::getEmployeeId));
        // 1.2 绩效计划信息
        Map<Long, HrmPerformancePlanDO> planMap =
                planService.getPlanMap(convertSet(assessments, HrmPerformanceAssessmentDO::getPlanId));
        // 1.3 部门信息
        Map<Long, DeptRespDTO> deptMap = deptApi.getDeptMap(
                convertSet(employees, HrmEmployeeDO::getDeptId));

        // 2. 拼接响应
        return convertList(employees, employee -> {
            HrmPerformanceArchiveEmployeeRespVO respVO = BeanUtils.toBean(
                    employee, HrmPerformanceArchiveEmployeeRespVO.class);
            respVO.setEmployeeId(employee.getId()).setEmployeeName(employee.getName())
                    .setEmployeeStatus(employee.getStatus()).setEmployeeType(employee.getType());
            // TODO @AI：findandthen
            DeptRespDTO dept = deptMap.get(employee.getDeptId());
            respVO.setDeptName(dept == null ? null : dept.getName());
            List<HrmPerformanceAssessmentDO> employeeAssessments = assessmentMap.getOrDefault(
                    employee.getId(), Collections.emptyList());
            respVO.setAssessmentCount((long) employeeAssessments.size());
            HrmPerformanceAssessmentDO latestAssessment = CollUtil.getFirst(employeeAssessments);
            if (latestAssessment != null) {
                respVO.setLatestAssessmentId(latestAssessment.getId())
                        .setLatestScore(latestAssessment.getScore())
                        .setLatestResultLevel(latestAssessment.getResultLevel());
                // TODO @AI：findandthen（看看其他有没其他）
                HrmPerformancePlanDO plan = planMap.get(latestAssessment.getPlanId());
                respVO.setLatestPlanName(plan == null ? null : plan.getName());
            }
            return respVO;
        });
    }

    private void buildPlanInfo(HrmPerformanceAssessmentRespVO respVO, HrmPerformancePlanDO plan) {
        if (plan == null) {
            return;
        }
        respVO.setName(plan.getName()).setCycleType(plan.getCycleType()).setCycle(plan.getCycle())
                .setStartTime(plan.getStartTime()).setEndTime(plan.getEndTime());
    }

    private void buildEmployeeInfo(HrmPerformanceAssessmentRespVO respVO, HrmEmployeeDO employee,
                                   Map<Long, DeptRespDTO> deptMap) {
        if (employee == null) {
            return;
        }
        respVO.setEmployeeName(employee.getName()).setJobNumber(employee.getJobNumber())
                .setMobile(employee.getMobile()).setDeptId(employee.getDeptId())
                .setEmployeeType(employee.getType()).setEmployeeStatus(employee.getStatus());
        // TODO @AI：findandthen（看看其他有没其他）
        DeptRespDTO dept = deptMap.get(employee.getDeptId());
        respVO.setDeptName(dept == null ? null : dept.getName());
    }

    private void buildStageInfo(HrmPerformanceAssessmentRespVO respVO,
                                HrmPerformanceAssessmentDO assessment,
                                List<HrmPerformanceAssessmentStageDO> assessmentStages,
                                Map<Long, List<HrmPerformanceAssessmentQuotaScoreDO>> quotaScoreMap,
                                Map<Long, HrmEmployeeDO> employeeMap) {
        List<HrmPerformanceAssessmentStageRespVO> stageRespVOs = new ArrayList<>(assessmentStages.size());
        for (HrmPerformanceAssessmentStageDO assessmentStage : assessmentStages) {
            HrmPerformanceAssessmentStageRespVO stageRespVO = BeanUtils.toBean(
                    assessmentStage, HrmPerformanceAssessmentStageRespVO.class);
            // TODO @AI：findandthen；如果不存在，不用强行设置"用户#" + assessmentStage.getHandlerUserId()；前端自己 - 就好了；
            HrmEmployeeDO handler = employeeMap.get(assessmentStage.getHandlerEmployeeId());
            stageRespVO.setHandlerName(handler == null
                    ? assessmentStage.getHandlerUserId() == null ? null
                    : "用户#" + assessmentStage.getHandlerUserId() : handler.getName());
            stageRespVO.setCanHandle(false).setCanScore(false);
            // TODO @AI：findandthen；如果不存在
            stageRespVO.setQuotaScoreList(BeanUtils.toBean(quotaScoreMap.getOrDefault(
                    assessmentStage.getId(), Collections.emptyList()),
                    HrmPerformanceAssessmentQuotaScoreRespVO.class));
            stageRespVOs.add(stageRespVO);
        }
        respVO.setStages(stageRespVOs);
        respVO.setCurrentStage(CollUtil.findOne(stageRespVOs,
                stage -> Objects.equals(stage.getType(), assessment.getStageType())
                        && Objects.equals(stage.getStatus(), HrmPerformanceAssessmentStageStatusEnum.PENDING.getStatus())));
        // TODO @AI：CollectionUtils filter
        List<HrmPerformanceAssessmentStageRespVO> reviewStageRespVOs = stageRespVOs.stream()
                .filter(stage -> REVIEW_STAGE_TYPES.contains(stage.getType()))
                .collect(Collectors.toList());
        respVO.setReviewStages(reviewStageRespVOs);
        respVO.setCurrentReviewStage(respVO.getCurrentStage() != null
                && reviewStageRespVOs.stream().anyMatch(stage -> Objects.equals(
                stage.getId(), respVO.getCurrentStage().getId())) ? respVO.getCurrentStage() : null);
        HrmPerformanceAssessmentStageRespVO targetStage = CollUtil.findOne(stageRespVOs,
                stage -> Objects.equals(stage.getType(),
                        HrmPerformanceStageTypeEnum.TARGET_CONFIRM.getType()));
        respVO.setTargetConfirmationEmployeeName(targetStage == null ? null : targetStage.getHandlerName());
        respVO.setCurrentHandlerName(resolveCurrentHandlerName(respVO, assessment, employeeMap));
    }

    // TODO @AI：方法注释？方法内注释；
    private void markStageAccess(HrmPerformanceAssessmentRespVO respVO, Long userId,
                                 List<HrmPerformanceAssessmentAppealRecordDO> appealRecords) {
        HrmPerformanceAssessmentStageRespVO currentStage = null;
        for (HrmPerformanceAssessmentStageRespVO stage : respVO.getStages()) {
            boolean canHandle = Objects.equals(stage.getStatus(),
                    HrmPerformanceAssessmentStageStatusEnum.PENDING.getStatus())
                    && Objects.equals(stage.getHandlerUserId(), userId);
            stage.setCanHandle(canHandle).setCanScore(canHandle && REVIEW_STAGE_TYPES.contains(stage.getType()));
            if (canHandle) {
                currentStage = stage;
            }
        }
        respVO.setCurrentStage(currentStage);
        respVO.setCurrentReviewStage(currentStage != null && REVIEW_STAGE_TYPES.contains(currentStage.getType())
                ? currentStage : null);
        respVO.setCanConfirmTarget(currentStage != null
                && Objects.equals(currentStage.getType(), HrmPerformanceStageTypeEnum.TARGET_CONFIRM.getType()));
        if (currentStage != null
                && Objects.equals(currentStage.getType(), HrmPerformanceStageTypeEnum.APPEAL_CONFIRM.getType())) {
            respVO.setAppealReviewStageIds(convertList(
                    appealRecords, HrmPerformanceAssessmentAppealRecordDO::getStageId));
        }
    }

    // TODO @AI：方法注释；方法内注释；
    private void markReviewAccess(HrmPerformanceAssessmentRespVO respVO, Long userId, Long stageId) {
        HrmPerformanceAssessmentStageRespVO selectedStage = null;
        for (HrmPerformanceAssessmentStageRespVO stage : respVO.getReviewStages()) {
            boolean canScore = Objects.equals(stage.getStatus(),
                    HrmPerformanceAssessmentStageStatusEnum.PENDING.getStatus())
                    && Objects.equals(stage.getHandlerUserId(), userId);
            stage.setCanScore(canScore);
            if (Objects.equals(stage.getId(), stageId)) {
                selectedStage = stage;
            }
        }
        respVO.setCurrentReviewStage(selectedStage);
        if (selectedStage == null
                || ObjUtil.notEqual(selectedStage.getStatus(), HrmPerformanceAssessmentStageStatusEnum.PENDING.getStatus())
                || Objects.equals(selectedStage.getVisibleContent(), HrmPerformanceReviewVisibleContentEnum.ALL.getContent())) {
            return;
        }
        respVO.setReviewStages(Collections.singletonList(selectedStage));
        respVO.setSelfComment(null).setReviewerComment(null);
        respVO.getQuotas().forEach(quota -> quota.setSelfScore(null).setReviewerScore(null)
                .setFinalScore(null).setComment(null));
    }

    private String resolveCurrentHandlerName(HrmPerformanceAssessmentRespVO respVO,
                                             HrmPerformanceAssessmentDO assessment,
                                             Map<Long, HrmEmployeeDO> employeeMap) {
        if (respVO.getCurrentStage() != null) {
            return respVO.getCurrentStage().getHandlerName();
        }
        if (ObjUtil.notEqual(assessment.getStageType(), HrmPerformanceStageTypeEnum.FILL_QUOTA.getType())
                && ObjUtil.notEqual(assessment.getStageType(), HrmPerformanceStageTypeEnum.RESULT_CONFIRM.getType())) {
            return null;
        }
        HrmEmployeeDO employee = employeeMap.get(assessment.getEmployeeId());
        return employee == null ? null : employee.getName();
    }

}
