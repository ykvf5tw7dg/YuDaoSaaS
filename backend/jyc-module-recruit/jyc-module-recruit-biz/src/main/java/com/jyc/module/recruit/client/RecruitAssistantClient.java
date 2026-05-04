package com.jyc.module.recruit.client;

import com.jyc.module.recruit.config.RecruitAssistantProperties;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Component;
import org.springframework.web.reactive.function.client.ClientResponse;
import org.springframework.web.reactive.function.client.WebClient;
import reactor.core.publisher.Mono;

/**
 * 招聘AI助手服务客户端
 */
@Component
@Slf4j
public class RecruitAssistantClient {

    private final RecruitAssistantProperties properties;
    private final WebClient webClient;

    public RecruitAssistantClient(
            RecruitAssistantProperties properties,
            @Qualifier("recruitAssistantWebClient") WebClient webClient) {
        this.properties = properties;
        this.webClient = webClient;
    }

    /**
     * 调用 Python 服务：岗位标准化
     */
    public Mono<String> standardizePosition(Integer jobId, Boolean saveToVectorDb) {
        log.info("Forwarding position standardize to Python service, jobId: {}, saveToVectorDb: {}",
                jobId, saveToVectorDb);

        return webClient.post()
                .uri("/recruit/positions/{jobId}/standardize?saveToVectorDb={save}",
                        jobId, saveToVectorDb)
                .exchangeToMono(response -> {
                    if (response.statusCode().isError()) {
                        return response.bodyToMono(String.class)
                                .doOnNext(body -> log.warn("Python service returned error status {}: {}",
                                        response.statusCode(), body))
                                .switchIfEmpty(Mono.just(String.format(
                                        "{\"code\":%d,\"data\":null,\"msg\":\"AI服务返回%d错误\"}",
                                        response.statusCode().value(), response.statusCode().value())));
                    }
                    return response.bodyToMono(String.class)
                            .doOnNext(body -> log.debug("Python service response length: {}",
                                    body != null ? body.length() : 0));
                });
    }

    /**
     * 调用 Python 服务：简历匹配岗位
     */
    public Mono<String> matchPositions(Integer resumeId, Integer topK, Boolean ensureStandardized) {
        log.info("Forwarding resume match-positions to Python service, resumeId: {}, topK: {}, ensureStandardized: {}",
                resumeId, topK, ensureStandardized);

        return webClient.get()
                .uri("/recruit/resumes/{resumeId}/match-positions?topK={topK}&ensureStandardized={ensure}",
                        resumeId, topK, ensureStandardized)
                .exchangeToMono(response -> {
                    if (response.statusCode().isError()) {
                        return response.bodyToMono(String.class)
                                .doOnNext(body -> log.warn("Python service returned error status {}: {}",
                                        response.statusCode(), body))
                                .switchIfEmpty(Mono.just(String.format(
                                        "{\"code\":%d,\"data\":null,\"msg\":\"AI服务返回%d错误\"}",
                                        response.statusCode().value(), response.statusCode().value())));
                    }
                    return response.bodyToMono(String.class)
                            .doOnNext(body -> log.debug("Python service response length: {}",
                                    body != null ? body.length() : 0));
                });
    }
}
