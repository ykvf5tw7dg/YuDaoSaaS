package cn.iocoder.yudao.framework.common.util.notice.builder;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class DDFeedCardMessageBuilder extends DDBaseMessageBuilder<DDFeedCardMessageBuilder> {
    private final Map<String, Object> content = new HashMap<>();



    public DDFeedCardMessageBuilder addLink(Map<String, String> link) {
        List<Map<String, String>> links = (List<Map<String, String>>) content.getOrDefault("links", new ArrayList<>());
        links.add(link);
        content.put("links", links);
        return this;
    }

    @Override
    String getMessageType() {
        return "";
    }

    public Map<String, Object> build() {
        Map<String, Object> message = new HashMap<>();
        message.put(MSG_TYPE_KEY, MsgType.feedCard.name());
        message.put(MsgType.feedCard.name(), content);
        if (!at.isEmpty()) {
            message.put("at", at);
        }
        return message;
    }

    @Override
    protected void initContentMap(Map<String, Object> markdownContent) {

    }


    @Override
    protected DDFeedCardMessageBuilder self() {
        return this;
    }
}
