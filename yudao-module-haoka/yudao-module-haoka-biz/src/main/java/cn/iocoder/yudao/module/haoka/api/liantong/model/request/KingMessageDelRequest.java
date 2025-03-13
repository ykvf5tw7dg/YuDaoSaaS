package cn.iocoder.yudao.module.haoka.api.liantong.model.request;

import cn.iocoder.yudao.module.haoka.api.liantong.base.annotation.FieldValidate;
import cn.iocoder.yudao.module.haoka.api.liantong.model.ZopRequest;
import cn.iocoder.yudao.module.haoka.api.liantong.model.response.KingMessageDelResponse;

/**
 * 消息删除接口接口请求类
 *
 * @author yandq
 * @since 2022-04-07
 */
public class KingMessageDelRequest implements ZopRequest<KingMessageDelResponse> {

    @Override
    public String getPathName() {
        return "消息删除接口接口";
    }

    @Override
    public String getPath() {
        return "/link/king/card/msg/del/v1";
    }

    @Override
    public Class<KingMessageDelResponse> getResponseClass() {
        return KingMessageDelResponse.class;
    }

    /**
     * 消息id,支持传多个，逗号分隔，如：5418052422792399,3018052422792357,1518061322813443
     */
    @FieldValidate(notNull = true)
    private String msgId;

    /**
     * 消息类型：3-下单消息；4-订单状态变更消息
     */
    @FieldValidate(notNull = true, matches = "^[34]{1}$")
    private String type;

    public String getMsgId() {
        return msgId;
    }

    public void setMsgId(String msgId) {
        this.msgId = msgId;
    }

    public void setType(String type) {
        this.type = type;
    }

    public String getType() {
        return type;
    }
}
