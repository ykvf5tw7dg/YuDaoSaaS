package com.jyc.module.recruit.controller.admin;

import cn.iocoder.yudao.framework.common.pojo.CommonResult;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import com.alibaba.fastjson.JSON;
import com.jyc.module.recruit.client.RecruitAssistantClient;
import com.jyc.module.recruit.controller.admin.dto.request.ResumeCreateRequest;
import com.jyc.module.recruit.controller.admin.dto.request.ResumePageRequest;
import com.jyc.module.recruit.controller.admin.dto.request.ResumeUpdateRequest;
import com.jyc.module.recruit.controller.admin.dto.response.ResumeListResponse;
import com.jyc.module.recruit.controller.admin.dto.response.ResumeResponse;
import com.jyc.module.recruit.controller.admin.dto.response.ParseBatchResult;
import com.jyc.module.recruit.convert.ResumeConverter;
import com.jyc.module.recruit.dal.dataobject.RecruitMatchConfigDO;
import com.jyc.module.recruit.dal.dataobject.ResumeDO;
import com.jyc.module.recruit.dal.dataobject.ResumeEnDO;
import com.jyc.module.recruit.dto.OperationResultDTO;
import com.jyc.module.recruit.service.MatchConfigService;
import com.jyc.module.recruit.service.ResumeService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import javax.annotation.Resource;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.validation.Valid;
import javax.validation.constraints.Min;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

import reactor.core.publisher.Mono;

import static cn.iocoder.yudao.framework.common.pojo.CommonResult.success;

/**
 * 简历控制器
 * 不再依赖Python服务，所有解析逻辑由Java实现
 * 统一使用驼峰命名
 */
@Tag(name = "管理后台 - 简历管理")
@RestController
@RequestMapping("/recruit/resume")
@Validated
public class ResumeController {

    private static final Logger log = LoggerFactory.getLogger(ResumeController.class);

    @Resource
    private ResumeService resumeService;

    @Resource
    private RecruitAssistantClient recruitAssistantClient;

    @Resource
    private MatchConfigService matchConfigService;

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

    // ===================== 匹配配置管理（本地 MySQL 处理，init/reset 透传 Python）=====================

    @SuppressWarnings("unchecked")
    private CommonResult<Map<String, Object>> proxyToPython(Mono<String> mono) {
        try {
            String raw = mono.block();
            if (raw == null || raw.isEmpty()) {
                return CommonResult.error(503, "AI服务未响应");
            }
            Map<String, Object> resp = JSON.parseObject(raw, Map.class);
            Object data = resp.get("data");
            if (data instanceof Map) {
                return success((Map<String, Object>) data);
            }
            // Python 返回的 data 是数组（List），包装为 map 以免外层二次包装
            if (data instanceof java.util.List) {
                java.util.Map<String, Object> wrapper = new java.util.HashMap<>();
                wrapper.put("items", data);
                return success(wrapper);
            }
            return success(resp);
        } catch (RuntimeException e) {
            Throwable cause = e.getCause();
            if (cause instanceof java.net.ConnectException
                    || e.getMessage() != null && e.getMessage().contains("Connection refused")) {
                return CommonResult.error(503, "AI服务暂时不可用");
            }
            if (e.getMessage() != null && e.getMessage().startsWith("Python service error:")) {
                return CommonResult.error(502, "AI服务处理失败");
            }
            return CommonResult.error(500, "请求失败: " + e.getMessage());
        }
    }

    @GetMapping("/matching-configs")
    @Operation(summary = "获取匹配维度配置")
    @PreAuthorize("@ss.hasPermission('recruit:resume:query')")
    public CommonResult<Map<String, Object>> getMatchingConfigs(
            @RequestParam(required = false) String entity_type) {
        List<RecruitMatchConfigDO> configs = matchConfigService.getMatchingConfigs(entity_type);
        Map<String, Object> wrapper = new HashMap<>();
        wrapper.put("items", configs);
        return success(wrapper);
    }

    @PostMapping("/matching-configs")
    @Operation(summary = "保存匹配维度配置")
    @PreAuthorize("@ss.hasPermission('recruit:resume:update')")
    public CommonResult<Map<String, Object>> saveMatchingConfig(HttpServletRequest request) {
        try {
            String body = request.getReader().lines()
                    .collect(java.util.stream.Collectors.joining());
            Map<String, Object> bodyMap = JSON.parseObject(body, Map.class);
            RecruitMatchConfigDO config = matchConfigService.saveMatchingConfig(bodyMap);
            Map<String, Object> result = new LinkedHashMap<>();
            result.put("id", config.getId());
            result.put("configName", config.getConfigName());
            return success(result);
        } catch (java.io.IOException e) {
            return CommonResult.error(400, "请求体读取失败");
        }
    }

    @PutMapping("/matching-configs/{id}")
    @Operation(summary = "更新匹配维度配置")
    @PreAuthorize("@ss.hasPermission('recruit:resume:update')")
    public CommonResult<Map<String, Object>> updateMatchingConfig(
            @PathVariable Integer id, HttpServletRequest request) {
        try {
            String body = request.getReader().lines()
                    .collect(java.util.stream.Collectors.joining());
            Map<String, Object> bodyMap = JSON.parseObject(body, Map.class);
            RecruitMatchConfigDO config = matchConfigService.updateMatchingConfig(id.longValue(), bodyMap);
            Map<String, Object> result = new LinkedHashMap<>();
            result.put("id", config.getId());
            result.put("configName", config.getConfigName());
            return success(result);
        } catch (java.io.IOException e) {
            return CommonResult.error(400, "请求体读取失败");
        }
    }

    @DeleteMapping("/matching-configs/{id}")
    @Operation(summary = "删除匹配维度配置")
    @PreAuthorize("@ss.hasPermission('recruit:resume:update')")
    public CommonResult<Map<String, Object>> deleteMatchingConfig(@PathVariable Integer id) {
        matchConfigService.deleteMatchingConfig(id.longValue());
        return success(new HashMap<>());
    }

    @PostMapping("/matching-configs/init")
    @Operation(summary = "初始化默认配置")
    @PreAuthorize("@ss.hasPermission('recruit:resume:update')")
    public CommonResult<Map<String, Object>> initMatchingConfigs() {
        return proxyToPython(recruitAssistantClient.initMatchingConfigs());
    }

    @PostMapping("/matching-configs/reset")
    @Operation(summary = "重置为默认配置")
    @PreAuthorize("@ss.hasPermission('recruit:resume:update')")
    public CommonResult<Map<String, Object>> resetMatchingConfigs() {
        return proxyToPython(recruitAssistantClient.resetMatchingConfigs());
    }

    // ===================== 简历维度摘要（供前端权重弹窗展示）=====================

    @GetMapping("/{resumeId}/dimension-summary")
    @Operation(summary = "获取简历在各匹配维度的数据摘要")
    @PreAuthorize("@ss.hasPermission('recruit:resume:query')")
    public CommonResult<Map<String, Object>> getResumeDimensionSummary(
            @PathVariable @Min(1) Integer resumeId) {
        Map<String, Object> summary = matchConfigService.getResumeDimensionSummary(resumeId);
        return success(summary);
    }

    // ===================== 匹配校准（透传 Python 服务）=====================

    @PutMapping("/calibrations")
    @Operation(summary = "保存匹配校准")
    @PreAuthorize("@ss.hasPermission('recruit:resume:update')")
    public CommonResult<Map<String, Object>> saveCalibration(HttpServletRequest request) {
        try {
            String body = request.getReader().lines()
                    .collect(java.util.stream.Collectors.joining());
            return proxyToPython(recruitAssistantClient.saveCalibration(body));
        } catch (java.io.IOException e) {
            return CommonResult.error(400, "请求体读取失败");
        }
    }

    @GetMapping("/resumes/{resumeId}/calibrations")
    @Operation(summary = "获取简历校准记录")
    @PreAuthorize("@ss.hasPermission('recruit:resume:query')")
    public CommonResult<Map<String, Object>> getResumeCalibrations(@PathVariable Integer resumeId) {
        return proxyToPython(recruitAssistantClient.getResumeCalibrations(resumeId));
    }

    @PostMapping("/cross-industry-note")
    @Operation(summary = "生成跨行业推荐说明")
    @PreAuthorize("@ss.hasPermission('recruit:resume:query')")
    public CommonResult<Map<String, Object>> generateCrossIndustryNote(HttpServletRequest request) {
        try {
            String body = request.getReader().lines()
                    .collect(java.util.stream.Collectors.joining());
            return proxyToPython(recruitAssistantClient.generateCrossIndustryNote(body));
        } catch (java.io.IOException e) {
            return CommonResult.error(400, "请求体读取失败");
        }
    }

    // ===================== 简历 CRUD =====================

    /**
     * 根据ID获取简历详情
     */
    @GetMapping("/{resumeId:\\d+}")
    @Operation(summary = "根据ID获取简历详情")
    @PreAuthorize("@ss.hasPermission('recruit:resume:query')")
    public CommonResult<ResumeResponse> getResume(@PathVariable @Min(1) Integer resumeId) {
        ResumeDO resume = resumeService.getResumeById(resumeId);
        ResumeResponse response = ResumeConverter.INSTANCE.convert(resume);
        // 检查是否已有英文版本
        ResumeEnDO enResume = resumeService.getEnglishResume(resumeId);
        response.setHasEnglish(enResume != null);
        return success(response);
    }

    /**
     * 创建新简历（支持文件上传）
     */
    @PostMapping("/create")
    @Operation(summary = "创建新简历（支持文件上传）")
    @PreAuthorize("@ss.hasPermission('recruit:resume:create')")
    public CommonResult<ResumeResponse> createResume(
            @RequestParam(value = "resumeFile", required = false) MultipartFile resumeFile,
            @RequestParam("data") String dataStr) {

        // 解析JSON字符串为DTO
        ResumeCreateRequest request = JSON.parseObject(dataStr, ResumeCreateRequest.class);

        ResumeDO resume = resumeService.createResume(request, resumeFile);
        ResumeResponse response = ResumeConverter.INSTANCE.convert(resume);
        return success(response);
    }

    /**
     * 更新简历信息（支持重新上传附件）
     */
    @PostMapping("/{resumeId}/update")
    @Operation(summary = "更新简历信息")
    @PreAuthorize("@ss.hasPermission('recruit:resume:update')")
    public CommonResult<ResumeResponse> updateResume(
            @PathVariable Integer resumeId,
            @RequestParam(value = "resumeFile", required = false) MultipartFile resumeFile,
            @RequestParam(value = "data", required = false) String dataStr) {

        // 解析 JSON 为 DTO
        ResumeUpdateRequest request;
        if (dataStr != null && !dataStr.isEmpty()) {
            request = JSON.parseObject(dataStr, ResumeUpdateRequest.class);
        } else {
            request = new ResumeUpdateRequest();
        }
        request.setId(resumeId);

        ResumeDO resume = resumeService.updateResume(resumeId, request, resumeFile);
        return success(ResumeConverter.INSTANCE.convert(resume));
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
     * 解析简历文件
     * 直接调用Java服务，使用LLM解析结构化数据
     * 返回驼峰命名的数据
     */
    @PostMapping("/parse-resume-file")
    @Operation(summary = "解析简历文件")
    @PreAuthorize("@ss.hasPermission('recruit:resume:parse')")
    public CommonResult<Map<String, Object>> parseResumeFile(
            @RequestParam("resumeFile") MultipartFile file) {

        log.info("开始解析简历文件: {}", file.getOriginalFilename());

        // 调用Java服务解析文件（返回驼峰命名数据）
        Map<String, Object> parsedData = resumeService.parseResumeFile(file);

        log.info("简历解析完成 - 提取字段: {}", parsedData.keySet());

        return success(parsedData);
    }

    /**
     * 批量解析简历文件
     * 支持一次上传多个文件，并发解析（线程池大小=5，总超时120秒）
     * 单个文件解析失败不影响其他文件
     */
    @PostMapping("/parse-batch")
    @Operation(summary = "批量解析简历文件")
    @PreAuthorize("@ss.hasPermission('recruit:resume:parse')")
    public CommonResult<List<ParseBatchResult>> parseResumeFilesBatch(
            @RequestParam("files") List<MultipartFile> files,
            @RequestParam(required = false) Integer jobId) {

        log.info("开始批量解析简历文件，共 {} 个，关联岗位ID: {}", files.size(), jobId);

        // 调用服务层并发解析
        List<ParseBatchResult> results = resumeService.parseResumeFiles(files, jobId);

        log.info("批量解析完成 - 总数: {}, 成功: {}, 失败: {}",
                results.size(),
                results.stream().filter(ParseBatchResult::isSuccess).count(),
                results.stream().filter(r -> !r.isSuccess()).count());

        return success(results);
    }

    /**
     * 解析并创建简历（一步完成）
     */
    @PostMapping("/upload-and-create")
    @Operation(summary = "解析并创建简历")
    @PreAuthorize("@ss.hasPermission('recruit:resume:create')")
    public CommonResult<ResumeResponse> uploadAndCreateResume(
            @RequestParam("resumeFile") MultipartFile file) {

        log.info("开始解析并创建简历: {}", file.getOriginalFilename());

        ResumeDO resume = resumeService.parseAndCreateResume(file);
        ResumeResponse response = ResumeConverter.INSTANCE.convert(resume);

        log.info("简历创建成功 - ID: {}, 姓名: {}", resume.getId(), resume.getName());
        return success(response);
    }

    /**
     * 预览简历附件
     * 返回PDF流用于iframe预览
     */
    @GetMapping("/preview-attachment/{resumeId}")
    @Operation(summary = "预览简历附件")
    @PreAuthorize("@ss.hasPermission('recruit:resume:query')")
    public void previewAttachment(@PathVariable Integer resumeId, HttpServletResponse response) {
        resumeService.previewAttachment(resumeId, response);
    }

    /**
     * 下载简历附件
     * 返回带自定义文件名的下载文件
     */
    @GetMapping("/download-attachment/{resumeId}")
    @Operation(summary = "下载简历附件")
    @PreAuthorize("@ss.hasPermission('recruit:resume:query')")
    public void downloadAttachment(@PathVariable Integer resumeId, HttpServletResponse response) {
        resumeService.downloadAttachment(resumeId, response);
    }

    /**
     * 下载格式化简历（LLM提取信息 → 生成标准化PDF）
     */
    @GetMapping("/download-standardized/{resumeId}")
    @Operation(summary = "下载格式化简历")
    @PreAuthorize("@ss.hasPermission('recruit:resume:query')")
    public void downloadStandardizedResume(
            @PathVariable Integer resumeId,
            @RequestParam(defaultValue = "false") boolean maskContact,
            HttpServletResponse response) {
        resumeService.downloadStandardizedResume(resumeId, maskContact, response);
    }

    /**
     * 根据简历ID推荐匹配的公司
     */
    @GetMapping("/{resumeId}/recommend-companies")
    @Operation(summary = "根据简历推荐匹配的公司")
    @PreAuthorize("@ss.hasPermission('recruit:resume:query')")
    public CommonResult<Map<String, Object>> recommendCompanies(@PathVariable @Min(1) Integer resumeId) {
        Map<String, Object> result = resumeService.recommendCompanies(resumeId);
        return success(result);
    }

    /**
     * 对简历进行中英双语标准化（旧简历按需调用）
     */
    @PostMapping("/{resumeId}/standardize")
    @Operation(summary = "简历中英双语标准化")
    @PreAuthorize("@ss.hasPermission('recruit:resume:update')")
    public CommonResult<Map<String, Object>> standardizeResume(@PathVariable @Min(1) Integer resumeId) {
        return success(resumeService.standardizeResume(resumeId));
    }

    /**
     * 根据简历推荐匹配的岗位（通过Python AI服务）
     */
    @GetMapping("/{resumeId}/match-positions")
    @Operation(summary = "根据简历推荐匹配岗位")
    @PreAuthorize("@ss.hasPermission('recruit:resume:query')")
    public CommonResult<Map<String, Object>> matchPositions(
            @PathVariable @Min(1) Integer resumeId,
            @RequestParam(required = false, defaultValue = "10") Integer topK,
            @RequestParam(required = false, defaultValue = "true") Boolean ensureStandardized) {

        log.info("Received resume match-positions request - resumeId: {}, topK: {}", resumeId, topK);

        try {
            String response = recruitAssistantClient
                    .matchPositions(resumeId, topK, ensureStandardized)
                    .block();

            Map<String, Object> pythonResp = JSON.parseObject(response, Map.class);
            Integer code = (Integer) pythonResp.get("code");
            if (code != null && code != 0) {
                String msg = (String) pythonResp.get("msg");
                log.warn("Python service returned error - code: {}, msg: {}", code, msg);
                return CommonResult.error(code != null ? code : 500,
                        msg != null ? msg : "岗位匹配服务返回错误");
            }

            @SuppressWarnings("unchecked")
            Map<String, Object> data = (Map<String, Object>) pythonResp.get("data");
            return success(data);

        } catch (RuntimeException e) {
            if (e.getCause() instanceof java.net.ConnectException) {
                log.error("Python service unavailable - resumeId: {}", resumeId, e);
                return CommonResult.error(503, "AI岗位匹配服务暂时不可用，请稍后重试");
            }
            if (e.getMessage() != null && e.getMessage().contains("timeout")) {
                log.error("Python service timeout - resumeId: {}", resumeId, e);
                return CommonResult.error(504, "AI岗位匹配服务响应超时，请稍后重试");
            }
            log.error("Resume match-positions processing error - resumeId: {}", resumeId, e);
            return CommonResult.error(500, "岗位匹配失败: " + e.getMessage());
        }
    }

    /**
     * 根据简历推荐匹配的岗位（支持自定义匹配权重）
     * 前端发送 Map<String,Object> 作为 JSON body，Java 将其作为 query params 透传到 Python 服务
     */
    @PostMapping("/{resumeId}/match-positions")
    @Operation(summary = "根据简历推荐匹配岗位（支持自定义权重）")
    @PreAuthorize("@ss.hasPermission('recruit:resume:query')")
    public CommonResult<Map<String, Object>> matchPositionsWithWeights(
            @PathVariable @Min(1) Integer resumeId,
            @RequestBody(required = false) Map<String, Object> body) {

        // 从 body 中提取已知字段，剩余作为自定义权重
        Integer topK = 10;
        Boolean ensureStandardized = true;
        Map<String, Object> customWeights = new java.util.HashMap<>();
        if (body != null) {
            if (body.get("topK") instanceof Integer) {
                topK = (Integer) body.get("topK");
            }
            if (body.get("ensureStandardized") instanceof Boolean) {
                ensureStandardized = (Boolean) body.get("ensureStandardized");
            }
            for (Map.Entry<String, Object> entry : body.entrySet()) {
                String key = entry.getKey();
                if (!"topK".equals(key) && !"ensureStandardized".equals(key)) {
                    customWeights.put(key, entry.getValue());
                }
            }
        }

        log.info("Received resume match-positions (with weights) - resumeId: {}, topK: {}, weights: {}",
                resumeId, topK, customWeights);

        try {
            String response = recruitAssistantClient
                    .matchPositions(resumeId, topK, ensureStandardized, customWeights)
                    .block();

            Map<String, Object> pythonResp = JSON.parseObject(response, Map.class);
            Integer code = (Integer) pythonResp.get("code");
            if (code != null && code != 0) {
                String msg = (String) pythonResp.get("msg");
                log.warn("Python service returned error - code: {}, msg: {}", code, msg);
                return CommonResult.error(code != null ? code : 500,
                        msg != null ? msg : "岗位匹配服务返回错误");
            }

            @SuppressWarnings("unchecked")
            Map<String, Object> data = (Map<String, Object>) pythonResp.get("data");
            return success(data);

        } catch (RuntimeException e) {
            if (e.getCause() instanceof java.net.ConnectException) {
                log.error("Python service unavailable - resumeId: {}", resumeId, e);
                return CommonResult.error(503, "AI岗位匹配服务暂时不可用，请稍后重试");
            }
            if (e.getMessage() != null && e.getMessage().contains("timeout")) {
                log.error("Python service timeout - resumeId: {}", resumeId, e);
                return CommonResult.error(504, "AI岗位匹配服务响应超时，请稍后重试");
            }
            log.error("Resume match-positions (with weights) processing error - resumeId: {}", resumeId, e);
            return CommonResult.error(500, "岗位匹配失败: " + e.getMessage());
        }
    }

    /**
     * 获取英文简历
     */
    @GetMapping("/{resumeId}/english")
    @Operation(summary = "获取英文简历")
    @PreAuthorize("@ss.hasPermission('recruit:resume:query')")
    public CommonResult<Map<String, Object>> getEnglishResume(@PathVariable @Min(1) Integer resumeId) {
        ResumeEnDO enResume = resumeService.getEnglishResume(resumeId);
        if (enResume == null) {
            return CommonResult.error(404, "英文简历不存在，请先调用标准化接口");
        }
        Map<String, Object> result = new java.util.HashMap<>();
        result.put("id", enResume.getId());
        result.put("resumeId", enResume.getResumeId());
        result.put("name", enResume.getName());
        result.put("workExperience", enResume.getWorkExperience());
        result.put("education", enResume.getEducation());
        result.put("projectExperience", enResume.getProjectExperience());
        result.put("skills", enResume.getSkills());
        result.put("certifications", enResume.getCertifications());
        result.put("researchAchievements", enResume.getResearchAchievements());
        return success(result);
    }

}