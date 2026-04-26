package com.jyc.module.recruit.controller.admin;

import cn.iocoder.yudao.framework.common.pojo.CommonResult;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import com.jyc.module.recruit.controller.admin.dto.request.ApplicationCreateRequest;
import com.jyc.module.recruit.controller.admin.dto.request.ApplicationPageRequest;
import com.jyc.module.recruit.controller.admin.dto.response.ApplicationResponse;
import com.jyc.module.recruit.service.ApplicationService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;

import static cn.iocoder.yudao.framework.common.pojo.CommonResult.success;

/**
 * 招聘申请控制器
 */
@Tag(name = "管理后台 - 招聘申请管理")
@RestController
@RequestMapping("/recruit/application")
@Validated
public class ApplicationController {

    @Resource
    private ApplicationService applicationService;

    /**
     * 分页查询招聘申请
     */
    @PostMapping("/page")
    @Operation(summary = "分页查询招聘申请")
    @PreAuthorize("@ss.hasPermission('recruit:application:query')")
    public CommonResult<PageResult<ApplicationResponse>> getApplicationPage(@RequestBody ApplicationPageRequest request) {
        return success(applicationService.getApplicationPage(request));
    }

    /**
     * 根据ID获取招聘申请详情
     */
    @GetMapping("/get")
    @Operation(summary = "根据ID获取招聘申请详情")
    @Parameter(name = "id", description = "申请ID", required = true)
    @PreAuthorize("@ss.hasPermission('recruit:application:query')")
    public CommonResult<ApplicationResponse> getApplication(@RequestParam("id") Integer id) {
        return success(applicationService.getApplicationById(id));
    }

    /**
     * 创建招聘申请（推荐简历到职位）
     */
    @PostMapping("/create")
    @Operation(summary = "创建招聘申请")
    @PreAuthorize("@ss.hasPermission('recruit:application:create')")
    public CommonResult<Integer> createApplication(@Validated @RequestBody ApplicationCreateRequest request) {
        return success(applicationService.createApplication(request));
    }

    /**
     * 根据简历ID查询已推荐的职位ID列表
     */
    @GetMapping("/resume/{resumeId}/recommended-jobs")
    @Operation(summary = "查询简历已推荐的职位")
    @Parameter(name = "resumeId", description = "简历ID", required = true)
    @PreAuthorize("@ss.hasPermission('recruit:application:query')")
    public CommonResult<java.util.List<Integer>> getRecommendedJobIds(@PathVariable Integer resumeId) {
        return success(applicationService.getRecommendedJobIds(resumeId));
    }

    /**
     * 审核通过
     */
    @PutMapping("/approve")
    @Operation(summary = "审核通过")
    @PreAuthorize("@ss.hasPermission('recruit:application:update')")
    public CommonResult<String> approve(
            @RequestParam("id") Integer id,
            @RequestParam(value = "remark", required = false) String remark) {
        boolean success = applicationService.approve(id, remark);
        if (success) {
            return CommonResult.success("审核通过成功");
        } else {
            return CommonResult.error(500, "审核通过失败");
        }
    }

    /**
     * 审核拒绝
     */
    @PutMapping("/reject")
    @Operation(summary = "审核拒绝")
    @PreAuthorize("@ss.hasPermission('recruit:application:update')")
    public CommonResult<String> reject(
            @RequestParam("id") Integer id,
            @RequestParam(value = "remark", required = false) String remark) {
        boolean success = applicationService.reject(id, remark);
        if (success) {
            return CommonResult.success("审核拒绝成功");
        } else {
            return CommonResult.error(500, "审核拒绝失败");
        }
    }

    /**
     * 撤销申请
     */
    @PutMapping("/cancel")
    @Operation(summary = "撤销申请")
    @PreAuthorize("@ss.hasPermission('recruit:application:update')")
    public CommonResult<String> cancel(@RequestParam("id") Integer id) {
        boolean success = applicationService.cancel(id);
        if (success) {
            return CommonResult.success("撤销成功");
        } else {
            return CommonResult.error(500, "撤销失败");
        }
    }

    /**
     * 删除申请
     */
    @DeleteMapping("/delete")
    @Operation(summary = "删除申请")
    @Parameter(name = "id", description = "申请ID", required = true)
    @PreAuthorize("@ss.hasPermission('recruit:application:delete')")
    public CommonResult<String> delete(@RequestParam("id") Integer id) {
        boolean success = applicationService.delete(id);
        if (success) {
            return CommonResult.success("删除成功");
        } else {
            return CommonResult.error(500, "删除失败");
        }
    }
}