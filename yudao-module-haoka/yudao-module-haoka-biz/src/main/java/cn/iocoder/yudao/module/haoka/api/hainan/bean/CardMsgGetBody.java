package cn.iocoder.yudao.module.haoka.api.hainan.bean;

/**
 * @author xiaoniu
 */
public class CardMsgGetBody {

    private String msgChannel;

    /**
     * 1：用户信息查询，2：推送信息查询，3：订单信息查询，4：订单状态变更
     */
    private String type;

    public String getMsgChannel() {
        return msgChannel;
    }

    public void setMsgChannel(String msgChannel) {
        this.msgChannel = msgChannel;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }
}
