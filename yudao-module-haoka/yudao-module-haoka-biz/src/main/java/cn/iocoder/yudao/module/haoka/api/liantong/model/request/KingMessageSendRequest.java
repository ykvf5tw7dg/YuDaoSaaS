package cn.iocoder.yudao.module.haoka.api.liantong.model.request;

import cn.iocoder.yudao.module.haoka.api.liantong.base.annotation.FieldValidate;
import cn.iocoder.yudao.module.haoka.api.liantong.model.ZopRequest;
import cn.iocoder.yudao.module.haoka.api.liantong.model.response.KingMessageSendResponse;

/**
 * 验证码发送接口请求类
 *
 * @author yandq
 * @since 2022-04-06
 */
public class KingMessageSendRequest implements ZopRequest<KingMessageSendResponse> {

    @Override
    public String getPathName() {
        return "验证码发送接口";
    }

    @Override
    public String getPath() {
        return "/link/king/card/message/send/v2";
    }

    @Override
    public Class<KingMessageSendResponse> getResponseClass() {
        return KingMessageSendResponse.class;
    }

    /**
     * 入网人身份证号码 （身份证中的X要求大写）
     */
    @FieldValidate(notNull = true, fixLen = 18, cert = true, matches = "(^\\d{18}$)|(^\\d{17}(\\d|X)$)")
    private String certId;

    /**
     * 联系电话 （用于接收短信验证码）
     */
    @FieldValidate(notNull = true, fixLen = 11, matches = "^(1)\\d{10}$")
    private String contactNum;

    /**
     * 触点编码：联通业务需求方指定分配,17位固定格式，如 08-1234-av23-89o6
     */
    @FieldValidate(notNull = true, matches = "^\\d{2}-\\w{4}-\\w{4}-\\w{4}$")
    private String channel;

    public String getCertId() {
        return certId;
    }

    public void setCertId(String certId) {
        this.certId = certId;
    }

    public String getContactNum() {
        return contactNum;
    }

    public void setContactNum(String contactNum) {
        this.contactNum = contactNum;
    }

    public String getChannel() {
        return channel;
    }

    public void setChannel(String channel) {
        this.channel = channel;
    }
}
