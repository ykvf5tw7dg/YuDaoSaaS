package cn.iocoder.yudao.module.iot.framework.baidumap.core.impl;

import cn.hutool.core.util.StrUtil;
import cn.iocoder.yudao.module.iot.framework.baidumap.config.BaiduMapProperties;
import cn.iocoder.yudao.module.iot.framework.baidumap.core.BaiduMapClient;
import cn.iocoder.yudao.module.iot.framework.baidumap.core.dto.BaiduMapIpLocationRespDTO;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.web.client.RestTemplate;
import org.springframework.web.util.UriComponentsBuilder;

import static cn.iocoder.yudao.framework.common.exception.util.ServiceExceptionUtil.exception;
import static cn.iocoder.yudao.module.iot.enums.ErrorCodeConstants.BAIDU_MAP_API_ERROR;

/**
 * 百度地图客户端实现类
 *
 * @author alwayssuper
 */
@Slf4j
@RequiredArgsConstructor
public class BaiduMapClientImpl implements BaiduMapClient {

    private final BaiduMapProperties properties;
    private final RestTemplate restTemplate;

    @Override
    public BaiduMapIpLocationRespDTO getLocationByIp(String ip) {
        if (StrUtil.isBlank(ip)) {
            log.warn("[getLocationByIp][IP地址为空]");
            return null;
        }

        try {
            // 构建请求URL
            String url = UriComponentsBuilder.fromPath("/location/ip")
                    .queryParam("ak", properties.getAk())
                    .queryParam("ip", ip)
                    .queryParam("coor", "bd09ll") // 坐标类型：百度经纬度坐标
                    .build()
                    .toUriString();

            // 发送请求
            ResponseEntity<BaiduMapIpLocationRespDTO> response = restTemplate.getForEntity(
                    url, BaiduMapIpLocationRespDTO.class);

            BaiduMapIpLocationRespDTO result = response.getBody();
            log.debug("[getLocationByIp][IP({}) 定位结果({})]", ip, result);

            // 检查响应状态
            if (result == null || !Integer.valueOf(0).equals(result.getStatus())) {
                log.error("[getLocationByIp][IP({}) 定位失败，状态码({})]", ip,
                        result != null ? result.getStatus() : "null");
                throw exception(BAIDU_MAP_API_ERROR);
            }

            return result;
        } catch (Exception e) {
            log.error("[getLocationByIp][IP({}) 定位异常]", ip, e);
            throw exception(BAIDU_MAP_API_ERROR);
        }
    }

}