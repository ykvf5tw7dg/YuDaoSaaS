package cn.iocoder.yudao.module.oa.controller.admin.workreport;

import org.springframework.web.bind.annotation.*;
import jakarta.annotation.Resource;
import org.springframework.validation.annotation.Validated;
import org.springframework.security.access.prepost.PreAuthorize;
import io.swagger.v3.oas.annotations.tags.Tag;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.Operation;

import jakarta.validation.constraints.*;
import jakarta.validation.*;
import java.util.*;

import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.common.pojo.CommonResult;
import static cn.iocoder.yudao.framework.common.pojo.CommonResult.success;

import cn.iocoder.yudao.module.oa.controller.admin.workreport.vo.*;
import cn.iocoder.yudao.module.oa.service.workreport.WorkReportService;

@Tag(name = "OA协同办公 - 工作汇报")
@RestController
@RequestMapping("/oa/work-report")
@Validated
public class WorkReportController {

    @Resource
    private WorkReportService workReportService;

    @PostMapping("/save")
    @Operation(summary = "保存工作汇报（草稿）")
    @PreAuthorize("@ss.hasPermission('oa:work-report:create')")
    public CommonResult<Long> saveWorkReport(@Valid @RequestBody WorkReportSaveReqVO createReqVO) {
        return success(workReportService.saveWorkReport(createReqVO));
    }

    @PostMapping("/submit")
    @Operation(summary = "提交工作汇报")
    @PreAuthorize("@ss.hasPermission('oa:work-report:create')")
    public CommonResult<Long> submitWorkReport(@Valid @RequestBody WorkReportSaveReqVO saveReqVO) {
        return success(workReportService.submitWorkReport(saveReqVO));
    }

    @PutMapping("/update")
    @Operation(summary = "更新工作汇报")
    @PreAuthorize("@ss.hasPermission('oa:work-report:update')")
    public CommonResult<Boolean> updateWorkReport(@Valid @RequestBody WorkReportSaveReqVO updateReqVO) {
        workReportService.updateWorkReport(updateReqVO);
        return success(true);
    }

    @DeleteMapping("/delete")
    @Operation(summary = "删除工作汇报")
    @Parameter(name = "id", description = "编号", required = true)
    @PreAuthorize("@ss.hasPermission('oa:work-report:delete')")
    public CommonResult<Boolean> deleteWorkReport(@RequestParam("id") Long id) {
        workReportService.deleteWorkReport(id);
        return success(true);
    }

    @DeleteMapping("/delete-list")
    @Operation(summary = "批量删除工作汇报")
    @Parameter(name = "ids", description = "编号", required = true)
    @PreAuthorize("@ss.hasPermission('oa:work-report:delete')")
    public CommonResult<Boolean> deleteWorkReportList(@RequestParam("ids") List<Long> ids) {
        workReportService.deleteWorkReportListByIds(ids);
        return success(true);
    }

    @GetMapping("/get")
    @Operation(summary = "获得工作汇报")
    @Parameter(name = "id", description = "编号", required = true, example = "1024")
    @PreAuthorize("@ss.hasPermission('oa:work-report:query')")
    public CommonResult<WorkReportRespVO> getWorkReport(@RequestParam("id") Long id) {
        return success(workReportService.getWorkReport(id));
    }

    @GetMapping("/my-page")
    @Operation(summary = "获得我的工作汇报分页")
    @PreAuthorize("@ss.hasPermission('oa:work-report:query')")
    public CommonResult<PageResult<WorkReportRespVO>> getMyReportPage(@Valid WorkReportPageReqVO pageReqVO) {
        return success(workReportService.getMyReportPage(pageReqVO));
    }

    @GetMapping("/subordinate-page")
    @Operation(summary = "获得下级工作汇报分页")
    @PreAuthorize("@ss.hasPermission('oa:work-report:query')")
    public CommonResult<PageResult<WorkReportRespVO>> getSubordinateReportPage(@Valid WorkReportPageReqVO pageReqVO) {
        return success(workReportService.getSubordinateReportPage(pageReqVO));
    }

}
