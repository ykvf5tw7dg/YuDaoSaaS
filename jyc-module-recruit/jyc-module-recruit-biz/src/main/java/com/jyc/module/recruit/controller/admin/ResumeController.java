package com.jyc.module.recruit.controller.admin;

import cn.iocoder.yudao.framework.common.pojo.CommonResult;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import com.jyc.module.recruit.controller.admin.dto.request.ResumeCreateRequest;
import com.jyc.module.recruit.controller.admin.dto.request.ResumePageRequest;
import com.jyc.module.recruit.controller.admin.dto.request.ResumeParseRequest;
import com.jyc.module.recruit.controller.admin.dto.request.ResumeUpdateRequest;
import com.jyc.module.recruit.controller.admin.dto.response.ResumeAnalyzeResponse;
import com.jyc.module.recruit.controller.admin.dto.response.ResumeParseResponse;
import com.jyc.module.recruit.controller.admin.dto.response.ResumeResponse;
import com.jyc.module.recruit.controller.admin.dto.response.ResumeUploadResponse;
import com.jyc.module.recruit.convert.ResumeConverter;
import com.jyc.module.recruit.dal.dataobject.ResumeAnalysisDO;
import com.jyc.module.recruit.dal.dataobject.ResumeDO;
import com.jyc.module.recruit.service.ResumeService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;
import javax.validation.Valid;

import static cn.iocoder.yudao.framework.common.pojo.CommonResult.success;

/**
 * 简历控制器
 */
@Tag(name = "管理后台 - 简历管理")
@RestController
@RequestMapping("/recruit/resume")
@Validated
public class ResumeController {
    
    @Resource
    private ResumeService resumeService;
    
    /**
     * 获取所有简历
     */
    @GetMapping("/list")
    @Operation(summary = "获取所有简历")
    @PreAuthorize("@ss.hasPermission('recruit:resume:query')")
    public CommonResult<PageResult<ResumeDO>> getResumes() {
        // 这里为了保持接口一致性，返回PageResult，但实际是获取所有
        PageResult<ResumeDO> pageResult = new PageResult<>(resumeService.getAllResumes(), (long) resumeService.getAllResumes().size());
        return success(pageResult);
    }
    
    /**
     * 分页查询简历
     */
    @PostMapping("/page")
    @Operation(summary = "分页查询简历")
    @PreAuthorize("@ss.hasPermission('recruit:resume:query')")
    public CommonResult<PageResult<ResumeDO>> getResumesPaginated(@Valid @RequestBody ResumePageRequest request) {
        PageResult<ResumeDO> pageResult = resumeService.getResumesPaginated(request);
        return success(pageResult);
    }
    
    /**
     * 根据ID获取简历详情
     */
    @GetMapping("/{resumeId}")
    @Operation(summary = "根据ID获取简历详情")
    @PreAuthorize("@ss.hasPermission('recruit:resume:query')")
    public CommonResult<ResumeDO> getResume(@PathVariable Integer resumeId) {
        ResumeDO resume = resumeService.getResumeById(resumeId);
        return success(resume);
    }
    
    /**
     * 创建新简历
     */
    @PostMapping
    @Operation(summary = "创建新简历")
    @PreAuthorize("@ss.hasPermission('recruit:resume:create')")
    public CommonResult<ResumeDO> createResume(@Valid @RequestBody ResumeCreateRequest request) {
        ResumeDO resume = resumeService.createResume(request);
        return success(resume);
    }
    
    /**
     * 更新简历信息
     */
    @PutMapping("/{resumeId}")
    @Operation(summary = "更新简历信息")
    @PreAuthorize("@ss.hasPermission('recruit:resume:update')")
    public CommonResult<ResumeDO> updateResume(
            @PathVariable Integer resumeId,
            @Valid @RequestBody ResumeUpdateRequest request) {
        
        // 确保请求中的ID与路径参数一致
        request.setId(resumeId);
        ResumeDO resume = resumeService.updateResume(resumeId, request);
        return success(resume);
    }
    
    /**
     * 删除简历
     */
    @DeleteMapping("/{resumeId}")
    @Operation(summary = "删除简历")
    @PreAuthorize("@ss.hasPermission('recruit:resume:delete')")
    public CommonResult<String> deleteResume(@PathVariable Integer resumeId) {
        boolean success = resumeService.deleteResume(resumeId);
        if (success) {
            return CommonResult.success("删除成功");
        } else {
            return CommonResult.error(500, "删除失败");
        }
    }
    
    /**
     * 根据简历ID获取LLM标准化分析结果
     */
    @GetMapping("/{resumeId}/analyze")
    @Operation(summary = "获取简历LLM分析结果")
    @PreAuthorize("@ss.hasPermission('recruit:resume:analyze')")
    public CommonResult<ResumeAnalyzeResponse> getResumeLLMAnalyze(@PathVariable Integer resumeId) {
        if (resumeId == null) {
            return CommonResult.error(400, "缺少简历ID参数");
        }
        
        ResumeAnalysisDO analysis = resumeService.getResumeLLMStandardize(resumeId);
        
        if (analysis != null) {
            // 使用MapStruct构建响应数据
            ResumeAnalyzeResponse response = ResumeConverter.INSTANCE.convert(analysis);
            return success(response);
        } else {
            return CommonResult.error(404, "未找到该简历的LLM标准化分析结果");
        }
    }
    
    /**
     * 解析简历文件
     */
    @PostMapping("/parse-resume-file")
    @Operation(summary = "解析简历文件")
    @PreAuthorize("@ss.hasPermission('recruit:resume:parse')")
    public CommonResult<ResumeParseResponse> parseResumeFile(@Valid @RequestBody ResumeParseRequest request) {
        try {
            ResumeParseResponse parsedData = resumeService.parseResumeFile(request);
            return success(parsedData);
        } catch (Exception e) {
            return CommonResult.error(500, "简历解析失败: " + e.getMessage());
        }
    }
    
    /**
     * 上传简历文件并解析
     */
    @PostMapping("/upload-resume")
    @Operation(summary = "上传简历文件并解析")
    @PreAuthorize("@ss.hasPermission('recruit:resume:upload')")
    public CommonResult<ResumeUploadResponse> uploadResume(@Valid @RequestBody ResumeParseRequest request) {
        try {
            // 解析文件内容
            ResumeParseResponse parsedData = resumeService.parseResumeFile(request);
            
            // 使用MapStruct将ResumeParseResponse转换为ResumeCreateRequest
            ResumeCreateRequest createRequest = ResumeConverter.INSTANCE.convert(parsedData);
            
            ResumeDO resume = resumeService.createResume(createRequest);
            
            // 使用MapStruct将ResumeDO转换为ResumeResponse
            ResumeResponse resumeResponse = ResumeConverter.INSTANCE.convert(resume);
            
            // 构建上传响应
            ResumeUploadResponse response = new ResumeUploadResponse();
            response.setSuccess(true);
            response.setData(resumeResponse);
            response.setMessage("简历上传、识别并存储成功");
            
            return success(response);
        } catch (Exception e) {
            return CommonResult.error(500, "简历上传失败: " + e.getMessage());
        }
    }
}
