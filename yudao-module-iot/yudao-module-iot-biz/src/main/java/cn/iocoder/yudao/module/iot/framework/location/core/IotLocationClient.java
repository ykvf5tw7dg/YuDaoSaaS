package cn.iocoder.yudao.module.iot.framework.location.core;

import cn.iocoder.yudao.module.iot.framework.location.core.dto.IotLocationRespDTO;

/**
 * IoT 位置服务客户端接口
 *
 * 抽象的位置服务接口，支持多种位置服务提供商实现
 *
 * @author alwayssuper
 */
public interface IotLocationClient {

    /**
     * IP定位服务：根据IP地址获取位置信息
     *
     * @param ip IP地址
     * @return 位置信息
     */
    IotLocationRespDTO getLocationByIp(String ip);

    /**
     * 获取位置服务提供商名称
     *
     * @return 提供商名称
     */
    String getProviderName();

}