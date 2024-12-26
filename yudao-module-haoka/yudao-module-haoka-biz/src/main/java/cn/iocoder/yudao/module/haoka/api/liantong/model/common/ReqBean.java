package cn.iocoder.yudao.module.haoka.api.liantong.model.common;

import com.alibaba.fastjson.annotation.JSONField;

/**
 * 请求Bean
 *
 * @author yandq
 * @since 2022-03-28
 */
public class ReqBean<T> {
    /**
     * 报文头
     * 放置系统参数
     */
    @JSONField(name = "head", ordinal = 1)
    ReqHeadBean head;

    /**
     * 报文体
     * 放置业务参数
     */
    @JSONField(name = "body", ordinal = 2)
    private T body;

    /**
     * 报文附加信息
     */
    @JSONField(name = "attached", ordinal = 3)
    AttachedBean attached;

    public ReqHeadBean getHead() {
        return head;
    }

    public void setHead(ReqHeadBean head) {
        this.head = head;
    }

    public T getBody() {
        return body;
    }

    public void setBody(T body) {
        this.body = body;
    }

    public AttachedBean getAttached() {
        return attached;
    }

    public void setAttached(AttachedBean attached) {
        this.attached = attached;
    }
}
