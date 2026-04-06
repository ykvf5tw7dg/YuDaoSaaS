package com.jyc.module.recruit.service;

import cn.iocoder.yudao.framework.common.util.json.JsonUtils;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import org.springframework.util.DigestUtils;
import org.springframework.util.StringUtils;
import org.springframework.web.client.RestTemplate;
import org.springframework.web.util.UriUtils;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.nio.charset.StandardCharsets;
import java.util.HashMap;
import java.util.Map;

/**
 * 腾讯云GIS服务
 */
@Component
@Slf4j
public class TencentGisService {

    @Value("${tencent.gis.key:}")
    private String apiKey;

    @Value("${tencent.gis.secret:}")
    private String apiSecret;

    @Value("${tencent.gis.endpoint:https://apis.map.qq.com}")
    private String endpoint;

    private static final String GEOCODER_PATH = "/ws/geocoder/v1/";

    private final RestTemplate restTemplate;

    public TencentGisService(RestTemplate restTemplate) {
        this.restTemplate = restTemplate;
    }

    private static final int SCALE = 8;
    private static final RoundingMode ROUNDING_MODE = RoundingMode.HALF_UP;

    /**
     * 根据地址获取经纬度
     *
     * @param address 地址
     * @return 包含 latitude 和 longitude（BigDecimal）的 Map，如果获取失败返回 null
     */
    public Map<String, BigDecimal> getCoordinates(String address) {
        if (!StringUtils.hasText(apiKey)) {
            log.warn("腾讯云GIS API密钥未配置，跳过经纬度获取");
            return null;
        }

        if (!StringUtils.hasText(address)) {
            log.warn("地址为空，跳过经纬度获取");
            return null;
        }

        try {
            // 参数按 ASCII 升序排列：address < key
            String sortedParams = "address=" + address + "&key=" + apiKey;

            // 若配置了 SK，计算签名
            String sig = null;
            if (StringUtils.hasText(apiSecret)) {
                // sig = MD5(路径 + "?" + 排序后参数 + SK)，小写
                String sigSource = GEOCODER_PATH + "?" + sortedParams + apiSecret;
                sig = DigestUtils.md5DigestAsHex(sigSource.getBytes(StandardCharsets.UTF_8));
            }

            // 构建最终请求 URL
            String url = endpoint + GEOCODER_PATH + "?" + sortedParams;
            if (sig != null) {
                url += "&sig=" + sig;
            }

            log.debug("调用腾讯云GIS接口: {}", url);

            // 发送请求
            String response = restTemplate.getForObject(url, String.class);

            // 解析响应
            Map<String, Object> responseMap = JsonUtils.parseObject(response, Map.class);

            if (responseMap == null) {
                log.error("腾讯云GIS接口返回空响应");
                return null;
            }

            Integer status = (Integer) responseMap.get("status");
            if (status != null && status == 0) {
                Map<String, Object> result = (Map<String, Object>) responseMap.get("result");
                if (result != null) {
                    Map<String, Object> location = (Map<String, Object>) result.get("location");
                    if (location != null) {
                        BigDecimal lat = BigDecimal.valueOf(((Number) location.get("lat")).doubleValue())
                                .setScale(SCALE, ROUNDING_MODE);
                        BigDecimal lng = BigDecimal.valueOf(((Number) location.get("lng")).doubleValue())
                                .setScale(SCALE, ROUNDING_MODE);

                        Map<String, BigDecimal> coordinates = new HashMap<>();
                        coordinates.put("latitude", lat);
                        coordinates.put("longitude", lng);

                        log.info("成功获取地址'{}'的经纬度: latitude={}, longitude={}", address, lat, lng);
                        return coordinates;
                    }
                }
            } else {
                String message = (String) responseMap.get("message");
                log.error("腾讯云GIS接口调用失败: status={}, message={}", status, message);
            }
        } catch (Exception e) {
            log.error("调用腾讯云GIS接口异常: {}", e.getMessage(), e);
        }

        return null;
    }

    /**
     * 获取API密钥是否已配置
     */
    public boolean isConfigured() {
        return StringUtils.hasText(apiKey);
    }
}
