package com.jyc.module.recruit.controller.admin;

import cn.iocoder.yudao.framework.common.pojo.CommonResult;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import com.jyc.module.recruit.controller.admin.dto.request.ResumeCreateRequest;
import com.jyc.module.recruit.controller.admin.dto.request.ResumePageRequest;
import com.jyc.module.recruit.controller.admin.dto.request.ResumeParseRequest;
import com.jyc.module.recruit.controller.admin.dto.request.ResumeUpdateRequest;
import com.jyc.module.recruit.controller.admin.dto.response.ResumeAnalyzeResponse;
import com.jyc.module.recruit.convert.ResumeConverter;
import com.jyc.module.recruit.dal.dataobject.ResumeAnalysisDO;
import com.jyc.module.recruit.dal.dataobject.ResumeDO;
import com.jyc.module.recruit.service.ResumeService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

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
     * 解析简历文件 - 直接透传到Python服务
     */
    @PostMapping("/parse-resume-file")
    @Operation(summary = "解析简历文件")
    @PreAuthorize("@ss.hasPermission('recruit:resume:parse')")
    public ResponseEntity<String> parseResumeFile(
            @RequestParam("resumeFile") MultipartFile file,
            @RequestParam(value = "filename", required = false) String filename) {
        try {
            if (file == null || file.isEmpty()) {
                return ResponseEntity.badRequest().body("请上传简历文件");
            }
            
            // 创建ResumeParseRequest
            ResumeParseRequest request = new ResumeParseRequest();
            
            // 将文件内容转换为Base64
            byte[] fileBytes = file.getBytes();
            String base64Content = "data:" + file.getContentType() + ";base64," + 
                                  java.util.Base64.getEncoder().encodeToString(fileBytes);
            request.setFileContent(base64Content);
            
            // 使用原始文件名或提供的文件名
            String actualFilename = filename != null ? filename : file.getOriginalFilename();
            request.setFilename(actualFilename);
            
            // 直接转发请求到Python服务，返回原始响应
            String pythonResponse = resumeService.parseResumeFile(request);
            
            // 返回Python服务的原始响应
            return ResponseEntity.ok()
                    .contentType(MediaType.APPLICATION_JSON)
                    .body(pythonResponse);
            
        } catch (Exception e) {
            // 返回错误响应，保持与Python服务一致的格式
            String errorMessage = e.getMessage();
            String errorResponse = "{\"error\": \"" + 
                (errorMessage != null ? errorMessage.replace("\"", "\\\"") : "未知错误") + 
                "\"}";
            
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .contentType(MediaType.APPLICATION_JSON)
                    .body(errorResponse);
        }
    }
    
    /**
     * 上传简历文件并解析 - 直接透传到Python服务
     */
    @PostMapping("/upload-resume")
    @Operation(summary = "上传简历文件并解析")
    @PreAuthorize("@ss.hasPermission('recruit:resume:upload')")
    public ResponseEntity<String> uploadResume(@Valid @RequestBody ResumeParseRequest request) {
        try {
            // 验证请求参数
            if (request == null || request.getFilename() == null || request.getFileContent() == null) {
                String errorResponse = "{\"error\": \"请求参数不完整\"}";
                return ResponseEntity.badRequest()
                        .contentType(MediaType.APPLICATION_JSON)
                        .body(errorResponse);
            }
            
            // 直接转发请求到Python服务，返回原始响应
            String pythonResponse = resumeService.parseResumeFile(request);
            
            // 返回Python服务的原始响应
            return ResponseEntity.ok()
                    .contentType(MediaType.APPLICATION_JSON)
                    .body(pythonResponse);
            
        } catch (Exception e) {
            // 返回错误响应，保持与Python服务一致的格式
            String errorMessage = e.getMessage();
            String errorResponse = "{\"error\": \"" + 
                (errorMessage != null ? errorMessage.replace("\"", "\\\"") : "未知错误") + 
                "\"}";
            
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .contentType(MediaType.APPLICATION_JSON)
                    .body(errorResponse);
        }
    }

    /**
     * 预览简历附件（返回PDF文件）
     */
    @GetMapping("/preview-attachment/{resumeId}")
    @Operation(summary = "预览简历附件")
    @PreAuthorize("@ss.hasPermission('recruit:resume:preview')")
    public ResponseEntity<byte[]> previewResumeAttachment(@PathVariable Integer resumeId) {
        if (resumeId == null) {
            return ResponseEntity.badRequest().body("缺少简历ID参数".getBytes());
        }
        
        try {
            byte[] pdfData = resumeService.previewResumeAttachment(resumeId);
            
            // 设置响应头
            HttpHeaders headers = new HttpHeaders();
            headers.setContentType(MediaType.APPLICATION_PDF);
            headers.setContentDispositionFormData("inline", "resume_" + resumeId + ".pdf");
            headers.setContentLength(pdfData.length);
            
            return new ResponseEntity<>(pdfData, headers, HttpStatus.OK);
            
        } catch (Exception e) {
            // 返回错误响应
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body(("预览简历附件失败: " + e.getMessage()).getBytes());
        }
    }
}
