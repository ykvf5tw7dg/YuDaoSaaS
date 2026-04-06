package com.jyc.module.recruit.client;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.io.buffer.DataBuffer;
import org.springframework.core.io.buffer.DataBufferUtils;
import org.springframework.core.io.buffer.DefaultDataBufferFactory;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Component;
import org.springframework.util.LinkedMultiValueMap;
import org.springframework.util.MultiValueMap;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.reactive.function.BodyInserters;
import org.springframework.web.reactive.function.client.WebClient;
import org.springframework.web.reactive.function.client.WebClientResponseException;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;
import reactor.core.scheduler.Schedulers;
import reactor.util.retry.Retry;

import java.time.Duration;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.Semaphore;

/**
 * Python助手服务客户端（响应式版本）
 */
@Component
@Slf4j
@RequiredArgsConstructor
public class ReactiveAssistantClient {

    private final WebClient assistantWebClient;

    @Value("${recruit.assistant.python-service.url:http://localhost:5000}")
    private String assistantBackendUrl;

    // 并发控制信号量，限制同时发往后端的请求数
    private static final Semaphore CONCURRENT_SEMAPHORE = new Semaphore(100);

    /**
     * 转发多部分表单请求（包含文件上传）- 响应式版本
     *
     * @param endpoint Assistant后端接口路径（不包含基础URL）
     * @param file 上传的文件（可选）
     * @param fileFieldName 文件字段名
     * @param formParams 其他表单参数
     * @return 转发响应
     */
    public Mono<ResponseEntity<String>> forwardMultipartRequest(
            String endpoint,
            MultipartFile file,
            String fileFieldName,
            Map<String, String> formParams) {

        return Mono.fromCallable(() -> {
                    MultiValueMap<String, Object> parts = new LinkedMultiValueMap<>();

                    // 添加文件（如果存在）
                    if (file != null && !file.isEmpty()) {
                        parts.add(fileFieldName, file.getResource());
                        log.debug("添加文件: {} (大小: {} bytes)", file.getOriginalFilename(), file.getSize());
                    }

                    // 添加其他表单参数
                    if (formParams != null) {
                        formParams.forEach((key, value) -> {
                            if (value != null && !value.trim().isEmpty()) {
                                parts.add(key, value);
                            }
                        });
                        log.debug("添加表单参数: {}", formParams.keySet());
                    }

                    log.debug("转发请求到Assistant后端: {}{}", assistantBackendUrl, endpoint);

                    return assistantWebClient.post()
                            .uri(endpoint)
                            .contentType(MediaType.MULTIPART_FORM_DATA)
                            .body(BodyInserters.fromMultipartData(parts));

                }).subscribeOn(Schedulers.boundedElastic())
                .flatMap(requestSpec -> executeRequestWithConcurrencyControl(requestSpec))
                .onErrorResume(this::handleError);
    }

    /**
     * 转发JSON请求 - 响应式版本
     *
     * @param endpoint Assistant后端接口路径（不包含基础URL）
     * @param requestBody 请求体（JSON对象）
     * @return 转发响应
     */
    public Mono<ResponseEntity<String>> forwardJsonRequest(
            String endpoint,
            Object requestBody) {

        log.debug("转发JSON请求到Assistant后端: {}{}", assistantBackendUrl, endpoint);

        return assistantWebClient.post()
                .uri(endpoint)
                .contentType(MediaType.APPLICATION_JSON)
                .bodyValue(requestBody)
                .retrieve()
                .toEntity(String.class)
                .transform(this::withConcurrencyControl)
                .transform(this::withRetry)
                .onErrorResume(this::handleError);
    }

    /**
     * 转发GET请求 - 响应式版本
     *
     * @param endpoint Assistant后端接口路径（不包含基础URL）
     * @return 转发响应
     */
    public Mono<ResponseEntity<String>> forwardGetRequest(String endpoint) {

        log.debug("转发GET请求到Assistant后端: {}{}", assistantBackendUrl, endpoint);

        return assistantWebClient.get()
                .uri(endpoint)
                .retrieve()
                .toEntity(String.class)
                .transform(this::withConcurrencyControl)
                .transform(this::withRetry)
                .onErrorResume(this::handleError);
    }

    /**
     * 转发GET请求并返回二进制响应 - 响应式版本
     * 用于处理PDF、图片等二进制文件
     *
     * @param endpoint Assistant后端接口路径（不包含基础URL）
     * @return 转发响应（二进制数据）
     */
    public Mono<ResponseEntity<byte[]>> forwardGetBinaryRequest(String endpoint) {

        log.debug("转发GET二进制请求到Assistant后端: {}{}", assistantBackendUrl, endpoint);

        return assistantWebClient.get()
                .uri(endpoint)
                .retrieve()
                .toEntity(byte[].class)
                .transform(this::withConcurrencyControl)
                .transform(this::withRetry)
                .onErrorResume(this::handleBinaryError);
    }

    /**
     * 流式文件上传（分块传输）- 响应式版本
     * 适用于大文件，减少内存占用
     */
    public Mono<ResponseEntity<String>> forwardStreamingMultipartRequest(
            String endpoint,
            MultipartFile file,
            String fileFieldName,
            Map<String, String> formParams) {

        if (file == null || file.isEmpty()) {
            return forwardMultipartRequest(endpoint, null, fileFieldName, formParams);
        }

        return Mono.fromCallable(() -> {
                    // 将文件转换为Flux<DataBuffer>进行流式传输
                    Flux<DataBuffer> fileContent = DataBufferUtils.read(
                            file.getResource(),
                            new DefaultDataBufferFactory(),
                            4096 // 缓冲区大小
                    );

                    MultiValueMap<String, Object> parts = new LinkedMultiValueMap<>();

                    // 添加流式文件部分
                    parts.add(fileFieldName, new ReactiveMultipartFile(
                            file.getOriginalFilename(),
                            fileContent,
                            file.getSize(),
                            file.getContentType()
                    ));

                    // 添加其他表单参数
                    if (formParams != null) {
                        formParams.forEach((key, value) -> {
                            if (value != null && !value.trim().isEmpty()) {
                                parts.add(key, value);
                            }
                        });
                    }

                    log.debug("流式转发文件请求到Assistant后端: {}{}, 文件: {} (大小: {} bytes)",
                            assistantBackendUrl, endpoint, file.getOriginalFilename(), file.getSize());

                    return assistantWebClient.post()
                            .uri(endpoint)
                            .contentType(MediaType.MULTIPART_FORM_DATA)
                            .body(BodyInserters.fromMultipartData(parts));

                }).subscribeOn(Schedulers.boundedElastic())
                .flatMap(requestSpec -> executeRequestWithConcurrencyControl(requestSpec))
                .onErrorResume(this::handleError);
    }

    /**
     * 专门处理简历上传（对应Python的create_resume2）
     */
    public Mono<ResponseEntity<String>> forwardResumeCreation(
            MultipartFile resumeFile,
            Map<String, String> formData) {

        // Python后端期望：multipart/form-data with resumeFile字段
        return forwardMultipartRequest(
                "/recruit-assistant/resume",
                resumeFile,
                "resumeFile",
                formData
        );
    }

    /**
     * 专门处理简历解析（对应Python的parse_resume_file）
     */
    public Mono<ResponseEntity<String>> forwardResumeParsing(
            MultipartFile resumeFile) {

        Map<String, String> params = new HashMap<>();
        params.put("action", "parse");

        return forwardMultipartRequest(
                "/recruit-assistant/parse-resume-file",
                resumeFile,
                "resumeFile",
                params
        );
    }

    /**
     * 执行请求并添加并发控制
     */
    private Mono<ResponseEntity<String>> executeRequestWithConcurrencyControl(
            WebClient.RequestHeadersSpec<?> requestSpec) {

        return Mono.fromCallable(() -> {
                    try {
                        CONCURRENT_SEMAPHORE.acquire();
                    } catch (InterruptedException e) {
                        Thread.currentThread().interrupt();
                        throw new RuntimeException("请求被中断", e);
                    }
                    return null;
                })
                .subscribeOn(Schedulers.boundedElastic())
                .then(requestSpec.retrieve().toEntity(String.class))
                .doFinally(signal -> CONCURRENT_SEMAPHORE.release());
    }

    /**
     * 添加并发控制
     */
    private <T> Mono<T> withConcurrencyControl(Mono<T> mono) {
        return Mono.fromCallable(() -> {
                    try {
                        CONCURRENT_SEMAPHORE.acquire();
                    } catch (InterruptedException e) {
                        Thread.currentThread().interrupt();
                        throw new RuntimeException("请求被中断", e);
                    }
                    return null;
                })
                .subscribeOn(Schedulers.boundedElastic())
                .then(mono)
                .doFinally(signal -> CONCURRENT_SEMAPHORE.release());
    }

    /**
     * 添加重试机制
     */
    private <T> Mono<T> withRetry(Mono<T> mono) {
        return mono.retryWhen(Retry.backoff(3, Duration.ofSeconds(1))
                .filter(this::isRetryableError)
                .onRetryExhaustedThrow((retryBackoffSpec, retrySignal) ->
                        new RuntimeException("请求重试失败，已达到最大重试次数"))
                .doBeforeRetry(retrySignal ->
                        log.warn("请求失败，进行第{}次重试，错误: {}",
                                retrySignal.totalRetries() + 1,
                                retrySignal.failure().getMessage()))
        );
    }

    /**
     * 判断是否为可重试的错误
     */
    private boolean isRetryableError(Throwable error) {
        // 网络错误、超时、5xx服务器错误可以重试
        if (error instanceof WebClientResponseException) {
            WebClientResponseException wcre = (WebClientResponseException) error;
            return wcre.getStatusCode().is5xxServerError();
        }

        // 连接超时、读取超时等网络错误
        return error.getMessage() != null && (
                error.getMessage().contains("timeout") ||
                error.getMessage().contains("Connection") ||
                error.getMessage().contains("reset")
        );
    }

    /**
     * 统一错误处理
     */
    private Mono<ResponseEntity<String>> handleError(Throwable error) {
        if (error instanceof WebClientResponseException) {
            WebClientResponseException wcre = (WebClientResponseException) error;
            log.error("Assistant后端返回错误: {} {}", wcre.getStatusCode(), wcre.getStatusText());
            return Mono.just(ResponseEntity
                    .status(wcre.getStatusCode())
                    .headers(wcre.getHeaders())
                    .body(wcre.getResponseBodyAsString()));
        }

        log.error("Assistant后端服务请求失败: {}", error.getMessage(), error);

        String errorMessage = "Assistant后端服务不可用";
        if (error.getMessage() != null && error.getMessage().contains("timeout")) {
            errorMessage = "Assistant后端服务响应超时";
        }

        return Mono.just(ResponseEntity
                .status(HttpStatus.BAD_GATEWAY)
                .body("{\"error\": \"" + errorMessage + "\", \"message\": \"" + error.getMessage() + "\"}"));
    }

    /**
     * 二进制响应错误处理
     */
    private Mono<ResponseEntity<byte[]>> handleBinaryError(Throwable error) {
        if (error instanceof WebClientResponseException) {
            WebClientResponseException wcre = (WebClientResponseException) error;
            log.error("Assistant后端返回错误: {} {}", wcre.getStatusCode(), wcre.getStatusText());
            return Mono.just(ResponseEntity
                    .status(wcre.getStatusCode())
                    .headers(wcre.getHeaders())
                    .body(wcre.getResponseBodyAsString().getBytes()));
        }

        log.error("Assistant后端服务请求失败: {}", error.getMessage(), error);

        String errorMessage = "Assistant后端服务不可用";
        if (error.getMessage() != null && error.getMessage().contains("timeout")) {
            errorMessage = "Assistant后端服务响应超时";
        }

        String errorJson = "{\"error\": \"" + errorMessage + "\", \"message\": \"" + error.getMessage() + "\"}";
        return Mono.just(ResponseEntity
                .status(HttpStatus.BAD_GATEWAY)
                .body(errorJson.getBytes()));
    }

    /**
     * 获取Assistant后端基础URL
     */
    public String getAssistantBackendUrl() {
        return assistantBackendUrl;
    }

    /**
     * 响应式MultipartFile包装类
     */
    private static class ReactiveMultipartFile {
        private final String filename;
        private final Flux<DataBuffer> content;
        private final long size;
        private final String contentType;

        public ReactiveMultipartFile(String filename, Flux<DataBuffer> content, long size, String contentType) {
            this.filename = filename;
            this.content = content;
            this.size = size;
            this.contentType = contentType;
        }

        public String getFilename() { return filename; }
        public Flux<DataBuffer> getContent() { return content; }
        public long getSize() { return size; }
        public String getContentType() { return contentType; }
    }
}