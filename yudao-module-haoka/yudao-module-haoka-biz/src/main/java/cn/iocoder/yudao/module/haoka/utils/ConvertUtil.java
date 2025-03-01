package cn.iocoder.yudao.module.haoka.utils;

import java.math.BigDecimal;
import java.time.Instant;
import java.time.LocalDateTime;
import java.time.ZoneId;

/**
 * 时间戳转时间工具类
 * @author xiongxiong
 */
public class ConvertUtil {

    public static LocalDateTime timestampToLocalDateTime(Long timestampInSeconds) {
        // 转换为 LocalDateTime（指定时区）
        return timestampToLocalDateTimeByZoneId(timestampInSeconds, ZoneId.of("Asia/Shanghai"));
    }

    public static LocalDateTime timestampToLocalDateTimeByZoneId(Long timestampInSeconds, ZoneId zoneId) {
        // 将时间戳从秒转换为毫秒
        Long timestampInMilliseconds = timestampInSeconds * 1000;

        // 将时间戳转换为 Instant
        Instant instant = Instant.ofEpochMilli(timestampInMilliseconds);

        // 转换为 LocalDateTime（指定时区）
        return instant.atZone(zoneId).toLocalDateTime();
    }

    public static BigDecimal convertFenToYuan(long amountInFen) {
        // 使用 BigDecimal 确保精度
        return new BigDecimal(amountInFen).divide(new BigDecimal(100));
    }
}
