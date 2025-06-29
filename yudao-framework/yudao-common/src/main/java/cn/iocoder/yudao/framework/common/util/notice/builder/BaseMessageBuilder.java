package cn.iocoder.yudao.framework.common.util.notice.builder;

import lombok.extern.slf4j.Slf4j;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
@Slf4j
public abstract class BaseMessageBuilder<T extends BaseMessageBuilder<T>> {
    protected Map<String, Object> at = new HashMap<>();
    protected String title;
    public T setTitle(String title) {
        this.title = title;
        return self();
    }

    /**
     * @param mobiles 在content里添加@人的手机号，且只有在群内的成员才可被@，非群内成员手机号会被脱敏。
     * @return
     */
    public T atMobiles(List<String> mobiles) {
        at.put("atMobiles", mobiles);
        return self();
    }

    /**
     * @param userIds 在content里添加@人的userId。
     * @return
     */
    public T atUserIds(List<String> userIds) {
        at.put("atUserIds", userIds);
        return self();
    }

    /**
     * @param isAtAll 是否@所有人。
     * @return
     */
    public T isAtAll(Boolean isAtAll) {
        at.put("isAtAll", isAtAll);
        return self();
    }

    protected abstract T self();


    /**
     * 生成带颜色的文本字符串
     * @param text 文本内容
     * @param color 颜色
     * @return 带颜色的文本
     */
    public static String colorText(final String text, final String color) {
        return String.format("<font color=\"%s\">%s</font>", color, text);
    }

    /**
     * 红色 #FF0000
     */
    public static String colorTextRed(String text) {
        return colorText(text, "#FF0000");
    }
    public static String colorTextRed(String key,String value) {
        return colorText(key, "#FF0000") + ":" + colorText(value, "#FF0000");
    }

    /**
     * 绿色 #00FF00
     */
    public static String colorTextGreen(String text) {
        return colorText(text, "#00FF00");
    }

    /**
     * 蓝色 #0000FF
     */
    public static String colorTextBlue(String text) {
        return colorText(text, "#0000FF");
    }

    /**
     * 橙色 #FFA500
     */
    public static String colorTextOrange(String text) {
        return colorText(text, "#FFA500");
    }

    /**
     * 紫色 #800080
     */
    public static String colorTextPurple(String text) {
        return colorText(text, "#800080");
    }

    /**
     * 灰色 #808080
     */
    public static String colorTextGray(String text) {
        return colorText(text, "#808080");
    }

    /**
     * 黑色 #000000
     */
    /**
     * 黄色 #FFFF00
     */
    public static String colorTextYellow(String text) {
        return colorText(text, "#FFFF00");
    }

    /**
     * 粉红色 #FFC0CB
     */
    public static String colorTextPink(String text) {
        return colorText(text, "#FFC0CB");
    }

    /**
     * 深红色 #8B0000
     */
    public static String colorTextDarkRed(String text) {
        return colorText(text, "#8B0000");
    }

    /**
     * 海蓝色 #4682B4
     */
    public static String colorTextSteelBlue(String text) {
        return colorText(text, "#4682B4");
    }

    /**
     * 棕色 #A52A2A
     */
    public static String colorTextBrown(String text) {
        return colorText(text, "#A52A2A");
    }
    public static String colorTextBlack(String text) {
        return colorText(text, "#000000");
    }
    public static String boldText(final String text) {
        return String.format("**%s**", text);
    }

    public abstract Map<String, Object> build();

}
