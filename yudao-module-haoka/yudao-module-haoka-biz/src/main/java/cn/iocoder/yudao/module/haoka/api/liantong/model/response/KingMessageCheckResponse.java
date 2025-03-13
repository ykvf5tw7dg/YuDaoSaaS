package cn.iocoder.yudao.module.haoka.api.liantong.model.response;

import cn.iocoder.yudao.module.haoka.api.liantong.model.ZopResponse;

/**
 * 验证码校验响应类
 *
 * @author yandq
 * @since 2022-04-06
 */
public class KingMessageCheckResponse extends ZopResponse {

    /**
     * 验证码流水号
     * 字段：ID 流水号
     * 例如：{\"ID\":\"22043001105484566001\"}
     *
     */
    private String body;

    public String getBody() {
        return body;
    }

    public void setBody(String body) {
        this.body = body;
    }
}
