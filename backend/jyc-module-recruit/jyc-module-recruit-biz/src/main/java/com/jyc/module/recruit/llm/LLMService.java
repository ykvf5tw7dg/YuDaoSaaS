package com.jyc.module.recruit.llm;

import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.jyc.module.recruit.llm.prompts.ResumeParsePrompt;
import com.jyc.module.recruit.service.ResumeService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.context.annotation.Lazy;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;
import reactor.core.publisher.Mono;

import java.time.Duration;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CompletableFuture;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/**
 * LLM服务
 * 使用WebClient调用OpenAI-compatible API（支持DeepSeek、OpenAI等）
 */
@Service
@Slf4j
public class LLMService {

    private final LLMProperties llmProperties;
    private final ResumeService resumeService;

    public LLMService(LLMProperties llmProperties, @Lazy ResumeService resumeService) {
        this.llmProperties = llmProperties;
        this.resumeService = resumeService;
    }

    /**
     * 解析简历文本，提取结构化数据
     * @param fileContent 简历文件文本内容
     * @return 结构化简历数据
     */
    public Map<String, Object> parseResume(String fileContent) {
        log.info("开始LLM简历解析 - 文本长度: {}", fileContent.length());

        String prompt = ResumeParsePrompt.getPrompt(fileContent);
        String responseText = callLLM(prompt);

        // 解析JSON响应
        Map<String, Object> parsedData = parseJsonResponse(responseText);

        log.info("LLM简历解析完成 - 提取字段: {}", parsedData.keySet());
        return parsedData;
    }

    /**
     * 简历-公司匹配（公开方法）
     * @param prompt 匹配提示词
     * @return LLM返回的结构化匹配结果
     */
    public Map<String, Object> matchResumeToCompanies(String prompt) {
        log.info("开始LLM简历-公司匹配");
        String responseText = callLLM(prompt);
        Map<String, Object> result = parseJsonResponse(responseText);
        log.info("LLM简历-公司匹配完成");
        return result;
    }

    /**
     * 调用LLM API
     * @param prompt 提示词
     * @return LLM响应文本
     */
    private String callLLM(String prompt) {
        LLMProperties.ProviderConfig config = llmProperties.getCurrentProviderConfig();

        log.info("调用LLM API - 提供商: {}, URL: {}, 模型: {}",
                llmProperties.getProvider(), config.getApiUrl(), config.getModel());

        // 验证 API Key
        String apiKey = config.getApiKey();
        if (apiKey == null || apiKey.isEmpty() || apiKey.equals("sk-xxx")) {
            log.error("API Key未配置或无效，请设置环境变量或在配置文件中指定有效的API Key");
            throw new RuntimeException("LLM API Key未配置，请设置 DEEPSEEK_API_KEY 或 OPENAI_API_KEY 环境变量");
        }

        // 创建 WebClient
        WebClient webClient = WebClient.builder()
                .baseUrl(config.getApiUrl())
                .defaultHeader("Authorization", "Bearer " + apiKey)
                .defaultHeader("Content-Type", "application/json")
                .build();

        // 构建请求体
        Map<String, Object> requestBody = new HashMap<>();
        requestBody.put("model", config.getModel());
        requestBody.put("temperature", config.getTemperature());

        List<Map<String, String>> messages = new ArrayList<>();
        Map<String, String> userMessage = new HashMap<>();
        userMessage.put("role", "user");
        userMessage.put("content", prompt);
        messages.add(userMessage);
        requestBody.put("messages", messages);

        log.debug("LLM请求体构建完成 - 提示词长度: {}", prompt.length());

        try {
            // 发送请求
            String responseJson = webClient.post()
                    .uri("/chat/completions")
                    .contentType(MediaType.APPLICATION_JSON)
                    .bodyValue(requestBody)
                    .retrieve()
                    .bodyToMono(String.class)
                    .timeout(Duration.ofMillis(llmProperties.getTimeout()))
                    .block();

            log.debug("LLM响应JSON长度: {}", responseJson != null ? responseJson.length() : 0);

            // 解析响应获取内容
            JSONObject responseObj = JSON.parseObject(responseJson);
            if (responseObj.containsKey("choices")) {
                List<JSONObject> choices = responseObj.getJSONArray("choices").toJavaList(JSONObject.class);
                if (!choices.isEmpty()) {
                    JSONObject message = choices.get(0).getJSONObject("message");
                    if (message != null && message.containsKey("content")) {
                        String content = message.getString("content");
                        log.info("LLM响应内容长度: {}", content.length());
                        return content;
                    }
                }
            }

            log.error("LLM响应格式异常: {}", responseJson);
            throw new RuntimeException("LLM返回数据格式异常");

        } catch (Exception e) {
            log.error("LLM API调用失败: {}", e.getMessage(), e);
            throw new RuntimeException("LLM API调用失败: " + e.getMessage(), e);
        }
    }

    /**
     * 解析LLM返回的JSON响应
     * @param responseText LLM响应文本
     * @return 解析后的Map
     */
    private Map<String, Object> parseJsonResponse(String responseText) {
        try {
            // 尝试直接解析JSON
            return JSON.parseObject(responseText, Map.class);
        } catch (Exception e) {
            log.warn("直接JSON解析失败，尝试提取JSON部分");

            // 如果直接解析失败，尝试提取JSON部分
            Pattern pattern = Pattern.compile("\\{.*\\}", Pattern.DOTALL);
            Matcher matcher = pattern.matcher(responseText);
            if (matcher.find()) {
                String jsonStr = matcher.group();
                try {
                    return JSON.parseObject(jsonStr, Map.class);
                } catch (Exception ex) {
                    log.error("提取的JSON部分解析失败: {}", ex.getMessage());
                    throw new RuntimeException("无法解析LLM返回的JSON格式数据");
                }
            } else {
                log.error("LLM响应不包含有效JSON格式");
                throw new RuntimeException("LLM返回的数据不包含有效的JSON格式");
            }
        }
    }

    /**
     * 提取JSON中的嵌套对象
     * @param data 数据Map
     * @param fieldName 字段名
     * @return 对象列表
     */
    public List<Map<String, Object>> extractObjectArray(Map<String, Object> data, String fieldName) {
        Object value = data.get(fieldName);
        if (value == null) {
            return new ArrayList<>();
        }

        if (value instanceof List) {
            List<Map<String, Object>> result = new ArrayList<>();
            for (Object item : (List<?>) value) {
                if (item instanceof Map) {
                    result.add((Map<String, Object>) item);
                } else if (item instanceof String) {
                    // 如果是字符串，转换为简单对象
                    Map<String, Object> simpleItem = new JSONObject();
                    simpleItem.put("value", item);
                    result.add(simpleItem);
                }
            }
            return result;
        } else if (value instanceof String) {
            // 如果是字符串，尝试解析为JSON数组
            try {
                List<?> parsed = JSON.parseArray((String) value);
                return extractObjectArrayFromList(parsed);
            } catch (Exception e) {
                // 解析失败，返回单元素列表
                Map<String, Object> simpleItem = new JSONObject();
                simpleItem.put("value", value);
                return List.of(simpleItem);
            }
        }

        return new ArrayList<>();
    }

    /**
     * 提取字符串数组
     * @param data 数据Map
     * @param fieldName 字段名
     * @return 字符串列表
     */
    public List<String> extractStringArray(Map<String, Object> data, String fieldName) {
        Object value = data.get(fieldName);
        if (value == null) {
            return new ArrayList<>();
        }

        if (value instanceof List) {
            List<String> result = new ArrayList<>();
            for (Object item : (List<?>) value) {
                if (item instanceof String) {
                    result.add((String) item);
                } else if (item instanceof Map) {
                    // 如果是对象，提取name或title字段
                    Map<String, Object> itemMap = (Map<String, Object>) item;
                    String name = (String) itemMap.getOrDefault("name",
                            itemMap.getOrDefault("title", ""));
                    if (name != null && !name.isEmpty()) {
                        result.add(name);
                    }
                }
            }
            return result;
        } else if (value instanceof String) {
            // 如果是字符串，尝试解析为JSON数组
            try {
                List<?> parsed = JSON.parseArray((String) value);
                return extractStringArrayFromList(parsed);
            } catch (Exception e) {
                // 解析失败，返回单元素列表
                return List.of((String) value);
            }
        }

        return new ArrayList<>();
    }

    /**
     * 提取中文部分
     * @param result LLM返回的三合一结果
     * @return 中文结构化数据
     */
    @SuppressWarnings("unchecked")
    public Map<String, Object> extractChinesePart(Map<String, Object> result) {
        Object chinese = result.get("chinese");
        if (chinese instanceof Map) {
            return (Map<String, Object>) chinese;
        }
        // 兼容旧格式：如果没有chinese字段，直接返回原结果
        return result;
    }

    /**
     * 提取英文部分
     * @param result LLM返回的三合一结果
     * @return 英文结构化数据
     */
    @SuppressWarnings("unchecked")
    public Map<String, Object> extractEnglishPart(Map<String, Object> result) {
        Object english = result.get("english");
        if (english instanceof Map) {
            return (Map<String, Object>) english;
        }
        return new java.util.HashMap<>();
    }

    /**
     * 提取检索摘要部分
     * @param result LLM返回的三合一结果
     * @return 检索摘要数据
     */
    @SuppressWarnings("unchecked")
    public Map<String, Object> extractSummaryPart(Map<String, Object> result) {
        Object summary = result.get("summary");
        if (summary instanceof Map) {
            return (Map<String, Object>) summary;
        }
        return new java.util.HashMap<>();
    }

    private List<Map<String, Object>> extractObjectArrayFromList(List<?> list) {
        List<Map<String, Object>> result = new ArrayList<>();
        for (Object item : list) {
            if (item instanceof Map) {
                result.add((Map<String, Object>) item);
            } else {
                Map<String, Object> simpleItem = new JSONObject();
                simpleItem.put("value", String.valueOf(item));
                result.add(simpleItem);
            }
        }
        return result;
    }

    private List<String> extractStringArrayFromList(List<?> list) {
        List<String> result = new ArrayList<>();
        for (Object item : list) {
            if (item instanceof String) {
                result.add((String) item);
            } else {
                result.add(String.valueOf(item));
            }
        }
        return result;
    }

    /**
     * 异步生成英文翻译和检索摘要
     * 输入：已结构化的中文简历数据
     * 输出：通过 ResumeService.saveEnglishAndSummaryFromTranslation 回调保存结果
     */
    public void generateEnglishAndSummaryAsync(Integer resumeId, Map<String, Object> chineseData) {
        CompletableFuture.runAsync(() -> {
            try {
                log.info("开始异步生成英文翻译和摘要 - resumeId: {}", resumeId);

                String chineseJson = JSON.toJSONString(chineseData);
                String prompt = ResumeParsePrompt.getTranslatePrompt(chineseJson);
                String responseText = callLLM(prompt);
                Map<String, Object> result = parseJsonResponse(responseText);

                // 通过注入的 ResumeService 回调保存结果
                resumeService.saveEnglishAndSummaryFromTranslation(resumeId, result);

                log.info("异步英文翻译和摘要生成完成 - resumeId: {}", resumeId);
            } catch (Exception e) {
                log.error("异步生成简历英文翻译失败 - resumeId: {}", resumeId, e);
            }
        });
    }
}