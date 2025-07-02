package cn.iocoder.yudao.module.system.util.webhook.builder;

import java.util.Map;

/**
 * @author binny1024
 * {@code @datetime} 2025/6/30 12:57
 */
public class QWMarkdownMessageBuilder extends MarkdownMessageBuilder {

    @Override
    public String getMessageTypeKey() {
        return "msgtype";
    }

    @Override
    protected void initContentMsgData(Map<String, Object> markdownContent) {
        markdownContent.put("content", content.toString());
    }
    @Override
    public String newLineFormat() {
//        return ">";
        return "\n> ";
    }
}
