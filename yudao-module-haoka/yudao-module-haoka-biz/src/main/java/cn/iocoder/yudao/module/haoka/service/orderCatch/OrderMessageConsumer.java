package cn.iocoder.yudao.module.haoka.service.orderCatch;

import cn.hutool.json.JSONUtil;
import cn.iocoder.yudao.framework.tenant.core.context.TenantContextHolder;
import cn.iocoder.yudao.module.haoka.controller.admin.orderCatch.po.DouDianOrderMessage;
import jakarta.annotation.Resource;
import lombok.extern.slf4j.Slf4j;
import org.springframework.amqp.rabbit.annotation.Queue;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.amqp.support.AmqpHeaders;
import org.springframework.messaging.handler.annotation.Header;
import org.springframework.stereotype.Component;

import com.rabbitmq.client.Channel;

@Component
@RabbitListener(queuesToDeclare = { @Queue(value = DouDianOrderMessage.QUEUE,durable = "true", autoDelete = "false") }, ackMode = "MANUAL")
@Slf4j
public class OrderMessageConsumer {
    @Resource
    private OrderCatchService orderCatchService;

    @RabbitListener(queuesToDeclare = { @Queue(value = DouDianOrderMessage.QUEUE,durable = "true", autoDelete = "false") }, ackMode = "MANUAL")
    public void onMessage(String message, Channel channel, @Header(AmqpHeaders.DELIVERY_TAG) long deliveryTag) {
        try {
            log.info("[onMessage][消息内容({})]", message);
            TenantContextHolder.setTenantId(162L);
            DouDianOrderMessage orderMessage = JSONUtil.toBean(message, DouDianOrderMessage.class);
            orderCatchService.catchOrders(orderMessage.getMessages());
            // 手动确认消息
            channel.basicAck(deliveryTag, false);
        } catch (Exception e) {
            try {
                // 处理失败，拒绝消息
                channel.basicNack(deliveryTag, false, true);
            } catch (Exception ex) {
                log.error("消息确认失败", ex);
            }
            log.error("消息处理失败", e);
        }
    }
}