package com.jyc.module.recruit.client;

import cn.iocoder.yudao.framework.common.util.json.JsonUtils;
import com.fasterxml.jackson.core.type.TypeReference;
import com.jyc.module.recruit.config.AssistantProperties;
import com.jyc.module.recruit.dto.AssistantResponse;
import com.jyc.module.recruit.dto.ResumeAnalysisData;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.core.io.ByteArrayResource;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Component;
import org.springframework.util.LinkedMultiValueMap;
import org.springframework.util.MultiValueMap;
import org.springframework.web.client.RestClientException;
import org.springframework.web.client.RestTemplate;
import org.springframework.web.util.UriComponentsBuilder;

/**
 * Python助手服务客户端
 */
@Component
@Slf4j
public class AssistantClient {

    private final AssistantProperties properties;
    private final RestTemplate assistantRestTemplate;

    public AssistantClient(AssistantProperties properties,
                          @Qualifier("assistantRestTemplate") RestTemplate assistantRestTemplate) {
        this.properties = properties;
        this.assistantRestTemplate = assistantRestTemplate;
    }

    /**
     * 获取简历LLM标准化分析结果
     *
     * @param resumeId 简历ID
     * @return 简历分析数据
     */
    public ResumeAnalysisData getResumeAnalysis(Integer resumeId) {
        String url = properties.getUrl() + "/recruit-assistant/resume/{resumeId}/analyze";
        
        try {
            log.debug("调用Python服务获取简历分析结果, resumeId: {}, url: {}", resumeId, url);
            
            ResponseEntity<String> response = assistantRestTemplate.getForEntity(url, String.class, resumeId);
            
            if (!response.getStatusCode().is2xxSuccessful() || response.getBody() == null) {
                throw new RuntimeException("Python服务调用失败，状态码: " + response.getStatusCode());
            }
            
            AssistantResponse<ResumeAnalysisData> serviceResponse = 
                JsonUtils.parseObject(response.getBody(), 
                    new TypeReference<AssistantResponse<ResumeAnalysisData>>() {});
            
            if (serviceResponse == null || serviceResponse.getCode() == null || serviceResponse.getCode() != 0) {
                throw new RuntimeException("Python服务返回错误: " + 
                    (serviceResponse != null ? serviceResponse.getMsg() : "未知错误"));
            }
            
            ResumeAnalysisData data = serviceResponse.getData();
            if (data == null) {
                throw new RuntimeException("Python服务返回数据为空");
            }
            
            if (data.getMetadata() != null) {
                log.debug("Python服务调用成功, resumeId: {}, 分析版本: {}", resumeId, data.getMetadata().getAnalysisVersion());
            } else {
                log.debug("Python服务调用成功, resumeId: {}, 元数据为空", resumeId);
            }
            
            return data;
            
        } catch (RestClientException e) {
            log.error("调用Python服务失败, resumeId: {}, url: {}, 错误: {}", resumeId, url, e.getMessage(), e);
            throw new RuntimeException("调用Python服务失败: " + e.getMessage(), e);
        }
    }

    /**
     * 预览简历附件（返回PDF文件）
     *
     * @param resumeId 简历ID
     * @return PDF文件的字节数组
     */
    public byte[] previewResumeAttachment(Integer resumeId) {
        String url = properties.getUrl() + "/recruit-assistant/resume/preview-attachment/{resumeId}";
        
        try {
            log.debug("调用Python服务预览简历附件, resumeId: {}, url: {}", resumeId, url);
            
            ResponseEntity<byte[]> response = assistantRestTemplate.getForEntity(url, byte[].class, resumeId);
            
            if (!response.getStatusCode().is2xxSuccessful()) {
                throw new RuntimeException("Python服务调用失败，状态码: " + response.getStatusCode());
            }
            
            byte[] pdfData = response.getBody();
            if (pdfData == null || pdfData.length == 0) {
                throw new RuntimeException("Python服务返回的PDF数据为空");
            }
            
            log.debug("Python服务调用成功, resumeId: {}, PDF文件大小: {} bytes", resumeId, pdfData.length);
            return pdfData;
            
        } catch (RestClientException e) {
            log.error("调用Python服务失败, resumeId: {}, url: {}, 错误: {}", resumeId, url, e.getMessage(), e);
            throw new RuntimeException("调用Python服务失败: " + e.getMessage(), e);
        }
    }

    /**
     * 解析简历文件 - 简单透传请求到Python服务
     *
     * @param fileBytes 简历文件的字节数组
     * @param filename 文件名
     * @return Python服务的原始响应
     */
    public String parseResumeFile(byte[] fileBytes, String filename) {
        String url = properties.getUrl() + "/recruit-assistant/parse-resume-file";
        
        try {
            log.debug("转发请求到Python服务, filename: {}, url: {}", filename, url);
            
            // 创建多部分请求
            HttpHeaders headers = new HttpHeaders();
            headers.setContentType(MediaType.MULTIPART_FORM_DATA);
            
            MultiValueMap<String, Object> body = new LinkedMultiValueMap<>();
            
            // 添加文件部分
            ByteArrayResource fileResource = new ByteArrayResource(fileBytes) {
                @Override
                public String getFilename() {
                    return filename;
                }
            };
            body.add("resumeFile", fileResource);
            
            HttpEntity<MultiValueMap<String, Object>> requestEntity = new HttpEntity<>(body, headers);
            
            // 直接转发请求，返回Python服务的原始响应
            ResponseEntity<String> response = assistantRestTemplate.postForEntity(url, requestEntity, String.class);
            
            log.debug("Python服务响应状态: {}, 响应体长度: {}", response.getStatusCode(), 
                     response.getBody() != null ? response.getBody().length() : 0);
            
            return response.getBody();
            
        } catch (RestClientException e) {
            log.error("转发请求到Python服务失败, filename: {}, url: {}, 错误: {}", filename, url, e.getMessage(), e);
            throw new RuntimeException("转发请求到Python服务失败: " + e.getMessage(), e);
        }
    }

    /**
     * 根据公司ID推荐匹配的简历 - 透传到Python服务
     *
     * @param companyId 公司ID
     * @param topK 推荐数量
     * @param saveMatchingLog 是否保存匹配日志
     * @param creator 创建者
     * @return Python服务的原始响应
     */
    public String recommendResumesForCompany(Integer companyId, Integer topK, Boolean saveMatchingLog, String creator) {
        String url = properties.getUrl() + "/recruit/company/" + companyId + "/recommend-resumes";
        
        try {
            log.debug("转发公司简历推荐请求到Python服务, companyId: {}, url: {}", companyId, url);
            
            // 构建查询参数
            UriComponentsBuilder builder = UriComponentsBuilder.fromHttpUrl(url);
            
            if (topK != null) {
                builder.queryParam("top_k", topK);
            }
            
            if (saveMatchingLog != null) {
                builder.queryParam("save_matching_log", saveMatchingLog.toString().toLowerCase());
            }
            
            if (creator != null) {
                builder.queryParam("creator", creator);
            }
            
            String fullUrl = builder.toUriString();
            log.debug("完整请求URL: {}", fullUrl);
            
            // 发送GET请求，返回原始响应
            ResponseEntity<String> response = assistantRestTemplate.getForEntity(fullUrl, String.class);
            
            log.debug("Python服务响应状态: {}, 响应体长度: {}", response.getStatusCode(), 
                     response.getBody() != null ? response.getBody().length() : 0);
            
            return response.getBody();
            
        } catch (RestClientException e) {
            log.error("转发公司简历推荐请求到Python服务失败, companyId: {}, url: {}, 错误: {}", companyId, url, e.getMessage(), e);
            throw new RuntimeException("转发公司简历推荐请求到Python服务失败: " + e.getMessage(), e);
        }
    }

    /**
     * 获取公司LLM标准化分析结果 - 透传到Python服务
     *
     * @param companyId 公司ID
     * @return Python服务的原始响应
     */
    public String getCompanyLlmAnalyze(Integer companyId) {
        String url = properties.getUrl() + "/recruit/company/" + companyId + "/analyze";
        
        try {
            log.debug("转发公司LLM分析请求到Python服务, companyId: {}, url: {}", companyId, url);
            
            // 发送GET请求，返回原始响应
            ResponseEntity<String> response = assistantRestTemplate.getForEntity(url, String.class);
            
            log.debug("Python服务响应状态: {}, 响应体长度: {}", response.getStatusCode(), 
                     response.getBody() != null ? response.getBody().length() : 0);
            
            return response.getBody();
            
        } catch (RestClientException e) {
            log.error("转发公司LLM分析请求到Python服务失败, companyId: {}, url: {}, 错误: {}", companyId, url, e.getMessage(), e);
            throw new RuntimeException("转发公司LLM分析请求到Python服务失败: " + e.getMessage(), e);
        }
    }
}
