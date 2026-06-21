package cn.iocoder.yudao.module.shop.framework.job;

import org.springframework.util.StringUtils;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

/**
 * Parser for Shop job handler parameters.
 */
public final class ShopJobParamUtils {

    private ShopJobParamUtils() {
    }

    public static Integer getPositiveInt(String param, String keyName) {
        if (!StringUtils.hasText(param) || !StringUtils.hasText(keyName)) {
            return null;
        }
        String trimmed = param.trim();
        if (trimmed.matches("\\d+")) {
            return toPositiveInt(trimmed);
        }
        Pattern pattern = Pattern.compile("(?:^|[\\s,;{])\"?" + Pattern.quote(keyName)
                + "\"?\\s*[:=]\\s*\"?(\\d+)\"?", Pattern.CASE_INSENSITIVE);
        Matcher matcher = pattern.matcher(trimmed);
        if (!matcher.find()) {
            return null;
        }
        return toPositiveInt(matcher.group(1));
    }

    private static Integer toPositiveInt(String rawValue) {
        try {
            int value = Integer.parseInt(rawValue);
            return value > 0 ? value : null;
        } catch (NumberFormatException ex) {
            return null;
        }
    }

}
