package com.ruoyi.mes.common.service;

import cn.hutool.crypto.SecureUtil;
import com.ruoyi.mes.common.domain.ApiResponse;
import com.ruoyi.mes.common.domain.ApiResponseNew;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Service;
import org.springframework.util.LinkedMultiValueMap;
import org.springframework.util.MultiValueMap;
import org.springframework.web.reactive.function.BodyInserters;
import org.springframework.web.reactive.function.client.ExchangeStrategies;
import org.springframework.web.reactive.function.client.WebClient;
import reactor.core.publisher.Flux;

import java.util.HashMap;
import java.util.Map;

/**
 * 新标准角阀获取接口 按照updateTime查询
 */
@Service
@Slf4j
public class ValveRestNew {

    private static  final String FACTORY_ID = "5";
    private static  final String FACTORY_CODE = "MS";
    private static  final String BASE_URL = "http://fa09.cn/openApi/production/record/download";

    private final WebClient webClient;

    public ValveRestNew(WebClient.Builder webClientBuilder) {
        this.webClient = webClientBuilder.baseUrl(BASE_URL)
                .exchangeStrategies(ExchangeStrategies.builder()
                        .codecs(clientCodecConfigurer -> clientCodecConfigurer
                                .defaultCodecs()
                                .maxInMemorySize(10*1024*1024))
                        .build())
                .build();
    }

    private String getMD5(String updateTime, String pageSize) {
        String sign = FACTORY_ID + FACTORY_CODE + updateTime + pageSize;
        return SecureUtil.md5(sign);
    }


    public Flux<ApiResponseNew> getValveRestResponse(String updateTime, String pageSize, String qrcodeType) {
        // 构建sign
        String sign = getMD5(updateTime, pageSize);

        Map<String, String> params = new HashMap<>();
        params.put("factoryId", FACTORY_ID);
        params.put("updateTime", updateTime);
        params.put("pageSize", pageSize);
        params.put("qrcodeType", qrcodeType);
        // 准备请求体
        MultiValueMap<String, String> formData = new LinkedMultiValueMap<>();
        params.forEach(formData::add);


        // 发送请求
        return webClient.post()
                .header(HttpHeaders.CONTENT_TYPE, MediaType.MULTIPART_FORM_DATA_VALUE)
                .header("sign", sign)
                .body(BodyInserters.fromFormData(formData))
                .retrieve()
                .bodyToFlux(ApiResponseNew.class);// 处理响应体;

    }

}
