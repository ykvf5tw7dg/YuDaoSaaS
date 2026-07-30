package cn.iocoder.yudao.module.hrm.controller.admin.portal.performance;

import cn.iocoder.yudao.framework.common.pojo.CommonResult;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.module.hrm.controller.admin.performance.vo.assessment.HrmPerformanceAssessmentRespVO;
import cn.iocoder.yudao.module.hrm.controller.admin.portal.performance.vo.process.HrmPortalPerformanceAppealReqVO;
import cn.iocoder.yudao.module.hrm.controller.admin.portal.performance.vo.process.HrmPortalPerformanceConfirmReqVO;
import cn.iocoder.yudao.module.hrm.controller.admin.portal.performance.vo.process.HrmPortalPerformanceHandleStageReqVO;
import cn.iocoder.yudao.module.hrm.controller.admin.portal.performance.vo.process.HrmPortalPerformanceProcessRespVO;
import cn.iocoder.yudao.module.hrm.controller.admin.portal.performance.vo.task.HrmPortalPerformanceTaskPageReqVO;
import cn.iocoder.yudao.module.hrm.dal.dataobject.employee.HrmEmployeeDO;
import cn.iocoder.yudao.module.hrm.dal.dataobject.performance.HrmPerformanceAssessmentDO;
import cn.iocoder.yudao.module.hrm.dal.dataobject.performance.HrmPerformanceAssessmentStageDO;
import cn.iocoder.yudao.module.hrm.service.employee.HrmEmployeeService;
import cn.iocoder.yudao.module.hrm.service.performance.HrmPerformanceAssessmentProcessService;
import cn.iocoder.yudao.module.hrm.service.performance.HrmPerformanceAssessmentQueryService;
import cn.iocoder.yudao.module.hrm.service.performance.HrmPerformanceAssessmentService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.annotation.Resource;
import jakarta.validation.Valid;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.Map;

import static cn.iocoder.yudao.framework.common.pojo.CommonResult.success;
import static cn.iocoder.yudao.framework.common.util.collection.CollectionUtils.convertList;
import static cn.iocoder.yudao.framework.common.util.collection.CollectionUtils.convertMap;
import static cn.iocoder.yudao.framework.common.util.collection.CollectionUtils.convertSet;
import static cn.iocoder.yudao.framework.common.util.collection.CollectionUtils.filterList;
import static cn.iocoder.yudao.framework.security.core.util.SecurityFrameworkUtils.getLoginUserId;

@Tag(name = "管理后台 - HRM 员工端绩效流程")
@RestController
@RequestMapping("/hrm/portal/performance")
@Validated
public class HrmPortalPerformanceProcessController {

    @Resource
    private HrmEmployeeService employeeService;
    @Resource
    private HrmPerformanceAssessmentService performanceAssessmentService;
    @Resource
    private HrmPerformanceAssessmentProcessService performanceAssessmentProcessService;
    @Resource
    private HrmPerformanceAssessmentQueryService performanceAssessmentQueryService;

    @GetMapping("/target-task/page")
    @Operation(summary = "获得我的绩效目标确认任务分页")
    @PreAuthorize("@ss.hasPermission('hrm:portal:query')")
    public CommonResult<PageResult<HrmPerformanceAssessmentRespVO>> getPerformanceTargetTaskPage(
            @Valid HrmPortalPerformanceTaskPageReqVO reqVO) {
        Long loginUserId = getLoginUserId();
        PageResult<HrmPerformanceAssessmentStageDO> pageResult =
                performanceAssessmentProcessService.getMyTargetConfirmationTaskPage(loginUserId, reqVO);
        return success(buildTaskRespVOPage(pageResult, loginUserId));
    }

    @GetMapping("/target-task/get")
    @Operation(summary = "获得待我确认的绩效目标明细")
    @PreAuthorize("@ss.hasPermission('hrm:portal:query')")
    public CommonResult<HrmPerformanceAssessmentRespVO> getPerformanceTargetTask(
            @RequestParam("id") Long id) {
        Long loginUserId = getLoginUserId();
        HrmPerformanceAssessmentDO assessment = performanceAssessmentProcessService.getTargetConfirmationTask(loginUserId, id);
        return success(performanceAssessmentQueryService.getProcessAssessmentRespVO(assessment, loginUserId));
    }

    @GetMapping("/result-audit-task/page")
    @Operation(summary = "获得我的绩效结果审核任务分页")
    @PreAuthorize("@ss.hasPermission('hrm:portal:query')")
    public CommonResult<PageResult<HrmPerformanceAssessmentRespVO>> getPerformanceResultAuditTaskPage(
            @Valid HrmPortalPerformanceTaskPageReqVO reqVO) {
        Long loginUserId = getLoginUserId();
        PageResult<HrmPerformanceAssessmentStageDO> pageResult =
                performanceAssessmentProcessService.getMyResultAuditTaskPage(loginUserId, reqVO);
        return success(buildTaskRespVOPage(pageResult, loginUserId));
    }

    @GetMapping("/result-audit-task/get")
    @Operation(summary = "获得待我处理的绩效结果审核明细")
    @PreAuthorize("@ss.hasPermission('hrm:portal:query')")
    public CommonResult<HrmPerformanceAssessmentRespVO> getPerformanceResultAuditTask(
            @RequestParam("id") Long id) {
        Long loginUserId = getLoginUserId();
        HrmPerformanceAssessmentDO assessment = performanceAssessmentProcessService.getResultAuditTask(loginUserId, id);
        return success(performanceAssessmentQueryService.getProcessAssessmentRespVO(assessment, loginUserId));
    }

    @PostMapping("/result-audit-task/handle")
    @Operation(summary = "处理绩效结果审核")
    @PreAuthorize("@ss.hasPermission('hrm:portal:performance-action')")
    public CommonResult<Boolean> handlePerformanceResultAudit(
            @Valid @RequestBody HrmPortalPerformanceHandleStageReqVO reqVO) {
        performanceAssessmentProcessService.handleResultAudit(getLoginUserId(), reqVO);
        return success(true);
    }

    @GetMapping("/result-confirm-task/page")
    @Operation(summary = "获得我的绩效结果确认任务分页")
    @PreAuthorize("@ss.hasPermission('hrm:portal:query')")
    public CommonResult<PageResult<HrmPerformanceAssessmentRespVO>> getPerformanceResultConfirmationTaskPage(
            @Valid HrmPortalPerformanceTaskPageReqVO reqVO) {
        Long loginUserId = getLoginUserId();
        PageResult<HrmPerformanceAssessmentStageDO> pageResult =
                performanceAssessmentProcessService.getMyResultConfirmationTaskPage(loginUserId, reqVO);
        return success(buildTaskRespVOPage(pageResult, loginUserId));
    }

    @GetMapping("/appeal-task/page")
    @Operation(summary = "获得我的绩效申诉处理任务分页")
    @PreAuthorize("@ss.hasPermission('hrm:portal:query')")
    public CommonResult<PageResult<HrmPerformanceAssessmentRespVO>> getPerformanceAppealTaskPage(
            @Valid HrmPortalPerformanceTaskPageReqVO reqVO) {
        Long loginUserId = getLoginUserId();
        PageResult<HrmPerformanceAssessmentStageDO> pageResult =
                performanceAssessmentProcessService.getMyAppealTaskPage(loginUserId, reqVO);
        return success(buildTaskRespVOPage(pageResult, loginUserId));
    }

    @GetMapping("/appeal-task/get")
    @Operation(summary = "获得待我处理的绩效申诉明细")
    @PreAuthorize("@ss.hasPermission('hrm:portal:query')")
    public CommonResult<HrmPerformanceAssessmentRespVO> getPerformanceAppealTask(
            @RequestParam("id") Long id) {
        Long loginUserId = getLoginUserId();
        HrmPerformanceAssessmentDO assessment =
                performanceAssessmentProcessService.getAppealTask(loginUserId, id);
        return success(performanceAssessmentQueryService.getProcessAssessmentRespVO(
                assessment, loginUserId));
    }

    @PostMapping("/appeal-task/handle")
    @Operation(summary = "处理绩效申诉")
    @PreAuthorize("@ss.hasPermission('hrm:portal:performance-action')")
    public CommonResult<Boolean> handlePerformanceAppeal(
            @Valid @RequestBody HrmPortalPerformanceHandleStageReqVO reqVO) {
        performanceAssessmentProcessService.handleAppeal(getLoginUserId(), reqVO);
        return success(true);
    }

    @PostMapping("/assessment/target-confirm")
    @Operation(summary = "确认我的绩效目标")
    @PreAuthorize("@ss.hasPermission('hrm:portal:performance-action')")
    public CommonResult<Boolean> confirmPerformanceTarget(
            @Valid @RequestBody HrmPortalPerformanceConfirmReqVO reqVO) {
        performanceAssessmentProcessService.confirmTarget(getLoginUserId(), reqVO);
        return success(true);
    }

    @PostMapping("/assessment/result-confirm")
    @Operation(summary = "确认我的绩效结果")
    @PreAuthorize("@ss.hasPermission('hrm:portal:performance-action')")
    public CommonResult<Boolean> confirmPerformanceResult(
            @Valid @RequestBody HrmPortalPerformanceConfirmReqVO reqVO) {
        validateOwnPerformanceAssessment(reqVO.getAssessmentId());
        performanceAssessmentProcessService.confirmResult(getLoginUserId(), reqVO);
        return success(true);
    }

    @PostMapping("/assessment/appeal")
    @Operation(summary = "提交我的绩效申诉")
    @PreAuthorize("@ss.hasPermission('hrm:portal:performance-action')")
    public CommonResult<HrmPortalPerformanceProcessRespVO> submitPerformanceAppeal(
            @Valid @RequestBody HrmPortalPerformanceAppealReqVO reqVO) {
        validateOwnPerformanceAssessment(reqVO.getAssessmentId());
        return success(performanceAssessmentProcessService.submitAppeal(getLoginUserId(), reqVO));
    }

    @SuppressWarnings("UnusedReturnValue")
    private HrmPerformanceAssessmentDO validateOwnPerformanceAssessment(Long assessmentId) {
        HrmEmployeeDO employee = employeeService.validateEmployeeBySelf(getLoginUserId());
        return performanceAssessmentService.validateAssessmentByEmployeeId(
                assessmentId, employee.getId());
    }

    // ==================== 拼接 VO ====================

    private PageResult<HrmPerformanceAssessmentRespVO> buildTaskRespVOPage(
            PageResult<HrmPerformanceAssessmentStageDO> pageResult, Long userId) {
        List<HrmPerformanceAssessmentStageDO> stages = pageResult.getList();
        // TODO @AI：getAssessmentList 抽个 map 的方法，更好理解；在 service 里；
        Map<Long, HrmPerformanceAssessmentDO> assessmentMap = convertMap(
                performanceAssessmentService.getAssessmentList(
                        convertSet(stages, HrmPerformanceAssessmentStageDO::getAssessmentId)),
                HrmPerformanceAssessmentDO::getId);
        List<HrmPerformanceAssessmentStageDO> validStages = filterList(stages,
                stage -> assessmentMap.containsKey(stage.getAssessmentId()));
        List<HrmPerformanceAssessmentRespVO> respVOList =
                performanceAssessmentQueryService.getTaskRespVOList(
                        convertList(validStages, stage -> assessmentMap.get(stage.getAssessmentId())),
                        convertList(validStages, HrmPerformanceAssessmentStageDO::getId), userId);
        return new PageResult<>(respVOList, pageResult.getTotal());
    }

}
