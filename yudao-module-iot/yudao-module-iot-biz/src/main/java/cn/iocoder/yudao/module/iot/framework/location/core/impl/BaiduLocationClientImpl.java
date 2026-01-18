package cn.iocoder.yudao.module.iot.framework.location.core.impl;

import cn.hutool.core.util.StrUtil;
import cn.iocoder.yudao.module.iot.framework.location.config.BaiduMapProperties;
import cn.iocoder.yudao.module.iot.framework.location.core.IotLocationClient;
import cn.iocoder.yudao.module.iot.framework.location.core.dto.BaiduMapIpLocationRespDTO;
import cn.iocoder.yudao.module.iot.framework.location.core.dto.IotLocationRespDTO;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.web.client.RestTemplate;
import org.springframework.web.util.UriComponentsBuilder;

/**
 * 百度地图位置服务客户端实现类
 *
 * @author alwayssuper
 */
@Slf4j
@RequiredArgsConstructor
public class BaiduLocationClientImpl implements IotLocationClient {

    private static final String PROVIDER_NAME = "百度地图";

    private final BaiduMapProperties properties;
    private final RestTemplate restTemplate;

    @Override
    public IotLocationRespDTO getLocationByIp(String ip) {
        if (StrUtil.isBlank(ip)) {
            log.warn("[getLocationByIp][IP地址为空]");
            return IotLocationRespDTO.error(PROVIDER_NAME, "IP地址为空");
        }

        try {
            // 构建请求URL
            String url = UriComponentsBuilder.fromHttpUrl(properties.getBaseUrl())
                    .path("/location/ip")
                    .queryParam("ak", properties.getAccessKey())
                    .queryParam("ip", ip)
                    .queryParam("coor", "bd09ll") // 坐标类型：百度经纬度坐标
                    .build()
                    .toUriString();

            // 发送请求
            ResponseEntity<BaiduMapIpLocationRespDTO> response = restTemplate.getForEntity(
                    url, BaiduMapIpLocationRespDTO.class);

            BaiduMapIpLocationRespDTO baiduResult = response.getBody();
            log.debug("[getLocationByIp][IP({}) 定位结果({})]", ip, baiduResult);

            // 检查响应状态
            if (baiduResult == null || !Integer.valueOf(0).equals(baiduResult.getStatus())) {
                String errorMsg = String.format("百度地图API调用失败，状态码：%s",
                        baiduResult != null ? baiduResult.getStatus() : "null");
                log.error("[getLocationByIp][IP({}) 定位失败，状态码({})]", ip,
                        baiduResult != null ? baiduResult.getStatus() : "null");
                return IotLocationRespDTO.error(PROVIDER_NAME, errorMsg);
            }

            // 转换为通用格式
            return convertToIotLocationResp(baiduResult);

        } catch (Exception e) {
            log.error("[getLocationByIp][IP({}) 定位异常]", ip, e);
            return IotLocationRespDTO.error(PROVIDER_NAME, "位置服务调用异常：" + e.getMessage());
        }
    }

    @Override
    public String getProviderName() {
        return PROVIDER_NAME;
    }

    /**
     * 将百度地图响应转换为通用格式
     *
     * @param baiduResult 百度地图响应
     * @return 通用位置响应
     */
    private IotLocationRespDTO convertToIotLocationResp(BaiduMapIpLocationRespDTO baiduResult) {
        IotLocationRespDTO result = IotLocationRespDTO.success(PROVIDER_NAME);

        if (baiduResult.getContent() != null) {
            BaiduMapIpLocationRespDTO.Content content = baiduResult.getContent();

            // 设置基本地址信息
            result.setAddress(content.getAddress());

            // 设置详细地址信息
            if (content.getAddressDetail() != null) {
                BaiduMapIpLocationRespDTO.AddressDetail detail = content.getAddressDetail();
                result.setProvince(detail.getProvince());
                result.setCity(detail.getCity());
                result.setDistrict(detail.getDistrict());
                result.setStreet(detail.getStreet());
                result.setStreetNumber(detail.getStreetNumber());
                result.setCityCode(detail.getCityCode());
            }

            // 设置坐标信息
            if (content.getPoint() != null) {
                BaiduMapIpLocationRespDTO.Point point = content.getPoint();
                result.setLongitude(point.getX());
                result.setLatitude(point.getY());
            }
        }

        return result;
    }

}