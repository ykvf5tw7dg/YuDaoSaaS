package cn.iocoder.yudao.module.system.util.webhook.dd;

import cn.iocoder.yudao.module.system.util.webhook.builder.BaseMessageBuilder;

import java.util.Map;

public class DLinkMessageBuilder extends BaseMessageBuilder<DLinkMessageBuilder> {
    private String messageUrl;
    private String picUrl;
    private String text;

    public DLinkMessageBuilder setMessageUrl(String messageUrl) {
        this.messageUrl = messageUrl;
        return this;
    }

    public DLinkMessageBuilder setPicUrl(String picUrl) {
        this.picUrl = picUrl;
        return this;
    }

    @Override
    public DLinkMessageBuilder setTitle(String title) {
        this.title = title;
        return this;
    }

    public DLinkMessageBuilder setText(String text) {
        this.text = text;
        return this;
    }

    @Override
    public String getMessageTypeKey() {
        return MSG_TYPE_KEY;
    }

    @Override
    public String getMessageTypeValue() {
        return MsgType.link.name();
    }

    @Override
    public String getMessageContentKey() {
        return "link";
    }

    @Override
    protected void initContentMsgData(Map<String, Object>  markdownContent) {
        markdownContent.put("messageUrl", messageUrl);
        markdownContent.put("picUrl", picUrl);
        markdownContent.put("title", title);
        markdownContent.put("text", text);
    }

    @Override
    protected DLinkMessageBuilder self() {
        return this;
    }
}
