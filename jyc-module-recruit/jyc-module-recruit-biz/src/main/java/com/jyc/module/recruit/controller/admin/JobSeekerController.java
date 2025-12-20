package com.jyc.module.recruit.controller.admin;

import cn.iocoder.yudao.framework.common.pojo.CommonResult;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import com.jyc.module.recruit.controller.admin.vo.JobSeekerCreateReqVO;
import com.jyc.module.recruit.controller.admin.vo.JobSeekerPageReqVO;
import com.jyc.module.recruit.controller.admin.vo.JobSeekerResetPasswordReqVO;
import com.jyc.module.recruit.controller.admin.vo.JobSeekerRespVO;
import com.jyc.module.recruit.convert.JobSeekerConvert;
import com.jyc.module.recruit.dal.dataobject.JobSeekerDO;
import com.jyc.module.recruit.service.JobSeekerService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;
import javax.validation.Valid;

import static cn.iocoder.yudao.framework.common.pojo.CommonResult.success;

@Tag(name = "管理后台 - 求职者管理")
@RestController
@RequestMapping("/recruit/job-seeker")
@Validated
public class JobSeekerController {

    @Resource
    private JobSeekerService jobSeekerService;

    @PostMapping("/create")
    @Operation(summary = "创建求职者")
    public CommonResult<Long> createJobSeeker(@Valid @RequestBody JobSeekerCreateReqVO createReqVO) {
        JobSeekerDO jobSeeker = JobSeekerConvert.INSTANCE.convert(createReqVO);
        jobSeekerService.createJobSeeker(jobSeeker);
        return success(jobSeeker.getId());
    }

    @PostMapping("/reset-password")
    @Operation(summary = "重置密码")
    public CommonResult<Boolean> resetPassword(@Valid @RequestBody JobSeekerResetPasswordReqVO reqVO) {
        jobSeekerService.resetPassword(reqVO.getId(), reqVO.getPassword());
        return success(true);
    }

    @GetMapping("/page")
    @Operation(summary = "获得求职者分页")
    public CommonResult<PageResult<JobSeekerRespVO>> getJobSeekerPage(@Valid @RequestBody JobSeekerPageReqVO pageReqVO) {
        PageResult<JobSeekerDO> pageResult = jobSeekerService.getJobSeekerPage(pageReqVO);
        return success(JobSeekerConvert.INSTANCE.convertPage(pageResult));
    }
}
