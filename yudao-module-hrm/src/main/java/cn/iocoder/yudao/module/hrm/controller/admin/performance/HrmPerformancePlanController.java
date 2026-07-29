package cn.iocoder.yudao.module.hrm.controller.admin.performance;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.ObjUtil;
import cn.hutool.core.util.StrUtil;
import cn.iocoder.yudao.framework.common.pojo.CommonResult;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.common.util.object.BeanUtils;
import cn.iocoder.yudao.module.hrm.controller.admin.performance.vo.assessment.HrmPerformancePlanResultLevelCountRespVO;
import cn.iocoder.yudao.module.hrm.controller.admin.performance.vo.assessment.HrmPerformancePlanStageCountRespVO;
import cn.iocoder.yudao.module.hrm.controller.admin.performance.vo.plan.HrmPerformancePlanPageReqVO;
import cn.iocoder.yudao.module.hrm.controller.admin.performance.vo.plan.HrmPerformancePlanRespVO;
import cn.iocoder.yudao.module.hrm.controller.admin.performance.vo.plan.HrmPerformancePlanSaveReqVO;
import cn.iocoder.yudao.module.hrm.dal.dataobject.performance.HrmPerformanceAssessmentDO;
import cn.iocoder.yudao.module.hrm.dal.dataobject.performance.HrmPerformanceAssessmentStageDO;
import cn.iocoder.yudao.module.hrm.dal.dataobject.performance.HrmPerformancePlanDO;
import cn.iocoder.yudao.module.hrm.enums.performance.HrmPerformanceAssessmentProcessStatusEnum;
import cn.iocoder.yudao.module.hrm.enums.performance.HrmPerformancePlanScopeTypeEnum;
import cn.iocoder.yudao.module.hrm.enums.performance.HrmPerformanceStageTypeEnum;
import cn.iocoder.yudao.module.hrm.service.performance.HrmPerformanceAssessmentService;
import cn.iocoder.yudao.module.hrm.service.performance.HrmPerformancePlanService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.annotation.Resource;
import jakarta.validation.Valid;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.Arrays;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.stream.Collectors;

import static cn.iocoder.yudao.framework.common.pojo.CommonResult.success;
import static cn.iocoder.yudao.framework.common.util.collection.CollectionUtils.convertList;
import static cn.iocoder.yudao.framework.common.util.collection.CollectionUtils.convertListByFlatMap;
import static cn.iocoder.yudao.framework.common.util.collection.CollectionUtils.convertMap;
import static cn.iocoder.yudao.framework.common.util.collection.CollectionUtils.convertMultiMap;
import static cn.iocoder.yudao.framework.common.util.collection.CollectionUtils.convertSet;
import static cn.iocoder.yudao.framework.common.util.collection.CollectionUtils.filterList;

@Tag(name = "管理后台 - HRM 绩效计划")
@RestController
@RequestMapping("/hrm/performance-plan")
@Validated
public class HrmPerformancePlanController {

    @Resource
    private HrmPerformancePlanService performancePlanService;
    @Resource
    private HrmPerformanceAssessmentService performanceAssessmentService;

    @PostMapping("/create")
    @Operation(summary = "创建绩效计划")
    @PreAuthorize("@ss.hasPermission('hrm:performance-plan:create')")
    public CommonResult<Long> createPlan(@Valid @RequestBody HrmPerformancePlanSaveReqVO reqVO) {
        return success(performancePlanService.createPlan(reqVO));
    }

    @PutMapping("/update")
    @Operation(summary = "更新绩效计划")
    @PreAuthorize("@ss.hasPermission('hrm:performance-plan:update')")
    public CommonResult<Boolean> updatePlan(@Valid @RequestBody HrmPerformancePlanSaveReqVO reqVO) {
        performancePlanService.updatePlan(reqVO);
        return success(true);
    }

    @DeleteMapping("/delete")
    @Operation(summary = "删除绩效计划")
    @Parameter(name = "id", description = "计划编号", required = true, example = "1024")
    @PreAuthorize("@ss.hasPermission('hrm:performance-plan:delete')")
    public CommonResult<Boolean> deletePlan(@RequestParam("id") Long id) {
        performancePlanService.deletePlan(id);
        return success(true);
    }

    @GetMapping("/get")
    @Operation(summary = "获得绩效计划")
    @PreAuthorize("@ss.hasPermission('hrm:performance-plan:query')")
    public CommonResult<HrmPerformancePlanRespVO> getPlan(@RequestParam("id") Long id) {
        return success(buildPlanRespVO(performancePlanService.getPlan(id)));
    }

    @GetMapping("/page")
    @Operation(summary = "获得绩效计划分页")
    @PreAuthorize("@ss.hasPermission('hrm:performance-plan:query')")
    public CommonResult<PageResult<HrmPerformancePlanRespVO>> getPlanPage(
            @Validated HrmPerformancePlanPageReqVO reqVO) {
        PageResult<HrmPerformancePlanDO> pageResult = performancePlanService.getPlanPage(reqVO);
        return success(new PageResult<>(buildPlanRespVOList(pageResult.getList()), pageResult.getTotal()));
    }

    @PostMapping("/start")
    @Operation(summary = "启动绩效计划")
    @PreAuthorize("@ss.hasPermission('hrm:performance-plan:update')")
    public CommonResult<Boolean> startPlan(@RequestParam("id") Long id) {
        performancePlanService.startPlan(id);
        return success(true);
    }

    @PostMapping("/open-scoring")
    @Operation(summary = "开启绩效评分")
    @PreAuthorize("@ss.hasPermission('hrm:performance-plan:update')")
    public CommonResult<Boolean> openScoring(@RequestParam("id") Long id) {
        performancePlanService.openScoring(id);
        return success(true);
    }

    @PostMapping("/start-interview")
    @Operation(summary = "发起绩效面谈")
    @PreAuthorize("@ss.hasPermission('hrm:performance-plan:update')")
    public CommonResult<Boolean> startInterview(@RequestParam("id") Long id) {
        performancePlanService.startInterview(id);
        return success(true);
    }

    @PostMapping("/archive")
    @Operation(summary = "归档绩效计划")
    @PreAuthorize("@ss.hasPermission('hrm:performance-plan:update')")
    public CommonResult<Boolean> archivePlan(@RequestParam("id") Long id) {
        performancePlanService.archivePlan(id);
        return success(true);
    }

    @PostMapping("/terminate")
    @Operation(summary = "终止绩效计划")
    @PreAuthorize("@ss.hasPermission('hrm:performance-plan:update')")
    public CommonResult<Boolean> terminatePlan(@RequestParam("id") Long id) {
        performancePlanService.terminatePlan(id);
        return success(true);
    }

    @GetMapping("/status-count")
    @Operation(summary = "获得绩效计划状态统计")
    @PreAuthorize("@ss.hasPermission('hrm:performance-plan:query')")
    public CommonResult<Map<Integer, Long>> getPlanStatusCount(@Validated HrmPerformancePlanPageReqVO reqVO) {
        return success(performancePlanService.getPlanStatusCount(reqVO));
    }

    @GetMapping("/stage-count")
    @Operation(summary = "获得绩效计划阶段统计")
    @PreAuthorize("@ss.hasPermission('hrm:performance-plan:query')")
    public CommonResult<List<HrmPerformancePlanStageCountRespVO>> getPlanStageCount(
            @RequestParam("planId") Long planId) {
        performancePlanService.validatePlanExists(planId);
        // 1.1 查询绩效计划的员工考核
        List<HrmPerformanceAssessmentDO> assessments =
                performanceAssessmentService.getAssessmentListByPlanId(planId);
        // 1.2 按考核阶段统计
        // TODO @AI：convertMap；或者  sum 啥的；看看能不能 CollectionUtils 复用；或者在抽个小方法在这个工具类里
        Map<Integer, Long> countMap = assessments.stream()
                .filter(assessment -> assessment.getStageType() != null)
                .collect(Collectors.groupingBy(HrmPerformanceAssessmentDO::getStageType,
                        LinkedHashMap::new, Collectors.counting()));
        // 2. 转换响应
        return success(convertList(Arrays.asList(HrmPerformanceStageTypeEnum.ARRAYS),
                stageType -> new HrmPerformancePlanStageCountRespVO()
                        .setStageType(stageType).setCount(countMap.get(stageType)),
                stageType -> countMap.getOrDefault(stageType, 0L) > 0));
    }

    @GetMapping("/level-count")
    @Operation(summary = "获得绩效结果等级统计")
    @PreAuthorize("@ss.hasPermission('hrm:performance-plan:query')")
    public CommonResult<List<HrmPerformancePlanResultLevelCountRespVO>> getPlanLevelCount(
            @RequestParam("planId") Long planId) {
        performancePlanService.validatePlanExists(planId);
        // 1.1 查询绩效计划的员工考核
        List<HrmPerformanceAssessmentDO> assessments =
                performanceAssessmentService.getAssessmentListByPlanId(planId);
        // 1.2 按结果等级统计
        // TODO @AI：convertMap；或者  sum 啥的；看看能不能 CollectionUtils 复用；或者在抽个小方法在这个工具类里
        Map<String, Long> levelCountMap = assessments.stream()
                .filter(assessment -> StrUtil.isNotBlank(assessment.getResultLevel()))
                .collect(Collectors.groupingBy(HrmPerformanceAssessmentDO::getResultLevel,
                        LinkedHashMap::new, Collectors.counting()));
        // 2. 转换响应
        return success(convertList(levelCountMap.entrySet(), entry -> new HrmPerformancePlanResultLevelCountRespVO()
                .setLevelName(entry.getKey()).setCount(entry.getValue())));
    }

    // ==================== 拼接 VO ====================

    private HrmPerformancePlanRespVO buildPlanRespVO(HrmPerformancePlanDO plan) {
        return plan == null ? null : CollUtil.getFirst(buildPlanRespVOList(Collections.singletonList(plan)));
    }

    private List<HrmPerformancePlanRespVO> buildPlanRespVOList(List<HrmPerformancePlanDO> plans) {
        // 1. 获得员工考核和阶段信息
        List<HrmPerformanceAssessmentDO> assessments = performanceAssessmentService.getAssessmentListByPlanIds(
                convertList(plans, HrmPerformancePlanDO::getId));
        Map<Long, List<HrmPerformanceAssessmentDO>> assessmentMap =
                convertMultiMap(assessments, HrmPerformanceAssessmentDO::getPlanId);
        List<HrmPerformanceAssessmentStageDO> stages = performanceAssessmentService.getAssessmentStageList(
                convertSet(assessments, HrmPerformanceAssessmentDO::getId));
        Map<Long, List<HrmPerformanceAssessmentStageDO>> stageMap =
                convertMultiMap(stages, HrmPerformanceAssessmentStageDO::getAssessmentId);
        // 2. 拼接响应
        Map<Long, HrmPerformancePlanDO> planMap = convertMap(plans, HrmPerformancePlanDO::getId);
        return BeanUtils.toBean(plans, HrmPerformancePlanRespVO.class, respVO -> {
            HrmPerformancePlanDO plan = planMap.get(respVO.getId());
            // 排除员工只用于计划内部维护，不返回给前端编辑
            respVO.setScopes(filterList(respVO.getScopes(), scope -> ObjUtil.notEqual(scope.getType(),
                    HrmPerformancePlanScopeTypeEnum.EXCLUDED_EMPLOYEE.getType())));
            if (plan.getAssessmentConfig() != null) {
                respVO.setAssessmentTemplateName(plan.getAssessmentConfig().getName());
            }
            if (plan.getResultConfig() != null) {
                respVO.setResultTemplateName(plan.getResultConfig().getName());
            }
            // TODO @AI：这里注释下；
            List<HrmPerformanceAssessmentDO> planAssessments =
                    assessmentMap.getOrDefault(plan.getId(), Collections.emptyList());
            List<HrmPerformanceAssessmentStageDO> planStages = convertListByFlatMap(
                    planAssessments, assessment -> stageMap.getOrDefault(
                            assessment.getId(), Collections.emptyList()).stream());
            respVO.setEmployeeCount(planAssessments.size())
                    // TODO @AI：CollectionUtils.getSumValue()
                    .setFinishedCount((int) planAssessments.stream()
                            .filter(assessment -> Objects.equals(assessment.getProcessStatus(),
                                    HrmPerformanceAssessmentProcessStatusEnum.FINISHED.getStatus()))
                            .count())
                    // TODO @AI：CollectionUtils.getSumValue()
                    .setStageCountMap(planAssessments.stream()
                            .filter(assessment -> assessment.getStageType() != null)
                            .collect(Collectors.groupingBy(HrmPerformanceAssessmentDO::getStageType,
                                    LinkedHashMap::new, Collectors.counting())))
                    .setScoringReady(performanceAssessmentService.isAssessmentScoringReady(plan, planAssessments))
                    .setInterviewReady(performanceAssessmentService.isAssessmentInterviewReady(plan, planAssessments, planStages))
                    .setArchiveReady(performanceAssessmentService.isAssessmentArchiveReady(plan, planAssessments));
        });
    }

}
