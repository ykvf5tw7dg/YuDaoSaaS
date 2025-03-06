package cn.iocoder.yudao.module.haoka.controller.admin.orderCatch.po;

import lombok.Data;

import java.io.Serializable;
import java.util.List;

/**
 * 抖音订单mq消息
 */
@Data
public class DouDianOrderMessage implements Serializable {
    /**
     * 队列名称
     */
    public static final String QUEUE = "SEND_DOUDIAN_ORDER_MESSAGE_QUEUE";
    /**
     * 消息内容
     */
    private List<Message<String>> messages;
}
