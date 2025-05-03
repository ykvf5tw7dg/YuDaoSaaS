package com.jyc.module.pelegant.controller.admin;

import cn.iocoder.yudao.framework.common.pojo.CommonResult;
import com.jyc.module.pelegant.dal.dataobject.JobDescriptionDO;
import com.jyc.module.pelegant.dal.dataobject.ResumeDO;
import com.jyc.module.pelegant.service.JobSeekerService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;
import javax.validation.Valid;
import java.util.List;

import static cn.iocoder.yudao.framework.common.pojo.CommonResult.success;
import static cn.iocoder.yudao.framework.security.core.util.SecurityFrameworkUtils.getLoginUserId;

@Tag(name = "PELEGANT APP - 求职者")
@RestController
@RequestMapping("/pelegant/job-seeker")
@Validated
public class JobSeekerController {

    @Resource
    private JobSeekerService jobSeekerService;

    @Operation(summary = "获取推荐岗位列表")
    @GetMapping("/get-recommend-jobs")
    public CommonResult<List<JobDescriptionDO>> getRecommendJobs() {
        final Long jobSeekerId = getLoginUserId();
        return success(jobSeekerService.recommendJobs(jobSeekerId));
    }

    @Operation(summary = "保存岗位")
    @PostMapping("/save-job")
    public CommonResult saveJob(@RequestParam("jobId") Long jobId) {
        final Long jobSeekerId = getLoginUserId();
        jobSeekerService.saveJob(jobSeekerId, jobId);
        return success("");
    }

    @Operation(summary = "获取保存岗位列表")
    @GetMapping("/get-saved-jobs")
    public CommonResult<List<JobDescriptionDO>> getSavedJobs() {
        final Long jobSeekerId = getLoginUserId();
        return success(jobSeekerService.getSavedJobs(jobSeekerId));
    }

    @Operation(summary = "申请岗位")
    @PostMapping("/apply-job")
    public CommonResult applyJob(@RequestParam("jobId") Long jobId) {
        final Long jobSeekerId = getLoginUserId();
        jobSeekerService.applyJob(jobSeekerId, jobId);
        return success("");
    }

    @Operation(summary = "获取申请的岗位列表")
    @GetMapping("/get-applied-jobs")
    public CommonResult<List<JobDescriptionDO>> getAppliedJobs() {
        final Long jobSeekerId = getLoginUserId();
        return success(jobSeekerService.getAppliedJobs(jobSeekerId));
    }

    @PostMapping("/upload-resume")
    @Operation(summary = "上传简历")
    public CommonResult uploadResume(@Valid @RequestBody ResumeDO resume) {
        jobSeekerService.uploadResume(resume);
        return success("");
    }
}
