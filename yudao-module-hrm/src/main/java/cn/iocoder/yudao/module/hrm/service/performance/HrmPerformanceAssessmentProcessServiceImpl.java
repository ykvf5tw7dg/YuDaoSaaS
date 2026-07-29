package cn.iocoder.yudao.module.hrm.service.performance;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.ObjUtil;
import cn.hutool.core.util.ObjectUtil;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.common.util.object.BeanUtils;
import cn.iocoder.yudao.framework.common.util.object.ObjectUtils;
import cn.iocoder.yudao.module.hrm.controller.admin.performance.vo.assessment.HrmPerformanceAssessmentProcessRecordRespVO;
import cn.iocoder.yudao.module.hrm.controller.admin.portal.vo.performance.HrmPortalPerformanceAppealReqVO;
import cn.iocoder.yudao.module.hrm.controller.admin.portal.vo.performance.HrmPortalPerformanceConfirmReqVO;
import cn.iocoder.yudao.module.hrm.controller.admin.portal.vo.performance.HrmPortalPerformanceHandleStageReqVO;
import cn.iocoder.yudao.module.hrm.controller.admin.portal.vo.performance.HrmPortalPerformanceProcessRespVO;
import cn.iocoder.yudao.module.hrm.dal.dataobject.employee.HrmEmployeeDO;
import cn.iocoder.yudao.module.hrm.dal.dataobject.performance.HrmPerformanceAssessmentAppealRecordDO;
import cn.iocoder.yudao.module.hrm.dal.dataobject.performance.HrmPerformanceAssessmentDO;
import cn.iocoder.yudao.module.hrm.dal.dataobject.performance.HrmPerformanceAssessmentQuotaDO;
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
import cn.iocoder.yudao.module.system.api.logger.OperateLogApi;
import cn.iocoder.yudao.module.system.api.logger.dto.OperateLogPageReqDTO;
import cn.iocoder.yudao.module.system.api.logger.dto.OperateLogRespDTO;
import cn.iocoder.yudao.module.system.api.permission.PermissionApi;
import cn.iocoder.yudao.module.system.api.user.AdminUserApi;
import cn.iocoder.yudao.module.system.api.user.dto.AdminUserRespDTO;
import com.baomidou.mybatisplus.core.conditions.update.LambdaUpdateWrapper;
import com.mzt.logapi.starter.annotation.LogRecord;
import jakarta.annotation.Resource;
import lombok.AllArgsConstructor;
import lombok.Getter;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.StringUtils;
import org.springframework.validation.annotation.Validated;

import java.math.BigDecimal;
import java.time.Duration;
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
import static cn.iocoder.yudao.framework.common.pojo.PageParam.PAGE_SIZE_NONE;
import static cn.iocoder.yudao.framework.common.util.collection.CollectionUtils.convertList;
import static cn.iocoder.yudao.framework.common.util.collection.CollectionUtils.convertMap;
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

    // TODO @AI：PERFORMANCE_PLAN_QUERY_PERMISSION 去掉把，controller 已经处理了呀。
    private static final String PERFORMANCE_PLAN_QUERY_PERMISSION = "hrm:performance-plan:query";
    private static final String PROCESS_RECORD_SOURCE_BUSINESS = "BUSINESS";
    private static final String PROCESS_RECORD_SOURCE_STAGE = "STAGE";
    private static final String PROCESS_RECORD_SOURCE_OPERATE_LOG = "OPERATE_LOG";

    private static final long PROCESS_RECORD_MATCH_SECONDS = 10L;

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
    @Resource
    private PermissionApi permissionApi;
    @Resource
    private OperateLogApi operateLogApi;
    @Resource
    private AdminUserApi adminUserApi;

    @Override
    public HrmPerformanceAssessmentDO getAssessmentForProcess(Long userId, Long id) {
        return validateAssessmentProcessPermission(userId, id);
    }

    // ==================== 阶段管理 ====================

    @Override
    public void initializeAssessmentStages(
            HrmPerformancePlanDO plan, HrmPerformanceAssessmentDO assessment) {
        List<HrmPerformanceAssessmentStageDO> existingStages =
                assessmentStageMapper.selectListByAssessmentId(assessment.getId());
        if (CollUtil.isNotEmpty(existingStages)) {
            return;
        }
        HrmEmployeeDO employee = employeeService.getEmployee(assessment.getEmployeeId());
        if (employee == null) {
            throw exception(EMPLOYEE_NOT_EXISTS);
        }

        // TODO @AI：是不是 build 好，最后批量插入？
        // 1. 初始化指标制定、目标确认阶段
        int sort = 1;
        // TODO @AI：这个 name 没有枚举的么？是不是使用 HrmPerformanceStageTypeEnum
        if (Objects.equals(plan.getQuotaSettingType(), HrmPerformanceQuotaSettingTypeEnum.EMPLOYEE.getType())) {
            assessmentStageMapper.insert(buildAssessmentStage(assessment.getId(),
                    HrmPerformanceStageTypeEnum.FILL_QUOTA.getType(), "员工填写",
                    employee.getId(), employee.getUserId(), sort++));
        }
        if (Boolean.TRUE.equals(plan.getTargetConfirmation())) {
            ResolvedReviewer handler = resolveReviewer(employee, plan.getTargetConfirmationStage());
            // TODO @AI： ObjUtil.hasEmpty()
            if (handler == null || handler.getUserId() == null) {
                throw exception(PERFORMANCE_TARGET_CONFIRM_CONFIG_INVALID);
            }
            assessmentStageMapper.insert(buildAssessmentStage(assessment.getId(),
                    HrmPerformanceStageTypeEnum.TARGET_CONFIRM.getType(), "目标确认",
                    handler.getEmployeeId(), handler.getUserId(), sort++));
        }

        // 2. 初始化评分阶段。无法解析的评分人权重合并到相邻可执行阶段
        List<HrmPerformanceAssessmentStageDO> reviewStages = new ArrayList<>();
        BigDecimal carriedWeight = BigDecimal.ZERO;
        for (ReviewStage planStage : plan.getReviewStages()) {
            ResolvedReviewer reviewer = resolveReviewer(employee, planStage.getRater());
            // TODO @AI： ObjUtil.hasEmpty()
            // TODO @AI：无法解析的评分人权重合并到相邻可执行阶段 放到这里更好？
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
        // TODO @AI：为什么不批量插入？
        for (HrmPerformanceAssessmentStageDO stage : reviewStages) {
            stage.setSort(sort++);
            assessmentStageMapper.insert(stage);
        }

        // 3. 初始化结果审核、结果确认、申诉和结束阶段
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

        // TODO @AI：如果批量插入；有没可能 sort 最后批量处理就好了？
        assessmentStageMapper.insert(buildAssessmentStage(assessment.getId(),
                HrmPerformanceStageTypeEnum.END.getType(), "结束", null, null, sort));
    }

    @Override
    public HrmPerformanceAssessmentStageDO activateFirstReviewStage(HrmPerformanceAssessmentDO assessment) {
        // TODO @AI：方法内注释，1. 2. 这种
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
        if (Objects.equals(stage.getStatus(),
                HrmPerformanceAssessmentStageStatusEnum.NOT_PROCESSED.getStatus())) {
            stage.setStatus(HrmPerformanceAssessmentStageStatusEnum.PENDING.getStatus());
            assessmentStageMapper.updateById(stage);
        }
        assessment.setStageSort(stage.getSort()).setStageType(stage.getType());
        return stage;
    }

    @Override
    public HrmPerformanceAssessmentStageDO activateAssessmentStage(HrmPerformanceAssessmentDO assessment, Integer type) {
        return activateStage(assessment, type, null);
    }

    // ==================== 流程记录 ====================

    // TODO @AI：时间线为什么要结合操作日志？这块有什么优化方案么？有点怪。
    @Override
    public List<HrmPerformanceAssessmentProcessRecordRespVO> getProcessRecordList(
            Long userId, Long assessmentId) {
        // 1. 查询员工绩效考核和运行阶段
        HrmPerformanceAssessmentDO assessment = validateAssessmentProcessPermission(userId, assessmentId);
        List<HrmPerformanceAssessmentStageDO> assessmentStages =
                assessmentStageMapper.selectListByAssessmentId(assessmentId);
        Map<Long, HrmEmployeeDO> employeeMap = employeeService.getEmployeeMap(
                convertSet(assessmentStages, HrmPerformanceAssessmentStageDO::getHandlerEmployeeId));

        // 2. 拼接操作日志、阶段记录和业务记录
        List<HrmPerformanceAssessmentProcessRecordRespVO> records = new ArrayList<>();
        addOperateLogRecords(records, assessmentId);
        addStageRecords(records, assessmentStages, employeeMap);
        addBusinessRecords(records, assessment);
        records.sort(Comparator.comparing(HrmPerformanceAssessmentProcessRecordRespVO::getOperateTime,
                Comparator.nullsLast(Comparator.naturalOrder())));
        return records;
    }

    // TODO @AI：时间线为什么要结合操作日志？这块有什么优化方案么？有点怪。
    // TODO @AI：等确认了，在评审
    private void addOperateLogRecords(
            List<HrmPerformanceAssessmentProcessRecordRespVO> records, Long assessmentId) {
        OperateLogPageReqDTO reqDTO = new OperateLogPageReqDTO();
        reqDTO.setPageSize(PAGE_SIZE_NONE);
        reqDTO.setType(HRM_PERFORMANCE_TYPE);
        reqDTO.setBizId(assessmentId);
        PageResult<OperateLogRespDTO> pageResult = operateLogApi.getOperateLogPage(reqDTO);
        List<OperateLogRespDTO> logs = pageResult == null || pageResult.getList() == null
                ? Collections.emptyList() : pageResult.getList();
        Map<Long, AdminUserRespDTO> userMap = adminUserApi.getUserMap(
                convertSet(logs, OperateLogRespDTO::getUserId));
        for (OperateLogRespDTO log : logs) {
            AdminUserRespDTO user = userMap.get(log.getUserId());
            records.add(new HrmPerformanceAssessmentProcessRecordRespVO()
                    .setTitle(log.getSubType()).setContent(log.getAction())
                    .setSource(PROCESS_RECORD_SOURCE_OPERATE_LOG)
                    .setOperatorUserId(log.getUserId())
                    .setOperatorName(StringUtils.hasText(log.getUserName()) ? log.getUserName()
                            : user == null ? null : user.getNickname())
                    .setOperateTime(log.getCreateTime()));
        }
    }

    // TODO @AI：时间线为什么要结合操作日志？这块有什么优化方案么？有点怪。
    // TODO @AI：等确认了，在评审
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
            records.add(buildBusinessRecord(
                    stage.getName(), content,
                    getEmployeeName(employeeMap, stage.getHandlerEmployeeId()),
                    stage.getSubmitTime())
                    .setSource(PROCESS_RECORD_SOURCE_STAGE)
                    .setStatus(stage.getStatus())
                    .setOperatorUserId(stage.getHandlerUserId()));
        }
    }

    // TODO @AI：时间线为什么要结合操作日志？这块有什么优化方案么？有点怪。
    // TODO @AI：等确认了，在评审
    private void addBusinessRecords(
            List<HrmPerformanceAssessmentProcessRecordRespVO> records,
            HrmPerformanceAssessmentDO assessment) {
        records.add(buildBusinessRecord(
                "加入绩效计划", "已加入绩效考核", null, assessment.getCreateTime()));
        if (assessment.getAppealSubmitTime() != null
                && !hasNearbyOperateLog(records, HRM_PERFORMANCE_APPEAL_SUB_TYPE,
                assessment.getAppealSubmitTime())) {
            records.add(buildBusinessRecord("提交绩效申诉", assessment.getAppealReason(),
                    null, assessment.getAppealSubmitTime()));
        }
        if (assessment.getArchiveTime() != null) {
            records.add(buildBusinessRecord(
                    "绩效归档", "绩效考核已归档", null, assessment.getArchiveTime()));
        }
    }

    // TODO @AI：时间线为什么要结合操作日志？这块有什么优化方案么？有点怪。
    // TODO @AI：等确认了，在评审
    private HrmPerformanceAssessmentProcessRecordRespVO buildBusinessRecord(
            String title, String content, String operatorName, LocalDateTime operateTime) {
        return new HrmPerformanceAssessmentProcessRecordRespVO()
                .setTitle(title).setContent(StringUtils.hasText(content) ? content : "-")
                .setSource(PROCESS_RECORD_SOURCE_BUSINESS)
                .setOperatorName(operatorName).setOperateTime(operateTime);
    }

    // TODO @AI：时间线为什么要结合操作日志？这块有什么优化方案么？有点怪。
    // TODO @AI：等确认了，在评审
    private boolean hasNearbyOperateLog(
            List<HrmPerformanceAssessmentProcessRecordRespVO> records,
            String title, LocalDateTime operateTime) {
        return records.stream().anyMatch(record ->
                Objects.equals(record.getSource(), PROCESS_RECORD_SOURCE_OPERATE_LOG)
                        && Objects.equals(record.getTitle(), title)
                        && record.getOperateTime() != null
                        && Math.abs(Duration.between(
                        record.getOperateTime(), operateTime).getSeconds())
                        <= PROCESS_RECORD_MATCH_SECONDS);
    }

    private String getEmployeeName(Map<Long, HrmEmployeeDO> employeeMap, Long employeeId) {
        HrmEmployeeDO employee = employeeMap.get(employeeId);
        return employee == null ? null : employee.getName();
    }

    // ==================== 流程处理 ====================

    // TODO @AI：为什么不将 type 作为参数？这样减少一些方法了呀。
    @Override
    public List<HrmPerformanceAssessmentDO> getMyTargetConfirmationTaskList(Long userId) {
        return getMyTaskList(userId, HrmPerformanceStageTypeEnum.TARGET_CONFIRM.getType());
    }

    // TODO @AI：为什么不将 type 作为参数？这样减少一些方法了呀。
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

        // TODO @AI：这里是不是要注释成 2.1. 2.2 2.3 更清晰点？（有没其他地方也是类似的问题）
        // 2. 更新目标确认结果
        LocalDateTime now = LocalDateTime.now();
        boolean pass = Objects.equals(reqVO.getPass(), HrmPerformanceConfirmationResultEnum.PASS.getResult());
        stage.setStatus(pass ? HrmPerformanceAssessmentStageStatusEnum.PROCESSED.getStatus()
                : HrmPerformanceAssessmentStageStatusEnum.REJECTED.getStatus())
                .setComment(reqVO.getComment()).setSubmitTime(now);
        assessmentStageMapper.updateById(stage);
        assessment.setTargetConfirmationResult(reqVO.getPass())
                .setTargetConfirmationComment(reqVO.getComment()).setTargetConfirmationTime(now);
        if (pass) {
            assessment.setStageType(HrmPerformanceStageTypeEnum.EXECUTING.getType());
        } else {
            activateStage(assessment, HrmPerformanceStageTypeEnum.FILL_QUOTA.getType(), null);
        }
        assessmentMapper.updateById(assessment);

        // TODO @AI：这个是不是要加下注释；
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

        // TODO @AI：这里是不是要注释成 2.1. 2.2 2.3 更清晰点？（有没其他地方也是类似的问题）
        // 2. 完成结果确认
        LocalDateTime now = LocalDateTime.now();
        stage.setStatus(HrmPerformanceAssessmentStageStatusEnum.PROCESSED.getStatus())
                .setComment(reqVO.getComment()).setSubmitTime(now);
        assessmentStageMapper.updateById(stage);
        HrmPerformanceAssessmentStageDO endStage = completeEndStage(assessment, now);
        assessment.setResultComment(reqVO.getComment()).setResultConfirmationTime(now)
                .setProcessStatus(HrmPerformanceAssessmentProcessStatusEnum.FINISHED.getStatus())
                .setStageType(HrmPerformanceStageTypeEnum.END.getType()).setStageSort(endStage.getSort());
        assessmentMapper.updateById(assessment);

        // TODO @AI：这个是不是要加下注释；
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
        // TODO @AI：这里是不是要注释成 2.1. 2.2 2.3 更清晰点？（有没其他地方也是类似的问题）
        HrmPerformanceAssessmentStageDO resultConfirmStage = validatePendingStage(
                assessment.getId(), HrmPerformanceStageTypeEnum.RESULT_CONFIRM.getType(), null);
        resultConfirmStage.setStatus(HrmPerformanceAssessmentStageStatusEnum.APPEALED.getStatus());
        assessmentStageMapper.updateById(resultConfirmStage);
        LocalDateTime now = LocalDateTime.now();
        HrmPerformanceAssessmentStageDO appealStage = activateStage(assessment,
                HrmPerformanceStageTypeEnum.APPEAL_CONFIRM.getType(),
                now.plusDays(plan.getAppealTimeoutDays()));
        // TODO @AI：转换后，批量插入？
        for (Long reviewStageId : reqVO.getReviewStageIds()) {
            HrmPerformanceAssessmentAppealRecordDO appealRecord = new HrmPerformanceAssessmentAppealRecordDO();
            appealRecord.setAssessmentId(assessment.getId()).setStageId(reviewStageId)
                    .setStatus(HrmPerformanceAppealRecordStatusEnum.NOT_PROCESSED.getStatus());
            assessmentAppealRecordMapper.insert(appealRecord);
        }
        // TODO @AI：是不是 new 出来，在更新？其他地方是不是也有类似问题
        assessment.setAppealReason(reqVO.getAppealReason()).setAppealFileUrls(reqVO.getAppealFileUrls())
                .setAppealSubmitTime(now).setAppealStatus(HrmPerformanceAppealStatusEnum.PENDING.getStatus())
                .setAppealTime(null).setAppealComment(null)
                .setProcessStatus(HrmPerformanceAssessmentProcessStatusEnum.PROCESSING.getStatus())
                .setStageType(HrmPerformanceStageTypeEnum.APPEAL_CONFIRM.getType())
                .setStageSort(appealStage.getSort());
        assessmentMapper.updateById(assessment);

        // TODO @AI：这个是不是要加下注释；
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
        // TODO @AI：这里是不是要注释成 2.1. 2.2 2.3 更清晰点？（有没其他地方也是类似的问题）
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

        // TODO @AI：这个是不是要加下注释；
        refreshPlanCompletionState(assessment.getPlanId());

        // TODO @AI：这个是不是要加下注释；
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

    // TODO @AI：是不是查询出来，在 Job 那；然后逐个处理哈？不然一个事务太大了。
    @Override
    @Transactional(rollbackFor = Exception.class)
    public void processAppealTimeout() {
        // 1. 查询超时的申诉阶段、员工绩效考核和绩效计划
        LocalDateTime now = LocalDateTime.now();
        List<HrmPerformanceAssessmentStageDO> stages = assessmentStageMapper
                .selectListByTypeAndStatusAndDeadlineTimeBefore(
                        HrmPerformanceStageTypeEnum.APPEAL_CONFIRM.getType(),
                        HrmPerformanceAssessmentStageStatusEnum.PENDING.getStatus(), now);
        if (CollUtil.isEmpty(stages)) {
            return;
        }
        List<HrmPerformanceAssessmentDO> assessments = assessmentMapper.selectByIds(
                convertSet(stages, HrmPerformanceAssessmentStageDO::getAssessmentId));
        Map<Long, HrmPerformanceAssessmentDO> assessmentMap =
                convertMap(assessments, HrmPerformanceAssessmentDO::getId);
        Map<Long, HrmPerformancePlanDO> planMap = planService.getPlanMap(
                convertSet(assessments, HrmPerformanceAssessmentDO::getPlanId));

        // 2. 处理超时的绩效申诉
        for (HrmPerformanceAssessmentStageDO stage : stages) {
            HrmPerformanceAssessmentDO assessment = assessmentMap.get(stage.getAssessmentId());
            if (assessment == null || ObjUtil.notEqual(assessment.getStageType(),
                    HrmPerformanceStageTypeEnum.APPEAL_CONFIRM.getType())) {
                continue;
            }
            HrmPerformancePlanDO plan = planMap.get(assessment.getPlanId());
            if (plan == null || ObjUtil.notEqual(plan.getStatus(), HrmPerformancePlanStatusEnum.RUNNING.getStatus())) {
                continue;
            }
            Integer pass = Objects.equals(plan.getAppealTimeoutAction(),
                    HrmPerformanceAppealTimeoutActionEnum.APPROVE.getAction())
                    ? HrmPerformanceConfirmationResultEnum.PASS.getResult()
                    : HrmPerformanceConfirmationResultEnum.REJECT.getResult();
            handleAppeal(plan, assessment, stage, pass, "申诉确认超期，系统自动处理");
        }
    }

    // TODO @AI：方法注释
    private void handleResultAudit(HrmPerformancePlanDO plan, HrmPerformanceAssessmentDO assessment,
                                   HrmPerformanceAssessmentStageDO stage, Integer pass,
                                   String comment, List<Long> reviewStageIds) {
        // TODO @AI：代码内注释；
        validateConfirmValue(pass, true);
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
        assessmentMapper.updateById(assessment);
        refreshPlanCompletionState(assessment.getPlanId());
    }

    // TODO @AI：方法注释
    private HrmPerformanceAssessmentStageDO completeResultAudit(
            HrmPerformancePlanDO plan, HrmPerformanceAssessmentDO assessment, LocalDateTime now) {
        // TODO @AI：代码内注释；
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
            // TODO @AI：两行注释，合并成 1 行？
            // 申诉发生在绩效面谈之后，重评完成时直接重新激活结果确认；
            // 首次审核完成则等待发起面谈。
            return interviewStarted
                    ? activateStage(assessment, HrmPerformanceStageTypeEnum.RESULT_CONFIRM.getType(), null) : null;
        }
        HrmPerformanceAssessmentStageDO endStage = completeEndStage(assessment, now);
        assessment.setProcessStatus(HrmPerformanceAssessmentProcessStatusEnum.FINISHED.getStatus())
                .setStageType(HrmPerformanceStageTypeEnum.END.getType()).setStageSort(endStage.getSort());
        return null;
    }

    // TODO @AI：方法注释
    private void handleAppeal(HrmPerformancePlanDO plan, HrmPerformanceAssessmentDO assessment,
                              HrmPerformanceAssessmentStageDO stage, Integer pass, String comment) {
        // TODO @AI：代码内注释；
        validateConfirmValue(pass, true);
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
        assessmentMapper.updateById(assessment);
        refreshPlanCompletionState(assessment.getPlanId());
    }

    // TODO @AI：方法注释
    private boolean reopenReviewStages(HrmPerformanceAssessmentDO assessment, List<Long> selectedStageIds) {
        // TODO @AI：代码内注释；
        List<HrmPerformanceAssessmentStageDO> reviewStages =
                assessmentStageMapper.selectListByAssessmentIdAndTypes(
                        assessment.getId(), REVIEW_TYPES);
        List<HrmPerformanceAssessmentStageDO> completedStages = filterList(reviewStages,
                stage -> Objects.equals(stage.getStatus(),
                        HrmPerformanceAssessmentStageStatusEnum.PROCESSED.getStatus()));
        Set<Long> selectedIdSet = selectedStageIds == null
                ? Collections.emptySet() : new HashSet<>(selectedStageIds);
        // TODO @AI：CollectionUtils 或者 CollUtil getfirst 能不能简化下；
        HrmPerformanceAssessmentStageDO firstStage = completedStages.stream()
                .filter(stage -> selectedIdSet.contains(stage.getId()))
                .min(Comparator.comparing(stage -> ObjUtil.defaultIfNull(stage.getSort(), 0))).orElse(null);
        if (firstStage == null) {
            return false;
        }
        for (HrmPerformanceAssessmentStageDO stage : completedStages) {
            // TODO @AI：这种防御性，可以去掉把。看看还有没其他地方也是类似的防御性，可以都清理掉；
            if (ObjUtil.defaultIfNull(stage.getSort(), 0)
                    < ObjUtil.defaultIfNull(firstStage.getSort(), 0)) {
                continue;
            }
            assessmentQuotaScoreMapper.deleteByAssessmentStageId(stage.getId());
            assessmentStageMapper.update(null, new LambdaUpdateWrapper<HrmPerformanceAssessmentStageDO>()
                    .eq(HrmPerformanceAssessmentStageDO::getId, stage.getId())
                    .set(HrmPerformanceAssessmentStageDO::getStatus,
                            Objects.equals(stage.getId(), firstStage.getId())
                                    ? HrmPerformanceAssessmentStageStatusEnum.PENDING.getStatus()
                                    : HrmPerformanceAssessmentStageStatusEnum.NOT_PROCESSED.getStatus())
                    .set(HrmPerformanceAssessmentStageDO::getScore, null)
                    .set(HrmPerformanceAssessmentStageDO::getComment, null)
                    .set(HrmPerformanceAssessmentStageDO::getRejectReason, null)
                    .set(HrmPerformanceAssessmentStageDO::getSubmitTime, null));
        }
        resetProcessStages(assessment.getId(), HrmPerformanceStageTypeEnum.RESULT_AUDIT.getType());
        resetProcessStages(assessment.getId(), HrmPerformanceStageTypeEnum.APPEAL_CONFIRM.getType());
        assessment.setProcessStatus(HrmPerformanceAssessmentProcessStatusEnum.PROCESSING.getStatus())
                .setStageSort(firstStage.getSort()).setStageType(firstStage.getType());
        return true;
    }

    // TODO @AI：方法注释、方法内注释
    private List<Long> completeAppealRecords(Long assessmentId) {
        List<HrmPerformanceAssessmentAppealRecordDO> records = assessmentAppealRecordMapper
                .selectListByAssessmentIdAndStatus(assessmentId,
                        HrmPerformanceAppealRecordStatusEnum.NOT_PROCESSED.getStatus());
        for (HrmPerformanceAssessmentAppealRecordDO record : records) {
            record.setStatus(HrmPerformanceAppealRecordStatusEnum.PROCESSED.getStatus());
            assessmentAppealRecordMapper.updateById(record);
        }
        return convertList(records, HrmPerformanceAssessmentAppealRecordDO::getStageId);
    }

    // TODO @AI：方法注释、方法内注释
    private void resetProcessStages(Long assessmentId, Integer type) {
        List<HrmPerformanceAssessmentStageDO> stages =
                assessmentStageMapper.selectListByAssessmentIdAndType(assessmentId, type);
        for (HrmPerformanceAssessmentStageDO stage : stages) {
            // TODO @AI：这个需要拿到 mybatis plus mapper 里操作，不要在 service 做这种操作；
            assessmentStageMapper.update(null, new LambdaUpdateWrapper<HrmPerformanceAssessmentStageDO>()
                    .eq(HrmPerformanceAssessmentStageDO::getId, stage.getId())
                    .set(HrmPerformanceAssessmentStageDO::getStatus,
                            HrmPerformanceAssessmentStageStatusEnum.NOT_PROCESSED.getStatus())
                    .set(HrmPerformanceAssessmentStageDO::getComment, null)
                    .set(HrmPerformanceAssessmentStageDO::getRejectReason, null)
                    .set(HrmPerformanceAssessmentStageDO::getSubmitTime, null)
                    .set(HrmPerformanceAssessmentStageDO::getDeadlineTime, null));
        }
    }

    // TODO @AI：方法注释、方法内注释
    private void clearFinalResult(HrmPerformanceAssessmentDO assessment) {
        assessment.setScore(null).setResultLevel(null).setCoefficient(BigDecimal.ONE);
        // TODO @AI：这个需要拿到 mybatis plus mapper 里操作，不要在 service 做这种操作；
        assessmentMapper.update(null, new LambdaUpdateWrapper<HrmPerformanceAssessmentDO>()
                .eq(HrmPerformanceAssessmentDO::getId, assessment.getId())
                .set(HrmPerformanceAssessmentDO::getScore, null)
                .set(HrmPerformanceAssessmentDO::getResultLevel, null)
                .set(HrmPerformanceAssessmentDO::getCoefficient, BigDecimal.ONE));
        // TODO @AI：这个需要拿到 mybatis plus mapper 里操作，不要在 service 做这种操作；
        assessmentQuotaMapper.update(null, new LambdaUpdateWrapper<HrmPerformanceAssessmentQuotaDO>()
                .eq(HrmPerformanceAssessmentQuotaDO::getAssessmentId, assessment.getId())
                .set(HrmPerformanceAssessmentQuotaDO::getFinalScore, null));
    }

    // TODO @AI：方法注释、方法内注释
    private HrmPerformanceAssessmentStageDO completeEndStage(
            HrmPerformanceAssessmentDO assessment, LocalDateTime submitTime) {
        List<HrmPerformanceAssessmentStageDO> stages =
                assessmentStageMapper.selectListByAssessmentIdAndType(
                        assessment.getId(), HrmPerformanceStageTypeEnum.END.getType());
        HrmPerformanceAssessmentStageDO stage = CollUtil.getFirst(stages);
        if (stage == null) {
            throw exception(PERFORMANCE_STAGE_ACTION_INVALID);
        }
        stage.setStatus(HrmPerformanceAssessmentStageStatusEnum.PROCESSED.getStatus())
                .setSubmitTime(submitTime);
        assessmentStageMapper.updateById(stage);
        return stage;
    }

    // TODO @AI：方法注释、方法内注释
    private int initializeHandlerStages(
            List<HandlerStage> handlerStages, HrmPerformanceAssessmentDO assessment,
            HrmEmployeeDO employee, Integer stageType, String stageName, int beginSort) {
        if (CollUtil.isEmpty(handlerStages)) {
            throw exception(PERFORMANCE_PROCESS_CONFIG_INVALID);
        }
        int sort = beginSort;
        for (int i = 0; i < handlerStages.size(); i++) {
            ResolvedReviewer handler = resolveReviewer(employee, handlerStages.get(i));
            if (handler == null || handler.getUserId() == null) {
                throw exception(PERFORMANCE_PROCESS_CONFIG_INVALID);
            }
            String name = handlerStages.size() == 1 ? stageName : stageName + "（第" + (i + 1) + "级）";
            assessmentStageMapper.insert(buildAssessmentStage(assessment.getId(), stageType, name,
                    handler.getEmployeeId(), handler.getUserId(), sort++));
        }
        return sort;
    }

    private HrmPerformanceAssessmentStageDO buildAssessmentStage(
            Long assessmentId, Integer type, String name,
            Long handlerEmployeeId, Long handlerUserId, Integer sort) {
        return new HrmPerformanceAssessmentStageDO().setAssessmentId(assessmentId)
                .setType(type).setName(name)
                .setHandlerEmployeeId(handlerEmployeeId).setHandlerUserId(handlerUserId)
                .setSort(sort)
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
        return resolveReviewer(employee, handlerStage.getType(), handlerStage.getLevel(),
                handlerStage.getEmployeeId());
    }

    // TODO @AI：方法注释、方法内注释
    private ResolvedReviewer resolveReviewer(
            HrmEmployeeDO employee, Integer raterType, Integer raterLevel,
            Long raterEmployeeId) {
        if (Objects.equals(raterType, HrmPerformanceRaterTypeEnum.SELF.getType())) {
            return new ResolvedReviewer(employee.getId(), employee.getUserId());
        }
        if (Objects.equals(raterType, HrmPerformanceRaterTypeEnum.SPECIFIED.getType())) {
            HrmEmployeeDO reviewer = employeeService.getEmployee(raterEmployeeId);
            return reviewer == null
                    ? null : new ResolvedReviewer(reviewer.getId(), reviewer.getUserId());
        }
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
            // TODO @AI：dept 非空
            if (dept.getLeaderUserId() == null) {
                return null;
            }
            Long leaderUserId = dept.getLeaderUserId();
            HrmEmployeeDO reviewer = employeeService.getEmployeeByUserId(leaderUserId);
            return new ResolvedReviewer(reviewer == null ? null : reviewer.getId(), leaderUserId);
        }
        return null;
    }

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

    // TODO @AI：方法注释、方法内注释
    private HrmPerformanceAssessmentDO getTask(Long userId, Long id, Integer type) {
        HrmPerformanceAssessmentDO assessment = validateAssessmentExists(id);
        validatePlanRunning(assessment);
        validateStageType(assessment, type);
        HrmPerformanceAssessmentStageDO stage = validatePendingStage(id, type, null);
        validateStageHandler(userId, stage);
        return assessment;
    }

    // TODO @AI：方法注释、方法内注释
    private HrmPerformanceAssessmentStageDO activateStage(
            HrmPerformanceAssessmentDO assessment, Integer type, LocalDateTime deadlineTime) {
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
        stage.setStatus(HrmPerformanceAssessmentStageStatusEnum.PENDING.getStatus())
                .setDeadlineTime(deadlineTime).setComment(null).setRejectReason(null).setSubmitTime(null);
        assessmentStageMapper.updateById(stage);
        assessment.setStageType(type).setStageSort(stage.getSort());
        return stage;
    }

    // TODO @AI：方法注释、方法内注释
    private HrmPerformanceAssessmentStageDO activateNextStage(
            HrmPerformanceAssessmentDO assessment, HrmPerformanceAssessmentStageDO currentStage,
            LocalDateTime deadlineTime) {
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
        nextStage.setStatus(HrmPerformanceAssessmentStageStatusEnum.PENDING.getStatus())
                .setDeadlineTime(deadlineTime);
        assessmentStageMapper.updateById(nextStage);
        return nextStage;
    }

    // TODO @AI：方法注释、方法内注释
    private HrmPerformanceAssessmentStageDO validatePendingStage(
            Long assessmentId, Integer type, Long stageId) {
        List<HrmPerformanceAssessmentStageDO> stages =
                assessmentStageMapper.selectListByAssessmentIdAndType(assessmentId, type);
        HrmPerformanceAssessmentStageDO stage = CollUtil.findOne(stages,
                item -> (stageId == null || Objects.equals(item.getId(), stageId))
                        && Objects.equals(item.getStatus(),
                        HrmPerformanceAssessmentStageStatusEnum.PENDING.getStatus()));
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

    // TODO @AI：方法注释、方法内注释
    private void validateReviewStageIds(Long assessmentId, List<Long> reviewStageIds) {
        if (CollUtil.isEmpty(reviewStageIds)) {
            throw exception(PERFORMANCE_DATA_ILLEGAL);
        }
        List<HrmPerformanceAssessmentStageDO> stages =
                assessmentStageMapper.selectListByAssessmentIdAndTypes(assessmentId, REVIEW_TYPES);
        Set<Long> completedStageIds = convertSet(stages, HrmPerformanceAssessmentStageDO::getId,
                stage -> Objects.equals(stage.getStatus(),
                        HrmPerformanceAssessmentStageStatusEnum.PROCESSED.getStatus()));
        if (!completedStageIds.containsAll(reviewStageIds)) {
            throw exception(PERFORMANCE_DATA_ILLEGAL);
        }
    }

    // TODO @AI：方法注释、方法内注释
    private void refreshPlanCompletionState(Long planId) {
        HrmPerformancePlanDO plan = validatePlanExists(planId);
        if (ObjUtil.notEqual(plan.getStatus(), HrmPerformancePlanStatusEnum.RUNNING.getStatus())) {
            return;
        }
        List<HrmPerformanceAssessmentDO> assessments = assessmentMapper.selectListByPlanId(planId);
        if (CollUtil.isEmpty(assessments)) {
            return;
        }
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
        planService.updatePlanStageTypeAndOperationType(planId, stageType, operationType);
    }

    // TODO @AI：方法注释、方法内注释
    private boolean isInterviewReady(HrmPerformancePlanDO plan,
                                     List<HrmPerformanceAssessmentDO> assessments) {
        if (!Boolean.TRUE.equals(plan.getResultConfirmation()) || !assessments.stream().allMatch(assessment ->
                Objects.equals(assessment.getStageType(), HrmPerformanceStageTypeEnum.RESULT_CONFIRM.getType())
                        && (!Boolean.TRUE.equals(plan.getResultAudit()) || Objects.equals(
                        assessment.getResultAuditStatus(), HrmPerformanceResultAuditStatusEnum.PASS.getStatus())))) {
            return false;
        }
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

    // TODO @AI：方法注释、方法内注释
    private HrmPerformanceAssessmentDO validateAssessmentProcessPermission(Long userId, Long assessmentId) {
        HrmPerformanceAssessmentDO assessment = validateAssessmentExists(assessmentId);
        HrmEmployeeDO employee = getEmployee(assessment.getEmployeeId());
        boolean owner = employee != null && Objects.equals(employee.getUserId(), userId);
        // TODO @AI：CollUtil anyMatch
        List<HrmPerformanceAssessmentStageDO> stages =
                assessmentStageMapper.selectListByAssessmentId(assessmentId);
        boolean handler = stages.stream()
                .anyMatch(stage -> Objects.equals(stage.getHandlerUserId(), userId));
        boolean planManager = permissionApi.hasAnyPermissions(userId, PERFORMANCE_PLAN_QUERY_PERMISSION);
        // TODO @AI：false 去比较，减少取反
        if (!owner && !handler && !planManager) {
            throw exception(PERFORMANCE_ASSESSMENT_NOT_EXISTS);
        }
        return assessment;
    }

    private HrmEmployeeDO validateOwnAssessment(Long userId, HrmPerformanceAssessmentDO assessment) {
        HrmEmployeeDO employee = getEmployee(assessment.getEmployeeId());
        if (employee == null || ObjUtil.notEqual(employee.getUserId(), userId)) {
            throw exception(PERFORMANCE_ASSESSMENT_NOT_EXISTS);
        }
        return employee;
    }

    // TODO @AI：已经判空，不用做这种防御性编程。你看看其他地方，是不是也有类似问题；
    private HrmEmployeeDO getEmployee(Long employeeId) {
        return employeeId == null ? null : employeeService.getEmployee(employeeId);
    }

    @Getter
    @AllArgsConstructor
    private static class ResolvedReviewer {

        private final Long employeeId;
        private final Long userId;

    }

}
