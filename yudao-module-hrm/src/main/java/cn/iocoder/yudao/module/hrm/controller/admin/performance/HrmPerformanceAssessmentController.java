package cn.iocoder.yudao.module.hrm.controller.admin.performance;

import cn.iocoder.yudao.framework.common.pojo.CommonResult;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.common.util.object.BeanUtils;
import cn.iocoder.yudao.module.hrm.controller.admin.performance.vo.archive.HrmPerformanceArchiveDeleteReqVO;
import cn.iocoder.yudao.module.hrm.controller.admin.performance.vo.archive.HrmPerformanceArchiveEmployeeDeleteReqVO;
import cn.iocoder.yudao.module.hrm.controller.admin.performance.vo.archive.HrmPerformanceArchiveEmployeePageReqVO;
import cn.iocoder.yudao.module.hrm.controller.admin.performance.vo.archive.HrmPerformanceArchiveEmployeeRespVO;
import cn.iocoder.yudao.module.hrm.controller.admin.performance.vo.archive.HrmPerformanceArchivePageReqVO;
import cn.iocoder.yudao.module.hrm.controller.admin.performance.vo.archive.HrmPerformanceArchivePlanRespVO;
import cn.iocoder.yudao.module.hrm.controller.admin.performance.vo.assessment.HrmPerformanceAssessmentBatchReqVO;
import cn.iocoder.yudao.module.hrm.controller.admin.performance.vo.assessment.HrmPerformanceAssessmentPageReqVO;
import cn.iocoder.yudao.module.hrm.controller.admin.performance.vo.assessment.HrmPerformanceAssessmentRespVO;
import cn.iocoder.yudao.module.hrm.controller.admin.performance.vo.assessment.HrmPerformanceProcessRecordRespVO;
import cn.iocoder.yudao.module.hrm.service.performance.HrmPerformanceAssessmentQueryService;
import cn.iocoder.yudao.module.hrm.service.performance.HrmPerformanceAssessmentService;
import cn.iocoder.yudao.module.hrm.service.performance.HrmPerformancePlanService;
import cn.iocoder.yudao.module.hrm.service.performance.HrmPerformanceAssessmentProcessService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.annotation.Resource;
import jakarta.validation.Valid;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

import static cn.iocoder.yudao.framework.common.pojo.CommonResult.success;
import static cn.iocoder.yudao.framework.security.core.util.SecurityFrameworkUtils.getLoginUserId;

@Tag(name = "管理后台 - HRM 员工绩效考核")
@RestController
@RequestMapping("/hrm/performance-assessment")
@Validated
public class HrmPerformanceAssessmentController {

    @Resource
    private HrmPerformanceAssessmentService performanceAssessmentService;
    @Resource
    private HrmPerformanceAssessmentProcessService performanceAssessmentProcessService;
    @Resource
    private HrmPerformanceAssessmentQueryService performanceAssessmentQueryService;
    @Resource
    private HrmPerformancePlanService performancePlanService;

    @PostMapping("/create-list")
    @Operation(summary = "添加员工绩效考核")
    @PreAuthorize("@ss.hasPermission('hrm:performance-plan:update')")
    public CommonResult<Boolean> createAssessmentList(
            @Valid @RequestBody HrmPerformanceAssessmentBatchReqVO reqVO) {
        performancePlanService.addAssessments(reqVO);
        return success(true);
    }

    @DeleteMapping("/delete-list")
    @Operation(summary = "移除员工绩效考核")
    @PreAuthorize("@ss.hasPermission('hrm:performance-plan:update')")
    public CommonResult<Boolean> deleteAssessmentList(
            @Valid @RequestBody HrmPerformanceAssessmentBatchReqVO reqVO) {
        performancePlanService.removeAssessments(reqVO);
        return success(true);
    }

    @GetMapping("/page")
    @Operation(summary = "获得员工绩效考核分页")
    @PreAuthorize("@ss.hasPermission('hrm:performance-plan:query')")
    public CommonResult<PageResult<HrmPerformanceAssessmentRespVO>> getAssessmentPage(
            @Validated HrmPerformanceAssessmentPageReqVO reqVO) {
        // TODO @AI：多个查询，要分摊下；performanceAssessmentService.getAssessmentPage(reqVO) 拆分下；
        // TODO @AI：getAssessmentRespVOPage 是不是 build 更合理哈？
        return success(performanceAssessmentQueryService.getAssessmentRespVOPage(
                performanceAssessmentService.getAssessmentPage(reqVO)));
    }

    // TODO @AI：为什么返回 id 列表？感觉不够优雅。
    @GetMapping("/unassigned-employee-id-list")
    @Operation(summary = "获得未加入指定绩效计划的员工编号列表")
    @PreAuthorize("@ss.hasPermission('hrm:performance-plan:query')")
    public CommonResult<List<Long>> getUnassignedEmployeeIdList(
            @RequestParam("planId") Long planId) {
        performancePlanService.validatePlanExists(planId);
        return success(performanceAssessmentService.getUnassignedEmployeeIdList(planId));
    }

    @GetMapping("/get")
    @Operation(summary = "获得员工绩效考核")
    @PreAuthorize("@ss.hasPermission('hrm:performance-plan:query')")
    public CommonResult<HrmPerformanceAssessmentRespVO> getAssessment(@RequestParam("id") Long id) {
        Long loginUserId = getLoginUserId();
        // TODO @AI：多个查询，要分摊下；performanceAssessmentService.getAssessmentForProcess(reqVO) 拆分下；
        // TODO @AI：getProcessAssessmentRespVO 是不是 build 更合理哈？
        return success(performanceAssessmentQueryService.getProcessAssessmentRespVO(
                performanceAssessmentProcessService.getAssessmentForProcess(loginUserId, id), loginUserId));
    }

    @GetMapping("/process-record-list")
    @Operation(summary = "获得绩效流程记录列表")
    @PreAuthorize("@ss.hasPermission('hrm:performance-plan:query')")
    public CommonResult<List<HrmPerformanceProcessRecordRespVO>> getProcessRecordList(@RequestParam("id") Long id) {
        return success(performanceAssessmentProcessService.getProcessRecordList(getLoginUserId(), id));
    }

    @GetMapping("/archive-page")
    @Operation(summary = "获得绩效归档分页")
    @PreAuthorize("@ss.hasPermission('hrm:performance-archive:query')")
    public CommonResult<PageResult<HrmPerformanceAssessmentRespVO>> getArchivePage(
            @Validated HrmPerformanceArchivePageReqVO reqVO) {
        // TODO @AI：多个查询，要分摊下；performanceAssessmentService.getArchivePage(reqVO) 拆分下；
        // TODO @AI：getAssessmentRespVOPage 是不是 build 更合理哈？
        return success(performanceAssessmentQueryService.getAssessmentRespVOPage(
                performanceAssessmentService.getArchivePage(reqVO)));
    }

    @GetMapping("/archive-employee-page")
    @Operation(summary = "获得员工绩效档案分页")
    @PreAuthorize("@ss.hasPermission('hrm:performance-archive:query')")
    public CommonResult<PageResult<HrmPerformanceArchiveEmployeeRespVO>> getArchiveEmployeePage(
            @Validated HrmPerformanceArchiveEmployeePageReqVO reqVO) {
        // TODO @AI：多个查询，要分摊下；performanceAssessmentService.getArchiveEmployeePage(reqVO) 拆分下；
        // TODO @AI：getArchiveEmployeeRespVOPage 是不是 build 更合理哈？
        return success(performanceAssessmentQueryService.getArchiveEmployeeRespVOPage(
                performanceAssessmentService.getArchiveEmployeePage(reqVO)));
    }

    @GetMapping("/archive-get")
    @Operation(summary = "获得绩效归档详情")
    @PreAuthorize("@ss.hasPermission('hrm:performance-archive:query')")
    public CommonResult<HrmPerformanceAssessmentRespVO> getArchiveAssessment(@RequestParam("id") Long id) {
        return success(performanceAssessmentQueryService.getAssessmentRespVO(
                performanceAssessmentService.getArchiveAssessment(id)));
    }

    @GetMapping("/archive-plan-simple-list")
    @Operation(summary = "获得绩效归档计划精简列表")
    @PreAuthorize("@ss.hasPermission('hrm:performance-archive:query')")
    public CommonResult<List<HrmPerformanceArchivePlanRespVO>> getArchivePlanSimpleList() {
        List<Long> planIds = performanceAssessmentService.getArchivePlanIdList();
        //  TODO @AI：是不是查询后，只返回需要的字段噢？
        return success(BeanUtils.toBean(performancePlanService.getPlanList(planIds), HrmPerformanceArchivePlanRespVO.class));
    }

    @DeleteMapping("/archive-delete")
    @Operation(summary = "删除绩效归档记录")
    @PreAuthorize("@ss.hasPermission('hrm:performance-archive:delete')")
    public CommonResult<Boolean> deleteArchiveRecords(@Valid @RequestBody HrmPerformanceArchiveDeleteReqVO reqVO) {
        performanceAssessmentService.deleteArchiveRecords(reqVO.getIds());
        return success(true);
    }

    @DeleteMapping("/archive-employee-delete")
    @Operation(summary = "删除员工的全部绩效档案")
    @PreAuthorize("@ss.hasPermission('hrm:performance-archive:delete')")
    public CommonResult<Boolean> deleteArchiveEmployeeRecords(
            @Valid @RequestBody HrmPerformanceArchiveEmployeeDeleteReqVO reqVO) {
        performanceAssessmentService.deleteArchiveRecordsByEmployeeIds(reqVO.getEmployeeIds());
        return success(true);
    }

}
