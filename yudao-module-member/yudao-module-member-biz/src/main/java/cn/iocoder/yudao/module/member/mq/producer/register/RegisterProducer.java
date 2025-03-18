package cn.iocoder.yudao.module.member.mq.producer.register;
import cn.iocoder.yudao.module.member.mq.message.register.RegisterSendMessage;
import lombok.extern.slf4j.Slf4j;
import org.springframework.context.ApplicationContext;
import org.springframework.stereotype.Component;

import jakarta.annotation.Resource;

/**
 * Register 会员注册相关消息的  Producer
 *
 * @author an
 * @since 2025/3/18 22:16
 */
@Slf4j
@Component
public class RegisterProducer {
    @Resource
    private ApplicationContext applicationContext;
    /**
     * 发送 {@link RegisterSendMessage} 消息
     *
     * @param mobile 手机号
     * @param login_ip 注册ip
     * @param invitationCode 邀请码
     */
    public void sendRegisterSendMessage(String mobile, String login_ip, String invitationCode) {
        RegisterSendMessage message = new RegisterSendMessage().
                setMobile(mobile).setLogin_ip(login_ip).setInvitationCode(invitationCode);
        applicationContext.publishEvent(message);
    }
}
