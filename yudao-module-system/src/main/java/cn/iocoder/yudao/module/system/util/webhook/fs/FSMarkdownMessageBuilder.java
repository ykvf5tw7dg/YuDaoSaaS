package cn.iocoder.yudao.module.system.util.webhook.fs;

import cn.iocoder.yudao.module.system.util.webhook.builder.MarkdownMessageBuilder;

import java.util.Map;

/**
 * https://open.feishu.cn/document/client-docs/bot-v3/add-custom-bot?lang=zh-CN#f62e72d5
 * @author binny1024
 * {@code @datetime} 2025/6/30 12:56
 * {
 *     "msg_type": "post",
 *     "content": {
 *         "post": {
 *             "zh_cn": {
 *                 "title": "项目更新通知",
 *                 "content": [
 *                     [{
 *                         "tag": "text",
 *                         "text": "项目有更新: "
 *                     }, {
 *                         "tag": "a",
 *                         "text": "请查看",
 *                         "href": "http://www.example.com/"
 *                     }, {
 *                         "tag": "at",
 *                         "user_id": "ou_18eac8********17ad4f02e8bbbb"
 *                     }]
 *                 ]
 *             }
 *         }
 *     }
 * }
 */
public class FSMarkdownMessageBuilder extends MarkdownMessageBuilder {
    @Override
    public String getMessageTypeKey() {
        return "msg_type";
    }

    /**
     * @return 消息的标志字段
     */
    @Override
    public String getMessageContentKey() {
        return "content";
    }

    /**
     * markdown格式的消息。
     * @param markdownContent
     */
    @Override
    protected void initContentMsgData(Map<String, Object> markdownContent) {
//        markdownContent.put("post", content);//markdown格式的消息。
//        markdownContent.put("title", title);//首屏会话透出的展示内容。
//        markdownContent.put("content", content);//兼容微信
//        Map<String, Object> markdownContent
    }

    @Override
    public String newLineFormat() {
        return "\n> ";
    }
}
