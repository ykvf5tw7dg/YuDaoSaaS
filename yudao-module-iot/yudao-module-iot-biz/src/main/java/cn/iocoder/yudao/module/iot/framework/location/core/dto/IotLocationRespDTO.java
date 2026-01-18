package cn.iocoder.yudao.module.iot.framework.location.core.dto;

import lombok.Data;

/**
 * IoT 位置信息响应 DTO
 *
 * 通用的位置信息响应对象，用于封装不同位置服务提供商的响应
 *
 * @author alwayssuper
 */
@Data
public class IotLocationRespDTO {

    /**
     * 是否成功
     */
    private Boolean success;

    /**
     * 错误信息
     */
    private String errorMessage;

    /**
     * 详细地址信息
     */
    private String address;

    /**
     * 省份
     */
    private String province;

    /**
     * 城市
     */
    private String city;

    /**
     * 区县
     */
    private String district;

    /**
     * 街道
     */
    private String street;

    /**
     * 街道号码
     */
    private String streetNumber;

    /**
     * 城市编码
     */
    private Integer cityCode;

    /**
     * 经度
     */
    private String longitude;

    /**
     * 纬度
     */
    private String latitude;

    /**
     * 位置服务提供商名称
     */
    private String provider;

    /**
     * 创建成功响应
     *
     * @param provider 提供商名称
     * @return 成功响应
     */
    public static IotLocationRespDTO success(String provider) {
        IotLocationRespDTO response = new IotLocationRespDTO();
        response.setSuccess(true);
        response.setProvider(provider);
        return response;
    }

    /**
     * 创建失败响应
     *
     * @param provider 提供商名称
     * @param errorMessage 错误信息
     * @return 失败响应
     */
    public static IotLocationRespDTO error(String provider, String errorMessage) {
        IotLocationRespDTO response = new IotLocationRespDTO();
        response.setSuccess(false);
        response.setProvider(provider);
        response.setErrorMessage(errorMessage);
        return response;
    }

}