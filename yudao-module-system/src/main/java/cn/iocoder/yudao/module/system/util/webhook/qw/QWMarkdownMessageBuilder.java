package cn.iocoder.yudao.module.system.util.webhook.qw;

import cn.iocoder.yudao.module.system.util.webhook.builder.MarkdownMessageBuilder;

import java.util.Map;

/**
 * @author binny1024
 * {@code @datetime} 2025/6/30 12:57
 * {
 *     "msgtype": "markdown",
 *     "markdown": {
 *         "content": "实时新增用户反馈<font color=\"warning\">132例</font>，请相关同事注意。\n>类型:<font color=\"comment\">用户反馈</font>\n>普通用户反馈:<font color=\"comment\">117例</font>\n>VIP用户反馈:<font color=\"comment\">15例</font>"
 *     }
 * }
 */
public class QWMarkdownMessageBuilder extends MarkdownMessageBuilder {

    @Override
    public String getMessageTypeKey() {
        return MSG_TYPE_KEY;
    }

    @Override
    public String getMessageContentKey() {
        return "markdown";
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
