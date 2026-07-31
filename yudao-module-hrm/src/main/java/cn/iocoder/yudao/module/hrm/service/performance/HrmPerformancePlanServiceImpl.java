package cn.iocoder.yudao.module.hrm.service.performance;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.ObjUtil;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.common.util.object.BeanUtils;
import cn.iocoder.yudao.module.hrm.controller.admin.employee.vo.employee.HrmEmployeeListReqVO;
import cn.iocoder.yudao.module.hrm.controller.admin.performance.vo.assessment.HrmPerformanceAssessmentBatchReqVO;
import cn.iocoder.yudao.module.hrm.controller.admin.performance.vo.plan.HrmPerformancePlanPageReqVO;
import cn.iocoder.yudao.module.hrm.controller.admin.performance.vo.plan.HrmPerformancePlanSaveReqVO;
import cn.iocoder.yudao.module.hrm.dal.dataobject.employee.HrmEmployeeDO;
import cn.iocoder.yudao.module.hrm.dal.dataobject.performance.HrmPerformanceAssessmentTemplateDO;
import cn.iocoder.yudao.module.hrm.dal.dataobject.performance.HrmPerformancePlanDO;
import cn.iocoder.yudao.module.hrm.dal.dataobject.performance.HrmPerformancePlanDO.HandlerStage;
import cn.iocoder.yudao.module.hrm.dal.dataobject.performance.HrmPerformancePlanDO.ReviewStage;
import cn.iocoder.yudao.module.hrm.dal.dataobject.performance.HrmPerformancePlanDO.Scope;
import cn.iocoder.yudao.module.hrm.dal.dataobject.performance.HrmPerformanceResultTemplateDO;
import cn.iocoder.yudao.module.hrm.dal.mysql.performance.HrmPerformancePlanMapper;
import cn.iocoder.yudao.module.hrm.enums.performance.HrmPerformancePlanOperationTypeEnum;
import cn.iocoder.yudao.module.hrm.enums.performance.HrmPerformancePlanScopeTypeEnum;
import cn.iocoder.yudao.module.hrm.enums.performance.HrmPerformancePlanStatusEnum;
import cn.iocoder.yudao.module.hrm.enums.performance.HrmPerformanceRaterTypeEnum;
import cn.iocoder.yudao.module.hrm.enums.performance.HrmPerformanceStageTypeEnum;
import cn.iocoder.yudao.module.hrm.service.employee.HrmEmployeeService;
import cn.iocoder.yudao.module.system.api.dept.DeptApi;
import com.mzt.logapi.context.LogRecordContext;
import com.mzt.logapi.starter.annotation.LogRecord;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.validation.annotation.Validated;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;

import static cn.iocoder.yudao.framework.common.exception.util.ServiceExceptionUtil.exception;
import static cn.iocoder.yudao.framework.common.util.collection.CollectionUtils.convertList;
import static cn.iocoder.yudao.framework.common.util.collection.CollectionUtils.convertSet;
import static cn.iocoder.yudao.framework.common.util.object.ObjectUtils.notEqualsAny;
import static cn.iocoder.yudao.module.hrm.enums.ErrorCodeConstants.PERFORMANCE_PLAN_NAME_DUPLICATE;
import static cn.iocoder.yudao.module.hrm.enums.ErrorCodeConstants.PERFORMANCE_PLAN_NOT_EXISTS;
import static cn.iocoder.yudao.module.hrm.enums.ErrorCodeConstants.PERFORMANCE_PLAN_STARTED_CANNOT_MODIFY;
import static cn.iocoder.yudao.module.hrm.enums.ErrorCodeConstants.PERFORMANCE_PLAN_STATUS_NOT_ALLOW_DELETE;
import static cn.iocoder.yudao.module.hrm.enums.ErrorCodeConstants.PERFORMANCE_STAGE_ACTION_INVALID;
import static cn.iocoder.yudao.module.hrm.enums.LogRecordConstants.HRM_PERFORMANCE_PLAN_ARCHIVE_SUB_TYPE;
import static cn.iocoder.yudao.module.hrm.enums.LogRecordConstants.HRM_PERFORMANCE_PLAN_ARCHIVE_SUCCESS;
import static cn.iocoder.yudao.module.hrm.enums.LogRecordConstants.HRM_PERFORMANCE_PLAN_CREATE_SUB_TYPE;
import static cn.iocoder.yudao.module.hrm.enums.LogRecordConstants.HRM_PERFORMANCE_PLAN_CREATE_SUCCESS;
import static cn.iocoder.yudao.module.hrm.enums.LogRecordConstants.HRM_PERFORMANCE_PLAN_DELETE_SUB_TYPE;
import static cn.iocoder.yudao.module.hrm.enums.LogRecordConstants.HRM_PERFORMANCE_PLAN_DELETE_SUCCESS;
import static cn.iocoder.yudao.module.hrm.enums.LogRecordConstants.HRM_PERFORMANCE_PLAN_INTERVIEW_SUB_TYPE;
import static cn.iocoder.yudao.module.hrm.enums.LogRecordConstants.HRM_PERFORMANCE_PLAN_INTERVIEW_SUCCESS;
import static cn.iocoder.yudao.module.hrm.enums.LogRecordConstants.HRM_PERFORMANCE_PLAN_OPEN_SCORING_SUB_TYPE;
import static cn.iocoder.yudao.module.hrm.enums.LogRecordConstants.HRM_PERFORMANCE_PLAN_OPEN_SCORING_SUCCESS;
import static cn.iocoder.yudao.module.hrm.enums.LogRecordConstants.HRM_PERFORMANCE_PLAN_START_SUB_TYPE;
import static cn.iocoder.yudao.module.hrm.enums.LogRecordConstants.HRM_PERFORMANCE_PLAN_START_SUCCESS;
import static cn.iocoder.yudao.module.hrm.enums.LogRecordConstants.HRM_PERFORMANCE_PLAN_TERMINATE_SUB_TYPE;
import static cn.iocoder.yudao.module.hrm.enums.LogRecordConstants.HRM_PERFORMANCE_PLAN_TERMINATE_SUCCESS;
import static cn.iocoder.yudao.module.hrm.enums.LogRecordConstants.HRM_PERFORMANCE_PLAN_TYPE;
import static cn.iocoder.yudao.module.hrm.enums.LogRecordConstants.HRM_PERFORMANCE_PLAN_UPDATE_SUB_TYPE;
import static cn.iocoder.yudao.module.hrm.enums.LogRecordConstants.HRM_PERFORMANCE_PLAN_UPDATE_SUCCESS;

/**
 * HRM 绩效计划 Service 实现类
 *
 * @author 芋道源码
 */
@Service
@Validated
public class HrmPerformancePlanServiceImpl implements HrmPerformancePlanService {

    @Resource
    private HrmPerformancePlanMapper performancePlanMapper;

    @Resource
    private HrmPerformanceAssessmentService performanceAssessmentService;
    @Resource
    private HrmPerformanceAssessmentTemplateService performanceAssessmentTemplateService;
    @Resource
    private HrmPerformanceResultTemplateService performanceResultTemplateService;
    @Resource
    private HrmEmployeeService employeeService;

    @Resource
    private DeptApi deptApi;

    @Override
    @Transactional(rollbackFor = Exception.class)
    @LogRecord(type = HRM_PERFORMANCE_PLAN_TYPE, subType = HRM_PERFORMANCE_PLAN_CREATE_SUB_TYPE,
            bizNo = "{{#performancePlan.id}}", success = HRM_PERFORMANCE_PLAN_CREATE_SUCCESS)
    public Long createPerformancePlan(HrmPerformancePlanSaveReqVO reqVO) {
        // 1. 校验计划配置
        validateNameUnique(null, reqVO.getName());
        HrmPerformanceAssessmentTemplateDO assessmentTemplate =
                performanceAssessmentTemplateService.validateAssessmentTemplateExists(reqVO.getAssessmentTemplateId());
        HrmPerformanceResultTemplateDO resultTemplate =
                performanceResultTemplateService.validateResultTemplateExists(reqVO.getResultTemplateId());
        validatePlanReferences(reqVO);

        // 2. 创建绩效计划
        reqVO.getAssessmentConfig().setName(assessmentTemplate.getName());
        reqVO.getResultConfig().setName(resultTemplate.getName());
        HrmPerformancePlanDO plan = buildPerformancePlanDO(reqVO)
                .setStatus(HrmPerformancePlanStatusEnum.NOT_STARTED.getStatus())
                .setStageType(HrmPerformanceStageTypeEnum.NOT_STARTED.getType())
                .setOperationType(null);
        performancePlanMapper.insert(plan);

        // 3. 创建员工绩效考核
        performanceAssessmentService.addAssessmentList(plan, resolvePlanScopeEmployeeIds(plan));

        // 4. 记录操作日志上下文
        LogRecordContext.putVariable("performancePlan", plan);
        return plan.getId();
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    @LogRecord(type = HRM_PERFORMANCE_PLAN_TYPE, subType = HRM_PERFORMANCE_PLAN_UPDATE_SUB_TYPE,
            bizNo = "{{#performancePlan.id}}", success = HRM_PERFORMANCE_PLAN_UPDATE_SUCCESS)
    public void updatePlan(HrmPerformancePlanSaveReqVO reqVO) {
        // 1. 校验计划配置
        HrmPerformancePlanDO oldPlan = validatePlanEditable(reqVO.getId());
        validateNameUnique(reqVO.getId(), reqVO.getName());
        HrmPerformanceAssessmentTemplateDO assessmentTemplate =
                performanceAssessmentTemplateService.validateAssessmentTemplateExists(reqVO.getAssessmentTemplateId());
        HrmPerformanceResultTemplateDO resultTemplate =
                performanceResultTemplateService.validateResultTemplateExists(reqVO.getResultTemplateId());
        validatePlanReferences(reqVO);

        // 2. 更新绩效计划，并保留内部维护的排除员工范围
        reqVO.getAssessmentConfig().setName(assessmentTemplate.getName());
        reqVO.getResultConfig().setName(resultTemplate.getName());
        HrmPerformancePlanDO plan = buildPerformancePlanDO(reqVO)
                .setStatus(oldPlan.getStatus()).setStageType(oldPlan.getStageType())
                .setOperationType(oldPlan.getOperationType());
        // 排除范围不由计划表单提交，需要从原计划合并到本次更新数据
        List<Scope> scopes = new ArrayList<>(plan.getScopes());
        Scope excludedScope = CollUtil.findOne(oldPlan.getScopes(),
                scope -> Objects.equals(scope.getType(), HrmPerformancePlanScopeTypeEnum.EXCLUDED_EMPLOYEE.getType()));
        if (excludedScope != null) {
            scopes.add(excludedScope);
        }
        plan.setScopes(scopes);
        performancePlanMapper.updateById(plan);

        // 3. 同步员工绩效考核
        performanceAssessmentService.syncAssessmentList(plan, resolvePlanScopeEmployeeIds(plan));

        // 4. 记录操作日志上下文
        LogRecordContext.putVariable("performancePlan", plan);
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    @LogRecord(type = HRM_PERFORMANCE_PLAN_TYPE, subType = HRM_PERFORMANCE_PLAN_DELETE_SUB_TYPE,
            bizNo = "{{#performancePlan.id}}", success = HRM_PERFORMANCE_PLAN_DELETE_SUCCESS)
    public void deletePlan(Long id) {
        // 1. 校验计划可以删除
        HrmPerformancePlanDO plan = validatePlanExists(id);
        // 仅未开始或已归档的计划允许删除
        if (notEqualsAny(plan.getStatus(),
                HrmPerformancePlanStatusEnum.DRAFT.getStatus(),
                HrmPerformancePlanStatusEnum.NOT_STARTED.getStatus(),
                HrmPerformancePlanStatusEnum.ARCHIVED.getStatus())) {
            throw exception(PERFORMANCE_PLAN_STATUS_NOT_ALLOW_DELETE);
        }

        // 2. 删除员工绩效考核和计划
        performanceAssessmentService.deleteAssessmentListByPlanId(id);
        performancePlanMapper.deleteById(id);

        // 3. 记录操作日志上下文
        LogRecordContext.putVariable("performancePlan", plan);
    }

    @Override
    public HrmPerformancePlanDO getPlan(Long id) {
        return performancePlanMapper.selectById(id);
    }

    @Override
    public PageResult<HrmPerformancePlanDO> getPlanPage(HrmPerformancePlanPageReqVO reqVO) {
        return performancePlanMapper.selectPage(reqVO);
    }

    @Override
    public List<HrmPerformancePlanDO> getPlanList(Collection<Long> ids) {
        if (CollUtil.isEmpty(ids)) {
            return Collections.emptyList();
        }
        return performancePlanMapper.selectByIds(ids);
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void addPerformancePlanEmployees(HrmPerformanceAssessmentBatchReqVO reqVO) {
        // 1. 校验计划和员工
        HrmPerformancePlanDO plan = validatePlanEditable(reqVO.getPlanId());
        employeeService.validateEmployeeListExists(reqVO.getEmployeeIds());

        // 2. 从排除范围移除员工
        updatePlanExcludedEmployeeIds(plan, reqVO.getEmployeeIds(), false);

        // 3. 添加员工绩效考核
        performanceAssessmentService.addAssessmentList(plan, reqVO.getEmployeeIds());
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void removePerformancePlanEmployees(HrmPerformanceAssessmentBatchReqVO reqVO) {
        // 1. 校验计划和员工
        HrmPerformancePlanDO plan = validatePlanEditable(reqVO.getPlanId());
        if (CollUtil.isEmpty(reqVO.getEmployeeIds())) {
            return;
        }
        employeeService.validateEmployeeListExists(reqVO.getEmployeeIds());

        // 2. 记录排除范围
        updatePlanExcludedEmployeeIds(plan, reqVO.getEmployeeIds(), true);

        // 3. 删除员工绩效考核
        performanceAssessmentService.deleteAssessmentList(plan.getId(), reqVO.getEmployeeIds());
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    @LogRecord(type = HRM_PERFORMANCE_PLAN_TYPE, subType = HRM_PERFORMANCE_PLAN_START_SUB_TYPE,
            bizNo = "{{#performancePlan.id}}", success = HRM_PERFORMANCE_PLAN_START_SUCCESS)
    public void startPlan(Long id) {
        // 1. 校验计划并补齐参评员工
        HrmPerformancePlanDO plan = validatePlanEditable(id);
        performanceAssessmentService.addAssessmentList(plan, resolvePlanScopeEmployeeIds(plan));

        // 2. 启动员工绩效考核
        Integer initialStage = performanceAssessmentService.startAssessmentList(plan);

        // 3. 更新计划状态
        performancePlanMapper.updateById(new HrmPerformancePlanDO().setId(id)
                .setStatus(HrmPerformancePlanStatusEnum.RUNNING.getStatus()));
        performancePlanMapper.updateStageTypeAndOperationTypeById(id, initialStage,
                Objects.equals(initialStage, HrmPerformanceStageTypeEnum.EXECUTING.getType())
                        ? HrmPerformancePlanOperationTypeEnum.START_SCORING.getType() : null);

        // 4. 记录操作日志上下文
        LogRecordContext.putVariable("performancePlan", plan);
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    @LogRecord(type = HRM_PERFORMANCE_PLAN_TYPE, subType = HRM_PERFORMANCE_PLAN_OPEN_SCORING_SUB_TYPE,
            bizNo = "{{#performancePlan.id}}", success = HRM_PERFORMANCE_PLAN_OPEN_SCORING_SUCCESS)
    public void openPerformancePlanScoring(Long id) {
        // 1. 开启员工绩效评分
        HrmPerformancePlanDO plan = validatePlanExists(id);
        Integer stageType = performanceAssessmentService.openAssessmentScoring(plan);

        // 2. 更新计划阶段
        performancePlanMapper.updateStageTypeAndOperationTypeById(id, stageType, null);

        // 3. 记录操作日志上下文
        LogRecordContext.putVariable("performancePlan", plan);
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    @LogRecord(type = HRM_PERFORMANCE_PLAN_TYPE, subType = HRM_PERFORMANCE_PLAN_INTERVIEW_SUB_TYPE,
            bizNo = "{{#performancePlan.id}}", success = HRM_PERFORMANCE_PLAN_INTERVIEW_SUCCESS)
    public void startInterview(Long id) {
        // 1. 发起员工绩效面谈
        HrmPerformancePlanDO plan = validatePlanExists(id);
        Integer nextStage = performanceAssessmentService.startAssessmentInterview(plan);

        // 2. 更新计划阶段
        performancePlanMapper.updateStageTypeAndOperationTypeById(id, nextStage,
                Boolean.TRUE.equals(plan.getResultConfirmation())
                        ? null : HrmPerformancePlanOperationTypeEnum.ARCHIVE.getType());

        // 3. 记录操作日志上下文
        LogRecordContext.putVariable("performancePlan", plan);
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    @LogRecord(type = HRM_PERFORMANCE_PLAN_TYPE, subType = HRM_PERFORMANCE_PLAN_ARCHIVE_SUB_TYPE,
            bizNo = "{{#performancePlan.id}}", success = HRM_PERFORMANCE_PLAN_ARCHIVE_SUCCESS)
    public void archivePlan(Long id) {
        // 1. 归档员工绩效考核
        HrmPerformancePlanDO plan = validatePlanExists(id);
        performanceAssessmentService.archiveAssessmentList(plan);

        // 2. 归档绩效计划
        performancePlanMapper.updateById(new HrmPerformancePlanDO().setId(id)
                .setStatus(HrmPerformancePlanStatusEnum.ARCHIVED.getStatus())
                .setStageType(HrmPerformanceStageTypeEnum.ARCHIVED.getType()));
        performancePlanMapper.updateStageTypeAndOperationTypeById(
                id, HrmPerformanceStageTypeEnum.ARCHIVED.getType(), null);

        // 3. 记录操作日志上下文
        LogRecordContext.putVariable("performancePlan", plan);
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    @LogRecord(type = HRM_PERFORMANCE_PLAN_TYPE, subType = HRM_PERFORMANCE_PLAN_TERMINATE_SUB_TYPE,
            bizNo = "{{#performancePlan.id}}", success = HRM_PERFORMANCE_PLAN_TERMINATE_SUCCESS)
    public void terminatePlan(Long id) {
        // 1. 校验计划运行中
        HrmPerformancePlanDO plan = validatePlanExists(id);
        // 只有运行中的计划允许终止
        if (ObjUtil.notEqual(plan.getStatus(), HrmPerformancePlanStatusEnum.RUNNING.getStatus())) {
            throw exception(PERFORMANCE_STAGE_ACTION_INVALID);
        }

        // 2. 删除员工绩效考核和计划
        performanceAssessmentService.deleteAssessmentListByPlanId(id);
        performancePlanMapper.deleteById(id);

        // 3. 记录操作日志上下文
        LogRecordContext.putVariable("performancePlan", plan);
    }

    @Override
    public Map<Integer, Long> getPlanStatusCount(HrmPerformancePlanPageReqVO reqVO) {
        return performancePlanMapper.selectCountMapByStatus(reqVO);
    }

    @Override
    public long getPlanCountByAssessmentTemplateId(Long assessmentTemplateId) {
        return performancePlanMapper.selectCountByAssessmentTemplateId(assessmentTemplateId);
    }

    @Override
    public long getPlanCountByResultTemplateId(Long resultTemplateId) {
        return performancePlanMapper.selectCountByResultTemplateId(resultTemplateId);
    }

    @Override
    public List<HrmPerformancePlanDO> getPlanListByPaidForMonth(String paidForMonth) {
        return performancePlanMapper.selectListByPaidForMonth(paidForMonth);
    }

    @Override
    public HrmPerformancePlanDO validatePlanExists(Long id) {
        HrmPerformancePlanDO plan = performancePlanMapper.selectById(id);
        if (plan == null) {
            throw exception(PERFORMANCE_PLAN_NOT_EXISTS);
        }
        return plan;
    }

    @Override
    public void updatePlanStageTypeAndOperationType(Long id, Integer stageType, Integer operationType) {
        performancePlanMapper.updateStageTypeAndOperationTypeById(id, stageType, operationType);
    }

    /**
     * 根据计划考评范围解析参评员工
     *
     * @param plan 绩效计划
     * @return 参评员工编号列表
     */
    private List<Long> resolvePlanScopeEmployeeIds(HrmPerformancePlanDO plan) {
        Set<Long> directEmployeeIds = new LinkedHashSet<>();
        Set<Long> employmentEmployeeIds = new LinkedHashSet<>();
        Set<Long> excludedEmployeeIds = new HashSet<>();
        boolean directScopeConfigured = false; // 是否配置员工或部门范围
        boolean employmentScopeConfigured = false; // 是否配置聘用形式范围
        for (Scope scope : plan.getScopes()) {
            if (Objects.equals(scope.getType(),
                    HrmPerformancePlanScopeTypeEnum.EXCLUDED_EMPLOYEE.getType())) {
                if (CollUtil.isNotEmpty(scope.getEmployeeIds())) {
                    excludedEmployeeIds.addAll(scope.getEmployeeIds());
                }
                continue;
            }
            if (Objects.equals(scope.getType(),
                    HrmPerformancePlanScopeTypeEnum.EMPLOYEE_DEPT.getType())) {
                directScopeConfigured = true;
                if (CollUtil.isNotEmpty(scope.getEmployeeIds())) {
                    directEmployeeIds.addAll(scope.getEmployeeIds());
                }
                if (CollUtil.isNotEmpty(scope.getDeptIds())) {
                    // 部门范围按当前部门员工展开
                    List<HrmEmployeeDO> employees = employeeService.getEmployeeListByDeptIds(scope.getDeptIds());
                    directEmployeeIds.addAll(convertSet(employees, HrmEmployeeDO::getId));
                }
                continue;
            }
            employmentScopeConfigured = true;
            for (Integer status : scope.getEmployeeStatuses()) {
                // 聘用形式范围按每个员工状态分别查询
                HrmEmployeeListReqVO employeeReqVO = new HrmEmployeeListReqVO()
                        .setType(scope.getEmployeeType()).setStatus(status);
                List<HrmEmployeeDO> employees = employeeService.getEmployeeList(employeeReqVO);
                employmentEmployeeIds.addAll(convertSet(employees, HrmEmployeeDO::getId));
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

    /**
     * 更新计划排除员工范围
     *
     * @param plan 绩效计划
     * @param employeeIds 员工编号集合
     * @param add 是否添加
     */
    private void updatePlanExcludedEmployeeIds(
            HrmPerformancePlanDO plan, Collection<Long> employeeIds, boolean add) {
        if (CollUtil.isEmpty(employeeIds)) {
            return;
        }

        // 1. 获得当前排除员工
        List<Scope> scopes = new ArrayList<>(plan.getScopes());
        Scope exclusionScope = CollUtil.findOne(scopes,
                scope -> Objects.equals(scope.getType(), HrmPerformancePlanScopeTypeEnum.EXCLUDED_EMPLOYEE.getType()));
        Set<Long> excludedEmployeeIds = new LinkedHashSet<>();
        if (exclusionScope != null && CollUtil.isNotEmpty(exclusionScope.getEmployeeIds())) {
            excludedEmployeeIds.addAll(exclusionScope.getEmployeeIds());
        }

        // 2. 添加或者移除排除员工
        if (add) {
            excludedEmployeeIds.addAll(employeeIds);
        } else {
            excludedEmployeeIds.removeAll(employeeIds);
        }
        if (exclusionScope == null && CollUtil.isNotEmpty(excludedEmployeeIds)) {
            exclusionScope = new Scope().setType(HrmPerformancePlanScopeTypeEnum.EXCLUDED_EMPLOYEE.getType());
            scopes.add(exclusionScope);
        }
        if (exclusionScope != null) {
            exclusionScope.setEmployeeIds(new ArrayList<>(excludedEmployeeIds));
            if (CollUtil.isEmpty(excludedEmployeeIds)) {
                scopes.remove(exclusionScope);
            }
        }

        // 3. 保存排除范围
        performancePlanMapper.updateById(
                new HrmPerformancePlanDO().setId(plan.getId()).setScopes(scopes));
        plan.setScopes(scopes);
    }

    /**
     * 校验计划关联的员工和部门
     *
     * @param reqVO 计划保存参数
     */
    private void validatePlanReferences(HrmPerformancePlanSaveReqVO reqVO) {
        // 1. 收集关联的员工和部门编号
        Set<Long> employeeIds = new LinkedHashSet<>();
        Set<Long> deptIds = new LinkedHashSet<>();
        for (HrmPerformancePlanSaveReqVO.Scope scope : reqVO.getScopes()) {
            if (ObjUtil.notEqual(scope.getType(),
                    HrmPerformancePlanScopeTypeEnum.EMPLOYEE_DEPT.getType())) {
                continue;
            }
            if (CollUtil.isNotEmpty(scope.getEmployeeIds())) {
                employeeIds.addAll(scope.getEmployeeIds());
            }
            if (CollUtil.isNotEmpty(scope.getDeptIds())) {
                deptIds.addAll(scope.getDeptIds());
            }
        }
        for (HrmPerformancePlanSaveReqVO.ReviewStage reviewStage : reqVO.getReviewStages()) {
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
        // 2. 校验员工和部门存在
        if (CollUtil.isNotEmpty(employeeIds)) {
            employeeService.validateEmployeeListExists(employeeIds);
        }
        if (CollUtil.isNotEmpty(deptIds)) {
            deptApi.validateDeptList(deptIds);
        }
    }

    private void addSpecifiedEmployeeId(
            Set<Long> employeeIds, HrmPerformancePlanSaveReqVO.HandlerStage stage) {
        if (Objects.equals(stage.getType(), HrmPerformanceRaterTypeEnum.SPECIFIED.getType())) {
            employeeIds.add(stage.getEmployeeId());
        }
    }

    // TODO @AI：// TODO @AI：是不是直接 tobean 拷贝就好了？不用这么复杂？
    /**
     * 构建绩效计划持久化对象
     *
     * @param reqVO 绩效计划保存参数
     * @return 绩效计划持久化对象
     */
    private HrmPerformancePlanDO buildPerformancePlanDO(HrmPerformancePlanSaveReqVO reqVO) {
        HrmPerformancePlanDO plan = BeanUtils.toBean(reqVO, HrmPerformancePlanDO.class)
                .setScopes(BeanUtils.toBean(reqVO.getScopes(), HrmPerformancePlanDO.Scope.class))
                .setTargetConfirmationStage(BeanUtils.toBean(reqVO.getTargetConfirmationStage(),
                        HrmPerformancePlanDO.HandlerStage.class))
                .setResultAuditStages(BeanUtils.toBean(reqVO.getResultAuditStages(),
                        HrmPerformancePlanDO.HandlerStage.class))
                .setAppealStages(BeanUtils.toBean(reqVO.getAppealStages(),
                        HrmPerformancePlanDO.HandlerStage.class));
        plan.setReviewStages(convertList(reqVO.getReviewStages(), reviewStage ->
                BeanUtils.toBean(reviewStage, HrmPerformancePlanDO.ReviewStage.class)
                        .setRater(BeanUtils.toBean(reviewStage.getRater(),
                                HrmPerformancePlanDO.HandlerStage.class))));
        HrmPerformanceAssessmentTemplateDO.AssessmentConfig assessmentConfig =
                BeanUtils.toBean(reqVO.getAssessmentConfig(),
                        HrmPerformanceAssessmentTemplateDO.AssessmentConfig.class);
        assessmentConfig.setDimensions(convertList(reqVO.getAssessmentConfig().getDimensions(), dimension ->
                BeanUtils.toBean(dimension, HrmPerformanceAssessmentTemplateDO.Dimension.class)
                        .setQuotas(BeanUtils.toBean(dimension.getQuotas(),
                                HrmPerformanceAssessmentTemplateDO.Quota.class))));
        plan.setAssessmentConfig(assessmentConfig);
        HrmPerformancePlanDO.ResultConfig resultConfig =
                BeanUtils.toBean(reqVO.getResultConfig(), HrmPerformancePlanDO.ResultConfig.class);
        resultConfig.setLevels(BeanUtils.toBean(reqVO.getResultConfig().getLevels(),
                HrmPerformanceResultTemplateDO.Level.class));
        return plan.setResultConfig(resultConfig);
    }

    /**
     * 校验绩效计划可以编辑
     *
     * @param id 绩效计划编号
     * @return 绩效计划
     */
    private HrmPerformancePlanDO validatePlanEditable(Long id) {
        HrmPerformancePlanDO plan = validatePlanExists(id);
        if (notEqualsAny(plan.getStatus(),
                HrmPerformancePlanStatusEnum.DRAFT.getStatus(), HrmPerformancePlanStatusEnum.NOT_STARTED.getStatus())) {
            throw exception(PERFORMANCE_PLAN_STARTED_CANNOT_MODIFY);
        }
        return plan;
    }

    private void validateNameUnique(Long id, String name) {
        HrmPerformancePlanDO plan = performancePlanMapper.selectByName(name);
        if (plan != null && ObjUtil.notEqual(plan.getId(), id)) {
            throw exception(PERFORMANCE_PLAN_NAME_DUPLICATE);
        }
    }

}
