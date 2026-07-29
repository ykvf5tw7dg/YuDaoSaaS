package cn.iocoder.yudao.module.hrm.service.performance;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.ObjUtil;
import cn.iocoder.yudao.framework.common.util.object.BeanUtils;
import cn.iocoder.yudao.module.hrm.controller.admin.performance.vo.assessment.HrmPerformanceAssessmentProcessRecordRespVO;
import cn.iocoder.yudao.module.hrm.controller.admin.portal.vo.performance.HrmPortalPerformanceAppealReqVO;
import cn.iocoder.yudao.module.hrm.controller.admin.portal.vo.performance.HrmPortalPerformanceConfirmReqVO;
import cn.iocoder.yudao.module.hrm.controller.admin.portal.vo.performance.HrmPortalPerformanceHandleStageReqVO;
import cn.iocoder.yudao.module.hrm.controller.admin.portal.vo.performance.HrmPortalPerformanceProcessRespVO;
import cn.iocoder.yudao.module.hrm.dal.dataobject.employee.HrmEmployeeDO;
import cn.iocoder.yudao.module.hrm.dal.dataobject.performance.HrmPerformanceAssessmentAppealRecordDO;
import cn.iocoder.yudao.module.hrm.dal.dataobject.performance.HrmPerformanceAssessmentDO;
import cn.iocoder.yudao.module.hrm.dal.dataobject.performance.HrmPerformanceAssessmentStageDO;
import cn.iocoder.yudao.module.hrm.dal.dataobject.performance.HrmPerformancePlanDO;
import cn.iocoder.yudao.module.hrm.dal.dataobject.performance.HrmPerformancePlanDO.HandlerStage;
import cn.iocoder.yudao.module.hrm.dal.dataobject.performance.HrmPerformancePlanDO.ReviewStage;
import cn.iocoder.yudao.module.hrm.dal.mysql.performance.HrmPerformanceAssessmentAppealRecordMapper;
import cn.iocoder.yudao.module.hrm.dal.mysql.performance.HrmPerformanceAssessmentMapper;
import cn.iocoder.yudao.module.hrm.dal.mysql.performance.HrmPerformanceAssessmentQuotaMapper;
import cn.iocoder.yudao.module.hrm.dal.mysql.performance.HrmPerformanceAssessmentQuotaScoreMapper;
import cn.iocoder.yudao.module.hrm.dal.mysql.performance.HrmPerformanceAssessmentStageMapper;
import cn.iocoder.yudao.module.hrm.enums.performance.HrmPerformanceAppealStatusEnum;
import cn.iocoder.yudao.module.hrm.enums.performance.HrmPerformanceAppealRecordStatusEnum;
import cn.iocoder.yudao.module.hrm.enums.performance.HrmPerformanceAppealTimeoutActionEnum;
import cn.iocoder.yudao.module.hrm.enums.performance.HrmPerformanceAssessmentProcessStatusEnum;
import cn.iocoder.yudao.module.hrm.enums.performance.HrmPerformanceAssessmentStageStatusEnum;
import cn.iocoder.yudao.module.hrm.enums.performance.HrmPerformanceConfirmationResultEnum;
import cn.iocoder.yudao.module.hrm.enums.performance.HrmPerformancePlanOperationTypeEnum;
import cn.iocoder.yudao.module.hrm.enums.performance.HrmPerformancePlanStatusEnum;
import cn.iocoder.yudao.module.hrm.enums.performance.HrmPerformanceQuotaSettingTypeEnum;
import cn.iocoder.yudao.module.hrm.enums.performance.HrmPerformanceRaterTypeEnum;
import cn.iocoder.yudao.module.hrm.enums.performance.HrmPerformanceResultAuditStatusEnum;
import cn.iocoder.yudao.module.hrm.enums.performance.HrmPerformanceStageTypeEnum;
import cn.iocoder.yudao.module.hrm.service.employee.HrmEmployeeService;
import cn.iocoder.yudao.module.system.api.dept.DeptApi;
import cn.iocoder.yudao.module.system.api.dept.dto.DeptRespDTO;
import com.mzt.logapi.starter.annotation.LogRecord;
import jakarta.annotation.Resource;
import lombok.AllArgsConstructor;
import lombok.Getter;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.StringUtils;
import org.springframework.validation.annotation.Validated;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;

import static cn.iocoder.yudao.framework.common.exception.util.ServiceExceptionUtil.exception;
import static cn.iocoder.yudao.framework.common.util.collection.CollectionUtils.convertList;
import static cn.iocoder.yudao.framework.common.util.collection.CollectionUtils.convertSet;
import static cn.iocoder.yudao.framework.common.util.collection.CollectionUtils.filterList;
import static cn.iocoder.yudao.module.hrm.enums.ErrorCodeConstants.EMPLOYEE_NOT_EXISTS;
import static cn.iocoder.yudao.module.hrm.enums.ErrorCodeConstants.PERFORMANCE_ASSESSMENT_NOT_EXISTS;
import static cn.iocoder.yudao.module.hrm.enums.ErrorCodeConstants.PERFORMANCE_DATA_ILLEGAL;
import static cn.iocoder.yudao.module.hrm.enums.ErrorCodeConstants.PERFORMANCE_PROCESS_CONFIG_INVALID;
import static cn.iocoder.yudao.module.hrm.enums.ErrorCodeConstants.PERFORMANCE_PROCESS_RUNNING_CANNOT_MODIFY;
import static cn.iocoder.yudao.module.hrm.enums.ErrorCodeConstants.PERFORMANCE_REVIEW_STAGE_CONFIG_INVALID;
import static cn.iocoder.yudao.module.hrm.enums.ErrorCodeConstants.PERFORMANCE_REVIEW_STAGE_NOT_EXISTS;
import static cn.iocoder.yudao.module.hrm.enums.ErrorCodeConstants.PERFORMANCE_STAGE_ACTION_INVALID;
import static cn.iocoder.yudao.module.hrm.enums.ErrorCodeConstants.PERFORMANCE_STAGE_NO_PERMISSION;
import static cn.iocoder.yudao.module.hrm.enums.ErrorCodeConstants.PERFORMANCE_TARGET_CONFIRM_CONFIG_INVALID;
import static cn.iocoder.yudao.module.hrm.enums.ErrorCodeConstants.PERFORMANCE_TARGET_CONFIRM_NO_PERMISSION;
import static cn.iocoder.yudao.module.hrm.enums.LogRecordConstants.HRM_PERFORMANCE_APPEAL_SUB_TYPE;
import static cn.iocoder.yudao.module.hrm.enums.LogRecordConstants.HRM_PERFORMANCE_APPEAL_SUCCESS;
import static cn.iocoder.yudao.module.hrm.enums.LogRecordConstants.HRM_PERFORMANCE_CONFIRM_RESULT_SUB_TYPE;
import static cn.iocoder.yudao.module.hrm.enums.LogRecordConstants.HRM_PERFORMANCE_CONFIRM_RESULT_SUCCESS;
import static cn.iocoder.yudao.module.hrm.enums.LogRecordConstants.HRM_PERFORMANCE_CONFIRM_TARGET_SUB_TYPE;
import static cn.iocoder.yudao.module.hrm.enums.LogRecordConstants.HRM_PERFORMANCE_CONFIRM_TARGET_SUCCESS;
import static cn.iocoder.yudao.module.hrm.enums.LogRecordConstants.HRM_PERFORMANCE_TYPE;
import static cn.iocoder.yudao.module.hrm.enums.performance.HrmPerformanceStageTypeEnum.REVIEW_TYPES;

/**
 * HRM 绩效流程 Service 实现类
 *
 * @author 芋道源码
 */
@Service
@Validated
public class HrmPerformanceAssessmentProcessServiceImpl
        implements HrmPerformanceAssessmentProcessService {

    private static final String PROCESS_RECORD_SOURCE_BUSINESS = "BUSINESS";
    private static final String PROCESS_RECORD_SOURCE_STAGE = "STAGE";

    @Resource
    private HrmPerformanceAssessmentMapper assessmentMapper;
    @Resource
    private HrmPerformanceAssessmentQuotaMapper assessmentQuotaMapper;
    @Resource
    private HrmPerformanceAssessmentStageMapper assessmentStageMapper;
    @Resource
    private HrmPerformanceAssessmentQuotaScoreMapper assessmentQuotaScoreMapper;
    @Resource
    private HrmPerformanceAssessmentAppealRecordMapper assessmentAppealRecordMapper;

    @Resource
    private HrmEmployeeService employeeService;
    @Resource
    private HrmPerformancePlanService planService;

    @Resource
    private DeptApi deptApi;

    @Override
    public HrmPerformanceAssessmentDO getAssessmentForProcess(Long id) {
        // TODO @AI：get 的时候，不应该去校验哈。
        return validateAssessmentExists(id);
    }

    // ==================== 阶段管理 ====================

    @Override
    public void initializeAssessmentStages(
            HrmPerformancePlanDO plan, HrmPerformanceAssessmentDO assessment) {
        // 1. 校验绩效阶段是否已初始化
        List<HrmPerformanceAssessmentStageDO> existingStages =
                assessmentStageMapper.selectListByAssessmentId(assessment.getId());
        if (CollUtil.isNotEmpty(existingStages)) {
            return;
        }
        // TODO @AI：employeeService 有存在的校验，直接复用；
        HrmEmployeeDO employee = employeeService.getEmployee(assessment.getEmployeeId());
        if (employee == null) {
            throw exception(EMPLOYEE_NOT_EXISTS);
        }

        List<HrmPerformanceAssessmentStageDO> stages = new ArrayList<>();

        // 2. 初始化指标制定、目标确认阶段
        if (Objects.equals(plan.getQuotaSettingType(), HrmPerformanceQuotaSettingTypeEnum.EMPLOYEE.getType())) {
            stages.add(buildAssessmentStage(assessment.getId(), HrmPerformanceStageTypeEnum.FILL_QUOTA,
                    employee.getId(), employee.getUserId()));
        }
        if (Boolean.TRUE.equals(plan.getTargetConfirmation())) {
            ResolvedReviewer handler = resolveReviewer(employee, plan.getTargetConfirmationStage());
            if (handler == null || handler.getUserId() == null) {
                throw exception(PERFORMANCE_TARGET_CONFIRM_CONFIG_INVALID);
            }
            stages.add(buildAssessmentStage(assessment.getId(), HrmPerformanceStageTypeEnum.TARGET_CONFIRM,
                    handler.getEmployeeId(), handler.getUserId()));
        }

        // 3. 初始化评分阶段。无法解析的评分人权重合并到相邻可执行阶段
        List<HrmPerformanceAssessmentStageDO> reviewStages = new ArrayList<>();
        BigDecimal carriedWeight = BigDecimal.ZERO;
        for (ReviewStage planStage : plan.getReviewStages()) {
            ResolvedReviewer reviewer = resolveReviewer(employee, planStage.getRater());
            // TODO @AI：这里注释下原因；
            if (reviewer == null || reviewer.getUserId() == null) {
                if (CollUtil.isEmpty(reviewStages)) {
                    carriedWeight = carriedWeight.add(planStage.getWeight());
                } else {
                    HrmPerformanceAssessmentStageDO lastStage = CollUtil.getLast(reviewStages);
                    lastStage.setWeight(lastStage.getWeight().add(planStage.getWeight()));
                }
                continue;
            }
            HrmPerformanceAssessmentStageDO assessmentStage = BeanUtils.toBean(
                    planStage, HrmPerformanceAssessmentStageDO.class);
            assessmentStage.setId(null).setAssessmentId(assessment.getId())
                    .setName(StringUtils.hasText(planStage.getName())
                            ? planStage.getName() : buildReviewName(planStage))
                    .setRaterType(planStage.getRater().getType())
                    .setType(Objects.equals(planStage.getRater().getType(),
                            HrmPerformanceRaterTypeEnum.SELF.getType())
                            ? HrmPerformanceStageTypeEnum.SELF_SCORE.getType()
                            : HrmPerformanceStageTypeEnum.OTHER_SCORE.getType())
                    .setHandlerEmployeeId(reviewer.getEmployeeId()).setHandlerUserId(reviewer.getUserId())
                    .setWeight(planStage.getWeight().add(carriedWeight))
                    .setStatus(HrmPerformanceAssessmentStageStatusEnum.NOT_PROCESSED.getStatus());
            carriedWeight = BigDecimal.ZERO;
            reviewStages.add(assessmentStage);
        }
        if (CollUtil.isEmpty(reviewStages)) {
            throw exception(PERFORMANCE_REVIEW_STAGE_CONFIG_INVALID);
        }
        if (carriedWeight.signum() > 0) {
            HrmPerformanceAssessmentStageDO lastStage = CollUtil.getLast(reviewStages);
            lastStage.setWeight(lastStage.getWeight().add(carriedWeight));
        }
        stages.addAll(reviewStages);

        // 4. 初始化结果审核、结果确认、申诉和结束阶段
        if (Boolean.TRUE.equals(plan.getResultAudit())) {
            addHandlerStages(stages, plan.getResultAuditStages(), assessment, employee,
                    HrmPerformanceStageTypeEnum.RESULT_AUDIT);
        }
        if (Boolean.TRUE.equals(plan.getResultConfirmation())) {
            stages.add(buildAssessmentStage(assessment.getId(), HrmPerformanceStageTypeEnum.RESULT_CONFIRM,
                    employee.getId(), employee.getUserId()));
            addHandlerStages(stages, plan.getAppealStages(), assessment, employee,
                    HrmPerformanceStageTypeEnum.APPEAL_CONFIRM);
        }
        stages.add(buildAssessmentStage(assessment.getId(), HrmPerformanceStageTypeEnum.END, null, null));

        // 5. 统一设置阶段顺序并批量插入
        for (int i = 0; i < stages.size(); i++) {
            stages.get(i).setSort(i + 1);
        }
        assessmentStageMapper.insertBatch(stages);
    }

    @Override
    public HrmPerformanceAssessmentStageDO activateFirstReviewStage(HrmPerformanceAssessmentDO assessment) {
        // 1. 查询待激活的首个评分阶段
        List<HrmPerformanceAssessmentStageDO> stages = assessmentStageMapper
                .selectListByAssessmentIdAndTypes(assessment.getId(), REVIEW_TYPES);
        HrmPerformanceAssessmentStageDO stage = CollUtil.findOne(stages,
                item -> Objects.equals(item.getStatus(),
                        HrmPerformanceAssessmentStageStatusEnum.PENDING.getStatus()));
        if (stage == null) {
            stage = CollUtil.findOne(stages, item -> Objects.equals(item.getStatus(),
                    HrmPerformanceAssessmentStageStatusEnum.NOT_PROCESSED.getStatus()));
        }
        if (stage == null) {
            throw exception(PERFORMANCE_REVIEW_STAGE_NOT_EXISTS);
        }

        // 2. 激活尚未处理的评分阶段
        if (Objects.equals(stage.getStatus(),
                HrmPerformanceAssessmentStageStatusEnum.NOT_PROCESSED.getStatus())) {
            stage.setStatus(HrmPerformanceAssessmentStageStatusEnum.PENDING.getStatus());
            assessmentStageMapper.updateById(stage);
        }

        // 3. 同步员工绩效考核的当前阶段
        assessment.setStageSort(stage.getSort()).setStageType(stage.getType());
        return stage;
    }

    @Override
    public HrmPerformanceAssessmentStageDO activateAssessmentStage(HrmPerformanceAssessmentDO assessment, Integer type) {
        return activateStage(assessment, type, null);
    }

    // ==================== 流程记录 ====================

    // TODO DONE @AI：流程时间线只组合业务状态和阶段记录；操作日志属于独立审计能力，不再混入流程。
    // TODO @AI：这个可以前端拼接么？后端只返回数据？
    // TODO @AI：如果不合适？我们 service 查询，controller 拼接是不是也可以哈。将 service 变薄一点；
    @Override
    public List<HrmPerformanceAssessmentProcessRecordRespVO> getProcessRecordList(Long assessmentId) {
        // 1. 查询员工绩效考核和运行阶段
        HrmPerformanceAssessmentDO assessment = validateAssessmentExists(assessmentId);
        List<HrmPerformanceAssessmentStageDO> assessmentStages =
                assessmentStageMapper.selectListByAssessmentId(assessmentId);
        Map<Long, HrmEmployeeDO> employeeMap = employeeService.getEmployeeMap(
                convertSet(assessmentStages, HrmPerformanceAssessmentStageDO::getHandlerEmployeeId));

        // 2. 拼接阶段记录和业务记录
        List<HrmPerformanceAssessmentProcessRecordRespVO> records = new ArrayList<>();
        addStageRecords(records, assessmentStages, employeeMap);
        addBusinessRecords(records, assessment);
        records.sort(Comparator.comparing(HrmPerformanceAssessmentProcessRecordRespVO::getOperateTime,
                Comparator.nullsLast(Comparator.naturalOrder())));
        return records;
    }

    /**
     * 添加已经开始处理的绩效阶段记录
     *
     * @param records 流程记录列表
     * @param assessmentStages 员工绩效考核阶段列表
     * @param employeeMap 员工 Map
     */
    private void addStageRecords(
            List<HrmPerformanceAssessmentProcessRecordRespVO> records,
            List<HrmPerformanceAssessmentStageDO> assessmentStages,
            Map<Long, HrmEmployeeDO> employeeMap) {
        for (HrmPerformanceAssessmentStageDO stage : assessmentStages) {
            if (Objects.equals(stage.getStatus(),
                    HrmPerformanceAssessmentStageStatusEnum.NOT_PROCESSED.getStatus())) {
                continue;
            }
            HrmPerformanceAssessmentStageStatusEnum status =
                    HrmPerformanceAssessmentStageStatusEnum.valueOf(stage.getStatus());
            String content = status == null ? "-" : status.getName();
            if (stage.getScore() != null) {
                content += "，阶段得分：" + stage.getScore();
            }
            if (StringUtils.hasText(stage.getComment())) {
                content += "，意见：" + stage.getComment();
            }
            // TODO @AI：构建 record；然后 set 下值；不要这么连续，看不太清楚；
            records.add(buildBusinessRecord(stage.getName(), content,
                    getEmployeeName(employeeMap, stage.getHandlerEmployeeId()), stage.getSubmitTime())
                    .setSource(PROCESS_RECORD_SOURCE_STAGE)
                    .setStatus(stage.getStatus())
                    .setOperatorUserId(stage.getHandlerUserId()));
        }
    }

    /**
     * 添加无法由阶段记录表达的绩效业务记录
     *
     * @param records 流程记录列表
     * @param assessment 员工绩效考核
     */
    private void addBusinessRecords(
            List<HrmPerformanceAssessmentProcessRecordRespVO> records,
            HrmPerformanceAssessmentDO assessment) {
        records.add(buildBusinessRecord(
                "加入绩效计划", "已加入绩效考核", null, assessment.getCreateTime()));
        if (assessment.getAppealSubmitTime() != null) {
            records.add(buildBusinessRecord("提交绩效申诉", assessment.getAppealReason(),
                    null, assessment.getAppealSubmitTime()));
        }
        if (assessment.getArchiveTime() != null) {
            records.add(buildBusinessRecord(
                    "绩效归档", "绩效考核已归档", null, assessment.getArchiveTime()));
        }
    }

    /**
     * 构建绩效业务流程记录
     *
     * @param title 记录标题
     * @param content 记录内容
     * @param operatorName 操作人名称
     * @param operateTime 操作时间
     * @return 绩效业务流程记录
     */
    private HrmPerformanceAssessmentProcessRecordRespVO buildBusinessRecord(
            String title, String content, String operatorName, LocalDateTime operateTime) {
        return new HrmPerformanceAssessmentProcessRecordRespVO()
                .setTitle(title).setContent(StringUtils.hasText(content) ? content : "-")
                .setSource(PROCESS_RECORD_SOURCE_BUSINESS)
                .setOperatorName(operatorName).setOperateTime(operateTime);
    }

    private String getEmployeeName(Map<Long, HrmEmployeeDO> employeeMap, Long employeeId) {
        HrmEmployeeDO employee = employeeMap.get(employeeId);
        return employee == null ? null : employee.getName();
    }

    // ==================== 流程处理 ====================

    // TODO DONE @AI：保留业务语义明确的公开方法，阶段类型只在内部通用查询方法中传递。
    // TODO @AI：还是按照我说的
    @Override
    public List<HrmPerformanceAssessmentDO> getMyTargetConfirmationTaskList(Long userId) {
        return getMyTaskList(userId, HrmPerformanceStageTypeEnum.TARGET_CONFIRM.getType());
    }

    // TODO DONE @AI：Controller 无需传递任意阶段类型，避免接口暴露超出目标确认范围的查询能力。
    // TODO @AI：还是按照我说的
    @Override
    public HrmPerformanceAssessmentDO getTargetConfirmationTask(Long userId, Long id) {
        return getTask(userId, id, HrmPerformanceStageTypeEnum.TARGET_CONFIRM.getType());
    }

    @Override
    public List<HrmPerformanceAssessmentDO> getMyResultAuditTaskList(Long userId) {
        return getMyTaskList(userId, HrmPerformanceStageTypeEnum.RESULT_AUDIT.getType());
    }

    @Override
    public HrmPerformanceAssessmentDO getResultAuditTask(Long userId, Long id) {
        return getTask(userId, id, HrmPerformanceStageTypeEnum.RESULT_AUDIT.getType());
    }

    @Override
    public List<HrmPerformanceAssessmentDO> getMyResultConfirmationTaskList(Long userId) {
        return getMyTaskList(userId, HrmPerformanceStageTypeEnum.RESULT_CONFIRM.getType());
    }

    @Override
    public List<HrmPerformanceAssessmentDO> getMyAppealTaskList(Long userId) {
        return getMyTaskList(userId, HrmPerformanceStageTypeEnum.APPEAL_CONFIRM.getType());
    }

    @Override
    public HrmPerformanceAssessmentDO getAppealTask(Long userId, Long id) {
        return getTask(userId, id, HrmPerformanceStageTypeEnum.APPEAL_CONFIRM.getType());
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    @LogRecord(type = HRM_PERFORMANCE_TYPE, subType = HRM_PERFORMANCE_CONFIRM_TARGET_SUB_TYPE,
            bizNo = "{{#reqVO.assessmentId}}", success = HRM_PERFORMANCE_CONFIRM_TARGET_SUCCESS)
    public void confirmTarget(Long userId, HrmPortalPerformanceConfirmReqVO reqVO) {
        // 1. 校验目标确认阶段
        HrmPerformanceAssessmentDO assessment = validateAssessmentExists(reqVO.getAssessmentId());
        validatePlanRunning(assessment);
        validateStageType(assessment, HrmPerformanceStageTypeEnum.TARGET_CONFIRM.getType());
        HrmPerformanceAssessmentStageDO stage = validatePendingStage(
                assessment.getId(), HrmPerformanceStageTypeEnum.TARGET_CONFIRM.getType(), null);
        if (ObjUtil.notEqual(stage.getHandlerUserId(), userId)) {
            throw exception(PERFORMANCE_TARGET_CONFIRM_NO_PERMISSION);
        }
        validateConfirmValue(reqVO.getPass(), true);

        // 2. 更新目标确认结果
        LocalDateTime now = LocalDateTime.now();
        boolean pass = Objects.equals(reqVO.getPass(), HrmPerformanceConfirmationResultEnum.PASS.getResult());
        // 2.1 完成目标确认阶段
        stage.setStatus(pass ? HrmPerformanceAssessmentStageStatusEnum.PROCESSED.getStatus()
                : HrmPerformanceAssessmentStageStatusEnum.REJECTED.getStatus())
                .setComment(reqVO.getComment()).setSubmitTime(now);
        assessmentStageMapper.updateById(stage);
        // 2.2 根据确认结果切换员工绩效考核阶段
        assessment.setTargetConfirmationResult(reqVO.getPass())
                .setTargetConfirmationComment(reqVO.getComment()).setTargetConfirmationTime(now);
        if (pass) {
            assessment.setStageType(HrmPerformanceStageTypeEnum.EXECUTING.getType());
        } else {
            activateStage(assessment, HrmPerformanceStageTypeEnum.FILL_QUOTA.getType(), null);
        }
        // 2.3 保存员工绩效考核
        assessmentMapper.updateById(assessment);

        // 3. 刷新绩效计划的完成状态
        refreshPlanCompletionState(assessment.getPlanId());
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    @LogRecord(type = HRM_PERFORMANCE_TYPE, subType = HRM_PERFORMANCE_CONFIRM_RESULT_SUB_TYPE,
            bizNo = "{{#reqVO.assessmentId}}", success = HRM_PERFORMANCE_CONFIRM_RESULT_SUCCESS)
    public void confirmResult(Long userId, HrmPortalPerformanceConfirmReqVO reqVO) {
        // 1. 校验结果确认阶段
        HrmPerformanceAssessmentDO assessment = validateAssessmentExists(reqVO.getAssessmentId());
        validatePlanRunning(assessment);
        validateOwnAssessment(userId, assessment);
        validateStageType(assessment, HrmPerformanceStageTypeEnum.RESULT_CONFIRM.getType());
        validateConfirmValue(reqVO.getPass(), false);
        HrmPerformanceAssessmentStageDO stage = validatePendingStage(
                assessment.getId(), HrmPerformanceStageTypeEnum.RESULT_CONFIRM.getType(), null);

        // 2. 完成结果确认
        LocalDateTime now = LocalDateTime.now();
        // 2.1 完成结果确认阶段
        stage.setStatus(HrmPerformanceAssessmentStageStatusEnum.PROCESSED.getStatus())
                .setComment(reqVO.getComment()).setSubmitTime(now);
        assessmentStageMapper.updateById(stage);
        // 2.2 完成绩效结束阶段
        HrmPerformanceAssessmentStageDO endStage = completeEndStage(assessment, now);
        // 2.3 保存员工绩效考核的结束状态
        assessment.setResultComment(reqVO.getComment()).setResultConfirmationTime(now)
                .setProcessStatus(HrmPerformanceAssessmentProcessStatusEnum.FINISHED.getStatus())
                .setStageType(HrmPerformanceStageTypeEnum.END.getType()).setStageSort(endStage.getSort());
        assessmentMapper.updateById(assessment);

        // 3. 刷新绩效计划的完成状态
        refreshPlanCompletionState(assessment.getPlanId());
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    @LogRecord(type = HRM_PERFORMANCE_TYPE, subType = HRM_PERFORMANCE_APPEAL_SUB_TYPE,
            bizNo = "{{#reqVO.assessmentId}}", success = HRM_PERFORMANCE_APPEAL_SUCCESS)
    public HrmPortalPerformanceProcessRespVO submitAppeal(Long userId, HrmPortalPerformanceAppealReqVO reqVO) {
        // 1. 校验申诉条件
        HrmPerformanceAssessmentDO assessment = validateAssessmentExists(reqVO.getAssessmentId());
        HrmPerformancePlanDO plan = validatePlanRunning(assessment);
        validateOwnAssessment(userId, assessment);
        validateStageType(assessment, HrmPerformanceStageTypeEnum.RESULT_CONFIRM.getType());
        if (Objects.equals(assessment.getAppealStatus(), HrmPerformanceAppealStatusEnum.PENDING.getStatus())) {
            throw exception(PERFORMANCE_PROCESS_RUNNING_CANNOT_MODIFY);
        }
        validateReviewStageIds(assessment.getId(), reqVO.getReviewStageIds());

        // 2. 启动申诉确认阶段
        // 2.1 标记结果确认阶段已申诉
        HrmPerformanceAssessmentStageDO resultConfirmStage = validatePendingStage(
                assessment.getId(), HrmPerformanceStageTypeEnum.RESULT_CONFIRM.getType(), null);
        resultConfirmStage.setStatus(HrmPerformanceAssessmentStageStatusEnum.APPEALED.getStatus());
        assessmentStageMapper.updateById(resultConfirmStage);
        // 2.2 激活首个申诉确认阶段
        LocalDateTime now = LocalDateTime.now();
        HrmPerformanceAssessmentStageDO appealStage = activateStage(assessment,
                HrmPerformanceStageTypeEnum.APPEAL_CONFIRM.getType(),
                now.plusDays(plan.getAppealTimeoutDays()));
        // 2.3 批量保存申诉涉及的评分阶段
        assessmentAppealRecordMapper.insertBatch(convertList(reqVO.getReviewStageIds(), reviewStageId ->
                new HrmPerformanceAssessmentAppealRecordDO().setAssessmentId(assessment.getId())
                        .setStageId(reviewStageId)
                        .setStatus(HrmPerformanceAppealRecordStatusEnum.NOT_PROCESSED.getStatus())));
        // 2.4 使用独立更新对象保存申诉信息
        HrmPerformanceAssessmentDO updateObj = new HrmPerformanceAssessmentDO().setId(assessment.getId())
                .setAppealReason(reqVO.getAppealReason()).setAppealFileUrls(reqVO.getAppealFileUrls())
                .setAppealSubmitTime(now).setAppealStatus(HrmPerformanceAppealStatusEnum.PENDING.getStatus())
                .setProcessStatus(HrmPerformanceAssessmentProcessStatusEnum.PROCESSING.getStatus())
                .setStageType(HrmPerformanceStageTypeEnum.APPEAL_CONFIRM.getType())
                .setStageSort(appealStage.getSort());
        assessmentMapper.updateById(updateObj);
        assessmentMapper.clearAppealResult(assessment.getId());

        // 3. 刷新绩效计划的完成状态
        refreshPlanCompletionState(assessment.getPlanId());
        return new HrmPortalPerformanceProcessRespVO().setId(assessment.getId()).setNextStageId(appealStage.getId());
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public HrmPortalPerformanceProcessRespVO startResultAudit(Long assessmentId) {
        // 1. 初始化结果审核阶段
        HrmPerformanceAssessmentDO assessment = validateAssessmentExists(assessmentId);
        HrmPerformancePlanDO plan = validatePlanRunning(assessment);
        LocalDateTime now = LocalDateTime.now();
        resetProcessStages(assessmentId, HrmPerformanceStageTypeEnum.RESULT_AUDIT.getType());
        assessment.setStatus(HrmPerformancePlanStatusEnum.RUNNING.getStatus())
                .setProcessStatus(HrmPerformanceAssessmentProcessStatusEnum.PROCESSING.getStatus())
                .setStageType(HrmPerformanceStageTypeEnum.RESULT_AUDIT.getType())
                .setResultAuditTime(null).setResultAuditReason(null);

        // 2. 根据计划配置启动首个处理节点
        HrmPerformanceAssessmentStageDO stage;
        if (Boolean.TRUE.equals(plan.getResultAudit())) {
            stage = activateStage(assessment, HrmPerformanceStageTypeEnum.RESULT_AUDIT.getType(), null);
            assessment.setResultAuditStatus(HrmPerformanceResultAuditStatusEnum.PENDING.getStatus());
        } else {
            assessment.setResultAuditStatus(HrmPerformanceResultAuditStatusEnum.PASS.getStatus())
                    .setResultAuditTime(now).setResultAuditReason("无需结果审核");
            stage = completeResultAudit(plan, assessment, now);
        }
        assessmentMapper.updateById(assessment);

        // 3. 刷新绩效计划的完成状态
        refreshPlanCompletionState(assessment.getPlanId());

        // 4. 返回下一个待处理阶段
        return new HrmPortalPerformanceProcessRespVO().setId(assessmentId)
                .setNextStageId(stage == null ? null : stage.getId());
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void handleResultAudit(Long userId, HrmPortalPerformanceHandleStageReqVO reqVO) {
        // 1. 校验结果审核阶段
        HrmPerformanceAssessmentDO assessment = validateAssessmentExists(reqVO.getAssessmentId());
        HrmPerformancePlanDO plan = validatePlanRunning(assessment);
        validateStageType(assessment, HrmPerformanceStageTypeEnum.RESULT_AUDIT.getType());
        HrmPerformanceAssessmentStageDO stage = validatePendingStage(assessment.getId(),
                HrmPerformanceStageTypeEnum.RESULT_AUDIT.getType(), reqVO.getStageId());
        validateStageHandler(userId, stage);

        // 2. 处理结果审核
        handleResultAudit(plan, assessment, stage, reqVO.getPass(), reqVO.getComment(), reqVO.getReviewStageIds());
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void handleAppeal(Long userId, HrmPortalPerformanceHandleStageReqVO reqVO) {
        // 1. 校验申诉处理阶段
        HrmPerformanceAssessmentDO assessment = validateAssessmentExists(reqVO.getAssessmentId());
        HrmPerformancePlanDO plan = validatePlanRunning(assessment);
        validateStageType(assessment, HrmPerformanceStageTypeEnum.APPEAL_CONFIRM.getType());
        HrmPerformanceAssessmentStageDO stage = validatePendingStage(assessment.getId(),
                HrmPerformanceStageTypeEnum.APPEAL_CONFIRM.getType(), reqVO.getStageId());
        validateStageHandler(userId, stage);

        // 2. 处理绩效申诉
        handleAppeal(plan, assessment, stage, reqVO.getPass(), reqVO.getComment());
    }

    @Override
    public List<HrmPerformanceAssessmentStageDO> getAppealTimeoutStageList(LocalDateTime deadlineTime) {
        return assessmentStageMapper.selectListByTypeAndStatusAndDeadlineTimeBefore(
                HrmPerformanceStageTypeEnum.APPEAL_CONFIRM.getType(),
                HrmPerformanceAssessmentStageStatusEnum.PENDING.getStatus(), deadlineTime);
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public boolean processAppealTimeout(Long stageId) {
        // 1.1 校验申诉阶段仍处于待处理状态
        HrmPerformanceAssessmentStageDO stage = assessmentStageMapper.selectById(stageId);
        if (stage == null
                || ObjUtil.notEqual(stage.getType(), HrmPerformanceStageTypeEnum.APPEAL_CONFIRM.getType())
                || ObjUtil.notEqual(stage.getStatus(),
                HrmPerformanceAssessmentStageStatusEnum.PENDING.getStatus())
                || stage.getDeadlineTime() == null || stage.getDeadlineTime().isAfter(LocalDateTime.now())) {
            return false;
        }
        // 1.2 校验员工绩效考核和绩效计划仍处于运行状态
        HrmPerformanceAssessmentDO assessment = assessmentMapper.selectById(stage.getAssessmentId());
        if (assessment == null || ObjUtil.notEqual(assessment.getStageType(),
                HrmPerformanceStageTypeEnum.APPEAL_CONFIRM.getType())) {
            return false;
        }
        HrmPerformancePlanDO plan = planService.getPlan(assessment.getPlanId());
        if (plan == null || ObjUtil.notEqual(plan.getStatus(), HrmPerformancePlanStatusEnum.RUNNING.getStatus())) {
            return false;
        }

        // 2. 根据计划的超时策略处理绩效申诉
        Integer pass = Objects.equals(plan.getAppealTimeoutAction(),
                HrmPerformanceAppealTimeoutActionEnum.APPROVE.getAction())
                ? HrmPerformanceConfirmationResultEnum.PASS.getResult()
                : HrmPerformanceConfirmationResultEnum.REJECT.getResult();
        handleAppeal(plan, assessment, stage, pass, "申诉确认超期，系统自动处理");
        return true;
    }

    /**
     * 处理绩效结果审核阶段
     *
     * @param plan 绩效计划
     * @param assessment 员工绩效考核
     * @param stage 当前审核阶段
     * @param pass 审核结果
     * @param comment 审核意见
     * @param reviewStageIds 需要重新评分的阶段编号列表
     */
    private void handleResultAudit(HrmPerformancePlanDO plan, HrmPerformanceAssessmentDO assessment,
                                   HrmPerformanceAssessmentStageDO stage, Integer pass,
                                   String comment, List<Long> reviewStageIds) {
        // 1. 校验审核结果
        validateConfirmValue(pass, true);

        // 2. 根据审核结果推进流程或退回评分阶段
        LocalDateTime now = LocalDateTime.now();
        if (Objects.equals(pass, HrmPerformanceConfirmationResultEnum.PASS.getResult())) {
            stage.setStatus(HrmPerformanceAssessmentStageStatusEnum.PROCESSED.getStatus())
                    .setComment(comment).setSubmitTime(now);
            assessmentStageMapper.updateById(stage);
            HrmPerformanceAssessmentStageDO nextStage = activateNextStage(assessment, stage, null);
            if (nextStage == null) {
                assessment.setResultAuditStatus(HrmPerformanceResultAuditStatusEnum.PASS.getStatus())
                        .setResultAuditTime(now).setResultAuditReason(comment);
                completeResultAudit(plan, assessment, now);
            } else {
                assessment.setStageSort(nextStage.getSort());
            }
        } else {
            validateReviewStageIds(assessment.getId(), reviewStageIds);
            stage.setStatus(HrmPerformanceAssessmentStageStatusEnum.REJECTED.getStatus())
                    .setComment(comment).setRejectReason(comment).setSubmitTime(now);
            assessmentStageMapper.updateById(stage);
            assessment.setResultAuditStatus(HrmPerformanceResultAuditStatusEnum.REJECT.getStatus())
                    .setResultAuditTime(now).setResultAuditReason(comment);
            clearFinalResult(assessment);
            reopenReviewStages(assessment, reviewStageIds);
        }

        // 3. 保存员工绩效考核并刷新计划状态
        assessmentMapper.updateById(assessment);
        refreshPlanCompletionState(assessment.getPlanId());
    }

    /**
     * 完成绩效结果审核，并进入结果确认或结束阶段
     *
     * @param plan 绩效计划
     * @param assessment 员工绩效考核
     * @param now 完成时间
     * @return 已激活的结果确认阶段；无需立即激活时返回 {@code null}
     */
    private HrmPerformanceAssessmentStageDO completeResultAudit(
            HrmPerformancePlanDO plan, HrmPerformanceAssessmentDO assessment, LocalDateTime now) {
        // 1. 配置结果确认时，切换到结果确认阶段
        if (Boolean.TRUE.equals(plan.getResultConfirmation())) {
            List<HrmPerformanceAssessmentStageDO> resultConfirmStages = assessmentStageMapper
                    .selectListByAssessmentIdAndType(assessment.getId(),
                            HrmPerformanceStageTypeEnum.RESULT_CONFIRM.getType());
            HrmPerformanceAssessmentStageDO resultConfirmStage = CollUtil.getFirst(resultConfirmStages);
            if (resultConfirmStage == null) {
                throw exception(PERFORMANCE_STAGE_ACTION_INVALID);
            }
            boolean interviewStarted = resultConfirmStages.stream().anyMatch(stage -> ObjUtil.notEqual(
                    stage.getStatus(), HrmPerformanceAssessmentStageStatusEnum.NOT_PROCESSED.getStatus()));
            resetProcessStages(assessment.getId(), HrmPerformanceStageTypeEnum.RESULT_CONFIRM.getType());
            assessment.setProcessStatus(HrmPerformanceAssessmentProcessStatusEnum.PROCESSING.getStatus())
                    .setStageType(HrmPerformanceStageTypeEnum.RESULT_CONFIRM.getType())
                    .setStageSort(resultConfirmStage.getSort());
            // TODO DONE @AI：申诉重评后直接重新激活结果确认；首次审核完成则等待发起绩效面谈。
            // TODO @AI：那还是注释下？更清晰点？
            return interviewStarted
                    ? activateStage(assessment, HrmPerformanceStageTypeEnum.RESULT_CONFIRM.getType(), null) : null;
        }

        // 2. 未配置结果确认时，直接结束员工绩效考核
        HrmPerformanceAssessmentStageDO endStage = completeEndStage(assessment, now);
        assessment.setProcessStatus(HrmPerformanceAssessmentProcessStatusEnum.FINISHED.getStatus())
                .setStageType(HrmPerformanceStageTypeEnum.END.getType()).setStageSort(endStage.getSort());
        return null;
    }

    /**
     * 处理绩效申诉确认阶段
     *
     * @param plan 绩效计划
     * @param assessment 员工绩效考核
     * @param stage 当前申诉确认阶段
     * @param pass 确认结果
     * @param comment 处理意见
     */
    private void handleAppeal(HrmPerformancePlanDO plan, HrmPerformanceAssessmentDO assessment,
                              HrmPerformanceAssessmentStageDO stage, Integer pass, String comment) {
        // 1. 校验申诉确认结果
        validateConfirmValue(pass, true);

        // 2. 根据确认结果继续下一级处理、重新评分或结束考核
        LocalDateTime now = LocalDateTime.now();
        if (Objects.equals(pass, HrmPerformanceConfirmationResultEnum.PASS.getResult())) {
            stage.setStatus(HrmPerformanceAssessmentStageStatusEnum.PROCESSED.getStatus())
                    .setComment(comment).setSubmitTime(now);
            assessmentStageMapper.updateById(stage);
            HrmPerformanceAssessmentStageDO nextStage = activateNextStage(assessment, stage,
                    now.plusDays(plan.getAppealTimeoutDays()));
            if (nextStage != null) {
                assessment.setStageSort(nextStage.getSort());
            } else {
                assessment.setAppealStatus(HrmPerformanceAppealStatusEnum.PASS.getStatus())
                        .setAppealTime(now).setAppealComment(comment);
                clearFinalResult(assessment);
                reopenReviewStages(assessment, completeAppealRecords(assessment.getId()));
            }
        } else {
            stage.setStatus(HrmPerformanceAssessmentStageStatusEnum.REJECTED.getStatus())
                    .setComment(comment).setRejectReason(comment).setSubmitTime(now);
            assessmentStageMapper.updateById(stage);
            HrmPerformanceAssessmentStageDO endStage = completeEndStage(assessment, now);
            assessment.setAppealStatus(HrmPerformanceAppealStatusEnum.REJECT.getStatus())
                    .setAppealTime(now).setAppealComment(comment)
                    .setProcessStatus(HrmPerformanceAssessmentProcessStatusEnum.FINISHED.getStatus())
                    .setStageType(HrmPerformanceStageTypeEnum.END.getType()).setStageSort(endStage.getSort());
            completeAppealRecords(assessment.getId());
        }

        // 3. 保存员工绩效考核并刷新计划状态
        assessmentMapper.updateById(assessment);
        refreshPlanCompletionState(assessment.getPlanId());
    }

    /**
     * 重新打开指定评分阶段及其后续已完成评分阶段
     *
     * @param assessment 员工绩效考核
     * @param selectedStageIds 指定评分阶段编号列表
     * @return 是否成功打开评分阶段
     */
    @SuppressWarnings("UnusedReturnValue")
    private boolean reopenReviewStages(HrmPerformanceAssessmentDO assessment, List<Long> selectedStageIds) {
        // 1. 获得最早需要重新评分的已完成阶段
        List<HrmPerformanceAssessmentStageDO> reviewStages = assessmentStageMapper.selectListByAssessmentIdAndTypes(
                assessment.getId(), REVIEW_TYPES);
        List<HrmPerformanceAssessmentStageDO> completedStages = filterList(reviewStages,
                stage -> Objects.equals(stage.getStatus(),
                        HrmPerformanceAssessmentStageStatusEnum.PROCESSED.getStatus()));
        Set<Long> selectedIdSet = selectedStageIds == null ? Collections.emptySet() : new HashSet<>(selectedStageIds);
        HrmPerformanceAssessmentStageDO firstStage = CollUtil.findOne(completedStages,
                stage -> selectedIdSet.contains(stage.getId()));
        if (firstStage == null) {
            return false;
        }

        // 2. 批量清理首个选中阶段及其后续阶段的评分结果
        // TODO @AI：这里是不是 2.1 2.1 这种，更清晰？
        List<HrmPerformanceAssessmentStageDO> reopenStages = filterList(completedStages,
                stage -> stage.getSort() >= firstStage.getSort());
        List<Long> reopenStageIds = convertList(reopenStages, HrmPerformanceAssessmentStageDO::getId);
        assessmentQuotaScoreMapper.deleteByAssessmentStageIds(reopenStageIds);
        assessmentStageMapper.resetByIds(Collections.singleton(firstStage.getId()),
                HrmPerformanceAssessmentStageStatusEnum.PENDING.getStatus());
        List<Long> subsequentStageIds = convertList(reopenStages, HrmPerformanceAssessmentStageDO::getId,
                stage -> !Objects.equals(stage.getId(), firstStage.getId()));
        if (CollUtil.isNotEmpty(subsequentStageIds)) {
            assessmentStageMapper.resetByIds(subsequentStageIds,
                    HrmPerformanceAssessmentStageStatusEnum.NOT_PROCESSED.getStatus());
        }

        // 3. 重置后续流程阶段，并切换到首个重新评分阶段
        resetProcessStages(assessment.getId(), HrmPerformanceStageTypeEnum.RESULT_AUDIT.getType());
        resetProcessStages(assessment.getId(), HrmPerformanceStageTypeEnum.APPEAL_CONFIRM.getType());
        assessment.setProcessStatus(HrmPerformanceAssessmentProcessStatusEnum.PROCESSING.getStatus())
                .setStageSort(firstStage.getSort()).setStageType(firstStage.getType());
        return true;
    }

    /**
     * 完成员工绩效考核的待处理申诉记录
     *
     * @param assessmentId 员工绩效考核编号
     * @return 申诉涉及的评分阶段编号列表
     */
    private List<Long> completeAppealRecords(Long assessmentId) {
        // 1. 查询待处理的申诉记录
        List<HrmPerformanceAssessmentAppealRecordDO> records = assessmentAppealRecordMapper
                .selectListByAssessmentIdAndStatus(assessmentId,
                        HrmPerformanceAppealRecordStatusEnum.NOT_PROCESSED.getStatus());
        if (CollUtil.isEmpty(records)) {
            return Collections.emptyList();
        }

        // 2. 批量完成申诉记录
        records.forEach(record -> record.setStatus(HrmPerformanceAppealRecordStatusEnum.PROCESSED.getStatus()));
        assessmentAppealRecordMapper.updateBatch(records);
        return convertList(records, HrmPerformanceAssessmentAppealRecordDO::getStageId);
    }

    /**
     * 重置员工绩效考核的指定流程阶段
     *
     * @param assessmentId 员工绩效考核编号
     * @param type 阶段类型
     */
    private void resetProcessStages(Long assessmentId, Integer type) {
        assessmentStageMapper.resetByAssessmentIdAndType(assessmentId, type,
                HrmPerformanceAssessmentStageStatusEnum.NOT_PROCESSED.getStatus());
    }

    /**
     * 清空员工绩效考核及指标的最终结果
     *
     * @param assessment 员工绩效考核
     */
    private void clearFinalResult(HrmPerformanceAssessmentDO assessment) {
        // 1. 同步清空内存中的最终结果
        assessment.setScore(null).setResultLevel(null).setCoefficient(BigDecimal.ONE);

        // 2. 清空员工绩效考核和指标结果
        assessmentMapper.clearResult(assessment.getId());
        assessmentQuotaMapper.clearFinalScoreByAssessmentId(assessment.getId());
    }

    /**
     * 完成员工绩效考核的结束阶段
     *
     * @param assessment 员工绩效考核
     * @param submitTime 完成时间
     * @return 结束阶段
     */
    private HrmPerformanceAssessmentStageDO completeEndStage(
            HrmPerformanceAssessmentDO assessment, LocalDateTime submitTime) {
        // 1. 查询结束阶段
        List<HrmPerformanceAssessmentStageDO> stages =
                assessmentStageMapper.selectListByAssessmentIdAndType(
                        assessment.getId(), HrmPerformanceStageTypeEnum.END.getType());
        HrmPerformanceAssessmentStageDO stage = CollUtil.getFirst(stages);
        if (stage == null) {
            throw exception(PERFORMANCE_STAGE_ACTION_INVALID);
        }

        // 2. 完成结束阶段
        stage.setStatus(HrmPerformanceAssessmentStageStatusEnum.PROCESSED.getStatus())
                .setSubmitTime(submitTime);
        assessmentStageMapper.updateById(stage);
        return stage;
    }

    /**
     * 添加多级处理人阶段
     *
     * @param stages 员工绩效考核阶段列表
     * @param handlerStages 处理人配置列表
     * @param assessment 员工绩效考核
     * @param employee 被考核员工
     * @param stageType 阶段类型
     */
    private void addHandlerStages(
            List<HrmPerformanceAssessmentStageDO> stages,
            List<HandlerStage> handlerStages, HrmPerformanceAssessmentDO assessment,
            HrmEmployeeDO employee, HrmPerformanceStageTypeEnum stageType) {
        // 1. 校验处理人阶段配置
        if (CollUtil.isEmpty(handlerStages)) {
            throw exception(PERFORMANCE_PROCESS_CONFIG_INVALID);
        }

        // 2. 解析并添加处理人阶段
        for (int i = 0; i < handlerStages.size(); i++) {
            ResolvedReviewer handler = resolveReviewer(employee, handlerStages.get(i));
            if (handler == null || handler.getUserId() == null) {
                throw exception(PERFORMANCE_PROCESS_CONFIG_INVALID);
            }
            String name = handlerStages.size() == 1 ? stageType.getName()
                    : stageType.getName() + "（第" + (i + 1) + "级）";
            stages.add(buildAssessmentStage(assessment.getId(), stageType, name,
                    handler.getEmployeeId(), handler.getUserId()));
        }
    }

    private HrmPerformanceAssessmentStageDO buildAssessmentStage(
            Long assessmentId, HrmPerformanceStageTypeEnum type,
            Long handlerEmployeeId, Long handlerUserId) {
        return buildAssessmentStage(assessmentId, type, type.getName(), handlerEmployeeId, handlerUserId);
    }

    private HrmPerformanceAssessmentStageDO buildAssessmentStage(
            Long assessmentId, HrmPerformanceStageTypeEnum type, String name,
            Long handlerEmployeeId, Long handlerUserId) {
        return new HrmPerformanceAssessmentStageDO().setAssessmentId(assessmentId)
                .setType(type.getType()).setName(name)
                .setHandlerEmployeeId(handlerEmployeeId).setHandlerUserId(handlerUserId)
                .setStatus(HrmPerformanceAssessmentStageStatusEnum.NOT_PROCESSED.getStatus());
    }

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

    private ResolvedReviewer resolveReviewer(
            HrmEmployeeDO employee, HandlerStage handlerStage) {
        return resolveReviewer(employee, handlerStage.getType(), handlerStage.getLevel(), handlerStage.getEmployeeId());
    }

    /**
     * 根据评分人配置解析实际处理员工和后台用户
     *
     * @param employee 被考核员工
     * @param raterType 评分人类型
     * @param raterLevel 评分人层级
     * @param raterEmployeeId 指定评分员工编号
     * @return 实际处理人；无法解析时返回 {@code null}
     */
    private ResolvedReviewer resolveReviewer(
            HrmEmployeeDO employee, Integer raterType, Integer raterLevel,
            Long raterEmployeeId) {
        // 1. 解析员工本人或指定员工
        if (Objects.equals(raterType, HrmPerformanceRaterTypeEnum.SELF.getType())) {
            return new ResolvedReviewer(employee.getId(), employee.getUserId());
        }
        if (Objects.equals(raterType, HrmPerformanceRaterTypeEnum.SPECIFIED.getType())) {
            HrmEmployeeDO reviewer = employeeService.getEmployee(raterEmployeeId);
            return reviewer == null
                    ? null : new ResolvedReviewer(reviewer.getId(), reviewer.getUserId());
        }

        // 2. 按层级解析员工直属上级
        if (Objects.equals(raterType, HrmPerformanceRaterTypeEnum.SUPERIOR.getType())) {
            HrmEmployeeDO reviewer = employee;
            for (int level = 0; level < ObjUtil.defaultIfNull(raterLevel, 1); level++) {
                reviewer = reviewer.getLeaderEmployeeId() == null
                        ? null : employeeService.getEmployee(reviewer.getLeaderEmployeeId());
                if (reviewer == null) {
                    return null;
                }
            }
            return new ResolvedReviewer(reviewer.getId(), reviewer.getUserId());
        }

        // 3. 按层级解析部门负责人
        if (Objects.equals(raterType, HrmPerformanceRaterTypeEnum.DEPT_LEADER.getType())) {
            Long deptId = employee.getDeptId();
            DeptRespDTO dept = null;
            for (int level = 0; level < ObjUtil.defaultIfNull(raterLevel, 1); level++) {
                dept = deptId == null ? null : deptApi.getDept(deptId);
                if (dept == null) {
                    return null;
                }
                deptId = dept.getParentId();
            }
            // TODO DONE @AI：循环内已经保证 dept 非空，此处只校验部门负责人账号。
            if (dept.getLeaderUserId() == null) {
                return null;
            }
            Long leaderUserId = dept.getLeaderUserId();
            HrmEmployeeDO reviewer = employeeService.getEmployeeByUserId(leaderUserId);
            return new ResolvedReviewer(reviewer == null ? null : reviewer.getId(), leaderUserId);
        }
        return null;
    }

    /**
     * 获得当前用户指定类型的待处理绩效任务列表
     *
     * @param userId 用户编号
     * @param type 阶段类型
     * @return 员工绩效考核列表
     */
    private List<HrmPerformanceAssessmentDO> getMyTaskList(Long userId, Integer type) {
        // 1. 查询当前用户待处理的阶段
        List<HrmPerformanceAssessmentStageDO> stages = assessmentStageMapper
                .selectListByHandlerUserIdAndTypeAndStatus(
                        userId, type, HrmPerformanceAssessmentStageStatusEnum.PENDING.getStatus());
        if (CollUtil.isEmpty(stages)) {
            return Collections.emptyList();
        }
        // 2. 批量查询员工考核和绩效计划
        List<HrmPerformanceAssessmentDO> assessments = assessmentMapper.selectByIds(
                convertSet(stages, HrmPerformanceAssessmentStageDO::getAssessmentId));
        Map<Long, HrmPerformancePlanDO> planMap = planService.getPlanMap(
                convertSet(assessments, HrmPerformanceAssessmentDO::getPlanId));
        // 3. 只返回运行中计划的当前阶段任务
        return filterList(assessments, assessment -> {
            if (ObjUtil.notEqual(assessment.getStageType(), type)) {
                return false;
            }
            HrmPerformancePlanDO plan = planMap.get(assessment.getPlanId());
            return plan != null && Objects.equals(
                    plan.getStatus(), HrmPerformancePlanStatusEnum.RUNNING.getStatus());
        });
    }

    /**
     * 获得当前用户指定类型的待处理绩效任务
     *
     * @param userId 用户编号
     * @param id 员工绩效考核编号
     * @param type 阶段类型
     * @return 员工绩效考核
     */
    private HrmPerformanceAssessmentDO getTask(Long userId, Long id, Integer type) {
        // 1. 校验员工绩效考核及计划状态
        HrmPerformanceAssessmentDO assessment = validateAssessmentExists(id);
        validatePlanRunning(assessment);
        validateStageType(assessment, type);

        // 2. 校验当前用户是待处理阶段的处理人
        HrmPerformanceAssessmentStageDO stage = validatePendingStage(id, type, null);
        validateStageHandler(userId, stage);
        return assessment;
    }

    /**
     * 激活员工绩效考核的指定类型阶段
     *
     * @param assessment 员工绩效考核
     * @param type 阶段类型
     * @param deadlineTime 截止时间
     * @return 已激活的阶段
     */
    private HrmPerformanceAssessmentStageDO activateStage(
            HrmPerformanceAssessmentDO assessment, Integer type, LocalDateTime deadlineTime) {
        // 1. 查询首个可激活阶段
        List<HrmPerformanceAssessmentStageDO> stages =
                assessmentStageMapper.selectListByAssessmentIdAndType(assessment.getId(), type);
        HrmPerformanceAssessmentStageDO stage = CollUtil.findOne(stages,
                item -> Objects.equals(item.getStatus(),
                        HrmPerformanceAssessmentStageStatusEnum.NOT_PROCESSED.getStatus())
                        || Objects.equals(item.getStatus(),
                        HrmPerformanceAssessmentStageStatusEnum.REJECTED.getStatus()));
        if (stage == null) {
            throw exception(PERFORMANCE_STAGE_ACTION_INVALID);
        }

        // 2. 激活阶段并同步员工绩效考核的当前阶段
        stage.setStatus(HrmPerformanceAssessmentStageStatusEnum.PENDING.getStatus())
                .setDeadlineTime(deadlineTime).setComment(null).setRejectReason(null).setSubmitTime(null);
        assessmentStageMapper.updateById(stage);
        assessment.setStageType(type).setStageSort(stage.getSort());
        return stage;
    }

    /**
     * 激活同类型的下一个员工绩效考核阶段
     *
     * @param assessment 员工绩效考核
     * @param currentStage 当前阶段
     * @param deadlineTime 截止时间
     * @return 下一个阶段；不存在时返回 {@code null}
     */
    private HrmPerformanceAssessmentStageDO activateNextStage(
            HrmPerformanceAssessmentDO assessment, HrmPerformanceAssessmentStageDO currentStage,
            LocalDateTime deadlineTime) {
        // 1. 查询当前阶段之后的首个未处理阶段
        List<HrmPerformanceAssessmentStageDO> stages = assessmentStageMapper
                .selectListByAssessmentIdAndType(assessment.getId(), currentStage.getType());
        HrmPerformanceAssessmentStageDO nextStage = CollUtil.findOne(stages,
                stage -> Objects.equals(stage.getStatus(),
                        HrmPerformanceAssessmentStageStatusEnum.NOT_PROCESSED.getStatus())
                        && ObjUtil.defaultIfNull(stage.getSort(), 0)
                        > ObjUtil.defaultIfNull(currentStage.getSort(), 0));
        if (nextStage == null) {
            return null;
        }

        // 2. 激活下一个阶段
        nextStage.setStatus(HrmPerformanceAssessmentStageStatusEnum.PENDING.getStatus())
                .setDeadlineTime(deadlineTime);
        assessmentStageMapper.updateById(nextStage);
        return nextStage;
    }

    /**
     * 校验并获得待处理的员工绩效考核阶段
     *
     * @param assessmentId 员工绩效考核编号
     * @param type 阶段类型
     * @param stageId 阶段编号
     * @return 待处理阶段
     */
    private HrmPerformanceAssessmentStageDO validatePendingStage(
            Long assessmentId, Integer type, Long stageId) {
        // 1. 查询指定类型的员工绩效考核阶段
        List<HrmPerformanceAssessmentStageDO> stages =
                assessmentStageMapper.selectListByAssessmentIdAndType(assessmentId, type);
        HrmPerformanceAssessmentStageDO stage = CollUtil.findOne(stages,
                item -> (stageId == null || Objects.equals(item.getId(), stageId))
                        && Objects.equals(item.getStatus(),
                        HrmPerformanceAssessmentStageStatusEnum.PENDING.getStatus()));

        // 2. 校验待处理阶段存在
        if (stage == null) {
            throw exception(PERFORMANCE_STAGE_ACTION_INVALID);
        }
        return stage;
    }

    private void validateStageHandler(Long userId, HrmPerformanceAssessmentStageDO stage) {
        if (ObjUtil.notEqual(stage.getHandlerUserId(), userId)) {
            throw exception(PERFORMANCE_STAGE_NO_PERMISSION);
        }
    }

    /**
     * 校验重新评分的阶段编号列表
     *
     * @param assessmentId 员工绩效考核编号
     * @param reviewStageIds 评分阶段编号列表
     */
    private void validateReviewStageIds(Long assessmentId, List<Long> reviewStageIds) {
        // 1. 校验评分阶段编号列表非空
        if (CollUtil.isEmpty(reviewStageIds)) {
            throw exception(PERFORMANCE_DATA_ILLEGAL);
        }

        // 2. 校验所有评分阶段均属于当前考核且已经完成
        List<HrmPerformanceAssessmentStageDO> stages =
                assessmentStageMapper.selectListByAssessmentIdAndTypes(assessmentId, REVIEW_TYPES);
        Set<Long> completedStageIds = convertSet(stages, HrmPerformanceAssessmentStageDO::getId,
                stage -> Objects.equals(stage.getStatus(),
                        HrmPerformanceAssessmentStageStatusEnum.PROCESSED.getStatus()));
        if (!completedStageIds.containsAll(reviewStageIds)) {
            throw exception(PERFORMANCE_DATA_ILLEGAL);
        }
    }

    /**
     * 根据全部员工绩效考核进度刷新绩效计划阶段和操作类型
     *
     * @param planId 绩效计划编号
     */
    @Override
    public void refreshPlanCompletionState(Long planId) {
        // 1. 校验绩效计划仍在运行
        HrmPerformancePlanDO plan = validatePlanExists(planId);
        if (ObjUtil.notEqual(plan.getStatus(), HrmPerformancePlanStatusEnum.RUNNING.getStatus())) {
            return;
        }

        // 2. 查询计划下的员工绩效考核
        List<HrmPerformanceAssessmentDO> assessments = assessmentMapper.selectListByPlanId(planId);
        if (CollUtil.isEmpty(assessments)) {
            return;
        }

        // 3. 根据全部考核进度计算计划阶段和下一操作
        Integer stageType = assessments.stream().map(HrmPerformanceAssessmentDO::getStageType)
                .filter(Objects::nonNull).min(Integer::compareTo).orElse(plan.getStageType());
        Integer operationType = null;
        if (assessments.stream().allMatch(assessment -> Objects.equals(
                assessment.getStageType(), HrmPerformanceStageTypeEnum.END.getType()))) {
            stageType = HrmPerformanceStageTypeEnum.END.getType();
            operationType = Boolean.TRUE.equals(plan.getResultConfirmation())
                    || Objects.equals(plan.getOperationType(), HrmPerformancePlanOperationTypeEnum.ARCHIVE.getType())
                    ? HrmPerformancePlanOperationTypeEnum.ARCHIVE.getType()
                    : HrmPerformancePlanOperationTypeEnum.START_INTERVIEW.getType();
        } else if (isInterviewReady(plan, assessments)) {
            stageType = HrmPerformanceStageTypeEnum.RESULT_CONFIRM.getType();
            operationType = HrmPerformancePlanOperationTypeEnum.START_INTERVIEW.getType();
        } else if (assessments.stream().allMatch(assessment -> Objects.equals(
                assessment.getStageType(), HrmPerformanceStageTypeEnum.EXECUTING.getType()))) {
            stageType = HrmPerformanceStageTypeEnum.EXECUTING.getType();
            operationType = HrmPerformancePlanOperationTypeEnum.START_SCORING.getType();
        }

        // 4. 更新绩效计划阶段和操作类型
        planService.updatePlanStageTypeAndOperationType(planId, stageType, operationType);
    }

    /**
     * 判断绩效计划是否已经可以发起结果面谈
     *
     * @param plan 绩效计划
     * @param assessments 员工绩效考核列表
     * @return 是否可以发起结果面谈
     */
    private boolean isInterviewReady(HrmPerformancePlanDO plan,
                                     List<HrmPerformanceAssessmentDO> assessments) {
        // 1. 校验计划启用结果确认
        if (!Boolean.TRUE.equals(plan.getResultConfirmation())) {
            return false;
        }

        // 2. 校验全部考核已完成结果审核并等待结果确认
        boolean assessmentReady = assessments.stream().allMatch(assessment ->
                Objects.equals(assessment.getStageType(), HrmPerformanceStageTypeEnum.RESULT_CONFIRM.getType())
                        && (!Boolean.TRUE.equals(plan.getResultAudit()) || Objects.equals(
                        assessment.getResultAuditStatus(), HrmPerformanceResultAuditStatusEnum.PASS.getStatus())));
        if (!assessmentReady) {
            return false;
        }

        // 3. 校验全部结果确认阶段尚未开始
        Set<Long> assessmentIds = convertSet(assessments, HrmPerformanceAssessmentDO::getId);
        List<HrmPerformanceAssessmentStageDO> stages =
                assessmentStageMapper.selectListByAssessmentIds(assessmentIds);
        Set<Long> waitingAssessmentIds = convertSet(stages,
                HrmPerformanceAssessmentStageDO::getAssessmentId,
                stage -> Objects.equals(stage.getType(), HrmPerformanceStageTypeEnum.RESULT_CONFIRM.getType())
                        && Objects.equals(stage.getStatus(),
                        HrmPerformanceAssessmentStageStatusEnum.NOT_PROCESSED.getStatus()));
        return waitingAssessmentIds.containsAll(assessmentIds);
    }

    private void validateConfirmValue(Integer pass, boolean allowReject) {
        if (Objects.equals(pass, HrmPerformanceConfirmationResultEnum.PASS.getResult())) {
            return;
        }
        if (allowReject && Objects.equals(pass, HrmPerformanceConfirmationResultEnum.REJECT.getResult())) {
            return;
        }
        throw exception(PERFORMANCE_DATA_ILLEGAL);
    }

    private void validateStageType(HrmPerformanceAssessmentDO assessment, Integer expectedType) {
        if (ObjUtil.notEqual(assessment.getStageType(), expectedType)) {
            throw exception(PERFORMANCE_STAGE_ACTION_INVALID);
        }
    }

    private HrmPerformancePlanDO validatePlanRunning(HrmPerformanceAssessmentDO assessment) {
        HrmPerformancePlanDO plan = validatePlanExists(assessment.getPlanId());
        if (ObjUtil.notEqual(plan.getStatus(), HrmPerformancePlanStatusEnum.RUNNING.getStatus())) {
            throw exception(PERFORMANCE_STAGE_ACTION_INVALID);
        }
        return plan;
    }

    private HrmPerformancePlanDO validatePlanExists(Long id) {
        return planService.validatePlanExists(id);
    }

    private HrmPerformanceAssessmentDO validateAssessmentExists(Long id) {
        HrmPerformanceAssessmentDO assessment = assessmentMapper.selectById(id);
        if (assessment == null) {
            throw exception(PERFORMANCE_ASSESSMENT_NOT_EXISTS);
        }
        return assessment;
    }

    @SuppressWarnings("UnusedReturnValue")
    private HrmEmployeeDO validateOwnAssessment(Long userId, HrmPerformanceAssessmentDO assessment) {
        HrmEmployeeDO employee = employeeService.getEmployee(assessment.getEmployeeId());
        if (employee == null || ObjUtil.notEqual(employee.getUserId(), userId)) {
            throw exception(PERFORMANCE_ASSESSMENT_NOT_EXISTS);
        }
        return employee;
    }

    // TODO @AI：注释下，字段、类名
    @Getter
    @AllArgsConstructor
    private static class ResolvedReviewer {

        private final Long employeeId;
        private final Long userId;

    }

}
