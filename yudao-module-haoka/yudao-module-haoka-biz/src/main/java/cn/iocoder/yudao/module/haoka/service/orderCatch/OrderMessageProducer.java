package cn.iocoder.yudao.module.haoka.service.orderCatch;

import cn.hutool.json.JSONUtil;
import cn.iocoder.yudao.module.haoka.controller.admin.orderCatch.po.DouDianOrderMessage;
import cn.iocoder.yudao.module.haoka.controller.admin.orderCatch.po.Message;
import jakarta.annotation.Resource;
import lombok.extern.slf4j.Slf4j;
import org.springframework.amqp.rabbit.connection.CorrelationData;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Slf4j
@Component
public class OrderMessageProducer {
    @Resource
    private RabbitTemplate rabbitTemplate;

    /**
     * 发送 {@link DouDianOrderMessage} 消息
     *
     * @param messages 消息内容
     */
    public void sendSmsSendMessage(List<Message> messages) {
        DouDianOrderMessage message = new DouDianOrderMessage();
        message.setMessages(messages);
        // 为消息添加唯一ID
        CorrelationData correlationData = new CorrelationData(UUID.randomUUID().toString());
        String jsonStr = JSONUtil.toJsonStr(message);
        log.error("订单消息内容：{}", jsonStr);
        rabbitTemplate.convertAndSend(DouDianOrderMessage.QUEUE, Optional.ofNullable(jsonStr), correlationData);
    }
}