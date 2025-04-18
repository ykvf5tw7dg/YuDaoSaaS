package cn.iocoder.yudao.module.member.mq.message.register;

import lombok.Data;
import jakarta.validation.constraints.NotNull;


/**
 * 发送会员注册的消息
 *
 * @author an
 */
@Data
public class RegisterSendMessage {
    /**
     * 手机号
     */
    @NotNull(message = "手机号不能为空")
    private String mobile;

    /**
     * 注册ip
     */
    private String login_ip;

    /**
     * 邀请码
     */
    private String  invitationCode;

}
