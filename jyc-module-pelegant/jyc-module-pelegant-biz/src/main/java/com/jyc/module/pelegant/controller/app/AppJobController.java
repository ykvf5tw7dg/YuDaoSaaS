package com.jyc.module.pelegant.controller.app;

import cn.iocoder.yudao.framework.common.pojo.CommonResult;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.tenant.core.aop.TenantIgnore;
import com.jyc.module.pelegant.controller.admin.dto.request.JobSearchRequest;
import com.jyc.module.pelegant.controller.admin.dto.response.JobSearchResponse;
import com.jyc.module.pelegant.dal.dataobject.JobDescriptionDO;
import com.jyc.module.pelegant.service.JobDescriptionService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.parameters.RequestBody;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import javax.annotation.Resource;
import javax.validation.Valid;

import static cn.iocoder.yudao.framework.common.pojo.CommonResult.success;


@Tag(name = "招聘管理 - 招聘岗位搜索")
@RestController
@RequestMapping("/pelegant/jd")
@Validated
public class AppJobController {
    @Resource
    private JobDescriptionService jobDescriptionService;

    @TenantIgnore
    @GetMapping("/get")
    @Operation(summary = "获得单位详情")
    public CommonResult<JobDescriptionDO> getJobDescription(@RequestParam("id") Integer id) {
        return success(jobDescriptionService.getJobDescription(id));
    }

    @TenantIgnore
    @GetMapping("/search")
    @Operation(summary = "搜索招聘岗位")
    public CommonResult<PageResult<JobSearchResponse>> search(@Valid @RequestBody JobSearchRequest request) {
        PageResult<JobSearchResponse> jobDescriptions = jobDescriptionService.search(request);
        return success(jobDescriptions);
    }
}
