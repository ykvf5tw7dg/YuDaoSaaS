package cn.iocoder.yudao.module.haoka.api.liantong.util;

import java.text.SimpleDateFormat;
import java.util.Date;

/**
 * 日期工具类
 *
 * @author yandq
 * @since 2022-03-28
 */
public class DateUtils {

    private final static String PATTERN = "yyyy-MM-dd HH:mm:ss.SSS";

    public static String format(Date date, String pattern) {
        return new SimpleDateFormat(pattern).format(date);
    }

    public static String format(Date date) {
        return format(date, PATTERN);
    }
}
