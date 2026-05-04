package com.jyc.module.recruit.client;

import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.jyc.module.recruit.config.ImageGenerationProperties;
import com.jyc.module.recruit.service.OssService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Component;
import org.springframework.web.reactive.function.client.WebClient;
import reactor.core.publisher.Mono;

import javax.annotation.Resource;
import java.io.ByteArrayOutputStream;
import java.io.InputStream;
import java.net.URL;
import java.time.Duration;
import java.util.HashMap;
import java.util.Map;

/**
 * 阿里通义万象图片生成客户端
 * 使用 WebClient 直接调用 DashScope HTTP API
 */
@Slf4j
@Component
public class WanImageClient {

    @Resource
    private ImageGenerationProperties imageGenerationProperties;

    @Resource
    private OssService ossService;

    /**
     * 生成图片
     *
     * @param prompt 提示词
     * @return 图片OSS URL
     */
    public String generateImage(String prompt) {
        return generateImage(prompt, null);
    }

    /**
     * 生成图片（带自定义参数）
     *
     * @param prompt    提示词
     * @param size      图片尺寸（可选）
     * @return 图片OSS URL
     */
    public String generateImage(String prompt, String size) {
        log.info("开始调用阿里万象生成图片 - 提示词长度: {}", prompt.length());

        try {
            ImageGenerationProperties.ProviderConfig config = imageGenerationProperties.getProviders().get("wan");
            if (config == null) {
                log.error("阿里万象配置不存在");
                throw new RuntimeException("阿里万象配置不存在");
            }

            String apiKey = config.getApiKey();
            String apiUrl = config.getApiUrl();
            String model = config.getModel() != null ? config.getModel() : "wan2.1-t2i-plus";
            String imageSize = size != null ? size : (config.getSize() != null ? config.getSize() : "1024*1024");

            if (apiKey == null || apiKey.isEmpty() || apiKey.equals("sk-xxx")) {
                log.error("阿里万象 API Key未配置");
                throw new RuntimeException("请配置 DASHSCOPE_API_KEY 环境变量");
            }

            // 构建请求体（万相异步调用格式）
            Map<String, Object> input = new HashMap<>();
            Map<String, Object> message = new HashMap<>();
            message.put("role", "user");
            message.put("content", new Map[]{Map.of("text", prompt)});
            input.put("messages", new Map[]{message});

            Map<String, Object> parameters = new HashMap<>();
            parameters.put("size", imageSize);
            parameters.put("n", 1);
            parameters.put("watermark", false);

            Map<String, Object> requestBody = new HashMap<>();
            requestBody.put("model", model);
            requestBody.put("input", input);
            requestBody.put("parameters", parameters);

            // 创建 WebClient
            WebClient webClient = WebClient.builder()
                    .baseUrl(apiUrl)
                    .defaultHeader("Authorization", "Bearer " + apiKey)
                    .defaultHeader("Content-Type", "application/json")
                    .defaultHeader("X-DashScope-Async", "enable")  // 异步调用
                    .build();

            log.debug("调用 DashScope API - model: {}, size: {}", model, imageSize);

            // 提交异步任务
            String responseJson = webClient.post()
                    .uri("/services/aigc/image-generation/generation")
                    .contentType(MediaType.APPLICATION_JSON)
                    .bodyValue(requestBody)
                    .retrieve()
                    .bodyToMono(String.class)
                    .timeout(Duration.ofMillis(30000))
                    .block();

            JSONObject response = JSON.parseObject(responseJson);
            String taskId = response.getJSONObject("output").getString("task_id");
            log.info("异步任务已提交 - taskId: {}", taskId);

            // 轮询查询结果
            String imageUrl = pollQueryTask(webClient, apiKey, taskId);
            log.info("图片生成成功 - URL: {}", imageUrl);

            // 下载并上传到OSS
            return downloadAndUploadToOss(imageUrl);

        } catch (Exception e) {
            log.error("阿里万象图片生成失败: {}", e.getMessage(), e);
            throw new RuntimeException("图片生成失败: " + e.getMessage());
        }
    }

    /**
     * 轮询查询任务结果
     */
    private String pollQueryTask(WebClient webClient, String apiKey, String taskId) {
        WebClient queryClient = WebClient.builder()
                .baseUrl(imageGenerationProperties.getProviders().get("wan").getApiUrl())
                .defaultHeader("Authorization", "Bearer " + apiKey)
                .build();

        int maxPollCount = 60;
        for (int i = 0; i < maxPollCount; i++) {
            try {
                String queryResponse = queryClient.get()
                        .uri("/tasks/{taskId}", taskId)
                        .retrieve()
                        .bodyToMono(String.class)
                        .timeout(Duration.ofMillis(5000))
                        .block();

                JSONObject result = JSON.parseObject(queryResponse);
                String status = result.getJSONObject("output").getString("task_status");
                log.debug("任务状态: {} (轮询次数: {})", status, i + 1);

                if ("SUCCEEDED".equals(status)) {
                    JSONObject choices = result.getJSONObject("output").getJSONArray("choices").getJSONObject(0);
                    JSONObject content = choices.getJSONObject("message").getJSONArray("content").getJSONObject(0);
                    return content.getString("image");

                } else if ("FAILED".equals(status)) {
                    String message = result.getString("message");
                    throw new RuntimeException("任务失败: " + message);

                } else if ("PENDING".equals(status) || "RUNNING".equals(status)) {
                    Thread.sleep(1000);

                } else {
                    Thread.sleep(1000);
                }

            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                throw new RuntimeException("轮询被中断");
            }
        }

        throw new RuntimeException("图片生成超时");
    }

    /**
     * 下载图片并上传到OSS
     */
    private String downloadAndUploadToOss(String imageUrl) {
        try {
            log.debug("开始下载图片: {}", imageUrl);

            URL url = new URL(imageUrl);
            InputStream inputStream = url.openStream();

            ByteArrayOutputStream baos = new ByteArrayOutputStream();
            byte[] buffer = new byte[1024];
            int bytesRead;
            while ((bytesRead = inputStream.read(buffer)) != -1) {
                baos.write(buffer, 0, bytesRead);
            }
            byte[] imageBytes = baos.toByteArray();
            inputStream.close();

            log.debug("图片下载完成 - 大小: {} bytes", imageBytes.length);

            String objectName = ossService.uploadImageBytes(imageBytes, "generated-posters/");
            log.info("图片上传OSS成功，objectName: {}", objectName);

            return objectName;

        } catch (Exception e) {
            log.error("图片下载或上传OSS失败: {}", e.getMessage(), e);
            throw new RuntimeException("图片持久化保存失败: " + e.getMessage());
        }
    }
}