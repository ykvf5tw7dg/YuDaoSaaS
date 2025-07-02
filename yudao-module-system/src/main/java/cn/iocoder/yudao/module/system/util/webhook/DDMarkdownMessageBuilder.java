package cn.iocoder.yudao.module.system.util.webhook;

import cn.iocoder.yudao.module.system.util.webhook.builder.MarkdownMessageBuilder;

import java.util.Map;

/**
 * @author binny1024
 * {@code @datetime} 2025/6/30 12:56
 */
public class DDMarkdownMessageBuilder extends MarkdownMessageBuilder {
    @Override
    public String getMessageTypeKey() {
        return "msgtype";
    }

    /**
     * markdown格式的消息。
     * @param markdownContent
     */
    @Override
    protected void initContentMsgData(Map<String, Object> markdownContent) {
        markdownContent.put("text", content);//markdown格式的消息。
        markdownContent.put("title", title);//首屏会话透出的展示内容。
        markdownContent.put("content", content);//兼容微信
    }

    @Override
    public String newLineFormat() {
        return "\n> ";
    }
}
