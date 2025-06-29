package cn.iocoder.yudao.framework.common.util.notice.builder;

import java.util.HashMap;
import java.util.Map;

public class DDActionCardMessageBuilder extends DDBaseMessageBuilder<DDActionCardMessageBuilder> {
    private final Map<String, Object> content = new HashMap<>();



    public DDActionCardMessageBuilder title(String title) {
        content.put("title", title);
        return this;
    }

    public DDActionCardMessageBuilder text(String text) {
        content.put("text", text);
        return this;
    }

    public DDActionCardMessageBuilder btnOrientation(String orientation) {
        content.put("btnOrientation", orientation); // "0" or "1"
        return this;
    }

    public DDActionCardMessageBuilder singleAction(String btnText, String actionUrl) {
        Map<String, Object> singleAction = new HashMap<>();
        singleAction.put("title", btnText);
        singleAction.put("actionURL", actionUrl);
        content.put("singleAction", singleAction);
        return this;
    }

    @Override
    String getMessageType() {
        return MsgType.actionCard.name();
    }

    public final Map<String, Object> build() {
        Map<String, Object> message = new HashMap<>();
        message.put(MSG_TYPE_KEY, MsgType.actionCard.name());
        message.put(MsgType.actionCard.name(), content);
        if (!at.isEmpty()) {
            message.put("at", at);
        }
        return message;
    }

    @Override
    protected void initContentMap(Map<String, Object> markdownContent) {

    }


    @Override
    protected DDActionCardMessageBuilder self() {
        return this;
    }
}
