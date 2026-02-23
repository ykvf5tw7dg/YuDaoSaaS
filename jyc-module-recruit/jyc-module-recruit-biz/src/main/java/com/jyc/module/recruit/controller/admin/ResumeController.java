package com.jyc.module.recruit.controller.admin;

import cn.iocoder.yudao.framework.common.pojo.CommonResult;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.common.util.json.JsonUtils;
import com.fasterxml.jackson.core.type.TypeReference;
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
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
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
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

import static cn.iocoder.yudao.framework.common.pojo.CommonResult.success;

/**
 * 简历控制器
 */
@Tag(name = "管理后台 - 简历管理")
@RestController
@RequestMapping("/recruit/resume")
@Validated
public class ResumeController {
    
    private static final Logger log = LoggerFactory.getLogger(ResumeController.class);
    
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
     * 创建新简历（支持文件上传，响应式）
     */
    @PostMapping(consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    @Operation(summary = "创建新简历（支持文件上传）")
    @PreAuthorize("@ss.hasPermission('recruit:resume:create')")
    public reactor.core.publisher.Mono<CommonResult<ResumeDO>> createResume(
            @RequestPart("data") ResumeCreateRequest request,
            @RequestPart(value = "resumeFile", required = false) MultipartFile resumeFile) {
        
        byte[] fileBytes = null;
        String filename = null;
        
        if (resumeFile != null && !resumeFile.isEmpty()) {
            try {
                fileBytes = resumeFile.getBytes();
                filename = resumeFile.getOriginalFilename();
            } catch (Exception e) {
                return reactor.core.publisher.Mono.just(CommonResult.error(500, "读取简历文件失败: " + e.getMessage()));
            }
        }
        
        return resumeService.createResume(request, fileBytes, filename)
                .map(CommonResult::success)
                .onErrorResume(e -> reactor.core.publisher.Mono.just(CommonResult.error(500, e.getMessage())));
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
     * 解析简历文件 - 将Python服务返回的JSON字符串反序列化成JSON对象，然后将key转换为camelCase
     */
    @PostMapping("/parse-resume-file")
    @Operation(summary = "解析简历文件")
    @PreAuthorize("@ss.hasPermission('recruit:resume:parse')")
    public ResponseEntity<String> parseResumeFile(
            @RequestParam("resumeFile") MultipartFile file,
            @RequestParam(value = "filename", required = false) String filename) {
        try {
            if (file == null || file.isEmpty()) {
                return ResponseEntity.badRequest()
                        .contentType(MediaType.APPLICATION_JSON)
                        .body("{\"error\": \"请上传简历文件\"}");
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
            
            // 调用Python服务获取原始响应
            String pythonResponse = resumeService.parseResumeFile(request);
            
            // 解析Python返回的JSON
            Map<String, Object> responseMap = JsonUtils.parseObject(pythonResponse, 
                new TypeReference<Map<String, Object>>() {});
            
            if (responseMap == null) {
                return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                        .contentType(MediaType.APPLICATION_JSON)
                        .body("{\"error\": \"解析简历文件失败：返回结果为空\"}");
            }
            
            // 将snake_case key转换为camelCase key
            Map<String, Object> camelCaseMap = convertKeysToCamelCase(responseMap);
            
            // 将转换后的Map转换为JSON字符串
            String camelCaseJson = JsonUtils.toJsonString(camelCaseMap);
            
            // 返回转换后的JSON字符串
            return ResponseEntity.ok()
                    .contentType(MediaType.APPLICATION_JSON)
                    .body(camelCaseJson);
            
        } catch (Exception e) {
            log.error("解析简历文件失败: {}", e.getMessage(), e);
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .contentType(MediaType.APPLICATION_JSON)
                    .body("{\"error\": \"解析简历文件失败: " + e.getMessage() + "\"}");
        }
    }
    
    /**
     * 将Map中的snake_case key转换为camelCase key
     */
    private Map<String, Object> convertKeysToCamelCase(Map<String, Object> map) {
        Map<String, Object> result = new LinkedHashMap<>();
        
        for (Map.Entry<String, Object> entry : map.entrySet()) {
            String key = entry.getKey();
            Object value = entry.getValue();
            
            // 将snake_case转换为camelCase
            String camelCaseKey = snakeToCamel(key);
            
            // 递归处理嵌套的Map
            if (value instanceof Map) {
                @SuppressWarnings("unchecked")
                Map<String, Object> nestedMap = (Map<String, Object>) value;
                value = convertKeysToCamelCase(nestedMap);
            }
            // 处理List中的Map
            else if (value instanceof List) {
                @SuppressWarnings("unchecked")
                List<Object> list = (List<Object>) value;
                value = convertListKeysToCamelCase(list);
            }
            
            result.put(camelCaseKey, value);
        }
        
        return result;
    }
    
    /**
     * 将List中的Map的key转换为camelCase
     */
    private List<Object> convertListKeysToCamelCase(List<Object> list) {
        List<Object> result = new ArrayList<>();
        
        for (Object item : list) {
            if (item instanceof Map) {
                @SuppressWarnings("unchecked")
                Map<String, Object> map = (Map<String, Object>) item;
                result.add(convertKeysToCamelCase(map));
            } else {
                result.add(item);
            }
        }
        
        return result;
    }
    
    /**
     * 将snake_case字符串转换为camelCase
     * 例如：applied_position -> appliedPosition
     */
    private String snakeToCamel(String snakeCase) {
        if (snakeCase == null || snakeCase.isEmpty()) {
            return snakeCase;
        }
        
        StringBuilder camelCase = new StringBuilder();
        boolean nextUpperCase = false;
        
        for (int i = 0; i < snakeCase.length(); i++) {
            char c = snakeCase.charAt(i);
            
            if (c == '_') {
                nextUpperCase = true;
            } else {
                if (nextUpperCase) {
                    camelCase.append(Character.toUpperCase(c));
                    nextUpperCase = false;
                } else {
                    camelCase.append(c);
                }
            }
        }
        
        return camelCase.toString();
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
