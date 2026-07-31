package cn.iocoder.yudao.module.hrm.service.performance;

import cn.hutool.core.collection.CollUtil;
import cn.iocoder.yudao.framework.common.util.object.BeanUtils;
import cn.iocoder.yudao.framework.test.core.ut.BaseDbUnitTest;
import cn.iocoder.yudao.module.hrm.controller.admin.performance.vo.assessment.HrmPerformanceAssessmentBatchReqVO;
import cn.iocoder.yudao.module.hrm.controller.admin.performance.vo.assessmenttemplate.HrmPerformanceAssessmentTemplateSaveReqVO;
import cn.iocoder.yudao.module.hrm.controller.admin.performance.vo.plan.HrmPerformancePlanPageReqVO;
import cn.iocoder.yudao.module.hrm.controller.admin.performance.vo.plan.HrmPerformancePlanSaveReqVO;
import cn.iocoder.yudao.module.hrm.controller.admin.performance.vo.resulttemplate.HrmPerformanceResultTemplateSaveReqVO;
import cn.iocoder.yudao.module.hrm.dal.dataobject.performance.HrmPerformanceAssessmentTemplateDO;
import cn.iocoder.yudao.module.hrm.dal.dataobject.performance.HrmPerformancePlanDO;
import cn.iocoder.yudao.module.hrm.dal.dataobject.performance.HrmPerformancePlanDO.HandlerStage;
import cn.iocoder.yudao.module.hrm.dal.dataobject.performance.HrmPerformancePlanDO.ResultConfig;
import cn.iocoder.yudao.module.hrm.dal.dataobject.performance.HrmPerformancePlanDO.ReviewStage;
import cn.iocoder.yudao.module.hrm.dal.dataobject.performance.HrmPerformancePlanDO.Scope;
import cn.iocoder.yudao.module.hrm.dal.dataobject.performance.HrmPerformanceResultTemplateDO;
import cn.iocoder.yudao.module.hrm.dal.dataobject.performance.HrmPerformanceResultTemplateDO.Level;
import cn.iocoder.yudao.module.hrm.dal.mysql.performance.HrmPerformancePlanMapper;
import cn.iocoder.yudao.module.hrm.enums.employee.HrmEmployeeStatusEnum;
import cn.iocoder.yudao.module.hrm.enums.employee.HrmEmployeeTypeEnum;
import cn.iocoder.yudao.module.hrm.enums.performance.HrmPerformanceCycleTypeEnum;
import cn.iocoder.yudao.module.hrm.enums.performance.HrmPerformancePlanOperationTypeEnum;
import cn.iocoder.yudao.module.hrm.enums.performance.HrmPerformancePlanScopeTypeEnum;
import cn.iocoder.yudao.module.hrm.enums.performance.HrmPerformancePlanStatusEnum;
import cn.iocoder.yudao.module.hrm.enums.performance.HrmPerformanceQuotaSettingTypeEnum;
import cn.iocoder.yudao.module.hrm.enums.performance.HrmPerformanceRaterTypeEnum;
import cn.iocoder.yudao.module.hrm.enums.performance.HrmPerformanceReviewScoringTypeEnum;
import cn.iocoder.yudao.module.hrm.enums.performance.HrmPerformanceReviewVisibleContentEnum;
import cn.iocoder.yudao.module.hrm.enums.performance.HrmPerformanceStageTypeEnum;
import cn.iocoder.yudao.module.hrm.service.employee.HrmEmployeeService;
import cn.iocoder.yudao.module.system.api.dept.DeptApi;
import jakarta.annotation.Resource;
import org.junit.jupiter.api.Test;
import org.springframework.context.annotation.Import;
import org.springframework.test.context.bean.override.mockito.MockitoBean;

import java.math.BigDecimal;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.Objects;

import static cn.iocoder.yudao.framework.common.util.collection.CollectionUtils.convertList;
import static cn.iocoder.yudao.framework.test.core.util.AssertUtils.assertServiceException;
import static cn.iocoder.yudao.module.hrm.enums.ErrorCodeConstants.PERFORMANCE_PLAN_STATUS_NOT_ALLOW_DELETE;
import static cn.iocoder.yudao.module.hrm.enums.ErrorCodeConstants.PERFORMANCE_STAGE_ACTION_INVALID;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.argThat;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

/**
 * {@link HrmPerformancePlanServiceImpl} 的单元测试类
 *
 * @author 芋道源码
 */
@Import(HrmPerformancePlanServiceImpl.class)
public class HrmPerformancePlanServiceImplTest extends BaseDbUnitTest {

    @Resource
    private HrmPerformancePlanServiceImpl planService;

    @Resource
    private HrmPerformancePlanMapper planMapper;

    @MockitoBean
    private HrmPerformanceAssessmentService assessmentService;
    @MockitoBean
    private HrmPerformanceAssessmentTemplateService assessmentTemplateService;
    @MockitoBean
    private HrmPerformanceResultTemplateService resultTemplateService;
    @MockitoBean
    private HrmEmployeeService employeeService;
    @MockitoBean
    private DeptApi deptApi;

    @Test
    public void testCreatePlan_success() {
        // 准备参数
        HrmPerformancePlanSaveReqVO reqVO = buildPlanSaveReqVO("季度绩效计划", 200L);
        CollUtil.getFirst(reqVO.getAssessmentConfig().getDimensions()).setName("计划专用业绩");

        // 调用
        Long planId = planService.createPerformancePlan(reqVO);

        // 断言
        HrmPerformancePlanDO plan = planMapper.selectById(planId);
        assertEquals(HrmPerformancePlanStatusEnum.NOT_STARTED.getStatus(), plan.getStatus());
        assertEquals(HrmPerformanceStageTypeEnum.NOT_STARTED.getType(), plan.getStageType());
        assertNull(plan.getOperationType());
        assertEquals(true, plan.getResultAudit());
        assertEquals(true, plan.getResultConfirmation());
        assertEquals("季度考核模板", plan.getAssessmentConfig().getName());
        assertEquals("计划专用业绩",
                CollUtil.getFirst(plan.getAssessmentConfig().getDimensions()).getName());
        assertEquals("季度结果模板", plan.getResultConfig().getName());
        verify(assessmentService).addAssessmentList(argThat(actualPlan ->
                Objects.equals(planId, actualPlan.getId())), eq(Collections.singletonList(200L)));
    }

    @Test
    public void testCreatePlan_scopeIntersectionNoMatch() {
        // mock 方法
        when(employeeService.getEmployeeList(any())).thenReturn(Collections.emptyList());
        // 准备参数
        HrmPerformancePlanSaveReqVO reqVO = buildPlanSaveReqVO("考评范围交集为空", 200L);
        HrmPerformancePlanSaveReqVO.Scope employmentScope = new HrmPerformancePlanSaveReqVO.Scope()
                .setType(HrmPerformancePlanScopeTypeEnum.EMPLOYMENT.getType())
                .setEmployeeType(HrmEmployeeTypeEnum.FORMAL.getType())
                .setEmployeeStatuses(Collections.singletonList(HrmEmployeeStatusEnum.REGULAR.getStatus()));
        reqVO.setScopes(Arrays.asList(CollUtil.getFirst(reqVO.getScopes()), employmentScope));

        // 调用
        Long planId = planService.createPerformancePlan(reqVO);

        // 断言
        verify(assessmentService).addAssessmentList(argThat(actualPlan ->
                Objects.equals(planId, actualPlan.getId())), eq(Collections.emptyList()));
    }

    @Test
    public void testUpdatePlan_success() {
        // mock 数据
        HrmPerformancePlanDO dbPlan = buildPlan(
                "季度绩效计划", HrmPerformancePlanStatusEnum.NOT_STARTED.getStatus(), 200L);
        planMapper.insert(dbPlan);
        // 准备参数
        HrmPerformancePlanSaveReqVO reqVO =
                buildPlanSaveReqVO("年度绩效计划", 200L, 201L).setId(dbPlan.getId());

        // 调用
        planService.updatePlan(reqVO);

        // 断言
        HrmPerformancePlanDO plan = planMapper.selectById(dbPlan.getId());
        assertEquals(reqVO.getName(), plan.getName());
        assertEquals(dbPlan.getStatus(), plan.getStatus());
        verify(assessmentService).syncAssessmentList(argThat(actualPlan ->
                Objects.equals(plan.getId(), actualPlan.getId())
                        && Objects.equals(plan.getName(), actualPlan.getName())),
                eq(Arrays.asList(200L, 201L)));
    }

    @Test
    public void testUpdatePlan_keepsExcludedEmployees() {
        // mock 数据
        HrmPerformancePlanDO dbPlan = buildPlan(
                "季度绩效计划", HrmPerformancePlanStatusEnum.NOT_STARTED.getStatus(), 200L, 201L);
        dbPlan.setScopes(Arrays.asList(
                CollUtil.getFirst(dbPlan.getScopes()),
                new Scope().setType(HrmPerformancePlanScopeTypeEnum.EXCLUDED_EMPLOYEE.getType())
                        .setEmployeeIds(Collections.singletonList(200L))));
        planMapper.insert(dbPlan);
        // 准备参数
        HrmPerformancePlanSaveReqVO reqVO =
                buildPlanSaveReqVO("年度绩效计划", 200L, 201L).setId(dbPlan.getId());

        // 调用
        planService.updatePlan(reqVO);

        // 断言
        HrmPerformancePlanDO plan = planMapper.selectById(dbPlan.getId());
        Scope excludedScope = CollUtil.findOne(plan.getScopes(), scope -> Objects.equals(
                scope.getType(), HrmPerformancePlanScopeTypeEnum.EXCLUDED_EMPLOYEE.getType()));
        assertEquals(Collections.singletonList(200L), excludedScope.getEmployeeIds());
        verify(assessmentService).syncAssessmentList(argThat(actualPlan ->
                Objects.equals(plan.getId(), actualPlan.getId())),
                eq(Collections.singletonList(201L)));
    }

    @Test
    public void testDeletePlan_success() {
        // mock 数据
        HrmPerformancePlanDO plan = buildPlan(
                "已归档计划", HrmPerformancePlanStatusEnum.ARCHIVED.getStatus(), 200L);
        planMapper.insert(plan);

        // 调用
        planService.deletePlan(plan.getId());

        // 断言
        assertNull(planMapper.selectById(plan.getId()));
        verify(assessmentService).deleteAssessmentListByPlanId(plan.getId());
    }

    @Test
    public void testDeletePlan_running() {
        // mock 数据
        HrmPerformancePlanDO plan = buildPlan(
                "进行中计划", HrmPerformancePlanStatusEnum.RUNNING.getStatus(), 200L);
        planMapper.insert(plan);

        // 调用，并断言异常
        assertServiceException(() -> planService.deletePlan(plan.getId()),
                PERFORMANCE_PLAN_STATUS_NOT_ALLOW_DELETE);
        verify(assessmentService, never()).deleteAssessmentListByPlanId(plan.getId());
    }

    @Test
    public void testAddAssessments_success() {
        // mock 数据
        HrmPerformancePlanDO plan = buildPlan(
                "待添加员工计划", HrmPerformancePlanStatusEnum.NOT_STARTED.getStatus(), 200L);
        planMapper.insert(plan);
        // 准备参数
        HrmPerformanceAssessmentBatchReqVO reqVO = new HrmPerformanceAssessmentBatchReqVO()
                .setPlanId(plan.getId()).setEmployeeIds(Collections.singletonList(201L));

        // 调用
        planService.addPerformancePlanEmployees(reqVO);

        // 断言
        verify(employeeService).validateEmployeeListExists(reqVO.getEmployeeIds());
        verify(assessmentService).addAssessmentList(argThat(actualPlan ->
                Objects.equals(plan.getId(), actualPlan.getId())), eq(reqVO.getEmployeeIds()));
    }

    @Test
    public void testRemoveAssessments_success() {
        // mock 数据
        HrmPerformancePlanDO plan = buildPlan(
                "待移除员工计划", HrmPerformancePlanStatusEnum.NOT_STARTED.getStatus(), 200L, 201L);
        planMapper.insert(plan);
        // 准备参数
        HrmPerformanceAssessmentBatchReqVO reqVO = new HrmPerformanceAssessmentBatchReqVO()
                .setPlanId(plan.getId()).setEmployeeIds(Collections.singletonList(200L));

        // 调用
        planService.removePerformancePlanEmployees(reqVO);

        // 断言
        HrmPerformancePlanDO updatedPlan = planMapper.selectById(plan.getId());
        Scope excludedScope = CollUtil.findOne(updatedPlan.getScopes(), scope -> Objects.equals(
                scope.getType(), HrmPerformancePlanScopeTypeEnum.EXCLUDED_EMPLOYEE.getType()));
        assertEquals(reqVO.getEmployeeIds(), excludedScope.getEmployeeIds());
        verify(assessmentService).deleteAssessmentList(plan.getId(), reqVO.getEmployeeIds());
    }

    @Test
    public void testRemoveAssessments_emptyEmployeeIds() {
        // mock 数据
        HrmPerformancePlanDO plan = buildPlan(
                "待移除员工计划", HrmPerformancePlanStatusEnum.NOT_STARTED.getStatus(), 200L);
        planMapper.insert(plan);
        // 准备参数
        HrmPerformanceAssessmentBatchReqVO reqVO = new HrmPerformanceAssessmentBatchReqVO()
                .setPlanId(plan.getId()).setEmployeeIds(Collections.emptyList());

        // 调用
        planService.removePerformancePlanEmployees(reqVO);

        // 断言
        verify(assessmentService, never()).deleteAssessmentList(
                eq(plan.getId()), any());
    }

    @Test
    public void testStartPlan_success() {
        // mock 数据
        HrmPerformancePlanDO plan = buildPlan(
                "待启动计划", HrmPerformancePlanStatusEnum.NOT_STARTED.getStatus(), 200L);
        planMapper.insert(plan);
        when(assessmentService.startAssessmentList(any(HrmPerformancePlanDO.class)))
                .thenReturn(HrmPerformanceStageTypeEnum.EXECUTING.getType());

        // 调用
        planService.startPlan(plan.getId());

        // 断言
        HrmPerformancePlanDO updatedPlan = planMapper.selectById(plan.getId());
        assertEquals(HrmPerformancePlanStatusEnum.RUNNING.getStatus(), updatedPlan.getStatus());
        assertEquals(HrmPerformanceStageTypeEnum.EXECUTING.getType(), updatedPlan.getStageType());
        assertEquals(HrmPerformancePlanOperationTypeEnum.START_SCORING.getType(),
                updatedPlan.getOperationType());
        verify(assessmentService).addAssessmentList(argThat(actualPlan ->
                Objects.equals(plan.getId(), actualPlan.getId())), eq(Collections.singletonList(200L)));
    }

    @Test
    public void testOpenScoring_success() {
        // mock 数据
        HrmPerformancePlanDO plan = buildPlan(
                "待开启评分计划", HrmPerformancePlanStatusEnum.RUNNING.getStatus(), 200L);
        planMapper.insert(plan);
        when(assessmentService.openAssessmentScoring(any(HrmPerformancePlanDO.class)))
                .thenReturn(HrmPerformanceStageTypeEnum.SELF_SCORE.getType());

        // 调用
        planService.openPerformancePlanScoring(plan.getId());

        // 断言
        HrmPerformancePlanDO updatedPlan = planMapper.selectById(plan.getId());
        assertEquals(HrmPerformanceStageTypeEnum.SELF_SCORE.getType(), updatedPlan.getStageType());
        assertNull(updatedPlan.getOperationType());
    }

    @Test
    public void testStartInterview_withResultConfirmation() {
        // mock 数据
        HrmPerformancePlanDO plan = buildPlan(
                "待发起面谈计划", HrmPerformancePlanStatusEnum.RUNNING.getStatus(), 200L);
        plan.setResultConfirmation(true);
        planMapper.insert(plan);
        when(assessmentService.startAssessmentInterview(any(HrmPerformancePlanDO.class)))
                .thenReturn(HrmPerformanceStageTypeEnum.RESULT_CONFIRM.getType());

        // 调用
        planService.startInterview(plan.getId());

        // 断言
        HrmPerformancePlanDO updatedPlan = planMapper.selectById(plan.getId());
        assertEquals(HrmPerformanceStageTypeEnum.RESULT_CONFIRM.getType(), updatedPlan.getStageType());
        assertNull(updatedPlan.getOperationType());
    }

    @Test
    public void testStartInterview_withoutResultConfirmation() {
        // mock 数据
        HrmPerformancePlanDO plan = buildPlan(
                "无需结果确认计划", HrmPerformancePlanStatusEnum.RUNNING.getStatus(), 200L);
        plan.setResultConfirmation(false);
        planMapper.insert(plan);
        when(assessmentService.startAssessmentInterview(any(HrmPerformancePlanDO.class)))
                .thenReturn(HrmPerformanceStageTypeEnum.END.getType());

        // 调用
        planService.startInterview(plan.getId());

        // 断言
        HrmPerformancePlanDO updatedPlan = planMapper.selectById(plan.getId());
        assertEquals(HrmPerformanceStageTypeEnum.END.getType(), updatedPlan.getStageType());
        assertEquals(HrmPerformancePlanOperationTypeEnum.ARCHIVE.getType(),
                updatedPlan.getOperationType());
    }

    @Test
    public void testArchivePlan_success() {
        // mock 数据
        HrmPerformancePlanDO plan = buildPlan(
                "待归档计划", HrmPerformancePlanStatusEnum.RUNNING.getStatus(), 200L);
        planMapper.insert(plan);

        // 调用
        planService.archivePlan(plan.getId());

        // 断言
        HrmPerformancePlanDO updatedPlan = planMapper.selectById(plan.getId());
        assertEquals(HrmPerformancePlanStatusEnum.ARCHIVED.getStatus(), updatedPlan.getStatus());
        assertEquals(HrmPerformanceStageTypeEnum.ARCHIVED.getType(), updatedPlan.getStageType());
        assertNull(updatedPlan.getOperationType());
        verify(assessmentService).archiveAssessmentList(argThat(actualPlan ->
                Objects.equals(plan.getId(), actualPlan.getId())));
    }

    @Test
    public void testTerminatePlan_success() {
        // mock 数据
        HrmPerformancePlanDO plan = buildPlan(
                "待终止计划", HrmPerformancePlanStatusEnum.RUNNING.getStatus(), 200L);
        planMapper.insert(plan);

        // 调用
        planService.terminatePlan(plan.getId());

        // 断言
        assertNull(planMapper.selectById(plan.getId()));
        verify(assessmentService).deleteAssessmentListByPlanId(plan.getId());
    }

    @Test
    public void testTerminatePlan_notRunning() {
        // mock 数据
        HrmPerformancePlanDO plan = buildPlan(
                "未开始计划", HrmPerformancePlanStatusEnum.NOT_STARTED.getStatus(), 200L);
        planMapper.insert(plan);

        // 调用，并断言异常
        assertServiceException(() -> planService.terminatePlan(plan.getId()),
                PERFORMANCE_STAGE_ACTION_INVALID);
        verify(assessmentService, never()).deleteAssessmentListByPlanId(plan.getId());
    }

    @Test
    public void testGetPlanStatusCount() {
        // mock 数据
        planMapper.insert(buildPlan(
                "研发季度考核", HrmPerformancePlanStatusEnum.NOT_STARTED.getStatus()));
        planMapper.insert(buildPlan(
                "研发月度考核", HrmPerformancePlanStatusEnum.RUNNING.getStatus()));
        // 测试 name 不匹配
        planMapper.insert(buildPlan(
                "销售季度考核", HrmPerformancePlanStatusEnum.ARCHIVED.getStatus()));
        // 准备参数
        HrmPerformancePlanPageReqVO reqVO = new HrmPerformancePlanPageReqVO();
        reqVO.setName("研发");
        reqVO.setStatus(HrmPerformancePlanStatusEnum.ARCHIVED.getStatus());

        // 调用
        Map<Integer, Long> countMap = planService.getPlanStatusCount(reqVO);

        // 断言
        assertEquals(2, countMap.size());
        assertEquals(1L, countMap.get(HrmPerformancePlanStatusEnum.NOT_STARTED.getStatus()));
        assertEquals(1L, countMap.get(HrmPerformancePlanStatusEnum.RUNNING.getStatus()));
    }

    // ========== 随机对象 ==========

    private HrmPerformancePlanSaveReqVO buildPlanSaveReqVO(String name, Long... employeeIds) {
        HrmPerformanceAssessmentTemplateDO template = buildAssessmentTemplate();
        when(assessmentTemplateService.validateAssessmentTemplateExists(template.getId()))
                .thenReturn(template);
        HrmPerformanceResultTemplateDO resultTemplate = buildResultTemplate();
        when(resultTemplateService.validateResultTemplateExists(resultTemplate.getId()))
                .thenReturn(resultTemplate);
        HrmPerformancePlanSaveReqVO.Scope scope = new HrmPerformancePlanSaveReqVO.Scope()
                .setType(HrmPerformancePlanScopeTypeEnum.EMPLOYEE_DEPT.getType())
                .setEmployeeIds(Arrays.asList(employeeIds));
        HrmPerformancePlanSaveReqVO reqVO = new HrmPerformancePlanSaveReqVO();
        reqVO.setName(name);
        reqVO.setAssessmentTemplateId(template.getId());
        reqVO.setAssessmentConfig(buildAssessmentTemplateSaveConfig());
        reqVO.setResultTemplateId(resultTemplate.getId());
        reqVO.setResultConfig(buildResultSaveConfig(resultTemplate.getName()));
        reqVO.setResultAuditStages(Collections.singletonList(buildHandlerStage()));
        reqVO.setAppealStages(Collections.singletonList(buildHandlerStage()));
        reqVO.setAppealTimeoutDays(2);
        reqVO.setAppealTimeoutAction(1);
        reqVO.setScopes(Collections.singletonList(scope));
        fillPlanProcessConfig(reqVO);
        return reqVO;
    }

    private HrmPerformancePlanDO buildPlan(String name, Integer status, Long... employeeIds) {
        Scope scope = new Scope().setType(HrmPerformancePlanScopeTypeEnum.EMPLOYEE_DEPT.getType())
                .setEmployeeIds(Arrays.asList(employeeIds));
        return HrmPerformancePlanDO.builder().name(name).assessmentTemplateId(100L)
                .assessmentConfig(buildAssessmentTemplateConfig())
                .scopes(Collections.singletonList(scope)).reviewStages(buildReviewStages())
                .resultTemplateId(200L).resultConfig(buildResultConfig("季度结果模板"))
                .resultAudit(true).resultConfirmation(true)
                .appealTimeoutDays(2).appealTimeoutAction(1)
                .status(status).stageType(HrmPerformanceStageTypeEnum.NOT_STARTED.getType()).build();
    }

    private static void fillPlanProcessConfig(HrmPerformancePlanSaveReqVO reqVO) {
        reqVO.setCycleType(HrmPerformanceCycleTypeEnum.MONTH.getType());
        reqVO.setQuotaSettingType(HrmPerformanceQuotaSettingTypeEnum.SYSTEM.getType());
        reqVO.setTargetConfirmation(false);
        reqVO.setReviewStages(buildReviewSaveStages());
        reqVO.setResultAudit(true);
        reqVO.setResultConfirmation(true);
        reqVO.setSyncToSalary(false);
    }

    private static List<ReviewStage> buildReviewStages() {
        ReviewStage selfStage = new ReviewStage();
        selfStage.setName("员工自评");
        selfStage.setRater(new HandlerStage().setType(HrmPerformanceRaterTypeEnum.SELF.getType()));
        selfStage.setWeight(BigDecimal.valueOf(30));
        selfStage.setScoringType(HrmPerformanceReviewScoringTypeEnum.QUOTA.getType());
        selfStage.setVisibleContent(HrmPerformanceReviewVisibleContentEnum.ALL.getContent());
        selfStage.setRequiredSetting(false);
        selfStage.setRejectAuthority(false);

        ReviewStage superiorStage = new ReviewStage();
        superiorStage.setName("直属上级评分");
        superiorStage.setRater(new HandlerStage()
                .setType(HrmPerformanceRaterTypeEnum.SUPERIOR.getType()).setLevel(1));
        superiorStage.setWeight(BigDecimal.valueOf(70));
        superiorStage.setScoringType(HrmPerformanceReviewScoringTypeEnum.QUOTA.getType());
        superiorStage.setVisibleContent(HrmPerformanceReviewVisibleContentEnum.ALL.getContent());
        superiorStage.setRequiredSetting(true);
        superiorStage.setRejectAuthority(true);
        return Arrays.asList(selfStage, superiorStage);
    }

    private static List<HrmPerformancePlanSaveReqVO.ReviewStage> buildReviewSaveStages() {
        HrmPerformancePlanSaveReqVO.ReviewStage selfStage =
                new HrmPerformancePlanSaveReqVO.ReviewStage();
        selfStage.setName("员工自评");
        selfStage.setRater(new HrmPerformancePlanSaveReqVO.HandlerStage()
                .setType(HrmPerformanceRaterTypeEnum.SELF.getType()));
        selfStage.setWeight(BigDecimal.valueOf(30));
        selfStage.setScoringType(HrmPerformanceReviewScoringTypeEnum.QUOTA.getType());
        selfStage.setVisibleContent(HrmPerformanceReviewVisibleContentEnum.ALL.getContent());
        selfStage.setRequiredSetting(false);
        selfStage.setRejectAuthority(false);

        HrmPerformancePlanSaveReqVO.ReviewStage superiorStage =
                new HrmPerformancePlanSaveReqVO.ReviewStage();
        superiorStage.setName("直属上级评分");
        superiorStage.setRater(new HrmPerformancePlanSaveReqVO.HandlerStage()
                .setType(HrmPerformanceRaterTypeEnum.SUPERIOR.getType()).setLevel(1));
        superiorStage.setWeight(BigDecimal.valueOf(70));
        superiorStage.setScoringType(HrmPerformanceReviewScoringTypeEnum.QUOTA.getType());
        superiorStage.setVisibleContent(HrmPerformanceReviewVisibleContentEnum.ALL.getContent());
        superiorStage.setRequiredSetting(true);
        superiorStage.setRejectAuthority(true);
        return Arrays.asList(selfStage, superiorStage);
    }

    private static HrmPerformanceAssessmentTemplateDO buildAssessmentTemplate() {
        HrmPerformanceAssessmentTemplateDO.AssessmentConfig config =
                buildAssessmentTemplateConfig();
        return HrmPerformanceAssessmentTemplateDO.builder().id(100L).name(config.getName())
                .scoreCalculation(config.getScoreCalculation())
                .upperLimitType(config.getUpperLimitType())
                .upperLimitScore(config.getUpperLimitScore())
                .dimensions(config.getDimensions()).build();
    }

    private static HrmPerformanceAssessmentTemplateDO.AssessmentConfig buildAssessmentTemplateConfig() {
        HrmPerformanceAssessmentTemplateDO.Quota quota =
                HrmPerformanceAssessmentTemplateDO.Quota.builder()
                        .name("目标达成率").standard("按完成质量评分")
                        .weight(BigDecimal.valueOf(100)).scoreType(1).build();
        HrmPerformanceAssessmentTemplateDO.Dimension dimension =
                HrmPerformanceAssessmentTemplateDO.Dimension.builder()
                        .name("业绩").quotaType(1).weight(BigDecimal.valueOf(100))
                        .allowEdit(false).quotas(Collections.singletonList(quota)).build();
        return HrmPerformanceAssessmentTemplateDO.AssessmentConfig.builder()
                .name("季度考核模板").scoreCalculation(1).upperLimitType(1)
                .upperLimitScore(BigDecimal.valueOf(100))
                .dimensions(Collections.singletonList(dimension)).build();
    }

    private static HrmPerformancePlanSaveReqVO.AssessmentConfig buildAssessmentTemplateSaveConfig() {
        HrmPerformanceAssessmentTemplateDO.AssessmentConfig config = buildAssessmentTemplateConfig();
        HrmPerformancePlanSaveReqVO.AssessmentConfig saveConfig = BeanUtils.toBean(
                config, HrmPerformancePlanSaveReqVO.AssessmentConfig.class);
        saveConfig.setDimensions(convertList(config.getDimensions(), dimension ->
                BeanUtils.toBean(dimension, HrmPerformanceAssessmentTemplateSaveReqVO.Dimension.class)
                        .setQuotas(BeanUtils.toBean(dimension.getQuotas(),
                                HrmPerformanceAssessmentTemplateSaveReqVO.Quota.class))));
        return saveConfig;
    }

    private static HrmPerformanceResultTemplateDO buildResultTemplate() {
        return HrmPerformanceResultTemplateDO.builder().id(200L).name("季度结果模板")
                .levels(buildResultLevels()).build();
    }

    private static ResultConfig buildResultConfig(String name) {
        return ResultConfig.builder().name(name).levels(buildResultLevels()).build();
    }

    private static HrmPerformancePlanSaveReqVO.ResultConfig buildResultSaveConfig(String name) {
        HrmPerformancePlanSaveReqVO.ResultConfig resultConfig =
                new HrmPerformancePlanSaveReqVO.ResultConfig();
        resultConfig.setName(name);
        resultConfig.setLevels(BeanUtils.toBean(
                buildResultLevels(), HrmPerformanceResultTemplateSaveReqVO.Level.class));
        return resultConfig;
    }

    private static HrmPerformancePlanSaveReqVO.HandlerStage buildHandlerStage() {
        return new HrmPerformancePlanSaveReqVO.HandlerStage()
                .setType(HrmPerformanceRaterTypeEnum.SUPERIOR.getType()).setLevel(1);
    }

    private static List<Level> buildResultLevels() {
        return Arrays.asList(
                Level.builder().name("A").minScore(BigDecimal.valueOf(90))
                        .maxScore(BigDecimal.valueOf(100))
                        .coefficient(BigDecimal.valueOf(1.2)).build(),
                Level.builder().name("B").minScore(BigDecimal.valueOf(80))
                        .maxScore(BigDecimal.valueOf(89.99))
                        .coefficient(BigDecimal.ONE).build(),
                Level.builder().name("C").minScore(BigDecimal.ZERO)
                        .maxScore(BigDecimal.valueOf(79.99))
                        .coefficient(BigDecimal.valueOf(0.8)).build());
    }

}
