package com.jyc.module.pelegant.controller.admin;

import cn.iocoder.yudao.framework.common.pojo.CommonResult;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import com.jyc.module.pelegant.controller.admin.dto.request.JobDescriptionPageRequest;
import com.jyc.module.pelegant.controller.admin.dto.request.JobSearchRequest;
import com.jyc.module.pelegant.controller.admin.dto.response.JobSearchResponse;
import com.jyc.module.pelegant.dal.dataobject.JobDescriptionDO;
import com.jyc.module.pelegant.service.JobDescriptionService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;
import javax.validation.Valid;

import static cn.iocoder.yudao.framework.common.pojo.CommonResult.success;


@Tag(name = "劳务派遣管理 - 单位管理")
@RestController
@RequestMapping("/pelegant/jd")
@Validated
public class JobDescriptionController {
    @Resource
    private JobDescriptionService jobDescriptionService;

    @PostMapping("/create")
    @Operation(summary = "创建单位")
    @PreAuthorize("@ss.hasPermission('pelegant:jd:create')")
    public CommonResult<Integer> create(@Valid @RequestBody JobDescriptionDO jobDescription) {
        return success(jobDescriptionService.createJobDescription(jobDescription));
    }

    @GetMapping("/list")
    @Operation(summary = "获得单位列表")
    @PreAuthorize("@ss.hasPermission('pelegant:jd:query')") 
    public CommonResult<PageResult<JobDescriptionDO>> getJobDescriptionsByPositionId(@Valid @RequestBody JobDescriptionPageRequest request) {
        PageResult<JobDescriptionDO> jobDescriptions = jobDescriptionService.list(request);
        return success(jobDescriptions);
    }

    @GetMapping("/get")
    @Operation(summary = "获得单位详情")
    @PreAuthorize("@ss.hasPermission('pelegant:jd:query')")
    public CommonResult<JobDescriptionDO> getJobDescription(@RequestParam("id") Integer id) {
        return success(jobDescriptionService.getJobDescription(id));
    }

    @GetMapping("/search")
    @Operation(summary = "查询招聘岗位")
    @PreAuthorize("@ss.hasPermission('pelegant:jd:search')")
    public CommonResult<PageResult<JobSearchResponse>> search(@Valid @RequestBody JobSearchRequest request) {
        PageResult<JobSearchResponse> jobDescriptions = jobDescriptionService.search(request);
        return success(jobDescriptions);
    }

    @PutMapping("/update")
    @Operation(summary = "更新单位信息")
    @PreAuthorize("@ss.hasPermission('pelegant:jd:update')")
    public CommonResult<Integer> update(@Valid @RequestBody JobDescriptionDO jobDescription) {
        return success(jobDescriptionService.updateJobDescription(jobDescription));
    }
}
