package cn.iocoder.yudao.module.iot.framework.baidumap.core;

import cn.iocoder.yudao.module.iot.framework.baidumap.core.dto.BaiduMapIpLocationRespDTO;

/**
 * 百度地图客户端接口
 *
 * @author alwayssuper
 */
public interface BaiduMapClient {

    /**
     * IP定位服务：根据IP地址获取位置信息
     *
     * @param ip IP地址
     * @return 位置信息
     */
    BaiduMapIpLocationRespDTO getLocationByIp(String ip);

}