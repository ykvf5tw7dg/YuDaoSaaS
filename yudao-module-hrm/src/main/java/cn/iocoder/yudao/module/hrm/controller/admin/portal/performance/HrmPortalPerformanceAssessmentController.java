package cn.iocoder.yudao.module.hrm.controller.admin.portal.performance;

import cn.hutool.core.util.ObjectUtil;
import cn.iocoder.yudao.framework.common.pojo.CommonResult;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.common.util.object.BeanUtils;
import cn.iocoder.yudao.module.hrm.controller.admin.performance.vo.assessment.HrmPerformanceAssessmentRespVO;
import cn.iocoder.yudao.module.hrm.controller.admin.performance.vo.assessment.HrmPerformanceProcessRecordRespVO;
import cn.iocoder.yudao.module.hrm.controller.admin.portal.performance.vo.assessment.HrmPortalPerformanceAssessmentPageReqVO;
import cn.iocoder.yudao.module.hrm.controller.admin.portal.performance.vo.assessment.HrmPortalPerformanceAssessmentRespVO;
import cn.iocoder.yudao.module.hrm.controller.admin.portal.performance.vo.assessment.HrmPortalPerformanceTaskCountRespVO;
import cn.iocoder.yudao.module.hrm.dal.dataobject.employee.HrmEmployeeDO;
import cn.iocoder.yudao.module.hrm.dal.dataobject.performance.HrmPerformanceAssessmentDO;
import cn.iocoder.yudao.module.hrm.enums.performance.HrmPerformanceAssessmentStageStatusEnum;
import cn.iocoder.yudao.module.hrm.enums.performance.HrmPerformancePlanStatusEnum;
import cn.iocoder.yudao.module.hrm.enums.performance.HrmPerformanceStageTypeEnum;
import cn.iocoder.yudao.module.hrm.service.employee.HrmEmployeeService;
import cn.iocoder.yudao.module.hrm.service.performance.HrmPerformanceAssessmentProcessService;
import cn.iocoder.yudao.module.hrm.service.performance.HrmPerformanceAssessmentQueryService;
import cn.iocoder.yudao.module.hrm.service.performance.HrmPerformanceAssessmentService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.annotation.Resource;
import jakarta.validation.Valid;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.Map;

import static cn.iocoder.yudao.framework.common.pojo.CommonResult.success;
import static cn.iocoder.yudao.framework.security.core.util.SecurityFrameworkUtils.getLoginUserId;
import static cn.iocoder.yudao.module.hrm.enums.performance.HrmPerformanceStageTypeEnum.REVIEW_TYPES;

@Tag(name = "管理后台 - HRM 员工端绩效考核")
@RestController
@RequestMapping("/hrm/portal/performance")
@Validated
public class HrmPortalPerformanceAssessmentController {

    @Resource
    private HrmEmployeeService employeeService;
    @Resource
    private HrmPerformanceAssessmentService performanceAssessmentService;
    @Resource
    private HrmPerformanceAssessmentProcessService performanceAssessmentProcessService;
    @Resource
    private HrmPerformanceAssessmentQueryService performanceAssessmentQueryService;

    @GetMapping("/assessment/page")
    @Operation(summary = "获得我的绩效分页")
    @PreAuthorize("@ss.hasPermission('hrm:portal:query')")
    public CommonResult<PageResult<HrmPortalPerformanceAssessmentRespVO>> getPerformanceAssessmentPage(
            @Valid HrmPortalPerformanceAssessmentPageReqVO reqVO) {
        HrmEmployeeDO employee = employeeService.validateEmployeeBySelf(getLoginUserId());
        PageResult<HrmPerformanceAssessmentDO> pageResult =
                performanceAssessmentService.getPortalAssessmentPage(reqVO, employee.getId());
        // 拼接 VO
        return success(buildPortalAssessmentRespVOPage(pageResult));
    }

    @GetMapping("/task-count")
    @Operation(summary = "获得我的绩效任务数量")
    @PreAuthorize("@ss.hasPermission('hrm:portal:query')")
    public CommonResult<HrmPortalPerformanceTaskCountRespVO> getPerformanceTaskCount(
            @RequestParam(value = "search", required = false) String search) {
        Long loginUserId = getLoginUserId();
        HrmEmployeeDO employee = employeeService.validateEmployeeBySelf(loginUserId);
        Map<Integer, Long> assessmentStatusCountMap =
                performanceAssessmentService.getAssessmentStatusCountMapByEmployeeId(employee.getId(), search);
        Map<Integer, Map<Integer, Long>> taskCountMap =
                performanceAssessmentProcessService.getMyTaskCountMap(loginUserId, search);
        // 拼接 VO
        return success(buildTaskCountRespVO(assessmentStatusCountMap, taskCountMap));
    }

    @GetMapping("/assessment/get")
    @Operation(summary = "获得我的员工绩效考核明细")
    @Parameter(name = "id", description = "员工绩效考核编号", required = true, example = "1")
    @PreAuthorize("@ss.hasPermission('hrm:portal:query')")
    public CommonResult<HrmPerformanceAssessmentRespVO> getPerformanceAssessment(
            @RequestParam("id") Long id,
            @RequestParam(value = "stageId", required = false) Long stageId) {
        Long loginUserId = getLoginUserId();
        HrmPerformanceAssessmentDO assessment = validateReadablePerformanceAssessment(loginUserId, id, stageId);
        // 拼接 VO
        if (stageId != null) {
            return success(performanceAssessmentQueryService.getTaskRespVO(assessment, stageId, loginUserId));
        }
        return success(performanceAssessmentQueryService.getProcessAssessmentRespVO(assessment, loginUserId));
    }

    @GetMapping("/assessment/process-record-list")
    @Operation(summary = "获得我的绩效流程记录")
    @Parameter(name = "id", description = "员工绩效考核编号", required = true, example = "1")
    @PreAuthorize("@ss.hasPermission('hrm:portal:query')")
    public CommonResult<List<HrmPerformanceProcessRecordRespVO>> getPerformanceProcessRecordList(
            @RequestParam("id") Long id,
            @RequestParam(value = "stageId", required = false) Long stageId) {
        HrmPerformanceAssessmentDO assessment = validateReadablePerformanceAssessment(getLoginUserId(), id, stageId);
        return success(performanceAssessmentQueryService.getProcessRecordList(assessment));
    }

    private HrmPerformanceAssessmentDO validateOwnPerformanceAssessment(Long loginUserId, Long assessmentId) {
        HrmEmployeeDO employee = employeeService.validateEmployeeBySelf(loginUserId);
        return performanceAssessmentService.validateAssessmentByEmployeeId(assessmentId, employee.getId());
    }

    private HrmPerformanceAssessmentDO validateReadablePerformanceAssessment(
            Long loginUserId, Long assessmentId, Long stageId) {
        if (stageId == null) {
            return validateOwnPerformanceAssessment(loginUserId, assessmentId);
        }
        performanceAssessmentProcessService.validateTaskStage(loginUserId, assessmentId, stageId);
        return performanceAssessmentService.getAssessment(assessmentId);
    }

    // ==================== 拼接 VO ====================

    private PageResult<HrmPortalPerformanceAssessmentRespVO> buildPortalAssessmentRespVOPage(
            PageResult<HrmPerformanceAssessmentDO> pageResult) {
        PageResult<HrmPerformanceAssessmentRespVO> respVOPage = performanceAssessmentQueryService.getAssessmentRespVOPage(pageResult);
        return new PageResult<>(BeanUtils.toBean(respVOPage.getList(), HrmPortalPerformanceAssessmentRespVO.class), respVOPage.getTotal());
    }

    private HrmPortalPerformanceTaskCountRespVO buildTaskCountRespVO(Map<Integer, Long> assessmentStatusCountMap,
                                                                     Map<Integer, Map<Integer, Long>> taskCountMap) {
        // 已归档的考核计入已评定，其余状态计入待评定
        long myCompletedCount = assessmentStatusCountMap.getOrDefault(HrmPerformancePlanStatusEnum.ARCHIVED.getStatus(), 0L);
        long myPendingCount = 0L;
        for (Map.Entry<Integer, Long> entry : assessmentStatusCountMap.entrySet()) {
            if (ObjectUtil.notEqual(entry.getKey(), HrmPerformancePlanStatusEnum.ARCHIVED.getStatus())) {
                myPendingCount += entry.getValue();
            }
        }
        Integer pendingStatus = HrmPerformanceAssessmentStageStatusEnum.PENDING.getStatus();
        Integer completedStatus = HrmPerformanceAssessmentStageStatusEnum.PROCESSED.getStatus();
        // 按流程类型和处理状态组装员工端各页签的待办、已办数量
        return new HrmPortalPerformanceTaskCountRespVO()
                .setMyPendingCount(myPendingCount).setMyCompletedCount(myCompletedCount)
                .setTargetPendingCount(getTaskCount(
                        taskCountMap, HrmPerformanceStageTypeEnum.TARGET_CONFIRM.getType(), pendingStatus))
                .setTargetCompletedCount(getTaskCount(
                        taskCountMap, HrmPerformanceStageTypeEnum.TARGET_CONFIRM.getType(), completedStatus))
                .setReviewPendingCount(getTaskCount(taskCountMap, REVIEW_TYPES, pendingStatus))
                .setReviewCompletedCount(getTaskCount(taskCountMap, REVIEW_TYPES, completedStatus))
                .setResultAuditPendingCount(getTaskCount(
                        taskCountMap, HrmPerformanceStageTypeEnum.RESULT_AUDIT.getType(), pendingStatus))
                .setResultAuditCompletedCount(getTaskCount(
                        taskCountMap, HrmPerformanceStageTypeEnum.RESULT_AUDIT.getType(), completedStatus))
                .setResultConfirmationPendingCount(getTaskCount(
                        taskCountMap, HrmPerformanceStageTypeEnum.RESULT_CONFIRM.getType(), pendingStatus))
                .setResultConfirmationCompletedCount(getTaskCount(
                        taskCountMap, HrmPerformanceStageTypeEnum.RESULT_CONFIRM.getType(), completedStatus))
                .setResultConfirmationAppealedCount(getTaskCount(
                        taskCountMap, HrmPerformanceStageTypeEnum.RESULT_CONFIRM.getType(),
                        HrmPerformanceAssessmentStageStatusEnum.APPEALED.getStatus()))
                .setAppealPendingCount(getTaskCount(
                        taskCountMap, HrmPerformanceStageTypeEnum.APPEAL_CONFIRM.getType(), pendingStatus))
                .setAppealCompletedCount(getTaskCount(
                        taskCountMap, HrmPerformanceStageTypeEnum.APPEAL_CONFIRM.getType(), completedStatus));
    }

    private long getTaskCount(Map<Integer, Map<Integer, Long>> countMap, Integer type, Integer status) {
        return countMap.getOrDefault(type, Collections.emptyMap()).getOrDefault(status, 0L);
    }

    @SuppressWarnings("SameParameterValue")
    private long getTaskCount(Map<Integer, Map<Integer, Long>> countMap,
                              Collection<Integer> types, Integer status) {
        long count = 0L;
        for (Integer type : types) {
            count += getTaskCount(countMap, type, status);
        }
        return count;
    }

}
