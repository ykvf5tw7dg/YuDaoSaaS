package cn.iocoder.yudao.module.member.mq.consumer.register;

import jakarta.annotation.Resource;
import lombok.extern.slf4j.Slf4j;
import org.springframework.context.event.EventListener;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Component;
import cn.iocoder.yudao.module.member.mq.message.register.RegisterSendMessage;
import cn.iocoder.yudao.module.crm.api.customer.CrmCustomerApi;

@Component
@Slf4j
public class RegisterSendConsumer {

    @Resource
    private CrmCustomerApi crmCustomerApi;

    @EventListener
    @Async // Spring Event 默认在 Producer 发送的线程，通过 @Async 实现异步
    public void onMessage(RegisterSendMessage message) {
        log.info("[onMessage][消息内容({})]", message);
        crmCustomerApi.doCreate(message.getMobile(), message.getLogin_ip(), message.getInvitationCode());
    }
}
