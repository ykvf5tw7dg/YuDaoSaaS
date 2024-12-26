package cn.iocoder.yudao.module.haoka.api.liantong.model.response;

import cn.iocoder.yudao.module.haoka.api.liantong.model.ZopResponse;

/**
 * 选号后置-意向单同步接口响应类
 *
 * @author yandq
 * @since 2022-04-06
 */
public class KingPreOrderSyncResponse extends ZopResponse {

    /**
     * 返回的字符串
     * orderNo：商城订单号
     * token：token
     * 例如："{\"orderNo\":\"1862042157565569\",\"token\":\"vCbYvi8TGiL5Ji5TgH0AtXJRkZWdbUMVDW2a6W5ygsqK3NUAUh8BDvOMGH+b9TEf8xgieOZElWWj4y9HpC3efcp5Bqtla1lMk3pYvjiMXZzvYfe0C9n96VzO9WwJTUa1ztCnW2/lnJ3bvyVpjTVsKGzAH5FV5yA6AL5QZ1qcIzA=\"}"
     */
    private String body;

    public String getBody() {
        return body;
    }

    public void setBody(String body) {
        this.body = body;
    }
}
