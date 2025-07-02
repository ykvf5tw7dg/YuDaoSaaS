package cn.iocoder.yudao.module.system.util.webhook.builder;

import java.util.Map;

public class DDLinkMessageBuilder extends DDBaseMessageBuilder<DDLinkMessageBuilder> {
    private String messageUrl;
    private String picUrl;
    private String text;

    public DDLinkMessageBuilder setMessageUrl(String messageUrl) {
        this.messageUrl = messageUrl;
        return this;
    }

    public DDLinkMessageBuilder setPicUrl(String picUrl) {
        this.picUrl = picUrl;
        return this;
    }

    @Override
    public DDLinkMessageBuilder setTitle(String title) {
        this.title = title;
        return this;
    }

    public DDLinkMessageBuilder setText(String text) {
        this.text = text;
        return this;
    }

    @Override
    public String getMessageTypeKey() {
        return "msgtype";
    }

    @Override
    public String getMessageTypeValue() {
        return MsgType.link.name();
    }

    @Override
    protected void initContentMsgData(Map<String, Object>  markdownContent) {
        markdownContent.put("messageUrl", messageUrl);
        markdownContent.put("picUrl", picUrl);
        markdownContent.put("title", title);
        markdownContent.put("text", text);
    }

    @Override
    protected DDLinkMessageBuilder self() {
        return this;
    }
}
