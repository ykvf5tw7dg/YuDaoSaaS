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

    // ===================== 匹配配置管理 =====================

    public Mono<String> getMatchingConfigs() {
        return webClient.get().uri("/recruit/matching-configs")
                .exchangeToMono(this::handleResponse);
    }

    public Mono<String> getMatchingConfigs(String entityType) {
        return webClient.get().uri("/recruit/matching-configs?entity_type=" + entityType)
                .exchangeToMono(this::handleResponse);
    }

    public Mono<String> saveMatchingConfig(String body) {
        return webClient.post().uri("/recruit/matching-configs")
                .bodyValue(body)
                .exchangeToMono(this::handleResponse);
    }

    public Mono<String> updateMatchingConfig(Integer id, String body) {
        return webClient.put().uri("/recruit/matching-configs/" + id)
                .bodyValue(body)
                .exchangeToMono(this::handleResponse);
    }

    public Mono<String> deleteMatchingConfig(Integer id) {
        return webClient.delete().uri("/recruit/matching-configs/" + id)
                .exchangeToMono(this::handleResponse);
    }

    public Mono<String> initMatchingConfigs() {
        return webClient.post().uri("/recruit/matching-configs/init")
                .exchangeToMono(this::handleResponse);
    }

    public Mono<String> resetMatchingConfigs() {
        return webClient.post().uri("/recruit/matching-configs/reset")
                .exchangeToMono(this::handleResponse);
    }

    // ===================== 匹配校准 =====================

    public Mono<String> saveCalibration(String body) {
        return webClient.put().uri("/recruit/calibrations")
                .bodyValue(body)
                .exchangeToMono(this::handleResponse);
    }

    public Mono<String> getResumeCalibrations(Integer resumeId) {
        return webClient.get().uri("/recruit/resumes/" + resumeId + "/calibrations")
                .exchangeToMono(this::handleResponse);
    }

    public Mono<String> generateCrossIndustryNote(String body) {
        return webClient.post().uri("/recruit/cross-industry-note")
                .bodyValue(body)
                .exchangeToMono(this::handleResponse);
    }

    // ===================== 内部辅助 =====================

    private Mono<String> handleResponse(ClientResponse response) {
        if (response.statusCode().isError()) {
            return response.bodyToMono(String.class)
                    .doOnNext(body -> log.warn("Python service error {}: {}",
                            response.statusCode(), body))
                    .flatMap(body -> Mono.error(
                            new RuntimeException("Python service error: " + body)));
        }
        return response.bodyToMono(String.class);
    }
}
