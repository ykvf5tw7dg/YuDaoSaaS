package com.jyc.module.recruit.service.impl;

import com.alibaba.fastjson.JSON;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.jyc.module.recruit.dal.dataobject.ResumeDO;
import com.jyc.module.recruit.service.ResumeParserService;
import com.jyc.module.recruit.util.LocalResumeParser;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.*;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;
import org.springframework.web.multipart.MultipartFile;

import javax.annotation.Resource;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
public class DeepSeekResumeParserServiceImpl implements ResumeParserService {

    @Value("${deepseek.api.key}")
    private String apiKey;

    @Value("${deepseek.api.url}")
    private String apiUrl;

    private final RestTemplate restTemplate;

    public DeepSeekResumeParserServiceImpl(RestTemplate restTemplate) {
        this.restTemplate = restTemplate;
    }

    @Resource
    private LocalResumeParser localResumeParser;

    @Override
    public ResumeDO parseResume(MultipartFile file, String modelType) {
        try {
            // 1. 先本地解析简历基本信息
            String resumeString = localResumeParser.parseResume(file.getInputStream(), file.getContentType());

            // 2. 只发送关键信息给大模型做进一步处理
            String requestBody = buildRequestBody(resumeString);
            String response = callDeepSeekAPI(requestBody);

            // 3. 解析大模型响应并转换为新的ResumeDO结构
            ResumeDO resume = parseResponseToResumeDO(response);

            return resume;
        } catch (Exception e) {
            throw new RuntimeException("DeepSeek简历解析失败", e);
        }
    }

    private String buildRequestBody(String resumeText) {
        Map<String, Object> prompt = new HashMap<>();
        prompt.put("model", "deepseek-chat");
        {
            Map<String, String> message1 = new HashMap<>();
            message1.put("role", "system");
            message1.put("content", "请将以下简历内容转换为结构化的JSON格式，要求返回的JSON必须严格匹配以下字段结构：" +
                    "{" +
                    "\"name\": \"\", " +
                    "\"gender\": \"\", " +
                    "\"birthDate\": \"\", " +
                    "\"appliedPosition\": \"\", " +
                    "\"graduateSchool\": \"\", " +
                    "\"graduationDate\": \"\", " +
                    "\"educationLevel\": \"\", " +
                    "\"major\": \"\", " +
                    "\"phone\": \"\", " +
                    "\"email\": \"\"" +
                    "}");

            Map<String, String> message2 = new HashMap<>();
            message2.put("role", "user");
            message2.put("content", resumeText);

            List<Map<String, String>> messages = new ArrayList<>();
            messages.add(message1);
            messages.add(message2);
            prompt.put("messages", messages);
        }
        prompt.put("temperature", 0.3);
        
        return JSON.toJSONString(prompt);
    }

    private String callDeepSeekAPI(String requestBody) {
        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_JSON);
        headers.setBearerAuth(apiKey);

        HttpEntity<String> request = new HttpEntity<>(requestBody, headers);
        ResponseEntity<String> response = restTemplate.exchange(
                apiUrl, HttpMethod.POST, request, String.class);

        return response.getBody();
    }

    private ResumeDO parseResponseToResumeDO(String response) {
        try {
            JsonNode rootNode = new ObjectMapper().readTree(response);
            JsonNode contentNode = rootNode.path("choices").get(0).path("message").path("content");
            String jsonContent = contentNode.asText();

            // 使用正则表达式删除字符串前后的反引号及可能存在的json前缀
            jsonContent = jsonContent.trim()
                .replaceAll("^`+", "")  // 去除开头的所有反引号
                .replaceAll("`+$", "")  // 去除结尾的所有反引号
                .replaceAll("^json", "");  // 去除json前缀
            
            // 解析JSON并手动构建ResumeDO
            JsonNode dataNode = new ObjectMapper().readTree(jsonContent);
            ResumeDO resume = new ResumeDO();
            
            // 设置基本字段
            if (dataNode.has("name")) {
                resume.setName(dataNode.get("name").asText());
            }
            if (dataNode.has("gender")) {
                resume.setGender(dataNode.get("gender").asText());
            }
            if (dataNode.has("birthDate")) {
                String birthDateStr = dataNode.get("birthDate").asText();
                if (!birthDateStr.isEmpty()) {
                    try {
                        resume.setBirthDate(LocalDate.parse(birthDateStr, DateTimeFormatter.ISO_LOCAL_DATE));
                    } catch (Exception e) {
                        // 日期解析失败，忽略
                    }
                }
            }
            if (dataNode.has("appliedPosition")) {
                resume.setAppliedPosition(dataNode.get("appliedPosition").asText());
            }
            if (dataNode.has("graduateSchool")) {
                resume.setGraduateSchool(dataNode.get("graduateSchool").asText());
            }
            if (dataNode.has("graduationDate")) {
                String graduationDateStr = dataNode.get("graduationDate").asText();
                if (!graduationDateStr.isEmpty()) {
                    try {
                        resume.setGraduationDate(LocalDate.parse(graduationDateStr, DateTimeFormatter.ISO_LOCAL_DATE));
                    } catch (Exception e) {
                        // 日期解析失败，忽略
                    }
                }
            }
            if (dataNode.has("educationLevel")) {
                resume.setEducationLevel(dataNode.get("educationLevel").asText());
            }
            if (dataNode.has("major")) {
                resume.setMajor(dataNode.get("major").asText());
            }
            if (dataNode.has("phone")) {
                resume.setPhone(dataNode.get("phone").asText());
            }
            if (dataNode.has("email")) {
                resume.setEmail(dataNode.get("email").asText());
            }
            
            return resume;
        } catch (Exception e) {
            throw new RuntimeException("解析DeepSeek响应失败", e);
        }
    }
}
