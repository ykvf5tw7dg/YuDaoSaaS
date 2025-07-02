package cn.iocoder.yudao.module.system.util.webhook.dd;

import cn.iocoder.yudao.module.system.util.webhook.builder.MarkdownMessageBuilder;

import java.util.Map;

/**
 * @author binny1024
 * {@code @datetime} 2025/6/30 12:56
 * <a href="https://open.dingtalk.com/document/orgapp/custom-bot-send-message-type#6f14e4d007kju">...</a>
 * {
 *      "msgtype": "markdown",
 *      "markdown": {
 *          "title":"杭州天气",
 *          "text": "#### 杭州天气 @150XXXXXXXX \n > 9度，西北风1级，空气良89，相对温度73%\n > ![screenshot](https://img.alicdn.com/tfs/TB1NwmBEL9TBuNjy1zbXXXpepXa-2400-1218.png)\n > ###### 10点20分发布 [天气](https://www.dingtalk.com) \n"
 *      },
 *       "at": {
 *           "atMobiles": [
 *               "150XXXXXXXX"
 *           ],
 *           "atUserIds": [
 *               "user123"
 *           ],
 *           "isAtAll": false
 *       }
 *  }
 */
public class DMarkdownMessageBuilder extends MarkdownMessageBuilder {
    @Override
    public String getMessageTypeKey() {
        return MSG_TYPE_KEY;
    }

    /**
     * @return 消息格式的key
     */
    @Override
    public String getMessageContentKey() {
        return "markdown";
    }

    /**
     * markdown格式的消息。
     * @param markdownContent
     */
    @Override
    protected void initContentMsgData(Map<String, Object> markdownContent) {
        markdownContent.put("text", content);//markdown格式的消息。
        markdownContent.put("title", title);//首屏会话透出的展示内容。
    }

    @Override
    public String newLineFormat() {
        return "\n> ";
    }
}
