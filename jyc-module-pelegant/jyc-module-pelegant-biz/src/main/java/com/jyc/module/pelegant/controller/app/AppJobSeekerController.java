package com.jyc.module.pelegant.controller.app;

import cn.iocoder.yudao.framework.common.pojo.CommonResult;
import cn.iocoder.yudao.framework.tenant.core.aop.TenantIgnore;

import com.jyc.module.pelegant.controller.admin.dto.response.JobSearchResponse;
import com.jyc.module.pelegant.dal.dataobject.ResumeDO;
import com.jyc.module.pelegant.dal.dataobject.JobSeekerDO;
import com.jyc.module.pelegant.controller.app.auth.vo.AppAuthLoginReqVO;
import com.jyc.module.pelegant.controller.app.auth.vo.AppAuthLoginRespVO;
import com.jyc.module.pelegant.controller.app.auth.vo.AppAuthUpdatePasswordReqVO;
import com.jyc.module.pelegant.service.JobSeekerService;
import com.jyc.module.pelegant.service.auth.JobSeekerAuthService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.core.io.ByteArrayResource;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.security.access.prepost.PreAuthorize;

import javax.annotation.Resource;
import java.io.IOException;
import java.io.File;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.Files;
import java.net.URLEncoder;
import javax.annotation.security.PermitAll;
import javax.servlet.http.HttpServletRequest;
import javax.validation.Valid;
import java.util.List;

import static cn.iocoder.yudao.framework.common.pojo.CommonResult.success;
import static cn.iocoder.yudao.framework.security.core.util.SecurityFrameworkUtils.getLoginUserId;

@Tag(name = "PELEGANT APP - 求职者")
@RestController
@RequestMapping("/pelegant/job-seeker")
@Validated
public class AppJobSeekerController {

    @Resource
    private JobSeekerService jobSeekerService;
    @Resource
    private JobSeekerAuthService jobSeekerAuthService;

    @TenantIgnore
    @Operation(summary = "获取推荐岗位列表")
    @GetMapping("/get-recommend-jobs")
    @PreAuthorize("isAuthenticated()")
    public CommonResult<List<JobSearchResponse>> getRecommendJobs() {
        final Long jobSeekerId = getLoginUserId();
        return success(jobSeekerService.recommendJobs(jobSeekerId));
    }

    @TenantIgnore
    @Operation(summary = "保存岗位")
    @PostMapping("/save-job")
    @PreAuthorize("isAuthenticated()")
    public CommonResult saveJob(@RequestParam("jobId") Long jobId) {
        final Long jobSeekerId = getLoginUserId();
        jobSeekerService.saveJob(jobSeekerId, jobId);
        return success("");
    }

    @TenantIgnore
    @Operation(summary = "获取保存岗位列表")
    @GetMapping("/get-saved-jobs")
    @PreAuthorize("isAuthenticated()")
    public CommonResult<List<JobSearchResponse>> getSavedJobs() {
        final Long jobSeekerId = getLoginUserId();
        return success(jobSeekerService.getSavedJobs(jobSeekerId));
    }

    @TenantIgnore
    @Operation(summary = "申请岗位")
    @PostMapping("/apply-job")
    @PreAuthorize("isAuthenticated()")
    public CommonResult applyJob(@RequestParam("jobId") Long jobId) {
        final Long jobSeekerId = getLoginUserId();
        jobSeekerService.applyJob(jobSeekerId, jobId);
        return success("");
    }

    @TenantIgnore
    @Operation(summary = "获取申请的岗位列表")
    @GetMapping("/get-applied-jobs")
    @PreAuthorize("isAuthenticated()")
    public CommonResult<List<JobSearchResponse>> getAppliedJobs() {
        final Long jobSeekerId = getLoginUserId();
        return success(jobSeekerService.getAppliedJobs(jobSeekerId));
    }

    @TenantIgnore
    @PostMapping(value = "/upload-resume", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    @Operation(summary = "上传简历")
    @PreAuthorize("isAuthenticated()")
    public CommonResult<String> uploadResume(
            @RequestPart("file") MultipartFile file,
            @RequestParam(value = "modelType", defaultValue = "openai") String modelType) {
        // 校验文件类型
        String contentType = file.getContentType();
        if (!"application/pdf".equals(contentType) && !contentType.startsWith("application/msword") 
                && !contentType.equals("application/vnd.openxmlformats-officedocument.wordprocessingml.document")) {
            throw new RuntimeException("只支持PDF或Word格式的简历");
        }
        
        // 处理文件上传
        final Long jobSeekerId = getLoginUserId();
        String filePath = jobSeekerService.uploadResume(jobSeekerId, file, modelType);
        return success(filePath);
    }

    @TenantIgnore
    @PermitAll
    @PostMapping("/login")
    @Operation(summary = "使用邮箱+密码登录")
    public CommonResult<AppAuthLoginRespVO> login(@RequestBody @Valid AppAuthLoginReqVO reqVO) {
        return success(jobSeekerAuthService.login(reqVO));
    }

    @TenantIgnore
    @PostMapping("/logout")
    @Operation(summary = "登出系统")
    public CommonResult<Boolean> logout(HttpServletRequest request) {
        jobSeekerAuthService.logout(request);
        return success(true);
    }

    @TenantIgnore
    @PutMapping("/update-password")
    @Operation(summary = "修改用户密码")
    @PreAuthorize("isAuthenticated()")
    public CommonResult<Boolean> updatePassword(@RequestBody @Valid AppAuthUpdatePasswordReqVO reqVO) {
        jobSeekerAuthService.updatePassword(getLoginUserId(), reqVO);
        return success(true);
    }

    @TenantIgnore
    @GetMapping("/get-profile")
    @Operation(summary = "获取个人信息")
    @PreAuthorize("isAuthenticated()")
    public CommonResult<JobSeekerDO> getProfile() {
        return success(jobSeekerService.getJobSeeker(getLoginUserId()));
    }

    @TenantIgnore
    @PutMapping("/update-profile")
    @Operation(summary = "更新个人信息")
    @PreAuthorize("isAuthenticated()")
    public CommonResult<Boolean> updateProfile(@RequestBody @Valid JobSeekerDO jobSeeker) {
        jobSeeker.setId(getLoginUserId());
        jobSeekerService.updateJobSeeker(jobSeeker);
        return success(true);
    }

    @TenantIgnore
    @GetMapping("/download-resume")
    @Operation(summary = "下载简历")
    @PreAuthorize("isAuthenticated()")
    public ResponseEntity<ByteArrayResource> downloadResume() throws IOException {
        final Long jobSeekerId = getLoginUserId();
        String filePath = jobSeekerService.getResumePath(jobSeekerId);
        
        File file = new File(filePath);
        if (!file.exists()) {
            throw new RuntimeException("简历文件不存在");
        }

        Path path = Paths.get(file.getAbsolutePath());
        ByteArrayResource resource = new ByteArrayResource(Files.readAllBytes(path));

        return ResponseEntity.ok()
                .contentType(MediaType.APPLICATION_OCTET_STREAM)
                .header(HttpHeaders.CONTENT_DISPOSITION, 
                        "attachment; filename*=UTF-8''" + URLEncoder.encode(file.getName(), "UTF-8"))
                .body(resource);
    }
}
