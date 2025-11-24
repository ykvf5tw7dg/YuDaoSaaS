package cn.iocoder.yudao.module.system.util.webhook.builder;

import cn.hutool.core.collection.CollectionUtil;
import lombok.extern.slf4j.Slf4j;

import java.util.HashMap;
import java.util.Map;

/**
 * @author jingliushuishen
 * {@code @datetime} 2025/6/17 12:54
 */
@Slf4j
public abstract class BaseMessageBuilder<T extends BaseMessageBuilder<T>> extends MessageBuilder<T> {
    protected static final String MSG_TYPE_KEY = "msgtype";
    // 支持的消息类型枚举
    protected enum MsgType {
        text, link, markdown, actionCard, feedCard
    }
    /**
     * 消息结构
     */
    protected Map<String, Object> message ;
    protected Map<String, Object> msgData;
    public abstract String getMessageTypeKey();
    public abstract String getMessageTypeValue();
    public abstract String getMessageContentKey();
    public Map<String, Object> build() {
        message = new HashMap<>();
        message.put(getMessageTypeKey(), getMessageTypeValue());
        msgData = new HashMap<>();
        initContentMsgData(msgData);
        if (CollectionUtil.isEmpty(msgData)){
            throw new RuntimeException("请设置内容");
        }
        message.put(getMessageContentKey(), msgData);
        if (!at.isEmpty()) {
            message.put("at", at);
        }
        return message;
    }

    protected abstract void initContentMsgData(Map<String, Object> markdownContent);

}
