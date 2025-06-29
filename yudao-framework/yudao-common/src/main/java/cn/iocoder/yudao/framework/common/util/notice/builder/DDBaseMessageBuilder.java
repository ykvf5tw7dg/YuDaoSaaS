package cn.iocoder.yudao.framework.common.util.notice.builder;

import cn.hutool.core.collection.CollectionUtil;
import lombok.extern.slf4j.Slf4j;

import java.util.HashMap;
import java.util.Map;

/**
 * @author xubinbin
 * {@code @datetime} 2025/6/17 12:54
 */
@Slf4j
public abstract class DDBaseMessageBuilder<T extends DDBaseMessageBuilder<T>> extends BaseMessageBuilder<T> {
    protected static final String DD_ROBOT_URL = "https://oapi.dingtalk.com/robot/send?access_token=";
    protected static final String MSG_TYPE_KEY = "msgtype";
    protected static final String MARKDOWN_TITLE_KEY = "title";
    protected static final String MARKDOWN_TEXT_KEY = "text";
    // 支持的消息类型枚举
    protected enum MsgType {
        text, link, markdown, actionCard, feedCard
    }
    /**
     * 消息结构
     */
    protected Map<String, Object> message ;
    protected Map<String, Object> markdownContent;
    abstract String getMessageType();
    public Map<String, Object> build() {
        message = new HashMap<>();
        message.put(MSG_TYPE_KEY, getMessageType());
        markdownContent = new HashMap<>();
        initContentMap(markdownContent);
        if (CollectionUtil.isEmpty(markdownContent)){
            throw new RuntimeException("请设置内容");
        }
        message.put(getMessageType(), markdownContent);
        if (!at.isEmpty()) {
            message.put("at", at);
        }
        return message;
    }

    protected abstract void initContentMap(Map<String, Object> markdownContent);

}
