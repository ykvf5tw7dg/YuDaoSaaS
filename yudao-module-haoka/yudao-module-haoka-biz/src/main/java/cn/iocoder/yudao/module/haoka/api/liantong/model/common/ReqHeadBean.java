package cn.iocoder.yudao.module.haoka.api.liantong.model.common;

import cn.iocoder.yudao.module.haoka.api.liantong.base.annotation.FieldValidate;
import com.alibaba.fastjson.annotation.JSONField;

/**
 * 请求头
 *
 * @author yandq
 * @since 2022-03-28
 */
public class ReqHeadBean {
    /**
     * 时间戳 yyyy-MM-dd HH:mm:ss.SSS
     */
    @JSONField(name = "timestamp")
    @FieldValidate(notNull = true)
    private String timestamp;

    /**
     * 流水号
     */
    @JSONField(name = "uuid", ordinal = 3)
    @FieldValidate(notNull = true)
    private String uuid;


    /**
     * 签名
     */
    @JSONField(name = "sign")
    @FieldValidate(notNull = true)
    private String sign;

    public String getTimestamp() {
        return timestamp;
    }

    public void setTimestamp(String timestamp) {
        this.timestamp = timestamp;
    }

    public String getUuid() {
        return uuid;
    }

    public void setUuid(String uuid) {
        this.uuid = uuid;
    }

    public String getSign() {
        return sign;
    }

    public void setSign(String sign) {
        this.sign = sign;
    }
}
