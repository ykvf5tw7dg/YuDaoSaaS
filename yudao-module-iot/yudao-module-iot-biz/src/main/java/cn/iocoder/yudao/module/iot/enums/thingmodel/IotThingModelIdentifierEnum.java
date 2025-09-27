package cn.iocoder.yudao.module.iot.enums.thingmodel;

import lombok.AllArgsConstructor;
import lombok.Getter;

/**
 * IoT 物模型标识符枚举类
 *
 * @author alwayssuper
 */
@AllArgsConstructor
@Getter
public enum IotThingModelIdentifierEnum {

    // ========== 物模型标识符 ==========

    /**
     * 标准地理位置物模型标识符
     */
    GEOLOCATION("GeoLocation", "标准地理位置物模型标识符"),

    // ========== 地理位置属性字段 ==========

    /**
     * 经度字段
     */
    LONGITUDE("Longitude", "经度字段"),

    /**
     * 纬度字段
     */
    LATITUDE("Latitude", "纬度字段"),

    /**
     * 海拔字段
     */
    ALTITUDE("Altitude", "海拔字段"),

    /**
     * 坐标系字段
     */
    COORDINATE_SYSTEM("CoordinateSystem", "坐标系字段");

    /**
     * 标识符值
     */
    private final String identifier;

    /**
     * 描述
     */
    private final String description;

}