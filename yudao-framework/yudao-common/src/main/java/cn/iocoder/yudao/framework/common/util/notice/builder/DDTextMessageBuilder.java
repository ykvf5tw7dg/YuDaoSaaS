package cn.iocoder.yudao.framework.common.util.notice.builder;

import java.util.Map;



/**
 * @author binny1023
 * @desc 钉钉机器人文本类型消息
 * {
 *     "at": {
 *         "atUserIds":[
 *             "014728255240768602"
 *         ],
 *         "isAtAll": false
 *     },
 *     "text": {
 *         "content":"我就是我, @014728255240768602 是不一样的烟火"
 *     },
 *     "msgtype":"text"
 * }
*/
public class DDTextMessageBuilder extends DDBaseMessageBuilder<DDTextMessageBuilder> {
    private final StringBuilder content = new StringBuilder();


    public DDTextMessageBuilder addContent(String contentText) {
        content.append(contentText).append("\n");
        return this;
    }

    /**
     * @return 消息类型，此时固定为：text。
     */
    @Override
    String getMessageType() {
        return MsgType.text.name();
    }

    /**
     * @param markdownContent 消息内容。
     */
    @Override
    protected void initContentMap(Map<String, Object> markdownContent) {
        markdownContent.put("content", content);
    }

    @Override
    protected DDTextMessageBuilder self() {
        return this;
    }
}
