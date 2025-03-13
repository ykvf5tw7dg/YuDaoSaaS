package cn.iocoder.yudao.framework.common.util.date;

import java.nio.charset.Charset;
import java.util.Calendar;
import java.util.Locale;
import java.util.TimeZone;

/**
 *
 *
 * @author 范劲松
 * @date 2022/08/06 13:17
 */
public class LocaleUtil {

    public static final TimeZone TIMEZONE_UTC = TimeZone.getTimeZone("UTC");
    public static final Charset CHARSET_1252 = Charset.forName("CP1252");
    private static final ThreadLocal<TimeZone> USER_TIME_ZONE = new ThreadLocal();
    private static final ThreadLocal<Locale> USER_LOCALE = new ThreadLocal();

    private LocaleUtil() {
    }

    public static void setUserTimeZone(TimeZone timezone) {
        USER_TIME_ZONE.set(timezone);
    }

    public static TimeZone getUserTimeZone() {
        TimeZone timeZone = USER_TIME_ZONE.get();
        return timeZone != null ? timeZone : TimeZone.getDefault();
    }

    public static void resetUserTimeZone() {
        USER_TIME_ZONE.remove();
    }

    public static void setUserLocale(Locale locale) {
        USER_LOCALE.set(locale);
    }

    public static Locale getUserLocale() {
        Locale locale = USER_LOCALE.get();
        return locale != null ? locale : Locale.getDefault();
    }

    public static void resetUserLocale() {
        USER_LOCALE.remove();
    }

    public static Calendar getLocaleCalendar() {
        return getLocaleCalendar(getUserTimeZone());
    }

    public static Calendar getLocaleCalendar(int year, int month, int day) {
        return getLocaleCalendar(year, month, day, 0, 0, 0);
    }

    public static Calendar getLocaleCalendar(int year, int month, int day, int hour, int minute, int second) {
        Calendar cal = getLocaleCalendar();
        cal.set(year, month, day, hour, minute, second);
        cal.clear(14);
        return cal;
    }

    public static Calendar getLocaleCalendar(TimeZone timeZone) {
        return Calendar.getInstance(timeZone, getUserLocale());
    }

}
