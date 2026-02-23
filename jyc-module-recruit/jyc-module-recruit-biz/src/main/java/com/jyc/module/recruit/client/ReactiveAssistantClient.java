package com.jyc.module.recruit.client;

import cn.iocoder.yudao.framework.common.util.json.JsonUtils;
import com.fasterxml.jackson.core.type.TypeReference;
import com.jyc.module.recruit.config.AssistantProperties;
import com.jyc.module.recruit.controller.admin.dto.request.ResumeCreateRequest;
import com.jyc.module.recruit.dal.dataobject.ResumeDO;
import com.jyc.module.recruit.dto.AssistantResponse;
import com.jyc.module.recruit.dto.ResumeAnalysisData;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.core.io.ByteArrayResource;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Component;
import org.springframework.util.LinkedMultiValueMap;
import org.springframework.util.MultiValueMap;
import org.springframework.web.reactive.function.BodyInserters;
import org.springframework.web.reactive.function.client.WebClient;
import reactor.core.publisher.Mono;

import java.util.Map;

/**
 * Python助手服务客户端（响应式版本）
 */
@Component
@Slf4j
public class ReactiveAssistantClient {

    private final AssistantProperties properties;
    private final WebClient webClient;

    public ReactiveAssistantClient(
            AssistantProperties properties,
            @Qualifier("assistantWebClient") WebClient webClient) {
        this.properties = properties;
        this.webClient = webClient;
    }

    /**
     * 获取简历LLM标准化分析结果（响应式）
     *
     * @param resumeId 简历ID
     * @return 简历分析数据的Mono
     */
    public Mono<ResumeAnalysisData> getResumeAnalysis(Integer resumeId) {
        String url = "/recruit-assistant/resume/{resumeId}/analyze";
        
        log.debug("调用Python服务获取简历分析结果（响应式）, resumeId: {}, url: {}", resumeId, url);
        
        return webClient.get()
                .uri(url, resumeId)
                .retrieve()
                .bodyToMono(String.class)
                .flatMap(responseBody -> {
                    try {
                        AssistantResponse<ResumeAnalysisData> serviceResponse = 
                            JsonUtils.parseObject(responseBody, 
                                new TypeReference<AssistantResponse<ResumeAnalysisData>>() {});
                        
                        if (serviceResponse == null || serviceResponse.getCode() == null || serviceResponse.getCode() != 0) {
                            String errorMsg = serviceResponse != null ? serviceResponse.getMsg() : "未知错误";
                            return Mono.error(new RuntimeException("Python服务返回错误: " + errorMsg));
                        }
                        
                        ResumeAnalysisData data = serviceResponse.getData();
                        if (data == null) {
                            return Mono.error(new RuntimeException("Python服务返回数据为空"));
                        }
                        
                        if (data.getMetadata() != null) {
                            log.debug("Python服务调用成功, resumeId: {}, 分析版本: {}", resumeId, data.getMetadata().getAnalysisVersion());
                        } else {
                            log.debug("Python服务调用成功, resumeId: {}, 元数据为空", resumeId);
                        }
                        
                        return Mono.just(data);
                    } catch (Exception e) {
                        return Mono.error(new RuntimeException("解析Python服务响应失败: " + e.getMessage(), e));
                    }
                })
                .onErrorResume(e -> {
                    log.error("调用Python服务失败, resumeId: {}, url: {}, 错误: {}", resumeId, url, e.getMessage(), e);
                    return Mono.error(new RuntimeException("调用Python服务失败: " + e.getMessage(), e));
                });
    }

    /**
     * 预览简历附件（返回PDF文件，响应式）
     *
     * @param resumeId 简历ID
     * @return PDF文件字节数组的Mono
     */
    public Mono<byte[]> previewResumeAttachment(Integer resumeId) {
        String url = "/recruit-assistant/resume/preview-attachment/{resumeId}";
        
        log.debug("调用Python服务预览简历附件（响应式）, resumeId: {}, url: {}", resumeId, url);
        
        return webClient.get()
                .uri(url, resumeId)
                .retrieve()
                .bodyToMono(byte[].class)
                .flatMap(pdfData -> {
                    if (pdfData == null || pdfData.length == 0) {
                        return Mono.error(new RuntimeException("Python服务返回的PDF数据为空"));
                    }
                    
                    log.debug("Python服务调用成功, resumeId: {}, PDF文件大小: {} bytes", resumeId, pdfData.length);
                    return Mono.just(pdfData);
                })
                .onErrorResume(e -> {
                    log.error("调用Python服务失败, resumeId: {}, url: {}, 错误: {}", resumeId, url, e.getMessage(), e);
                    return Mono.error(new RuntimeException("调用Python服务失败: " + e.getMessage(), e));
                });
    }

    /**
     * 解析简历文件 - 简单透传请求到Python服务（响应式）
     *
     * @param fileBytes 简历文件的字节数组
     * @param filename 文件名
     * @return Python服务原始响应的Mono
     */
    public Mono<String> parseResumeFile(byte[] fileBytes, String filename) {
        String url = "/recruit-assistant/parse-resume-file";
        
        log.debug("转发请求到Python服务（响应式）, filename: {}, url: {}", filename, url);
        
        MultiValueMap<String, Object> body = new LinkedMultiValueMap<>();
        
        // 添加文件部分
        ByteArrayResource fileResource = new ByteArrayResource(fileBytes) {
            @Override
            public String getFilename() {
                return filename;
            }
        };
        body.add("resumeFile", fileResource);
        
        return webClient.post()
                .uri(url)
                .contentType(MediaType.MULTIPART_FORM_DATA)
                .body(BodyInserters.fromMultipartData(body))
                .retrieve()
                .bodyToMono(String.class)
                .doOnSuccess(response -> {
                    log.debug("Python服务响应状态: 200, 响应体长度: {}", response != null ? response.length() : 0);
                })
                .onErrorResume(e -> {
                    log.error("转发请求到Python服务失败, filename: {}, url: {}, 错误: {}", filename, url, e.getMessage(), e);
                    return Mono.error(new RuntimeException("转发请求到Python服务失败: " + e.getMessage(), e));
                });
    }

    /**
     * 根据公司ID推荐匹配的简历 - 透传到Python服务（响应式）
     *
     * @param companyId 公司ID
     * @param topK 推荐数量
     * @param saveMatchingLog 是否保存匹配日志
     * @param creator 创建者
     * @return Python服务原始响应的Mono
     */
    public Mono<String> recommendResumesForCompany(Integer companyId, Integer topK, Boolean saveMatchingLog, String creator) {
        // 构建查询参数
        StringBuilder queryBuilder = new StringBuilder();
        if (topK != null) {
            queryBuilder.append("top_k=").append(topK).append("&");
        }
        if (saveMatchingLog != null) {
            queryBuilder.append("save_matching_log=").append(saveMatchingLog.toString().toLowerCase()).append("&");
        }
        if (creator != null) {
            queryBuilder.append("creator=").append(creator).append("&");
        }
        
        // 构建完整URL
        String baseUrl = "/recruit/company/" + companyId + "/recommend-resumes";
        final String requestUrl;
        if (queryBuilder.length() > 0) {
            String queryParams = queryBuilder.substring(0, queryBuilder.length() - 1);
            requestUrl = baseUrl + "?" + queryParams;
        } else {
            requestUrl = baseUrl;
        }
        
        log.debug("转发公司简历推荐请求到Python服务（响应式）, companyId: {}, url: {}", companyId, requestUrl);
        
        return webClient.get()
                .uri(requestUrl)
                .retrieve()
                .bodyToMono(String.class)
                .doOnSuccess(response -> {
                    log.debug("Python服务响应状态: 200, 响应体长度: {}", response != null ? response.length() : 0);
                })
                .onErrorResume(e -> {
                    log.error("转发公司简历推荐请求到Python服务失败, companyId: {}, url: {}, 错误: {}", companyId, requestUrl, e.getMessage(), e);
                    return Mono.error(new RuntimeException("转发公司简历推荐请求到Python服务失败: " + e.getMessage(), e));
                });
    }

    /**
     * 获取公司LLM标准化分析结果 - 透传到Python服务（响应式）
     *
     * @param companyId 公司ID
     * @return Python服务原始响应的Mono
     */
    public Mono<String> getCompanyLlmAnalyze(Integer companyId) {
        String url = "/recruit/company/" + companyId + "/analyze";
        
        log.debug("转发公司LLM分析请求到Python服务（响应式）, companyId: {}, url: {}", companyId, url);
        
        return webClient.get()
                .uri(url)
                .retrieve()
                .bodyToMono(String.class)
                .doOnSuccess(response -> {
                    log.debug("Python服务响应状态: 200, 响应体长度: {}", response != null ? response.length() : 0);
                })
                .onErrorResume(e -> {
                    log.error("转发公司LLM分析请求到Python服务失败, companyId: {}, url: {}, 错误: {}", companyId, url, e.getMessage(), e);
                    return Mono.error(new RuntimeException("转发公司LLM分析请求到Python服务失败: " + e.getMessage(), e));
                });
    }

    /**
     * 创建新简历（支持文件上传，响应式）
     *
     * @param request 简历创建请求数据
     * @param resumeFile 简历文件字节数组（可选）
     * @param filename 文件名（如果提供文件）
     * @return 创建的简历数据的Mono
     */
    public Mono<ResumeDO> createResume(ResumeCreateRequest request, byte[] resumeFile, String filename) {
        String url = "/recruit-assistant/resume";
        
        log.debug("调用Python服务创建简历（响应式）, url: {}, 姓名: {}", url, request.getName());
        
        MultiValueMap<String, Object> body = new LinkedMultiValueMap<>();
        
        // 将ResumeCreateRequest转换为JSON字符串，作为表单字段
        String requestJson = JsonUtils.toJsonString(request);
        body.add("data", requestJson);
        log.debug("添加简历数据到请求: {}", requestJson);
        
        // 如果有文件，添加文件部分
        if (resumeFile != null && resumeFile.length > 0 && filename != null && !filename.isEmpty()) {
            ByteArrayResource fileResource = new ByteArrayResource(resumeFile) {
                @Override
                public String getFilename() {
                    return filename;
                }
            };
            body.add("resumeFile", fileResource);
            log.debug("添加简历文件到请求, 文件名: {}, 文件大小: {} bytes", filename, resumeFile.length);
        }
        
        return webClient.post()
                .uri(url)
                .contentType(MediaType.MULTIPART_FORM_DATA)
                .body(BodyInserters.fromMultipartData(body))
                .retrieve()
                .bodyToMono(String.class)
                .flatMap(responseBody -> {
                    log.debug("Python服务响应: {}", responseBody);
                    
                    try {
                        // 解析为Map以检查success字段
                        Map<String, Object> responseMap = JsonUtils.parseObject(responseBody, 
                            new TypeReference<Map<String, Object>>() {});
                        
                        if (responseMap == null || !Boolean.TRUE.equals(responseMap.get("success"))) {
                            String errorMsg = responseMap != null ? (String) responseMap.get("message") : "未知错误";
                            return Mono.error(new RuntimeException("Python服务返回错误: " + errorMsg));
                        }
                        
                        // 提取data字段并转换为ResumeDO
                        Map<String, Object> dataMap = (Map<String, Object>) responseMap.get("data");
                        if (dataMap == null) {
                            return Mono.error(new RuntimeException("Python服务返回数据为空"));
                        }
                        
                        // 将Map转换为ResumeDO
                        ResumeDO resume = convertMapToResumeDO(dataMap);
                        
                        log.debug("Python服务调用成功, 创建简历ID: {}, 姓名: {}", resume.getId(), resume.getName());
                        return Mono.just(resume);
                    } catch (Exception e) {
                        return Mono.error(new RuntimeException("处理Python服务响应失败: " + e.getMessage(), e));
                    }
                })
                .onErrorResume(e -> {
                    log.error("调用Python服务创建简历失败, url: {}, 错误: {}", url, e.getMessage(), e);
                    return Mono.error(new RuntimeException("调用Python服务创建简历失败: " + e.getMessage(), e));
                });
    }

    /**
     * 将Map转换为ResumeDO
     * 处理Python返回的ISO日期字符串到Java日期类型的转换
     */
    private ResumeDO convertMapToResumeDO(Map<String, Object> dataMap) {
        ResumeDO resume = new ResumeDO();
        
        // 设置基本字段，使用安全转换
        resume.setId(safeGetInteger(dataMap, "id"));
        resume.setName(safeGetString(dataMap, "name"));
        resume.setGender(safeGetString(dataMap, "gender"));
        resume.setAppliedPosition(safeGetString(dataMap, "applied_position"));
        resume.setGraduateSchool(safeGetString(dataMap, "graduate_school"));
        resume.setEducationLevel(safeGetString(dataMap, "education_level"));
        resume.setMajor(safeGetString(dataMap, "major"));
        resume.setResumeAttachment(safeGetString(dataMap, "resume_attachment"));
        resume.setPhone(safeGetString(dataMap, "phone"));
        resume.setEmail(safeGetString(dataMap, "email"));
        resume.setInviterId(safeGetInteger(dataMap, "inviter_id"));
        resume.setRecruitUserId(safeGetInteger(dataMap, "recruit_user_id"));
        resume.setWorkExperience(safeGetString(dataMap, "work_experience"));
        resume.setEducation(safeGetString(dataMap, "education"));
        resume.setProjectExperience(safeGetString(dataMap, "project_experience"));
        resume.setResearchAchievements(safeGetString(dataMap, "research_achievements"));
        resume.setCertifications(safeGetString(dataMap, "certifications"));
        resume.setSkills(safeGetString(dataMap, "skills"));
        resume.setCreator(safeGetString(dataMap, "creator"));
        resume.setUpdater(safeGetString(dataMap, "updater"));
        resume.setDeleted(safeGetInteger(dataMap, "deleted"));
        resume.setTenantId(safeGetInteger(dataMap, "tenant_id"));
        
        // 处理日期字段
        String birthDateStr = safeGetString(dataMap, "birth_date");
        if (birthDateStr != null && !birthDateStr.isEmpty()) {
            try {
                resume.setBirthDate(java.time.LocalDate.parse(birthDateStr));
            } catch (Exception e) {
                log.warn("解析出生日期失败: {}, 错误: {}", birthDateStr, e.getMessage());
            }
        }
        
        String graduationDateStr = safeGetString(dataMap, "graduation_date");
        if (graduationDateStr != null && !graduationDateStr.isEmpty()) {
            try {
                resume.setGraduationDate(java.time.LocalDate.parse(graduationDateStr));
            } catch (Exception e) {
                log.warn("解析毕业日期失败: {}, 错误: {}", graduationDateStr, e.getMessage());
            }
        }
        
        String createTimeStr = safeGetString(dataMap, "create_time");
        if (createTimeStr != null && !createTimeStr.isEmpty()) {
            try {
                // 处理可能的时区后缀
                String normalizedTime = createTimeStr.replace("Z", "");
                resume.setCreateTime(java.time.LocalDateTime.parse(normalizedTime));
            } catch (Exception e) {
                log.warn("解析创建时间失败: {}, 错误: {}", createTimeStr, e.getMessage());
            }
        }
        
        String updateTimeStr = safeGetString(dataMap, "update_time");
        if (updateTimeStr != null && !updateTimeStr.isEmpty()) {
            try {
                // 处理可能的时区后缀
                String normalizedTime = updateTimeStr.replace("Z", "");
                resume.setUpdateTime(java.time.LocalDateTime.parse(normalizedTime));
            } catch (Exception e) {
                log.warn("解析更新时间失败: {}, 错误: {}", updateTimeStr, e.getMessage());
            }
        }
        
        return resume;
    }
    
    /**
     * 安全获取字符串值
     */
    private String safeGetString(Map<String, Object> map, String key) {
        Object value = map.get(key);
        return value != null ? value.toString() : null;
    }
    
    /**
     * 安全获取整数值
     */
    private Integer safeGetInteger(Map<String, Object> map, String key) {
        Object value = map.get(key);
        if (value == null) {
            return null;
        }
        if (value instanceof Integer) {
            return (Integer) value;
        }
        if (value instanceof Number) {
            return ((Number) value).intValue();
        }
        try {
            return Integer.parseInt(value.toString());
        } catch (NumberFormatException e) {
            log.warn("无法将值转换为整数, key: {}, value: {}", key, value);
            return null;
        }
    }
}