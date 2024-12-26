package cn.iocoder.yudao.module.haoka.api.liantong.model.response;

import cn.iocoder.yudao.module.haoka.api.liantong.model.ZopResponse;

/**
 * 选号后置-正式单同步通用响应类
 *
 * @author yandq
 * @since 2022-04-06
 */
public class KingOrderSyncResponse extends ZopResponse {
    /**
     * 返回体，JSON字符串，包含字段
     * 订单号：orderNo
     * 上传三照短链：shortUrl
     * 商城订单编码：mallOrderId【部分流程返回】
     * 预占号码：preNumber
     * 例：{\"mallOrderId\":\"363067187203\",\"orderNo\":\"1962041937730469\",\"preNumber\":\"13104876751\",\"shortUrl\":\"https://uc.gtimg.cn/AjIxeJEl\"}
     */
    private String body;

    public String getBody() {
        return body;
    }

    public void setBody(String body) {
        this.body = body;
    }
}
