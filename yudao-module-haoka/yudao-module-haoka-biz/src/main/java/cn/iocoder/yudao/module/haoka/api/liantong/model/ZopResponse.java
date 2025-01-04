package cn.iocoder.yudao.module.haoka.api.liantong.model;

import lombok.Data;

import java.io.Serializable;

/**
 * ZOP响应类
 *
 * @author yandq
 * @since 2022-03-28
 */
@Data
public abstract class ZopResponse implements Serializable {
    /**
     * 返回编码
     */
    private String rspCode;
    /**
     * 返回描述
     */
    private String rspDesc;
    /**
     * 返回流水号
     */
    private String uuid;

    public String getRspCode() {
        return rspCode;
    }

    public void setRspCode(String rspCode) {
        this.rspCode = rspCode;
    }

    public String getRspDesc() {
        return rspDesc;
    }

    public void setRspDesc(String rspDesc) {
        this.rspDesc = rspDesc;
    }

    public String getUuid() {
        return uuid;
    }

    public void setUuid(String uuid) {
        this.uuid = uuid;
    }
}
