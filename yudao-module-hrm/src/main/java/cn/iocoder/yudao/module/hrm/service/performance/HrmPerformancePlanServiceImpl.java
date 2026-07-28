package cn.iocoder.yudao.module.hrm.service.performance;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.ObjUtil;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.common.util.object.BeanUtils;
import cn.iocoder.yudao.framework.common.util.object.ObjectUtils;
import cn.iocoder.yudao.module.hrm.controller.admin.employee.vo.employee.HrmEmployeeListReqVO;
import cn.iocoder.yudao.module.hrm.controller.admin.performance.vo.plan.HrmPerformancePlanPageReqVO;
import cn.iocoder.yudao.module.hrm.controller.admin.performance.vo.plan.HrmPerformancePlanSaveReqVO;
import cn.iocoder.yudao.module.hrm.controller.admin.performance.vo.assessment.HrmPerformanceAssessmentBatchReqVO;
import cn.iocoder.yudao.module.hrm.dal.dataobject.employee.HrmEmployeeDO;
import cn.iocoder.yudao.module.hrm.dal.dataobject.performance.HrmPerformanceAssessmentTemplateDO;
import cn.iocoder.yudao.module.hrm.dal.dataobject.performance.HrmPerformanceAssessmentStageDO;
import cn.iocoder.yudao.module.hrm.dal.dataobject.performance.HrmPerformancePlanDO;
import cn.iocoder.yudao.module.hrm.dal.dataobject.performance.HrmPerformancePlanDO.HandlerStage;
import cn.iocoder.yudao.module.hrm.dal.dataobject.performance.HrmPerformancePlanDO.ResultConfig;
import cn.iocoder.yudao.module.hrm.dal.dataobject.performance.HrmPerformancePlanDO.ReviewStage;
import cn.iocoder.yudao.module.hrm.dal.dataobject.performance.HrmPerformancePlanDO.Scope;
import cn.iocoder.yudao.module.hrm.dal.dataobject.performance.HrmPerformanceAssessmentDO;
import cn.iocoder.yudao.module.hrm.dal.dataobject.performance.HrmPerformanceResultTemplateDO;
import cn.iocoder.yudao.module.hrm.dal.dataobject.performance.HrmPerformanceResultTemplateDO.Level;
import cn.iocoder.yudao.module.hrm.dal.mysql.performance.HrmPerformanceAssessmentQuotaMapper;
import cn.iocoder.yudao.module.hrm.dal.mysql.performance.HrmPerformanceAssessmentAppealRecordMapper;
import cn.iocoder.yudao.module.hrm.dal.mysql.performance.HrmPerformanceAssessmentDimensionMapper;
import cn.iocoder.yudao.module.hrm.dal.mysql.performance.HrmPerformanceAssessmentQuotaScoreMapper;
import cn.iocoder.yudao.module.hrm.dal.mysql.performance.HrmPerformanceAssessmentStageMapper;
import cn.iocoder.yudao.module.hrm.dal.mysql.performance.HrmPerformanceAssessmentMapper;
import cn.iocoder.yudao.module.hrm.dal.mysql.performance.HrmPerformancePlanMapper;
import cn.iocoder.yudao.module.hrm.enums.performance.HrmPerformanceAppealStatusEnum;
import cn.iocoder.yudao.module.hrm.enums.performance.HrmPerformanceAppealTimeoutActionEnum;
import cn.iocoder.yudao.module.hrm.enums.performance.HrmPerformanceAssessmentProcessStatusEnum;
import cn.iocoder.yudao.module.hrm.enums.performance.HrmPerformancePlanStatusEnum;
import cn.iocoder.yudao.module.hrm.enums.performance.HrmPerformancePlanScopeTypeEnum;
import cn.iocoder.yudao.module.hrm.enums.performance.HrmPerformancePlanOperationTypeEnum;
import cn.iocoder.yudao.module.hrm.enums.performance.HrmPerformanceQuotaSettingTypeEnum;
import cn.iocoder.yudao.module.hrm.enums.performance.HrmPerformanceRaterTypeEnum;
import cn.iocoder.yudao.module.hrm.enums.performance.HrmPerformanceResultAuditStatusEnum;
import cn.iocoder.yudao.module.hrm.enums.performance.HrmPerformanceAssessmentStageStatusEnum;
import cn.iocoder.yudao.module.hrm.enums.performance.HrmPerformanceStageTypeEnum;
import cn.iocoder.yudao.module.hrm.service.employee.HrmEmployeeService;
import cn.iocoder.yudao.module.system.api.dept.DeptApi;
import cn.iocoder.yudao.module.system.api.dept.dto.DeptRespDTO;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.CollectionUtils;
import org.springframework.util.StringUtils;
import org.springframework.validation.annotation.Validated;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.*;
import java.util.stream.Collectors;

import static cn.iocoder.yudao.framework.common.exception.util.ServiceExceptionUtil.exception;
import static cn.iocoder.yudao.module.hrm.enums.ErrorCodeConstants.EMPLOYEE_NOT_EXISTS;
import static cn.iocoder.yudao.module.hrm.enums.ErrorCodeConstants.PERFORMANCE_ARCHIVE_NOT_READY;
import static cn.iocoder.yudao.module.hrm.enums.ErrorCodeConstants.PERFORMANCE_DATA_ILLEGAL;
import static cn.iocoder.yudao.module.hrm.enums.ErrorCodeConstants.PERFORMANCE_INTERVIEW_NOT_READY;
import static cn.iocoder.yudao.module.hrm.enums.ErrorCodeConstants.PERFORMANCE_ASSESSMENT_NOT_EXISTS;
import static cn.iocoder.yudao.module.hrm.enums.ErrorCodeConstants.PERFORMANCE_PLAN_NAME_DUPLICATE;
import static cn.iocoder.yudao.module.hrm.enums.ErrorCodeConstants.PERFORMANCE_PLAN_NOT_EXISTS;
import static cn.iocoder.yudao.module.hrm.enums.ErrorCodeConstants.PERFORMANCE_PLAN_STATUS_NOT_ALLOW_DELETE;
import static cn.iocoder.yudao.module.hrm.enums.ErrorCodeConstants.PERFORMANCE_PLAN_STARTED_CANNOT_MODIFY;
import static cn.iocoder.yudao.module.hrm.enums.ErrorCodeConstants.PERFORMANCE_PROCESS_CONFIG_INVALID;
import static cn.iocoder.yudao.module.hrm.enums.ErrorCodeConstants.PERFORMANCE_REVIEW_STAGE_CONFIG_INVALID;
import static cn.iocoder.yudao.module.hrm.enums.ErrorCodeConstants.PERFORMANCE_REVIEW_STAGE_NOT_EXISTS;
import static cn.iocoder.yudao.module.hrm.enums.ErrorCodeConstants.PERFORMANCE_SCORING_NOT_READY;
import static cn.iocoder.yudao.module.hrm.enums.ErrorCodeConstants.PERFORMANCE_STAGE_ACTION_INVALID;
import static cn.iocoder.yudao.module.hrm.enums.ErrorCodeConstants.PERFORMANCE_TARGET_CONFIRM_CONFIG_INVALID;

/**
 * HRM 绩效计划 Service 实现类
 *
 * @author 芋道源码
 */
@Service
@Validated
public class HrmPerformancePlanServiceImpl implements HrmPerformancePlanService {

    // TODO @AI：不要直接调用对方的方法，要通过 service
    // TODO @AI：performancePlanMapper 不要漏前缀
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
    private HrmPerformanceAssessmentTemplateService assessmentTemplateService;
    @Resource
    private HrmPerformanceResultTemplateService resultTemplateService;
    @Resource
    private HrmEmployeeService employeeService;
    @Resource
    private HrmPerformanceAssessmentQuotaService assessmentQuotaService;

    @Resource
    private DeptApi deptApi;

    @Override
    @Transactional(rollbackFor = Exception.class)
    public Long createPlan(HrmPerformancePlanSaveReqVO reqVO) {
        // 1. 校验计划配置
        validateNameUnique(null, reqVO.getName());
        HrmPerformanceAssessmentTemplateDO assessmentTemplate =
                assessmentTemplateService.validateAssessmentTemplateExists(reqVO.getAssessmentTemplateId());
        HrmPerformanceResultTemplateDO resultTemplate =
                resultTemplateService.validateResultTemplateExists(reqVO.getResultTemplateId());
        validatePlanReferences(reqVO);

        // 2. 创建绩效计划
        HrmPerformancePlanDO plan = BeanUtils.toBean(reqVO, HrmPerformancePlanDO.class);
        plan.setAssessmentConfig(buildAssessmentConfig(assessmentTemplate, reqVO.getAssessmentConfig()))
                .setResultConfig(buildResultConfig(resultTemplate, reqVO.getResultConfig()))
                .setStatus(HrmPerformancePlanStatusEnum.NOT_STARTED.getStatus())
                .setStageType(HrmPerformanceStageTypeEnum.NOT_STARTED.getType()).setOperationType(null);
        planMapper.insert(plan);

        // 3. 添加参评员工
        addAssessments(plan.getId(), resolvePlanScopeEmployeeIds(plan));
        return plan.getId();
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void updatePlan(HrmPerformancePlanSaveReqVO reqVO) {
        // 1. 校验计划配置
        HrmPerformancePlanDO oldPlan = validatePlanExists(reqVO.getId());
        validatePlanEditable(oldPlan);
        validateNameUnique(reqVO.getId(), reqVO.getName());
        HrmPerformanceAssessmentTemplateDO assessmentTemplate =
                assessmentTemplateService.validateAssessmentTemplateExists(reqVO.getAssessmentTemplateId());
        HrmPerformanceResultTemplateDO resultTemplate =
                resultTemplateService.validateResultTemplateExists(reqVO.getResultTemplateId());
        validatePlanReferences(reqVO);

        // 2. 更新绩效计划
        HrmPerformancePlanDO plan = BeanUtils.toBean(reqVO, HrmPerformancePlanDO.class);
        plan.setAssessmentConfig(buildAssessmentConfig(assessmentTemplate, reqVO.getAssessmentConfig()))
                .setResultConfig(buildResultConfig(resultTemplate, reqVO.getResultConfig()))
                .setStatus(oldPlan.getStatus()).setStageType(oldPlan.getStageType())
                .setOperationType(oldPlan.getOperationType());
        // TODO @AI：这里的 scopes 是为什么？
        List<Scope> scopes = new ArrayList<>(plan.getScopes());
        for (Scope oldScope : oldPlan.getScopes()) {
            if (Objects.equals(oldScope.getType(), HrmPerformancePlanScopeTypeEnum.EXCLUDED_EMPLOYEE.getType())) {
                scopes.add(oldScope);
                break;
            }
        }
        plan.setScopes(scopes);
        planMapper.updateById(plan);

        // 3. 更新参评员工
        syncAssessments(reqVO.getId(), resolvePlanScopeEmployeeIds(plan));
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void deletePlan(Long id) {
        // TODO @AI：补充注释
        // TODO @AI：一次性就不要抽了；
        // TODO @AI：不要这么连环调用噢；
        validatePlanDeletable(validatePlanExists(id));

        // TODO @AI：补充注释
        deletePlanData(id);
    }

    @Override
    public HrmPerformancePlanDO getPlan(Long id) {
        return planMapper.selectById(id);
    }

    @Override
    public PageResult<HrmPerformancePlanDO> getPlanPage(HrmPerformancePlanPageReqVO reqVO) {
        return planMapper.selectPage(reqVO);
    }

    @Override
    public List<HrmPerformancePlanDO> getPlanList(Collection<Long> ids) {
        if (CollUtil.isEmpty(ids)) {
            return Collections.emptyList();
        }
        return planMapper.selectByIds(ids);
    }

    @Override
    public Map<Long, HrmPerformancePlanProgress> getPlanProgressMap(Collection<Long> ids) {
        if (CollUtil.isEmpty(ids)) {
            return Collections.emptyMap();
        }
        // TODO @AI：可以 controller 查询关联，进行拼接么？这样一方面减少 HrmPerformancePlanProgress？一方面减少 service 逻辑；
        return planMapper.selectByIds(ids).stream().collect(Collectors.toMap(
                HrmPerformancePlanDO::getId, this::buildPlanProgress));
    }

    // TODO @AI：这个是不是可以拿到 HrmPerformanceAssessmentService 里噢？
    @Override
    @Transactional(rollbackFor = Exception.class)
    public void addAssessments(HrmPerformanceAssessmentBatchReqVO reqVO) {
        validatePlanEditable(validatePlanExists(reqVO.getPlanId()));
        employeeService.validateEmployeeListExists(reqVO.getEmployeeIds());
        removeExcludedAssessments(reqVO.getPlanId(), reqVO.getEmployeeIds());
        addAssessments(reqVO.getPlanId(), reqVO.getEmployeeIds());
    }

    // TODO @AI：这个是不是可以拿到 HrmPerformanceAssessmentService 里噢？
    @Override
    @Transactional(rollbackFor = Exception.class)
    public void removeAssessments(HrmPerformanceAssessmentBatchReqVO reqVO) {
        validatePlanEditable(validatePlanExists(reqVO.getPlanId()));
        if (CollUtil.isEmpty(reqVO.getEmployeeIds())) {
            return;
        }
        employeeService.validateEmployeeListExists(reqVO.getEmployeeIds());
        for (Long employeeId : reqVO.getEmployeeIds()) {
            HrmPerformanceAssessmentDO assessment = assessmentMapper.selectByPlanIdAndEmployeeId(
                    reqVO.getPlanId(), employeeId);
            if (assessment == null) {
                continue;
            }
            deleteAssessment(assessment);
        }
        addExcludedAssessments(reqVO.getPlanId(), reqVO.getEmployeeIds());
    }

    // TODO @AI：是不是要加点注释；
    @Override
    @Transactional(rollbackFor = Exception.class)
    public void startPlan(Long id) {
        HrmPerformancePlanDO plan = validatePlanExists(id);
        validatePlanEditable(plan);
        addAssessments(id, resolvePlanScopeEmployeeIds(plan));
        // TODO @AI：这了为什么要判空
        List<HrmPerformanceAssessmentDO> assessments = assessmentMapper.selectListByPlanId(id);
        if (assessments.isEmpty()) {
            throw exception(PERFORMANCE_DATA_ILLEGAL);
        }

        // TODO @AI：是不是要抽到 assessmentService 里，更加聚合？？？？
        List<ReviewStage> reviewStages = plan.getReviewStages();
        Integer initialStage = Objects.equals(plan.getQuotaSettingType(), HrmPerformanceQuotaSettingTypeEnum.EMPLOYEE.getType())
                ? HrmPerformanceStageTypeEnum.FILL_QUOTA.getType() : HrmPerformanceStageTypeEnum.EXECUTING.getType();
        for (HrmPerformanceAssessmentDO assessment : assessments) {
            assessmentQuotaService.ensureAssessmentQuotaList(plan, assessment);
            initializeAssessmentStages(plan, assessment, reviewStages);
            assessment.setStatus(HrmPerformancePlanStatusEnum.RUNNING.getStatus());
            assessment.setProcessStatus(HrmPerformanceAssessmentProcessStatusEnum.PROCESSING.getStatus());
            assessment.setStageType(initialStage);
            assessment.setStageSort(0);
            if (Objects.equals(initialStage, HrmPerformanceStageTypeEnum.FILL_QUOTA.getType())) {
                HrmPerformanceAssessmentStageDO fillStage = activateStage(
                        assessment, HrmPerformanceStageTypeEnum.FILL_QUOTA.getType());
                assessment.setStageSort(fillStage.getSort());
            }
            assessment.setTargetConfirmationResult(null);
            assessment.setTargetConfirmationComment(null);
            assessment.setTargetConfirmationTime(null);
            assessmentMapper.updateById(assessment);
        }

        // TODO @AI：new 出来设置，貌似更靠谱一点？
        plan.setStatus(HrmPerformancePlanStatusEnum.RUNNING.getStatus());
        plan.setStageType(initialStage);
        plan.setOperationType(Objects.equals(initialStage, HrmPerformanceStageTypeEnum.EXECUTING.getType())
                ? HrmPerformancePlanOperationTypeEnum.START_SCORING.getType() : null);
        planMapper.updateById(plan);
        planMapper.updateStageTypeAndOperationTypeById(plan.getId(), plan.getStageType(), plan.getOperationType());
    }

    // TODO @AI：补充注释噢。
    @Override
    @Transactional(rollbackFor = Exception.class)
    public void openScoring(Long id) {
        HrmPerformancePlanDO plan = validatePlanExists(id);
        List<HrmPerformanceAssessmentDO> assessments = assessmentMapper.selectListByPlanId(id);
        if (!isScoringReady(plan, assessments)) {
            throw exception(PERFORMANCE_SCORING_NOT_READY);
        }

        // TODO @AI：是不是要抽到 assessmentService 里，更加聚合？？？？
        List<ReviewStage> reviewStages = plan.getReviewStages();
        Integer planStageType = null;
        for (HrmPerformanceAssessmentDO assessment : assessments) {
            assessmentQuotaService.ensureAssessmentQuotaList(plan, assessment);
            initializeAssessmentStages(plan, assessment, reviewStages);
            HrmPerformanceAssessmentStageDO firstReviewStage = activateFirstReviewStage(assessment);
            assessment.setStatus(HrmPerformancePlanStatusEnum.RUNNING.getStatus());
            assessmentMapper.updateById(assessment);
            if (planStageType == null) {
                planStageType = firstReviewStage.getType();
            }
        }

        // TODO @AI：更新注释；
        planMapper.updateStageTypeAndOperationTypeById(plan.getId(), planStageType, null);
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void startInterview(Long id) {
        // 1. 校验所有员工考核已完成结果审核，且尚未发起绩效面谈
        HrmPerformancePlanDO plan = validatePlanExists(id);
        List<HrmPerformanceAssessmentDO> assessments = assessmentMapper.selectListByPlanId(id);
        if (!isInterviewReady(plan, assessments)) {
            throw exception(PERFORMANCE_INTERVIEW_NOT_READY);
        }

        // 2. 启动结果确认；未配置结果确认时，直接开放归档操作
        // TODO @AI：是不是要抽到 assessmentService 里，更加聚合？？？？
        boolean resultConfirmationEnabled = Boolean.TRUE.equals(plan.getResultConfirmation());
        Integer nextStage = resultConfirmationEnabled
                ? HrmPerformanceStageTypeEnum.RESULT_CONFIRM.getType()
                : HrmPerformanceStageTypeEnum.END.getType();
        if (resultConfirmationEnabled) {
            for (HrmPerformanceAssessmentDO assessment : assessments) {
                HrmPerformanceAssessmentStageDO assessmentStage = activateStage(
                        assessment, HrmPerformanceStageTypeEnum.RESULT_CONFIRM.getType());
                assessment.setProcessStatus(HrmPerformanceAssessmentProcessStatusEnum.PROCESSING.getStatus())
                        .setStageType(nextStage).setStageSort(assessmentStage.getSort());
                assessmentMapper.updateById(assessment);
            }
        }

        // TODO @AI：更新注释；
        planMapper.updateStageTypeAndOperationTypeById(plan.getId(), nextStage, resultConfirmationEnabled
                ? null : HrmPerformancePlanOperationTypeEnum.ARCHIVE.getType());
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void archivePlan(Long id) {
        // TODO @AI：校验的注释；
        HrmPerformancePlanDO plan = validatePlanExists(id);
        List<HrmPerformanceAssessmentDO> assessments = assessmentMapper.selectListByPlanId(id);
        if (!isArchiveReady(plan, assessments)) {
            throw exception(PERFORMANCE_ARCHIVE_NOT_READY);
        }

        // TODO @AI：是不是 new 去更新，更合理点哈？
        plan.setStatus(HrmPerformancePlanStatusEnum.ARCHIVED.getStatus());
        plan.setStageType(HrmPerformanceStageTypeEnum.ARCHIVED.getType());
        plan.setOperationType(null);
        // TODO @AI：更新注释；
        planMapper.updateById(plan);
        planMapper.updateStageTypeAndOperationTypeById(plan.getId(), plan.getStageType(), null);

        // TODO @AI：是不是要抽到 assessmentService 里，更加聚合？？？？
        LocalDateTime now = LocalDateTime.now();
        for (HrmPerformanceAssessmentDO assessment : assessments) {
            assessment.setStatus(HrmPerformancePlanStatusEnum.ARCHIVED.getStatus());
            assessment.setProcessStatus(HrmPerformanceAssessmentProcessStatusEnum.FINISHED.getStatus());
            assessment.setStageType(HrmPerformanceStageTypeEnum.ARCHIVED.getType());
            assessment.setArchiveTime(now);
            assessmentMapper.updateById(assessment);
        }
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void terminatePlan(Long id) {
        // TODO @AI：校验的注释；
        HrmPerformancePlanDO plan = validatePlanExists(id);
        validatePlanRunning(plan);

        // TODO @AI：删除掉注释；
        // TODO @AI：一般抽取，都叫 deletePlan0；
        deletePlanData(id);
    }

    @Override
    public Map<Integer, Long> getPlanStatusCount(HrmPerformancePlanPageReqVO reqVO) {
        // TODO DONE @AI：Service 返回数据库实际分组结果，缺失状态由 Controller 展示时补 0。
        return planMapper.selectCountMapByStatus(reqVO);
    }

    @Override
    public long getPlanCountByAssessmentTemplateId(Long assessmentTemplateId) {
        // TODO @AI：不要直接 mapper 的公用方法，要抽出去放在 mapper 里。
        return planMapper.selectCount(HrmPerformancePlanDO::getAssessmentTemplateId, assessmentTemplateId);
    }

    @Override
    public long getPlanCountByResultTemplateId(Long resultTemplateId) {
        // TODO @AI：不要直接 mapper 的公用方法，要抽出去放在 mapper 里。
        return planMapper.selectCount(HrmPerformancePlanDO::getResultTemplateId, resultTemplateId);
    }

    @Override
    public Map<Integer, Long> getPlanStageCount(Long planId) {
        validatePlanExists(planId);
        // TODO @AI：是不是放在 controller 去 convert？
        return assessmentMapper.selectListByPlanId(planId).stream()
                .filter(assessment -> assessment.getStageType() != null)
                .collect(Collectors.groupingBy(HrmPerformanceAssessmentDO::getStageType,
                        LinkedHashMap::new, Collectors.counting()));
    }

    @Override
    public Map<String, Long> getPlanLevelCount(Long planId) {
        // TODO @AI：是不是放在 controller 去 convert？
        validatePlanExists(planId);
        return assessmentMapper.selectListByPlanId(planId).stream()
                .filter(assessment -> StringUtils.hasText(assessment.getResultLevel()))
                .collect(Collectors.groupingBy(HrmPerformanceAssessmentDO::getResultLevel,
                        LinkedHashMap::new, Collectors.counting()));
    }

    // TODO @AI：方法注释；
    // TODO @AI：方法内的注释；
    private List<Long> resolvePlanScopeEmployeeIds(HrmPerformancePlanDO plan) {
        List<Scope> scopes = plan.getScopes();
        Set<Long> directEmployeeIds = new LinkedHashSet<>();
        Set<Long> employmentEmployeeIds = new LinkedHashSet<>();
        Set<Long> excludedEmployeeIds = new HashSet<>();
        boolean directScopeConfigured = false; // TODO @AI：这里注释下
        boolean employmentScopeConfigured = false; // TODO @AI：这里注释下
        for (Scope scope : scopes) {
            if (Objects.equals(scope.getType(), HrmPerformancePlanScopeTypeEnum.EXCLUDED_EMPLOYEE.getType())) {
                if (CollUtil.isNotEmpty(scope.getEmployeeIds())) {
                    excludedEmployeeIds.addAll(scope.getEmployeeIds());
                }
                continue;
            }
            if (Objects.equals(scope.getType(), HrmPerformancePlanScopeTypeEnum.EMPLOYEE_DEPT.getType())) {
                directScopeConfigured = true;
                if (CollUtil.isNotEmpty(scope.getEmployeeIds())) {
                    directEmployeeIds.addAll(scope.getEmployeeIds());
                }
                // TODO @AI：convert？CollUtil
                if (CollUtil.isNotEmpty(scope.getDeptIds())) {
                    directEmployeeIds.addAll(employeeService.getEmployeeListByDeptIds(scope.getDeptIds()).stream()
                            .map(HrmEmployeeDO::getId).collect(Collectors.toList()));
                }
                continue;
            }
            employmentScopeConfigured = true;
            for (Integer status : scope.getEmployeeStatuses()) {
                HrmEmployeeListReqVO employeeReqVO = new HrmEmployeeListReqVO();
                employeeReqVO.setType(scope.getEmployeeType());
                employeeReqVO.setStatus(status);
                employmentEmployeeIds.addAll(employeeService.getEmployeeList(employeeReqVO).stream()
                        .map(HrmEmployeeDO::getId).collect(Collectors.toList()));
            }
        }
        Set<Long> resultEmployeeIds;
        if (directScopeConfigured && employmentScopeConfigured) {
            directEmployeeIds.retainAll(employmentEmployeeIds);
            resultEmployeeIds = directEmployeeIds;
        } else if (employmentScopeConfigured) {
            resultEmployeeIds = employmentEmployeeIds;
        } else {
            resultEmployeeIds = directEmployeeIds;
        }
        resultEmployeeIds.removeAll(excludedEmployeeIds);
        return new ArrayList<>(resultEmployeeIds);
    }

    // TODO @AI：一次性，就不要抽小方法；
    private void addExcludedAssessments(Long planId, List<Long> employeeIds) {
        if (CollUtil.isEmpty(employeeIds)) {
            return;
        }
        updatePlanExcludedEmployeeIds(planId, employeeIds, true);
    }

    // TODO @AI：一次性，就不要抽小方法；
    private void removeExcludedAssessments(Long planId, List<Long> employeeIds) {
        if (CollUtil.isEmpty(employeeIds)) {
            return;
        }
        updatePlanExcludedEmployeeIds(planId, employeeIds, false);
    }

    // TODO @AI：方法注释；
    private void updatePlanExcludedEmployeeIds(Long planId, List<Long> employeeIds, boolean add) {
        HrmPerformancePlanDO plan = validatePlanExists(planId);
        List<Scope> scopes = new java.util.ArrayList<>(plan.getScopes());
        Scope exclusionScope = null;
        for (Scope scope : scopes) {
            if (Objects.equals(scope.getType(), HrmPerformancePlanScopeTypeEnum.EXCLUDED_EMPLOYEE.getType())) {
                exclusionScope = scope;
                break;
            }
        }
        Set<Long> excludedEmployeeIds = new LinkedHashSet<>();
        if (exclusionScope != null && CollUtil.isNotEmpty(exclusionScope.getEmployeeIds())) {
            excludedEmployeeIds.addAll(exclusionScope.getEmployeeIds());
        }
        if (add) {
            excludedEmployeeIds.addAll(employeeIds);
        } else {
            // TODO @AI：需要改下么？
            excludedEmployeeIds.removeAll(employeeIds);
        }
        if (exclusionScope == null) {
            if (CollUtil.isEmpty(excludedEmployeeIds)) {
                return;
            }
            exclusionScope = new Scope();
            exclusionScope.setType(HrmPerformancePlanScopeTypeEnum.EXCLUDED_EMPLOYEE.getType());
            scopes.add(exclusionScope);
        }
        exclusionScope.setEmployeeIds(new java.util.ArrayList<>(excludedEmployeeIds));
        if (CollUtil.isEmpty(excludedEmployeeIds)) {
            scopes.remove(exclusionScope);
        }
        planMapper.updateById(new HrmPerformancePlanDO().setId(planId).setScopes(scopes));
    }

    // TODO @AI：方法注释
    private String buildReviewName(ReviewStage stage) {
        HandlerStage rater = stage.getRater();
        if (Objects.equals(rater.getType(), HrmPerformanceRaterTypeEnum.SELF.getType())) {
            return "员工自评";
        }
        if (Objects.equals(rater.getType(), HrmPerformanceRaterTypeEnum.SUPERIOR.getType())) {
            return Objects.equals(rater.getLevel(), 1)
                    ? "直属上级评分" : "第" + rater.getLevel() + "级上级评分";
        }
        if (Objects.equals(rater.getType(), HrmPerformanceRaterTypeEnum.DEPT_LEADER.getType())) {
            return Objects.equals(rater.getLevel(), 1)
                    ? "直属部门负责人评分" : "第" + rater.getLevel() + "级部门负责人评分";
        }
        HrmEmployeeDO employee = employeeService.getEmployee(rater.getEmployeeId());
        return employee == null ? "指定员工评分" : employee.getName() + "评分";
    }

    // TODO @AI：方法注释、代码内注释
    private void initializeAssessmentStages(HrmPerformancePlanDO plan,
                                            HrmPerformanceAssessmentDO assessment,
                                            List<ReviewStage> planReviewStages) {
        if (CollUtil.isNotEmpty(assessmentStageMapper.selectListByAssessmentId(assessment.getId()))) {
            return;
        }
        HrmEmployeeDO employee = selectEmployee(assessment.getEmployeeId());
        if (employee == null) {
            throw exception(EMPLOYEE_NOT_EXISTS);
        }
        int sort = 1;
        // TODO @AI：是不是抽到 assessmentservice 里更合理？
        if (Objects.equals(plan.getQuotaSettingType(), HrmPerformanceQuotaSettingTypeEnum.EMPLOYEE.getType())) {
            assessmentStageMapper.insert(buildAssessmentStage(assessment.getId(),
                    HrmPerformanceStageTypeEnum.FILL_QUOTA.getType(), "员工填写",
                    employee.getId(), employee.getUserId(), sort++));
        }
        if (Boolean.TRUE.equals(plan.getTargetConfirmation())) {
            ResolvedReviewer handler = resolveReviewer(employee, plan.getTargetConfirmationStage());
            if (handler == null || handler.userId() == null) {
                throw exception(PERFORMANCE_TARGET_CONFIRM_CONFIG_INVALID);
            }
            assessmentStageMapper.insert(buildAssessmentStage(assessment.getId(),
                    HrmPerformanceStageTypeEnum.TARGET_CONFIRM.getType(), "目标确认",
                    handler.employeeId(), handler.userId(), sort++));
        }

        List<HrmPerformanceAssessmentStageDO> reviewStages = new java.util.ArrayList<>();
        BigDecimal carriedWeight = BigDecimal.ZERO;
        for (ReviewStage planStage : planReviewStages) {
            ResolvedReviewer reviewer = resolveReviewer(employee, planStage.getRater());
            if (reviewer == null || reviewer.userId() == null) {
                if (reviewStages.isEmpty()) {
                    carriedWeight = carriedWeight.add(planStage.getWeight());
                } else {
                    HrmPerformanceAssessmentStageDO lastStage = CollUtil.getLast(reviewStages);
                    lastStage.setWeight(lastStage.getWeight().add(planStage.getWeight()));
                }
                continue;
            }
            HrmPerformanceAssessmentStageDO assessmentStage = BeanUtils.toBean(planStage,
                    HrmPerformanceAssessmentStageDO.class);
            assessmentStage.setId(null).setAssessmentId(assessment.getId());
            assessmentStage.setName(StringUtils.hasText(planStage.getName())
                    ? planStage.getName() : buildReviewName(planStage));
            assessmentStage.setRaterType(planStage.getRater().getType());
            assessmentStage.setType(Objects.equals(planStage.getRater().getType(),
                    HrmPerformanceRaterTypeEnum.SELF.getType())
                    ? HrmPerformanceStageTypeEnum.SELF_SCORE.getType()
                    : HrmPerformanceStageTypeEnum.OTHER_SCORE.getType());
            assessmentStage.setHandlerEmployeeId(reviewer.employeeId())
                    .setHandlerUserId(reviewer.userId());
            assessmentStage.setWeight(planStage.getWeight().add(carriedWeight))
                    .setStatus(HrmPerformanceAssessmentStageStatusEnum.NOT_PROCESSED.getStatus());
            carriedWeight = BigDecimal.ZERO;
            reviewStages.add(assessmentStage);
        }
        if (reviewStages.isEmpty()) {
            throw exception(PERFORMANCE_REVIEW_STAGE_CONFIG_INVALID);
        }
        if (carriedWeight.signum() > 0) {
            HrmPerformanceAssessmentStageDO lastStage = CollUtil.getLast(reviewStages);
            lastStage.setWeight(lastStage.getWeight().add(carriedWeight));
        }
        for (HrmPerformanceAssessmentStageDO stage : reviewStages) {
            stage.setSort(sort++);
            assessmentStageMapper.insert(stage);
        }

        if (Boolean.TRUE.equals(plan.getResultAudit())) {
            sort = initializeHandlerStages(plan.getResultAuditStages(), assessment, employee,
                    HrmPerformanceStageTypeEnum.RESULT_AUDIT.getType(), "结果审核", sort);
        }
        if (Boolean.TRUE.equals(plan.getResultConfirmation())) {
            assessmentStageMapper.insert(buildAssessmentStage(assessment.getId(),
                    HrmPerformanceStageTypeEnum.RESULT_CONFIRM.getType(), "结果确认",
                    employee.getId(), employee.getUserId(), sort++));
            sort = initializeHandlerStages(plan.getAppealStages(), assessment, employee,
                    HrmPerformanceStageTypeEnum.APPEAL_CONFIRM.getType(), "申诉确认", sort);
        }
        assessmentStageMapper.insert(buildAssessmentStage(assessment.getId(),
                HrmPerformanceStageTypeEnum.END.getType(), "结束", null, null, sort));
    }

    private int initializeHandlerStages(List<HandlerStage> handlerStages,
                                        HrmPerformanceAssessmentDO assessment,
                                        HrmEmployeeDO employee, Integer stageType,
                                        String stageName, int beginSort) {
        if (CollUtil.isEmpty(handlerStages)) {
            throw exception(PERFORMANCE_PROCESS_CONFIG_INVALID);
        }
        int sort = beginSort;
        for (int i = 0; i < handlerStages.size(); i++) {
            HandlerStage handlerStage = handlerStages.get(i);
            ResolvedReviewer handler = resolveReviewer(employee, handlerStage);
            if (handler == null || handler.userId() == null) {
                throw exception(PERFORMANCE_PROCESS_CONFIG_INVALID);
            }
            String name = handlerStages.size() == 1 ? stageName
                    : stageName + "（第" + (i + 1) + "级）";
            assessmentStageMapper.insert(buildAssessmentStage(assessment.getId(), stageType, name,
                    handler.employeeId(), handler.userId(), sort++));
        }
        return sort;
    }

    // TODO @AI：链式调用，直接 new 返回就行把？
    private HrmPerformanceAssessmentStageDO buildAssessmentStage(
            Long assessmentId, Integer type, String name,
            Long handlerEmployeeId, Long handlerUserId, Integer sort) {
        HrmPerformanceAssessmentStageDO stage = new HrmPerformanceAssessmentStageDO();
        stage.setAssessmentId(assessmentId).setType(type).setName(name);
        stage.setHandlerEmployeeId(handlerEmployeeId).setHandlerUserId(handlerUserId);
        stage.setSort(sort).setStatus(HrmPerformanceAssessmentStageStatusEnum.NOT_PROCESSED.getStatus());
        return stage;
    }

    private ResolvedReviewer resolveReviewer(HrmEmployeeDO employee, HandlerStage handlerStage) {
        return resolveReviewer(employee, handlerStage.getType(), handlerStage.getLevel(),
                handlerStage.getEmployeeId());
    }

    // TODO @AI：直接使用 HrmEmployeeDO 是不是可以简化 VO；或者直接使用 HrmEmployeeDO 只是字段没这么全；
    // TODO @AI：代码注释；方法内注释；
    private ResolvedReviewer resolveReviewer(HrmEmployeeDO employee, Integer raterType, Integer raterLevel,
                                             Long raterEmployeeId) {
        if (Objects.equals(raterType, HrmPerformanceRaterTypeEnum.SELF.getType())) {
            return new ResolvedReviewer(employee.getId(), employee.getUserId());
        }
        if (Objects.equals(raterType, HrmPerformanceRaterTypeEnum.SPECIFIED.getType())) {
            HrmEmployeeDO reviewer = selectEmployee(raterEmployeeId);
            return reviewer == null ? null : new ResolvedReviewer(reviewer.getId(), reviewer.getUserId());
        }
        if (Objects.equals(raterType, HrmPerformanceRaterTypeEnum.SUPERIOR.getType())) {
            HrmEmployeeDO reviewer = employee;
            for (int level = 0; level < nvl(raterLevel, 1); level++) {
                reviewer = reviewer.getLeaderEmployeeId() == null ? null
                        : selectEmployee(reviewer.getLeaderEmployeeId());
                if (reviewer == null) {
                    return null;
                }
            }
            return new ResolvedReviewer(reviewer.getId(), reviewer.getUserId());
        }
        if (Objects.equals(raterType, HrmPerformanceRaterTypeEnum.DEPT_LEADER.getType())) {
            Long deptId = employee.getDeptId();
            DeptRespDTO dept = null;
            for (int level = 0; level < nvl(raterLevel, 1); level++) {
                dept = deptId == null ? null : deptApi.getDept(deptId);
                if (dept == null) {
                    return null;
                }
                deptId = dept.getParentId();
            }
            if (dept.getLeaderUserId() == null) {
                return null;
            }
            Long leaderUserId = dept.getLeaderUserId();
            HrmEmployeeDO reviewer = employeeService.getEmployeeByUserId(leaderUserId);
            return new ResolvedReviewer(reviewer == null ? null : reviewer.getId(), leaderUserId);
        }
        return null;
    }

    // TODO @AI：方法注释；方法内注释；
    private HrmPerformanceAssessmentStageDO activateFirstReviewStage(
            HrmPerformanceAssessmentDO assessment) {
        List<HrmPerformanceAssessmentStageDO> stages = assessmentStageMapper
                .selectListByAssessmentIdAndTypes(assessment.getId(), Arrays.asList(
                        HrmPerformanceStageTypeEnum.SELF_SCORE.getType(),
                        HrmPerformanceStageTypeEnum.OTHER_SCORE.getType()));
        HrmPerformanceAssessmentStageDO stage = stages.stream()
                .filter(item -> Objects.equals(item.getStatus(), HrmPerformanceAssessmentStageStatusEnum.PENDING.getStatus()))
                .findFirst()
                .orElseGet(() -> stages.stream()
                        .filter(item -> Objects.equals(item.getStatus(), HrmPerformanceAssessmentStageStatusEnum.NOT_PROCESSED.getStatus()))
                        .findFirst().orElseThrow(() -> exception(PERFORMANCE_REVIEW_STAGE_NOT_EXISTS)));
        if (Objects.equals(stage.getStatus(), HrmPerformanceAssessmentStageStatusEnum.NOT_PROCESSED.getStatus())) {
            stage.setStatus(HrmPerformanceAssessmentStageStatusEnum.PENDING.getStatus());
            assessmentStageMapper.updateById(stage);
        }
        assessment.setStageSort(stage.getSort());
        assessment.setStageType(stage.getType());
        return stage;
    }

    // TODO @AI：方法注释；方法内注释；
    // TODO @AI：感觉抽一些到 assesmentservice 里；
    private HrmPerformanceAssessmentStageDO activateStage(
            HrmPerformanceAssessmentDO assessment, Integer type) {
        HrmPerformanceAssessmentStageDO stage = assessmentStageMapper
                .selectListByAssessmentIdAndType(assessment.getId(), type).stream()
                .filter(item -> Objects.equals(item.getStatus(),
                        HrmPerformanceAssessmentStageStatusEnum.NOT_PROCESSED.getStatus())
                        || Objects.equals(item.getStatus(),
                        HrmPerformanceAssessmentStageStatusEnum.REJECTED.getStatus()))
                .findFirst().orElseThrow(() -> exception(PERFORMANCE_STAGE_ACTION_INVALID));
        stage.setStatus(HrmPerformanceAssessmentStageStatusEnum.PENDING.getStatus())
                .setComment(null).setRejectReason(null).setSubmitTime(null);
        assessmentStageMapper.updateById(stage);
        return stage;
    }

    // TODO @AI：感觉抽一些到 assesmentservice 里；
    private void deleteAssessmentProcessData(Long assessmentId) {
        List<Long> stageIds = assessmentStageMapper.selectListByAssessmentId(assessmentId).stream()
                .map(HrmPerformanceAssessmentStageDO::getId)
                .collect(Collectors.toList());
        if (CollUtil.isNotEmpty(stageIds)) {
            assessmentQuotaScoreMapper.deleteByAssessmentStageIds(stageIds);
        }
        assessmentStageMapper.deleteByAssessmentId(assessmentId);
        assessmentAppealRecordMapper.deleteByAssessmentId(assessmentId);
    }

    // TODO @AI：感觉抽一些到 assesmentservice 里；
    private void deleteAssessmentProcessData(Collection<Long> assessmentIds) {
        if (CollUtil.isEmpty(assessmentIds)) {
            return;
        }
        List<Long> stageIds = assessmentStageMapper.selectListByAssessmentIds(assessmentIds).stream()
                .map(HrmPerformanceAssessmentStageDO::getId)
                .collect(Collectors.toList());
        if (CollUtil.isNotEmpty(stageIds)) {
            assessmentQuotaScoreMapper.deleteByAssessmentStageIds(stageIds);
        }
        assessmentStageMapper.deleteByAssessmentIds(assessmentIds);
        assessmentAppealRecordMapper.deleteByAssessmentIds(assessmentIds);
    }

    // TODO @AI：为什么需要 userid？
    // TODO @AI：lombok 简化？
    private static final class ResolvedReviewer {

        private final Long employeeId;
        private final Long userId;

        private ResolvedReviewer(Long employeeId, Long userId) {
            this.employeeId = employeeId;
            this.userId = userId;
        }

        private Long employeeId() {
            return employeeId;
        }

        private Long userId() {
            return userId;
        }

    }

    // TODO @AI：应该传入 plan？甚至这个方法抽到 assessmentService 里去？
    private void addAssessments(Long planId, List<Long> employeeIds) {
        if (CollUtil.isEmpty(employeeIds)) {
            return;
        }
        // TODO @AI：这里就不用校验存在了把。。。
        HrmPerformancePlanDO plan = validatePlanExists(planId);
        for (Long employeeId : employeeIds) {
            // TODO @AI：批量查询；
            if (assessmentMapper.selectByPlanIdAndEmployeeId(planId, employeeId) != null) {
                continue;
            }
            // TODO @AI：链式调用；
            HrmPerformanceAssessmentDO assessment = new HrmPerformanceAssessmentDO();
            assessment.setPlanId(planId);
            assessment.setEmployeeId(employeeId);
            assessment.setStatus(nvl(plan.getStatus(), HrmPerformancePlanStatusEnum.NOT_STARTED.getStatus()));
            assessment.setProcessStatus(HrmPerformanceAssessmentProcessStatusEnum.PROCESSING.getStatus());
            assessment.setStageType(nvl(plan.getStageType(), HrmPerformanceStageTypeEnum.NOT_STARTED.getType()));
            assessment.setStageSort(0);
            assessment.setScore(BigDecimal.ZERO);
            assessment.setCoefficient(BigDecimal.ONE);
            assessment.setAppealStatus(HrmPerformanceAppealStatusEnum.NONE.getStatus());
            assessmentMapper.insert(assessment);
            if (Objects.equals(plan.getStatus(), HrmPerformancePlanStatusEnum.RUNNING.getStatus())) {
                assessmentQuotaService.ensureAssessmentQuotaList(plan, assessment);
            }
        }
    }

    // TODO @AI：感觉抽一些到 assesmentservice 里；
    private void syncAssessments(Long planId, List<Long> employeeIds) {
        Set<Long> addedEmployeeIds = new LinkedHashSet<>();
        if (CollUtil.isNotEmpty(employeeIds)) {
            addedEmployeeIds.addAll(employeeIds);
        }
        for (HrmPerformanceAssessmentDO assessment : assessmentMapper.selectListByPlanId(planId)) {
            if (addedEmployeeIds.remove(assessment.getEmployeeId())) {
                continue;
            }
            deleteAssessment(assessment);
        }
        addAssessments(planId, new java.util.ArrayList<>(addedEmployeeIds));
    }

    // TODO @AI：感觉抽一些到 assesmentservice 里；
    private void deleteAssessment(HrmPerformanceAssessmentDO assessment) {
        deleteAssessmentProcessData(assessment.getId());
        assessmentQuotaMapper.deleteByAssessmentId(assessment.getId());
        assessmentDimensionMapper.deleteByAssessmentId(assessment.getId());
        assessmentMapper.deleteById(assessment.getId());
    }

    // TODO @AI：感觉抽一些到 assesmentservice 里；
    private void deleteAssessments(Long planId) {
        List<HrmPerformanceAssessmentDO> assessments = assessmentMapper.selectListByPlanId(planId);
        if (CollUtil.isEmpty(assessments)) {
            return;
        }
        List<Long> assessmentIds = assessments.stream()
                .map(HrmPerformanceAssessmentDO::getId)
                .collect(Collectors.toList());
        deleteAssessmentProcessData(assessmentIds);
        assessmentQuotaMapper.deleteByAssessmentIds(assessmentIds);
        assessmentDimensionMapper.deleteByAssessmentIds(assessmentIds);
        assessmentMapper.deleteByIds(assessmentIds);
    }

    private void deletePlanData(Long planId) {
        deleteAssessments(planId);
        planMapper.deleteById(planId);
    }

    private boolean isScoringReady(HrmPerformancePlanDO plan,
                                   List<HrmPerformanceAssessmentDO> assessments) {
        // TODO AI：CollUtil.anyMatch()
        return Objects.equals(plan.getStatus(), HrmPerformancePlanStatusEnum.RUNNING.getStatus()) && !assessments.isEmpty()
                && assessments.stream().allMatch(assessment -> Objects.equals(assessment.getStageType(),
                HrmPerformanceStageTypeEnum.EXECUTING.getType()));
    }

    private boolean isInterviewReady(HrmPerformancePlanDO plan,
                                     List<HrmPerformanceAssessmentDO> assessments) {
        // TODO @AI：notequals；
        if (!Objects.equals(plan.getStatus(), HrmPerformancePlanStatusEnum.RUNNING.getStatus())
                || CollUtil.isEmpty(assessments)) {
            return false;
        }
        // TODO @AI：faluse 不要取反
        if (!Boolean.TRUE.equals(plan.getResultConfirmation())) {
            return Objects.equals(plan.getOperationType(),
                    HrmPerformancePlanOperationTypeEnum.START_INTERVIEW.getType())
                    && assessments.stream().allMatch(assessment -> Objects.equals(
                    assessment.getStageType(), HrmPerformanceStageTypeEnum.END.getType()));
        }
        // TODO @AI：减少取反；
        if (!assessments.stream().allMatch(assessment -> Objects.equals(
                assessment.getStageType(), HrmPerformanceStageTypeEnum.RESULT_CONFIRM.getType())
                && (!Boolean.TRUE.equals(plan.getResultAudit()) || Objects.equals(
                assessment.getResultAuditStatus(), HrmPerformanceResultAuditStatusEnum.PASS.getStatus())))) {
            return false;
        }
        // TODO @AI：CollectionUtils convertset；
        Set<Long> assessmentIds = assessments.stream().map(HrmPerformanceAssessmentDO::getId)
                .collect(Collectors.toSet());
        // TODO @AI：先查询？然后在 filter？（不要混在一行）；
        Set<Long> waitingAssessmentIds = assessmentStageMapper.selectListByAssessmentIds(assessmentIds).stream()
                .filter(stage -> Objects.equals(stage.getType(), HrmPerformanceStageTypeEnum.RESULT_CONFIRM.getType())
                        && Objects.equals(stage.getStatus(),
                        HrmPerformanceAssessmentStageStatusEnum.NOT_PROCESSED.getStatus()))
                .map(HrmPerformanceAssessmentStageDO::getAssessmentId).collect(Collectors.toSet());
        return waitingAssessmentIds.containsAll(assessmentIds);
    }

    // TODO @AI：方法注释；
    private boolean isArchiveReady(HrmPerformancePlanDO plan,
                                   List<HrmPerformanceAssessmentDO> assessments) {
        return Objects.equals(plan.getStatus(), HrmPerformancePlanStatusEnum.RUNNING.getStatus()) && !assessments.isEmpty()
                && Objects.equals(plan.getOperationType(), HrmPerformancePlanOperationTypeEnum.ARCHIVE.getType())
                && assessments.stream().allMatch(assessment -> Objects.equals(assessment.getStageType(),
                HrmPerformanceStageTypeEnum.END.getType()));
    }

    // TODO @AI：getEmployee 改成为空，直接返回 null；这样这里简化掉；
    private HrmEmployeeDO selectEmployee(Long employeeId) {
        return employeeId == null ? null : employeeService.getEmployee(employeeId);
    }

    private HrmPerformancePlanProgress buildPlanProgress(HrmPerformancePlanDO plan) {
        List<HrmPerformanceAssessmentDO> assessments = assessmentMapper.selectListByPlanId(plan.getId());
        HrmPerformancePlanProgress progress = new HrmPerformancePlanProgress();
        progress.setEmployeeCount(assessments.size());
        // TODO @AI：项目里，有方便的 countmap 方法么？如果没有，是不是封装一个
        progress.setFinishedCount((int) assessments.stream()
                .filter(assessment -> Objects.equals(assessment.getProcessStatus(),
                        HrmPerformanceAssessmentProcessStatusEnum.FINISHED.getStatus())).count());
        // TODO @AI：项目里，有方便的 countmap 方法么？如果没有，是不是封装一个
        progress.setStageCountMap(assessments.stream()
                .filter(assessment -> assessment.getStageType() != null)
                .collect(Collectors.groupingBy(HrmPerformanceAssessmentDO::getStageType,
                        LinkedHashMap::new, Collectors.counting())));
        progress.setScoringReady(isScoringReady(plan, assessments));
        progress.setInterviewReady(isInterviewReady(plan, assessments));
        progress.setArchiveReady(isArchiveReady(plan, assessments));
        return progress;
    }

    // TODO @AI：是不是不用做这些。不用 trim；简化为先；相信前端；
    private HrmPerformanceAssessmentTemplateDO.AssessmentConfig buildAssessmentConfig(
            HrmPerformanceAssessmentTemplateDO template,
            HrmPerformanceAssessmentTemplateDO.AssessmentConfig sourceConfig) {
        HrmPerformanceAssessmentTemplateDO.AssessmentConfig config = BeanUtils.toBean(sourceConfig,
                HrmPerformanceAssessmentTemplateDO.AssessmentConfig.class);
        config.setName(template.getName());
        // TODO @AI：convertList；
        config.setDimensions(sourceConfig.getDimensions().stream().map(source -> {
            HrmPerformanceAssessmentTemplateDO.Dimension dimension = BeanUtils.toBean(source,
                    HrmPerformanceAssessmentTemplateDO.Dimension.class);
            dimension.setQuotas(BeanUtils.toBean(source.getQuotas(),
                    HrmPerformanceAssessmentTemplateDO.Quota.class));
            dimension.setName(dimension.getName().trim());
            for (HrmPerformanceAssessmentTemplateDO.Quota quota : dimension.getQuotas()) {
                quota.setName(quota.getName().trim());
            }
            return dimension;
        }).collect(Collectors.toList()));
        return config;
    }

    // TODO @AI：是不是不用做这些。不用 trim；简化为先；相信前端；
    private ResultConfig buildResultConfig(HrmPerformanceResultTemplateDO template, ResultConfig sourceConfig) {
        ResultConfig resultConfig = BeanUtils.toBean(sourceConfig, ResultConfig.class);
        resultConfig.setName(template.getName());
        resultConfig.setLevels(BeanUtils.toBean(sourceConfig.getLevels(), Level.class));
        for (Level level : resultConfig.getLevels()) {
            level.setName(level.getName().trim());
        }
        return resultConfig;
    }

    // TODO @AI：References 具体的 employeeId、deptId 更清晰点；
    private void validatePlanReferences(HrmPerformancePlanSaveReqVO reqVO) {
        // TODO @AI：注释
        Set<Long> employeeIds = new LinkedHashSet<>();
        Set<Long> deptIds = new LinkedHashSet<>();
        for (Scope scope : reqVO.getScopes()) {
            if (ObjUtil.notEqual(scope.getType(), HrmPerformancePlanScopeTypeEnum.EMPLOYEE_DEPT.getType())) {
                continue;
            }
            // TODO @AI：CollUtil.addAll() 是不是可以简化噢？
            if (CollUtil.isNotEmpty(scope.getEmployeeIds())) {
                employeeIds.addAll(scope.getEmployeeIds());
            }
            // TODO @AI：CollUtil.addAll() 是不是可以简化噢？
            if (CollUtil.isNotEmpty(scope.getDeptIds())) {
                deptIds.addAll(scope.getDeptIds());
            }
        }
        for (ReviewStage reviewStage : reqVO.getReviewStages()) {
            addSpecifiedEmployeeId(employeeIds, reviewStage.getRater());
        }
        if (Boolean.TRUE.equals(reqVO.getTargetConfirmation())) {
            addSpecifiedEmployeeId(employeeIds, reqVO.getTargetConfirmationStage());
        }
        if (Boolean.TRUE.equals(reqVO.getResultAudit())) {
            reqVO.getResultAuditStages().forEach(stage -> addSpecifiedEmployeeId(employeeIds, stage));
        }
        if (Boolean.TRUE.equals(reqVO.getResultConfirmation())) {
            reqVO.getAppealStages().forEach(stage -> addSpecifiedEmployeeId(employeeIds, stage));
        }
        // TODO @AI：注释
        if (CollUtil.isNotEmpty(employeeIds)) {
            employeeService.validateEmployeeListExists(employeeIds);
        }
        if (CollUtil.isNotEmpty(deptIds)) {
            deptApi.validateDeptList(deptIds);
        }
    }

    private void addSpecifiedEmployeeId(Set<Long> employeeIds, HandlerStage stage) {
        if (Objects.equals(stage.getType(), HrmPerformanceRaterTypeEnum.SPECIFIED.getType())) {
            employeeIds.add(stage.getEmployeeId());
        }
    }

    private HrmPerformancePlanDO validatePlanExists(Long id) {
        HrmPerformancePlanDO plan = planMapper.selectById(id);
        if (plan == null) {
            throw exception(PERFORMANCE_PLAN_NOT_EXISTS);
        }
        return plan;
    }

    private void validatePlanEditable(HrmPerformancePlanDO plan) {
        // TODO @AI：notequals 简化下； ObjectUtils.notEqualsAny()
        if (!Objects.equals(plan.getStatus(), HrmPerformancePlanStatusEnum.DRAFT.getStatus())
                && !Objects.equals(plan.getStatus(), HrmPerformancePlanStatusEnum.NOT_STARTED.getStatus())) {
            throw exception(PERFORMANCE_PLAN_STARTED_CANNOT_MODIFY);
        }
    }

    private void validatePlanDeletable(HrmPerformancePlanDO plan) {
        // TODO @AI：notequals 简化下； ObjectUtils.notEqualsAny()
        if (!Objects.equals(plan.getStatus(), HrmPerformancePlanStatusEnum.DRAFT.getStatus())
                && !Objects.equals(plan.getStatus(), HrmPerformancePlanStatusEnum.NOT_STARTED.getStatus())
                && !Objects.equals(plan.getStatus(), HrmPerformancePlanStatusEnum.ARCHIVED.getStatus())) {
            throw exception(PERFORMANCE_PLAN_STATUS_NOT_ALLOW_DELETE);
        }
    }

    @SuppressWarnings("UnusedReturnValue")
    private HrmPerformancePlanDO validatePlanRunning(HrmPerformancePlanDO plan) {
        // TODO @AI：notequals 简化下；
        if (!Objects.equals(plan.getStatus(), HrmPerformancePlanStatusEnum.RUNNING.getStatus())) {
            throw exception(PERFORMANCE_STAGE_ACTION_INVALID);
        }
        return plan;
    }

    private void validateNameUnique(Long id, String name) {
        HrmPerformancePlanDO plan = planMapper.selectByName(name);
        // TODO @AI：notequals 简化下；
        if (plan != null && !Objects.equals(plan.getId(), id)) {
            throw exception(PERFORMANCE_PLAN_NAME_DUPLICATE);
        }
    }

    // TODO @AI：看看怎么去掉这个方法；本身有 defaultNull 之类的方法；
    private static <T> T nvl(T value, T defaultValue) {
        return value == null ? defaultValue : value;
    }

}
