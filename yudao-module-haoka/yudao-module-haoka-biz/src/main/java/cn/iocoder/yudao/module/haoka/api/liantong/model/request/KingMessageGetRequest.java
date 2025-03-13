package cn.iocoder.yudao.module.haoka.api.liantong.model.request;

import cn.iocoder.yudao.module.haoka.api.liantong.base.annotation.FieldValidate;
import cn.iocoder.yudao.module.haoka.api.liantong.model.ZopRequest;
import cn.iocoder.yudao.module.haoka.api.liantong.model.response.KingMessageGetResponse;

/**
 * 消息获取接口请求类
 *
 * @author yandq
 * @since 2022-04-07
 */
public class KingMessageGetRequest implements ZopRequest<KingMessageGetResponse> {

    @Override
    public String getPathName() {
        return "消息获取接口";
    }

    @Override
    public String getPath() {
        return "/link/king/card/msg/get/v1";
    }

    @Override
    public Class<KingMessageGetResponse> getResponseClass() {
        return KingMessageGetResponse.class;
    }

    /**
     * 消息渠道编码：联通管理员分配
     * 特别注意和渠道编码不一样
     */
    @FieldValidate(notNull = true)
    private String msgChannel;

    /**
     * 消息类型：3-下单消息；4-订单状态变更消息
     */
    @FieldValidate(notNull = true, matches = "^[34]{1}$")
    private String type;

    public String getMsgChannel() {
        return msgChannel;
    }

    public void setMsgChannel(String msgChannel) {
        this.msgChannel = msgChannel;
    }

    public void setType(String type) {
        this.type = type;
    }

    public String getType() {
        return type;
    }
}
