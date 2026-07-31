package cn.iocoder.yudao.module.hrm.controller.admin.portal.performance;

import cn.iocoder.yudao.framework.common.pojo.CommonResult;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.module.hrm.controller.admin.performance.vo.assessment.HrmPerformanceAssessmentRespVO;
import cn.iocoder.yudao.module.hrm.controller.admin.portal.performance.vo.process.HrmPortalPerformanceProcessRespVO;
import cn.iocoder.yudao.module.hrm.controller.admin.portal.performance.vo.review.HrmPortalPerformanceFillQuotaReqVO;
import cn.iocoder.yudao.module.hrm.controller.admin.portal.performance.vo.review.HrmPortalPerformanceReviewRejectReqVO;
import cn.iocoder.yudao.module.hrm.controller.admin.portal.performance.vo.review.HrmPortalPerformanceScorePreviewRespVO;
import cn.iocoder.yudao.module.hrm.controller.admin.portal.performance.vo.review.HrmPortalPerformanceScoreReqVO;
import cn.iocoder.yudao.module.hrm.controller.admin.portal.performance.vo.task.HrmPortalPerformanceTaskPageReqVO;
import cn.iocoder.yudao.module.hrm.dal.dataobject.employee.HrmEmployeeDO;
import cn.iocoder.yudao.module.hrm.dal.dataobject.performance.HrmPerformanceAssessmentDO;
import cn.iocoder.yudao.module.hrm.dal.dataobject.performance.HrmPerformanceAssessmentStageDO;
import cn.iocoder.yudao.module.hrm.service.employee.HrmEmployeeService;
import cn.iocoder.yudao.module.hrm.service.performance.HrmPerformanceAssessmentQueryService;
import cn.iocoder.yudao.module.hrm.service.performance.HrmPerformanceAssessmentReviewService;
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
import static cn.iocoder.yudao.framework.common.util.collection.CollectionUtils.convertSet;
import static cn.iocoder.yudao.framework.common.util.collection.CollectionUtils.filterList;
import static cn.iocoder.yudao.framework.security.core.util.SecurityFrameworkUtils.getLoginUserId;

// TODO @AI：需要讨论：所有 HrmPerformanceAssessmentController 相关的方法名，都需要重新设计下；可以参考 bpm 里的 controller 的 url 风格；

// TODO @AI：这个是不是拿到 /Users/yunai/Java/yudao-hrm-all/ruoyi-vue-pro-jdk25/yudao-module-hrm/src/main/java/cn/iocoder/yudao/module/hrm/controller/admin/portal/performance/HrmPortalPerformanceAssessmentController.java 里；
@Tag(name = "管理后台 - HRM 员工端绩效评分")
@RestController
@RequestMapping("/hrm/portal/performance")
@Validated
public class HrmPortalPerformanceReviewController {

    @Resource
    private HrmEmployeeService employeeService;
    @Resource
    private HrmPerformanceAssessmentService performanceAssessmentService;
    @Resource
    private HrmPerformanceAssessmentReviewService performanceAssessmentReviewService;
    @Resource
    private HrmPerformanceAssessmentQueryService performanceAssessmentQueryService;

    @GetMapping("/fill-task/page")
    @Operation(summary = "获得我的绩效指标填写任务分页")
    @PreAuthorize("@ss.hasPermission('hrm:portal:query')")
    public CommonResult<PageResult<HrmPerformanceAssessmentRespVO>> getPerformanceFillTaskPage(
            @Valid HrmPortalPerformanceTaskPageReqVO reqVO) {
        Long loginUserId = getLoginUserId();
        PageResult<HrmPerformanceAssessmentStageDO> pageResult =
                performanceAssessmentReviewService.getMyFillQuotaTaskPage(loginUserId, reqVO);
        return success(buildTaskRespVOPage(pageResult, loginUserId));
    }

    @GetMapping("/review-task/page")
    @Operation(summary = "获得我的绩效评分任务分页")
    @PreAuthorize("@ss.hasPermission('hrm:portal:query')")
    public CommonResult<PageResult<HrmPerformanceAssessmentRespVO>> getPerformanceReviewTaskPage(
            @Valid HrmPortalPerformanceTaskPageReqVO reqVO) {
        Long loginUserId = getLoginUserId();
        PageResult<HrmPerformanceAssessmentStageDO> pageResult =
                performanceAssessmentReviewService.getMyReviewTaskPage(loginUserId, reqVO);
        return success(buildTaskRespVOPage(pageResult, loginUserId));
    }

    @GetMapping("/review-task/get")
    @Operation(summary = "获得待我评分的绩效任务明细")
    @PreAuthorize("@ss.hasPermission('hrm:portal:query')")
    public CommonResult<HrmPerformanceAssessmentRespVO> getPerformanceReviewTask(
            @RequestParam("id") Long id) {
        Long loginUserId = getLoginUserId();
        HrmPerformanceAssessmentStageDO stage = performanceAssessmentReviewService.getReviewTask(loginUserId, id);
        HrmPerformanceAssessmentDO assessment = performanceAssessmentService.getAssessment(stage.getAssessmentId());
        // 拼接 VO
        return success(performanceAssessmentQueryService.getTaskRespVO(assessment, stage.getId(), loginUserId));
    }

    @PostMapping("/assessment/quota")
    @Operation(summary = "填写我的绩效指标")
    @PreAuthorize("@ss.hasPermission('hrm:portal:performance-action')")
    public CommonResult<Boolean> fillPerformanceQuota(
            @Valid @RequestBody HrmPortalPerformanceFillQuotaReqVO reqVO) {
        validateOwnPerformanceAssessment(reqVO.getAssessmentId());
        performanceAssessmentReviewService.fillQuota(getLoginUserId(), reqVO);
        return success(true);
    }

    @PostMapping("/review-task/score-preview")
    @Operation(summary = "试算绩效评分")
    @PreAuthorize("@ss.hasPermission('hrm:portal:performance-action')")
    public CommonResult<HrmPortalPerformanceScorePreviewRespVO> previewPerformanceReview(
            @Valid @RequestBody HrmPortalPerformanceScoreReqVO reqVO) {
        return success(performanceAssessmentReviewService.previewScore(getLoginUserId(), reqVO));
    }

    @PostMapping("/review-task/score")
    @Operation(summary = "提交绩效自评或他评")
    @PreAuthorize("@ss.hasPermission('hrm:portal:performance-action')")
    public CommonResult<HrmPortalPerformanceProcessRespVO> scorePerformanceReview(
            @Valid @RequestBody HrmPortalPerformanceScoreReqVO reqVO) {
        return success(performanceAssessmentReviewService.scoreAssessment(getLoginUserId(), reqVO));
    }

    @PostMapping("/review-task/reject")
    @Operation(summary = "驳回上一绩效评分阶段")
    @PreAuthorize("@ss.hasPermission('hrm:portal:performance-action')")
    public CommonResult<Boolean> rejectPerformanceReview(
            @Valid @RequestBody HrmPortalPerformanceReviewRejectReqVO reqVO) {
        performanceAssessmentReviewService.rejectReviewStage(getLoginUserId(), reqVO);
        return success(true);
    }

    @SuppressWarnings("UnusedReturnValue")
    private HrmPerformanceAssessmentDO validateOwnPerformanceAssessment(Long assessmentId) {
        HrmEmployeeDO employee = employeeService.validateEmployeeBySelf(getLoginUserId());
        return performanceAssessmentService.validateAssessmentByEmployeeId(assessmentId, employee.getId());
    }

    // ==================== 拼接 VO ====================

    private PageResult<HrmPerformanceAssessmentRespVO> buildTaskRespVOPage(
            PageResult<HrmPerformanceAssessmentStageDO> pageResult, Long userId) {
        List<HrmPerformanceAssessmentStageDO> stages = pageResult.getList();
        Map<Long, HrmPerformanceAssessmentDO> assessmentMap = performanceAssessmentService.getAssessmentMap(
                convertSet(stages, HrmPerformanceAssessmentStageDO::getAssessmentId));
        List<HrmPerformanceAssessmentStageDO> validStages = filterList(stages,
                stage -> assessmentMap.containsKey(stage.getAssessmentId()));
        List<HrmPerformanceAssessmentRespVO> respVOList =
                performanceAssessmentQueryService.getTaskRespVOList(
                        convertList(validStages, stage -> assessmentMap.get(stage.getAssessmentId())),
                        convertList(validStages, HrmPerformanceAssessmentStageDO::getId), userId);
        return new PageResult<>(respVOList, pageResult.getTotal());
    }

}
