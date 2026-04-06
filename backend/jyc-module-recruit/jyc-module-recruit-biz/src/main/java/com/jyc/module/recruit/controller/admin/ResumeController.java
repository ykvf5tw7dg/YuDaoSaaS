package com.jyc.module.recruit.controller.admin;

import cn.iocoder.yudao.framework.common.pojo.CommonResult;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import com.alibaba.fastjson.JSON;
import com.jyc.module.recruit.client.ReactiveAssistantClient;
import com.jyc.module.recruit.controller.admin.dto.request.ResumePageRequest;
import com.jyc.module.recruit.controller.admin.dto.request.ResumeUpdateRequest;
import com.jyc.module.recruit.controller.admin.dto.response.ResumeListResponse;
import com.jyc.module.recruit.controller.admin.dto.response.ResumeResponse;
import com.jyc.module.recruit.convert.ResumeConverter;
import com.jyc.module.recruit.dal.dataobject.ResumeDO;
import com.jyc.module.recruit.dto.OperationResultDTO;
import com.jyc.module.recruit.service.ResumeService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import reactor.core.publisher.Mono;

import javax.annotation.Resource;
import javax.validation.Valid;
import javax.validation.constraints.Min;
import java.net.URLEncoder;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.*;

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
    private static final DateTimeFormatter DATE_FORMATTER = DateTimeFormatter.ofPattern("yyyyMMdd");

    @Resource
    private ResumeService resumeService;
    @Resource
    private ReactiveAssistantClient reactiveAssistantClient;

    /**
     * 获取所有简历
     */
    @GetMapping("/list")
    @Operation(summary = "获取所有简历")
    @PreAuthorize("@ss.hasPermission('recruit:resume:query')")
    public CommonResult<PageResult<ResumeListResponse>> getResumes() {
        List<ResumeDO> resumes = resumeService.getAllResumes();
        List<ResumeListResponse> responseList = ResumeConverter.INSTANCE.toListResponseList(resumes);
        PageResult<ResumeListResponse> pageResult = new PageResult<>(responseList, (long) responseList.size());
        return success(pageResult);
    }

    /**
     * 分页查询简历
     */
    @PostMapping("/page")
    @Operation(summary = "分页查询简历")
    @PreAuthorize("@ss.hasPermission('recruit:resume:query')")
    public CommonResult<PageResult<ResumeListResponse>> getResumesPaginated(@Valid @RequestBody ResumePageRequest request) {
        PageResult<ResumeDO> pageResult = resumeService.getResumesPaginated(request);
        List<ResumeListResponse> responseList = ResumeConverter.INSTANCE.toListResponseList(pageResult.getList());
        return success(new PageResult<>(responseList, pageResult.getTotal()));
    }

    /**
     * 根据ID获取简历详情
     */
    @GetMapping("/{resumeId}")
    @Operation(summary = "根据ID获取简历详情")
    @PreAuthorize("@ss.hasPermission('recruit:resume:query')")
    public CommonResult<ResumeResponse> getResume(@PathVariable @Min(1) Integer resumeId) {
        ResumeDO resume = resumeService.getResumeById(resumeId);
        ResumeResponse response = ResumeConverter.INSTANCE.convert(resume);
        return success(response);
    }

    /**
     * 创建新简历（支持文件上传，响应式）
     */
    @PostMapping("/create")
    @Operation(summary = "创建新简历（支持文件上传）")
    @PreAuthorize("@ss.hasPermission('recruit:resume:create')")
    public reactor.core.publisher.Mono<CommonResult<ResumeDO>> createResume(
            @RequestParam(value = "resumeFile", required = false) MultipartFile resumeFile,
            @RequestParam("data") String request) {

        return reactiveAssistantClient.forwardResumeCreation(resumeFile, JSON.parseObject(request, Map.class));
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
        OperationResultDTO result = resumeService.deleteResume(resumeId);
        if (result.getSuccess()) {
            return CommonResult.success(result.getMessage());
        } else {
            return CommonResult.error(result.getErrorCode() != null ? result.getErrorCode() : 500, 
                                      result.getMessage());
        }
    }

    /**
     * 根据简历ID获取LLM标准化分析结果
     */
    @GetMapping("/{resumeId}/analyze")
    @Operation(summary = "获取简历LLM分析结果")
    @PreAuthorize("@ss.hasPermission('recruit:resume:analyze')")
    public Mono<ResponseEntity<String>> getResumeLLMAnalyze(@PathVariable Integer resumeId) {
        final String endpoint = "/recruit-assistant/resume/" + resumeId + "/analyze";
        return reactiveAssistantClient.forwardGetRequest(endpoint);
    }

    /**
     * 解析简历文件 - 将Python服务返回的JSON字符串反序列化成JSON对象，然后将key转换为camelCase
     */
    @PostMapping("/parse-resume-file")
    @Operation(summary = "解析简历文件")
    @PreAuthorize("@ss.hasPermission('recruit:resume:parse')")
    public Mono<ResponseEntity<String>> parseResumeFile(
            @RequestParam("resumeFile") MultipartFile file,
            @RequestParam(value = "filename", required = false) String filename) {
        final String endpoint = "/recruit-assistant/parse-resume-file";
        final Map<String, String> map = new HashMap<>();
        return reactiveAssistantClient.forwardMultipartRequest(endpoint, file, filename == null ? file.getName() : filename, map);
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
    public Mono<ResponseEntity<byte[]>> previewResumeAttachment(@PathVariable Integer resumeId) {
        String endpoint = "/recruit-assistant/resume/preview-attachment/" + resumeId;
        return reactiveAssistantClient.forwardGetBinaryRequest(endpoint);
    }

    /**
     * 下载简历附件（返回PDF文件，带自定义文件名）
     */
    @GetMapping("/download-attachment/{resumeId}")
    @Operation(summary = "下载简历附件")
    @PreAuthorize("@ss.hasPermission('recruit:resume:download')")
    public Mono<ResponseEntity<byte[]>> downloadResumeAttachment(
            @PathVariable Integer resumeId,
            @RequestParam(required = false) String position,
            @RequestParam(required = false) String name) {

        // 1. 查询简历信息（如果前端未传姓名/职位，则从数据库获取）
        ResumeDO resume = resumeService.getResumeById(resumeId);
        if (resume == null) {
            return Mono.just(ResponseEntity.notFound().build());
        }

        // 2. 使用前端传参或数据库值
        String finalName = (name != null && !name.isEmpty()) ? name : resume.getName();
        String finalPosition = (position != null && !position.isEmpty()) ? position : resume.getAppliedPosition();

        // 3. 生成文件名: 职位-姓名-YYYYMMDD-JY推荐.pdf
        String date = LocalDate.now().format(DATE_FORMATTER);
        String fileName;
        try {
            fileName = URLEncoder.encode(
                    String.format("%s-%s-%s-JY推荐.pdf", finalPosition, finalName, date),
                    "UTF-8"
            );
        } catch (Exception e) {
            fileName = String.format("%s-%s-%s-JY推荐.pdf", finalPosition, finalName, date);
        }

        // 4. 调用 Python 服务获取 PDF
        final String endpoint = "/recruit-assistant/resume/preview-attachment/" + resumeId;

        final String finalFileName = fileName;
        return reactiveAssistantClient.forwardGetBinaryRequest(endpoint)
                .map(response -> ResponseEntity.ok()
                        .header("Content-Disposition", "attachment; filename=\"" + finalFileName + "\"")
                        .header("Content-Type", "application/pdf")
                        .body(response.getBody())
                );
    }
}
