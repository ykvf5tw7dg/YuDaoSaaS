package com.jyc.module.recruit.controller.admin;

import cn.iocoder.yudao.framework.common.pojo.CommonResult;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import com.jyc.module.recruit.dal.dataobject.ResumeAnalysisDO;
import com.jyc.module.recruit.dal.dataobject.ResumeDO;
import com.jyc.module.recruit.service.ResumeService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;
import java.time.LocalDateTime;
import java.util.HashMap;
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
    
    @Resource
    private ResumeService resumeService;
    
    /**
     * 获取所有简历
     */
    @GetMapping("/list")
    @Operation(summary = "获取所有简历")
    @PreAuthorize("@ss.hasPermission('recruit:resume:query')")
    public CommonResult<List<ResumeDO>> getResumes() {
        List<ResumeDO> resumes = resumeService.getAllResumes();
        return success(resumes);
    }
    
    /**
     * 分页查询简历（支持查询条件）
     */
    @PostMapping("/page")
    @Operation(summary = "分页查询简历")
    @PreAuthorize("@ss.hasPermission('recruit:resume:query')")
    public CommonResult<PageResult<ResumeDO>> getResumesPaginated(@RequestBody Map<String, Object> request) {
        // 使用类型安全的方式获取参数
        int page = getIntegerValue(request, "page", 1);
        int limit = getIntegerValue(request, "limit", 20);
        
        Map<String, Object> queryParams = new HashMap<>();
        addStringParamIfPresent(request, queryParams, "name", "name");
        addStringParamIfPresent(request, queryParams, "applied_position", "appliedPosition");
        addStringParamIfPresent(request, queryParams, "graduate_school", "graduateSchool");
        addStringParamIfPresent(request, queryParams, "education_level", "educationLevel");
        addStringParamIfPresent(request, queryParams, "major", "major");
        
        Map<String, Object> result = resumeService.getResumesPaginated(page, limit, queryParams);
        
        @SuppressWarnings("unchecked")
        List<ResumeDO> items = (List<ResumeDO>) result.get("list");
        long total = getLongValue(result, "total_count", 0L);
        int pages = (int) Math.ceil((double) total / limit);
        
        PageResult<ResumeDO> pageResponse = new PageResult<>(items, total);
        
        return success(pageResponse);
    }
    
    /**
     * 如果请求中存在字符串参数，则添加到查询参数中
     */
    private void addStringParamIfPresent(Map<String, Object> request, Map<String, Object> queryParams, 
                                         String requestKey, String queryKey) {
        Object value = request.get(requestKey);
        if (value instanceof String) {
            queryParams.put(queryKey, value);
        } else if (value != null) {
            queryParams.put(queryKey, value.toString());
        }
    }
    
    private int getIntegerValue(Map<String, Object> map, String key, int defaultValue) {
        Object value = map.get(key);
        if (value instanceof Integer) {
            return (Integer) value;
        } else if (value instanceof String) {
            try {
                return Integer.parseInt((String) value);
            } catch (NumberFormatException e) {
                return defaultValue;
            }
        } else if (value instanceof Number) {
            return ((Number) value).intValue();
        }
        return defaultValue;
    }
    
    private long getLongValue(Map<String, Object> map, String key, long defaultValue) {
        Object value = map.get(key);
        if (value instanceof Long) {
            return (Long) value;
        } else if (value instanceof Integer) {
            return ((Integer) value).longValue();
        } else if (value instanceof String) {
            try {
                return Long.parseLong((String) value);
            } catch (NumberFormatException e) {
                return defaultValue;
            }
        } else if (value instanceof Number) {
            return ((Number) value).longValue();
        }
        return defaultValue;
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
     * 创建新简历（支持文件上传）
     */
    @PostMapping
    @Operation(summary = "创建新简历")
    @PreAuthorize("@ss.hasPermission('recruit:resume:create')")
    public CommonResult<ResumeDO> createResume(@RequestBody Map<String, Object> request) {
        if (request.get("name") == null) {
            return CommonResult.error(400, "姓名是必填字段");
        }
        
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
            @RequestBody Map<String, Object> request) {
        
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
    public CommonResult<Map<String, Object>> getResumeLLMAnalyze(@PathVariable Integer resumeId) {
        if (resumeId == null) {
            return CommonResult.error(400, "缺少简历ID参数");
        }
        
        ResumeAnalysisDO analysis = resumeService.getResumeLLMStandardize(resumeId);
        
        if (analysis != null) {
            // 构建完整的响应数据
            Map<String, Object> responseData = new HashMap<>();
            responseData.put("id", resumeId);
            responseData.put("resume_id", resumeId);
            responseData.put("analysis_data", analysis);
            responseData.put("analysis_version", "2.0");
            responseData.put("analysis_timestamp", LocalDateTime.now().toString());
            responseData.put("create_time", LocalDateTime.now().toString());
            responseData.put("update_time", LocalDateTime.now().toString());
            
            return success(responseData);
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
    public CommonResult<Map<String, Object>> parseResumeFile(@RequestBody Map<String, Object> request) {
        String fileContent = (String) request.get("file_content");
        if (fileContent == null || fileContent.isEmpty()) {
            return CommonResult.error(400, "文件内容不能为空");
        }
        
        try {
            Map<String, Object> parsedData = resumeService.parseResumeFile(fileContent);
            
            // 添加文件路径信息和默认值
            parsedData.put("resume_attachment", "");
            parsedData.put("creator", "system");
            parsedData.put("tenant_id", 1);
            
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
    public CommonResult<Map<String, Object>> uploadResume(@RequestBody Map<String, Object> request) {
        String fileContent = (String) request.get("file_content");
        if (fileContent == null || fileContent.isEmpty()) {
            return CommonResult.error(400, "请提供简历文件内容");
        }
        
        try {
            // 解析文件内容
            Map<String, Object> parsedData = resumeService.parseResumeFile(fileContent);
            
            // 添加文件路径信息和默认值
            parsedData.put("resume_attachment", "");
            parsedData.put("creator", "system");
            parsedData.put("tenant_id", 1);
            
            // 创建简历记录
            ResumeDO resume = resumeService.createResume(parsedData);
            
            Map<String, Object> responseData = new HashMap<>();
            responseData.put("success", true);
            responseData.put("data", resume);
            responseData.put("message", "简历上传、识别并存储成功");
            
            return success(responseData);
        } catch (Exception e) {
            return CommonResult.error(500, "简历上传失败: " + e.getMessage());
        }
    }
}
