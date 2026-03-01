package com.jyc.module.labor.client;

import com.jyc.module.labor.config.LaborAssistantProperties;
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

/**
 * Flask助手服务客户端（响应式版本）
 */
@Component
@Slf4j
public class LaborAssistantClient {

    private final LaborAssistantProperties properties;
    private final WebClient webClient;

    public LaborAssistantClient(
            LaborAssistantProperties properties,
            @Qualifier("laborAssistantWebClient") WebClient webClient) {
        this.properties = properties;
        this.webClient = webClient;
    }

    /**
     * 加载邮件配置 - 代理 GET /salary/load-config/{tenant_id}
     *
     * @param tenantId 租户ID
     * @return Flask服务原始响应的Mono
     */
    public Mono<String> loadMailConfig(String tenantId) {
        String url = "/salary/load-config/{tenant_id}";
        
        log.debug("转发加载邮件配置请求到Flask服务, url: {}, tenantId: {}", url, tenantId);
        
        return webClient.get()
                .uri(url, tenantId)
                .retrieve()
                .bodyToMono(String.class)
                .doOnSuccess(response -> {
                    log.debug("Flask服务响应状态: 200, 响应体长度: {}", response != null ? response.length() : 0);
                })
                .onErrorResume(e -> {
                    log.error("转发加载邮件配置请求到Flask服务失败, url: {}, tenantId: {}, 错误: {}", url, tenantId, e.getMessage(), e);
                    return Mono.error(new RuntimeException("转发加载邮件配置请求到Flask服务失败: " + e.getMessage(), e));
                });
    }

    /**
     * 保存邮件配置 - 代理 POST /salary/save-config
     *
     * @param config 邮件配置JSON字符串
     * @return Flask服务原始响应的Mono
     */
    public Mono<String> saveMailConfig(String config) {
        String url = "/salary/save-config";
        
        log.debug("转发保存邮件配置请求到Flask服务, url: {}, 配置长度: {}", url, config != null ? config.length() : 0);
        
        return webClient.post()
                .uri(url)
                .contentType(MediaType.APPLICATION_JSON)
                .bodyValue(config)
                .retrieve()
                .bodyToMono(String.class)
                .doOnSuccess(response -> {
                    log.debug("Flask服务响应状态: 200, 响应体长度: {}", response != null ? response.length() : 0);
                })
                .onErrorResume(e -> {
                    log.error("转发保存邮件配置请求到Flask服务失败, url: {}, 错误: {}", url, e.getMessage(), e);
                    return Mono.error(new RuntimeException("转发保存邮件配置请求到Flask服务失败: " + e.getMessage(), e));
                });
    }

    /**
     * 处理工资文件 - 代理 POST /salary/process-salary-file
     * 支持多文件上传和表单数据
     *
     * @param salaryFileBytes 工资文件字节数组
     * @param salaryFilename 工资文件名
     * @param employeeFileBytes 员工文件字节数组
     * @param employeeFilename 员工文件名
     * @param mailConfigJson 邮件配置JSON字符串
     * @return Flask服务原始响应的Mono
     */
    public Mono<String> processSalaryFile(byte[] salaryFileBytes, String salaryFilename,
                                          byte[] employeeFileBytes, String employeeFilename,
                                          String mailConfigJson) {
        String url = "/salary/process-salary-file";
        
        log.debug("转发处理工资文件请求到Flask服务, url: {}, 工资文件: {}, 员工文件: {}", 
                 url, salaryFilename, employeeFilename);
        
        MultiValueMap<String, Object> body = new LinkedMultiValueMap<>();
        
        // 添加工资文件
        if (salaryFileBytes != null && salaryFileBytes.length > 0 && salaryFilename != null) {
            ByteArrayResource salaryFileResource = new ByteArrayResource(salaryFileBytes) {
                @Override
                public String getFilename() {
                    return salaryFilename;
                }
            };
            body.add("salary-file", salaryFileResource);
            log.debug("添加工资文件到请求, 文件名: {}, 文件大小: {} bytes", salaryFilename, salaryFileBytes.length);
        }
        
        // 添加员工文件
        if (employeeFileBytes != null && employeeFileBytes.length > 0 && employeeFilename != null) {
            ByteArrayResource employeeFileResource = new ByteArrayResource(employeeFileBytes) {
                @Override
                public String getFilename() {
                    return employeeFilename;
                }
            };
            body.add("employee-file", employeeFileResource);
            log.debug("添加员工文件到请求, 文件名: {}, 文件大小: {} bytes", employeeFilename, employeeFileBytes.length);
        }
        
        // 添加邮件配置
        if (mailConfigJson != null && !mailConfigJson.isEmpty()) {
            body.add("mail-config", mailConfigJson);
            log.debug("添加邮件配置到请求: {}", mailConfigJson);
        }
        
        return webClient.post()
                .uri(url)
                .contentType(MediaType.MULTIPART_FORM_DATA)
                .body(BodyInserters.fromMultipartData(body))
                .retrieve()
                .bodyToMono(String.class)
                .doOnSuccess(response -> {
                    log.debug("Flask服务响应状态: 200, 响应体长度: {}", response != null ? response.length() : 0);
                })
                .onErrorResume(e -> {
                    log.error("转发处理工资文件请求到Flask服务失败, url: {}, 错误: {}", url, e.getMessage(), e);
                    return Mono.error(new RuntimeException("转发处理工资文件请求到Flask服务失败: " + e.getMessage(), e));
                });
    }

    /**
     * 通用请求转发方法 - 用于其他需要转发的接口
     *
     * @param method 请求方法 (GET, POST, PUT, DELETE)
     * @param url 请求URL
     * @param body 请求体 (对于POST/PUT)
     * @return Flask服务原始响应的Mono
     */
    public Mono<String> forwardRequest(String method, String url, Object body) {
        log.debug("转发请求到Flask服务, method: {}, url: {}", method, url);
        
        WebClient.RequestBodySpec requestSpec = webClient.method(org.springframework.http.HttpMethod.valueOf(method))
                .uri(url);
        
        if (body != null) {
            requestSpec.contentType(MediaType.APPLICATION_JSON)
                    .bodyValue(body);
        }
        
        return requestSpec.retrieve()
                .bodyToMono(String.class)
                .doOnSuccess(response -> {
                    log.debug("Flask服务响应状态: 200, 响应体长度: {}", response != null ? response.length() : 0);
                })
                .onErrorResume(e -> {
                    log.error("转发请求到Flask服务失败, method: {}, url: {}, 错误: {}", method, url, e.getMessage(), e);
                    return Mono.error(new RuntimeException("转发请求到Flask服务失败: " + e.getMessage(), e));
                });
    }
}