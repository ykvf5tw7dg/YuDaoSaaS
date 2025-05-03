package com.jyc.module.pelegant.controller.admin;

import cn.iocoder.yudao.framework.common.pojo.CommonResult;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import com.jyc.module.pelegant.controller.admin.dto.request.ResumePageRequest;
import com.jyc.module.pelegant.dal.dataobject.ResumeDO;
import com.jyc.module.pelegant.service.ResumeService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.*;
import javax.annotation.Resource;
import javax.validation.Valid;
import java.util.List;

import static cn.iocoder.yudao.framework.common.pojo.CommonResult.success;

@Tag(name = "管理后台 - 简历管理")
@RestController
@RequestMapping("/pelegant/resume")
public class ResumeController {

    @Resource
    private ResumeService resumeService;

    @PostMapping("/create")
    @Operation(summary = "创建简历")
    public CommonResult<Long> createResume(@Valid @RequestBody ResumeDO resume) {
        return success(resumeService.createResume(resume));
    }

    @PutMapping("/update")
    @Operation(summary = "更新简历")
    public CommonResult updateResume(@Valid @RequestBody ResumeDO resume) {
        resumeService.updateResume(resume);
        return success("");
    }

    @DeleteMapping("/delete")
    @Operation(summary = "删除简历")
    public void deleteResume(@RequestParam("id") Long id) {
        resumeService.deleteResume(id);
    }

    @GetMapping("/get/{id}")
    @Operation(summary = "获取简历详情")
    public CommonResult<ResumeDO> getResume(@PathVariable("id") Long id) {
        return success(resumeService.getResume(id));
    }

    @GetMapping("/list")
    @Operation(summary = "获取简历列表")
    public CommonResult<List<ResumeDO>> getResumeList(@RequestParam("userId") Long userId) {
        return success(resumeService.getResumeList(userId));
    }

    @GetMapping("/page")
    @Operation(summary = "获取简历分页")
    public CommonResult<PageResult<ResumeDO>> getResumePage(@Valid ResumePageRequest request) {
        return success(resumeService.page(request));
    }
}
