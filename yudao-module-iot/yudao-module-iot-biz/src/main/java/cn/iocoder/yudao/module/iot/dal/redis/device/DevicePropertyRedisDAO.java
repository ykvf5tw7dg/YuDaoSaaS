package cn.iocoder.yudao.module.iot.dal.redis.device;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.map.MapUtil;
import cn.hutool.core.util.StrUtil;
import cn.iocoder.yudao.framework.common.util.json.JsonUtils;
import cn.iocoder.yudao.module.iot.dal.dataobject.device.IotDeviceDO;
import cn.iocoder.yudao.module.iot.dal.dataobject.device.IotDevicePropertyDO;
import jakarta.annotation.Resource;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.stereotype.Repository;

import java.math.BigDecimal;
import java.time.Duration;
import java.util.Collections;
import java.util.List;
import java.util.Map;

import static cn.iocoder.yudao.framework.common.util.collection.CollectionUtils.convertMap;
import static cn.iocoder.yudao.module.iot.dal.redis.RedisKeyConstants.DEVICE_PROPERTY;

/**
 * {@link IotDevicePropertyDO} 的 Redis DAO
 */
@Repository
@Slf4j
public class DevicePropertyRedisDAO {

    public static final String GEOLOCATION_IDENTIFIER = "GeoLocation";

    @Resource
    private StringRedisTemplate stringRedisTemplate;

    public Map<String, IotDevicePropertyDO> get(Long id) {
        String redisKey = formatKey(id);
        Map<Object, Object> entries = stringRedisTemplate.opsForHash().entries(redisKey);
        if (CollUtil.isEmpty(entries)) {
            return Collections.emptyMap();
        }
        return convertMap(entries.entrySet(),
                entry -> (String) entry.getKey(),
                entry -> JsonUtils.parseObject((String) entry.getValue(), IotDevicePropertyDO.class));
    }

    public void putAll(Long id, Map<String, IotDevicePropertyDO> properties) {
        if (CollUtil.isEmpty(properties)) {
            return;
        }
        String redisKey = formatKey(id);
        stringRedisTemplate.opsForHash().putAll(redisKey, convertMap(properties.entrySet(),
                Map.Entry::getKey,
                entry -> JsonUtils.toJsonString(entry.getValue())));
    }

    private static String formatKey(Long id) {
        return String.format(DEVICE_PROPERTY, id);
    }

    /**
     * 获取设备定位坐标（经纬度）
     *
     * @param device 设备信息
     * @return 经纬度数组 [纬度, 经度]，如果没有则返回null
     */
    public BigDecimal[] getDeviceLocationCoordinate(IotDeviceDO device) {
        try {
            // 获取设备所有属性
            Map<String, IotDevicePropertyDO> properties = get(device.getId());
            if (CollUtil.isEmpty(properties)) {
                return null;
            }

            // 1. 优先查询标准GeoLocation
            BigDecimal[] standardLocation = getStandardLocationFromProperties(properties);
            if (standardLocation != null) {
                return standardLocation;
            }

            // 2. 降级查询自定义经纬度字段
            return getCustomLocationFromProperties(properties);

        } catch (Exception e) {
            log.warn("[getDeviceLocationCoordinate][获取设备定位坐标失败] deviceId={}, error={}",
                    device.getId(), e.getMessage());
            return null;
        }
    }

    /**
     * 从属性Map中获取标准GeoLocation定位坐标
     */
    private BigDecimal[] getStandardLocationFromProperties(Map<String, IotDevicePropertyDO> properties) {
        IotDevicePropertyDO geoLocationProperty = properties.get(GEOLOCATION_IDENTIFIER);
        if (geoLocationProperty == null || geoLocationProperty.getValue() == null) {
            return null;
        }

        if (geoLocationProperty.getValue() instanceof Map) {
            @SuppressWarnings("unchecked")
            Map<String, Object> locationMap = (Map<String, Object>) geoLocationProperty.getValue();
            BigDecimal longitude = convertToBigDecimal(locationMap.get("Longitude"));
            BigDecimal latitude = convertToBigDecimal(locationMap.get("Latitude"));

            if (longitude != null && latitude != null) {
                return new BigDecimal[]{latitude, longitude};
            }
        }
        return null;
    }

    /**
     * 从属性Map中获取自定义经纬度字段坐标
     */
    private BigDecimal[] getCustomLocationFromProperties(Map<String, IotDevicePropertyDO> properties) {
        BigDecimal latitude = null;
        BigDecimal longitude = null;

        // 遍历所有属性，查找经纬度字段
        for (Map.Entry<String, IotDevicePropertyDO> entry : properties.entrySet()) {
            String identifier = entry.getKey();
            IotDevicePropertyDO property = entry.getValue();

            if (property == null || property.getValue() == null) {
                continue;
            }

            // 根据字段名称判断是经度还是纬度
            if (isLatitudeField(identifier)) {
                latitude = convertToBigDecimal(property.getValue());
            } else if (isLongitudeField(identifier)) {
                longitude = convertToBigDecimal(property.getValue());
            }
        }

        if (latitude != null && longitude != null) {
            return new BigDecimal[]{latitude, longitude};
        }
        return null;
    }

    /**
     * 判断是否为纬度字段
     */
    private boolean isLatitudeField(String identifier) {
        if (StrUtil.isBlank(identifier)) {
            return false;
        }
        String lowerIdentifier = identifier.toLowerCase();
        return lowerIdentifier.contains("lat") ||
               lowerIdentifier.contains("纬度") ||
               lowerIdentifier.equalsIgnoreCase("Latitude");
    }

    /**
     * 判断是否为经度字段
     */
    private boolean isLongitudeField(String identifier) {
        if (StrUtil.isBlank(identifier)) {
            return false;
        }
        String lowerIdentifier = identifier.toLowerCase();
        return lowerIdentifier.contains("lng") ||
               lowerIdentifier.contains("lon") ||
               lowerIdentifier.contains("经度") ||
               lowerIdentifier.equalsIgnoreCase("Longitude");
    }

    /**
     * 将值转换为BigDecimal
     */
    private BigDecimal convertToBigDecimal(Object value) {
        if (value instanceof BigDecimal) {
            return (BigDecimal) value;
        } else if (value instanceof Number) {
            return BigDecimal.valueOf(((Number) value).doubleValue());
        } else if (value instanceof String) {
            try {
                return new BigDecimal((String) value);
            } catch (NumberFormatException e) {
                log.debug("[convertToBigDecimal][字符串转BigDecimal失败] value={}", value);
                return null;
            }
        }
        return null;
    }

}
