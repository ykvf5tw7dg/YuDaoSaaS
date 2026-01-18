package cn.iocoder.yudao.module.iot.framework.location.core.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;

/**
 * 百度地图IP定位响应DTO
 *
 * @author alwayssuper
 */
@Data
public class BaiduMapIpLocationRespDTO {

   //TODO:讨论：这个貌似不能取消，这个是用来接收百度相关api返回值的，返回格式里应该带这个字段
    /**
     * 返回状态码
     * 0 - 成功
     */
    private Integer status;

    /**
     * 位置信息
     */
    private Content content;

    @Data
    public static class Content {

        /**
         * 详细地址信息
         */
        private String address;

        /**
         * 地址详情
         */
        @JsonProperty("address_detail")
        private AddressDetail addressDetail;

        /**
         * 位置坐标
         */
        private Point point;

    }

    @Data
    public static class AddressDetail {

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
        @JsonProperty("street_number")
        private String streetNumber;

        /**
         * 城市编码
         */
        @JsonProperty("city_code")
        private Integer cityCode;

    }

    @Data
    public static class Point {

        /**
         * 纬度
         */
        private String y;

        /**
         * 经度
         */
        private String x;

    }

}