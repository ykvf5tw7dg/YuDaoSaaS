package com.jyc.module.recruit.config;

import lombok.RequiredArgsConstructor;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.client.SimpleClientHttpRequestFactory;
import org.springframework.http.converter.ByteArrayHttpMessageConverter;
import org.springframework.http.converter.FormHttpMessageConverter;
import org.springframework.http.converter.HttpMessageConverter;
import org.springframework.http.converter.StringHttpMessageConverter;
import org.springframework.http.converter.json.MappingJackson2HttpMessageConverter;
import org.springframework.web.client.RestTemplate;

import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;

/**
 * Python助手服务RestTemplate配置
 */
@Configuration
@RequiredArgsConstructor
public class AssistantRestTemplateConfig {

    private final AssistantProperties assistantProperties;

    @Bean("assistantRestTemplate")
    public RestTemplate assistantRestTemplate() {
        SimpleClientHttpRequestFactory factory = new SimpleClientHttpRequestFactory();
        factory.setConnectTimeout(assistantProperties.getTimeout().getConnect());
        factory.setReadTimeout(assistantProperties.getTimeout().getRead());
        
        RestTemplate restTemplate = new RestTemplate(factory);
        
        // 配置消息转换器，支持multipart/form-data
        List<HttpMessageConverter<?>> messageConverters = new ArrayList<>();
        
        // 支持字符串转换
        messageConverters.add(new StringHttpMessageConverter(StandardCharsets.UTF_8));
        
        // 支持表单数据转换（包括multipart/form-data）
        messageConverters.add(new FormHttpMessageConverter());
        
        // 支持JSON转换
        messageConverters.add(new MappingJackson2HttpMessageConverter());
        
        // 支持字节数组转换（用于文件下载）
        messageConverters.add(new ByteArrayHttpMessageConverter());
        
        restTemplate.setMessageConverters(messageConverters);
        
        return restTemplate;
    }
}
