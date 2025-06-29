package cn.iocoder.yudao.framework.common.util.notice.builder;

import java.util.Map;

public class DDMarkdownMessageBuilder extends DDBaseMessageBuilder<DDMarkdownMessageBuilder> {
    private final StringBuilder content = new StringBuilder();

    /**
     * 添加普通键值对
     * @param key
     * @param value
     * @return
     */
    public DDMarkdownMessageBuilder addContent(final String key, final String value) {
        this.content.append("\n> ").append(key).append("：").append(value).append("\n");
        return this;
    }
    public DDMarkdownMessageBuilder addContentRed(final String key, final String value) {
        this.content.append("\n> ").append(colorTextRed(key)).append("：").append(colorTextRed(value)).append("\n");
        return this;
    }
    public DDMarkdownMessageBuilder addContentBlue(final String key, final String value) {
        this.content.append("\n> ").append(colorTextBlue(key)).append("：").append(colorTextBlue(value)).append("\n");
        return this;
    }
    public DDMarkdownMessageBuilder addContentGreen(final String key, final String value) {
        this.content.append("\n> ").append(colorTextGreen(key)).append("：").append(colorTextGreen(value)).append("\n");
        return this;
    }
    public DDMarkdownMessageBuilder addContentGray(final String key, final String value) {
        this.content.append("\n> ").append(colorTextGray(key)).append("：").append(colorTextGray(value)).append("\n");
        return this;
    }
    public DDMarkdownMessageBuilder addContentOrange(final String key, final String value) {
        this.content.append("\n> ").append(colorTextOrange(key)).append("：").append(colorTextOrange(value)).append("\n");
        return this;
    }

    /**
     * 添加纯文本行
     * @param key
     * @return
     */
    public DDMarkdownMessageBuilder addContent(final String key) {
        this.content.append("\n>").append(key).append("\n");
        return this;
    }

    /**
     * 添加图片
     * @param imageUrl
     * @return
     */
    public DDMarkdownMessageBuilder addImage(final String imageUrl) {
        this.content.append("![]( ").append(imageUrl).append(" )\n");
        return this;
    }


    /**
     * 添加带描述的图片
     * @param alt
     * @param imageUrl
     * @return
     */
    public DDMarkdownMessageBuilder addImageWithAlt(final String alt, final String imageUrl) {
        this.content.append("![").append(alt).append("](").append(imageUrl).append(")\n");
        return this;
    }

    /**
     * @return 消息类型，此时固定为：markdown。
     */
    @Override
    String getMessageType() {
        return MsgType.markdown.name();
    }

    /**
     * markdown格式的消息。
     * @param markdownContent
     */
    @Override
    protected void initContentMap(Map<String, Object> markdownContent) {
        markdownContent.put("text", content);//markdown格式的消息。
        markdownContent.put("title", title);//首屏会话透出的展示内容。
    }

    @Override
    protected DDMarkdownMessageBuilder self() {
        return this;
    }
}
