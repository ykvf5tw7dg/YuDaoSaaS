package com.jyc.module.recruit.service.impl;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.jyc.module.recruit.dal.dataobject.ResumeDO;
import com.jyc.module.recruit.service.ResumeParserService;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.*;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.Base64;

@Service
public class OpenAIResumeParserServiceImpl implements ResumeParserService {

    @Value("${openai.api.key}")
    private String apiKey;

    @Value("${openai.api.url}")
    private String apiUrl;

    private final RestTemplate restTemplate;

    public OpenAIResumeParserServiceImpl(RestTemplate restTemplate) {
        this.restTemplate = restTemplate;
    }

    @Override
    public ResumeDO parseResume(MultipartFile file, String modelType) {
        try {
            // 1. 将文件转换为base64
            String base64Content = convertToBase64(file);
            
            // 2. 构建请求体
            String requestBody = buildRequestBody(base64Content);
            
            // 3. 调用OpenAI API
            String response = callOpenAIAPI(requestBody);
            
            // 4. 解析响应并转换为ResumeDO
            return parseResponseToResumeDO(response);
        } catch (Exception e) {
            throw new RuntimeException("简历解析失败", e);
        }
    }

    private String convertToBase64(MultipartFile file) throws IOException {
        byte[] fileContent = file.getBytes();
        return Base64.getEncoder().encodeToString(fileContent);
    }

    private String buildRequestBody(String base64Content) {
        return String.format("{" +
                "\"model\": \"gpt-4-vision-preview\"," +
                "\"messages\": [{" +
                    "\"role\": \"user\"," +
                    "\"content\": [{" +
                        "\"type\": \"text\"," +
                        "\"text\": \"请解析这份简历，返回JSON格式的数据，包含以下字段：name, gender, birthDate, appliedPosition, graduateSchool, graduationDate, educationLevel, major, phone, email\"" +
                    "},{" +
                        "\"type\": \"image_url\"," +
                        "\"image_url\": {" +
                            "\"url\": \"data:%s;base64,%s\"" +
                        "}" +
                    "}]" +
                "}]," +
                "\"max_tokens\": 1000" +
            "}", getContentType(), base64Content);
    }

    private String getContentType() {
        // 可以根据实际需求扩展更多文件类型
        return "application/pdf"; // PDF文件
        // return "application/msword"; // DOC文件
        // return "application/vnd.openxmlformats-officedocument.wordprocessingml.document"; // DOCX文件
    }

    private String callOpenAIAPI(String requestBody) {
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
            throw new RuntimeException("解析简历失败", e);
        }
    }
}
