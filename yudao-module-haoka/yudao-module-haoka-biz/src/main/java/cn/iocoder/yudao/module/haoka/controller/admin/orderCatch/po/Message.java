package cn.iocoder.yudao.module.haoka.controller.admin.orderCatch.po;

import com.fasterxml.jackson.annotation.JsonProperty;

import java.io.Serializable;

public class Message<T> implements Serializable {
    @JsonProperty("tag")
    private String tag;

    @JsonProperty("msg_id")
    private String msgId;

    @JsonProperty("data")
    private T data;

    // Getters and Setters
    public String getTag() {
        return tag;
    }

    public void setTag(String tag) {
        this.tag = tag;
    }

    public String getMsgId() {
        return msgId;
    }

    public void setMsgId(String msgId) {
        this.msgId = msgId;
    }

    public T getData() {
        return data;
    }

    public void setData(T data) {
        this.data = data;
    }
}