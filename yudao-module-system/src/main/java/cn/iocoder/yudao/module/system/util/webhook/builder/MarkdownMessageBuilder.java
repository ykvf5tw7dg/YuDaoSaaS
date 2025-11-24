package cn.iocoder.yudao.module.system.util.webhook.builder;

public abstract class MarkdownMessageBuilder extends BaseMessageBuilder<MarkdownMessageBuilder> {
    protected final StringBuilder content = new StringBuilder();

    /**
     * @return 换行格式
     */
    public String newLineFormat() {
        return "\n> ";
    }
    public MarkdownMessageBuilder addContent(final String key, final String value) {
        this.content.append(newLineFormat()).append(key).append("：").append(value).append("\n");
        return this;
    }
    public MarkdownMessageBuilder addContentRed(final String key, final String value) {
        this.content.append(newLineFormat()).append(colorTextRed(key)).append("：").append(colorTextRed(value)).append("\n");
        return this;
    }
    public MarkdownMessageBuilder addContentBlue(final String key, final String value) {
        this.content.append(newLineFormat()).append(colorTextBlue(key)).append("：").append(colorTextBlue(value)).append("\n");
        return this;
    }
    public MarkdownMessageBuilder addContentGreen(final String key, final String value) {
        this.content.append(newLineFormat()).append(colorTextGreen(key)).append("：").append(colorTextGreen(value)).append("\n");
        return this;
    }
    public MarkdownMessageBuilder addContentGray(final String key, final String value) {
        this.content.append(newLineFormat()).append(colorTextGray(key)).append("：").append(colorTextGray(value)).append("\n");
        return this;
    }
    public MarkdownMessageBuilder addContentOrange(final String key, final String value) {
        this.content.append(newLineFormat()).append(colorTextOrange(key)).append("：").append(colorTextOrange(value)).append("\n");
        return this;
    }

    /**
     * 文本加粗
     * @param text 文本内容
     * @return
     */
    public static String boldText(final String text) {
        return String.format("** %s **", text);
    }
    /**
     * 文本着色
     * @param text 文本内容
     * @param color 颜色
     * @return
     */
    public static String colorText(final String text, final String color) {
        return String.format("<font color='%s'>%s</font>", color, text);
    }
    /**
     * 添加纯文本行
     * @param key
     * @return
     */
    public MarkdownMessageBuilder addContent(final String key) {
        this.content.append(newLineFormat()).append(key).append("\n");
        return this;
    }

    /**
     * 添加图片
     * @param imageUrl
     * @return
     */
    public MarkdownMessageBuilder addImage(final String imageUrl) {
        this.content.append("![]( ").append(imageUrl).append(" )\n");
        return this;
    }


    /**
     * 添加带描述的图片
     * @param alt
     * @param imageUrl
     * @return
     */
    public MarkdownMessageBuilder addImageWithAlt(final String alt, final String imageUrl) {
        this.content.append("![").append(alt).append("](").append(imageUrl).append(")\n");
        return this;
    }

    /**
     * @return 消息类型，此时固定为：markdown。
     */
    @Override
    public String getMessageTypeValue() {
        return MsgType.markdown.name();
    }


    @Override
    protected MarkdownMessageBuilder self() {
        return this;
    }
}
