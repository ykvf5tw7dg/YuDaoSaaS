package cn.iocoder.yudao.module.haoka.api.liantong.model.response;

import cn.iocoder.yudao.module.haoka.api.liantong.model.ZopResponse;

/**
 * 省份移网订单接入接口响应类
 *
 * @author abin
 * @since 2022-09−15
 */
public class KingDirectOrderSyncResponse extends ZopResponse {
    /**
     * 接口响应信息体
     * orderId：订单号
     * orderNo：订单编号
     * shortUrls：上传照片短链（orderSyncType=0意向单同步时无此字段，正式单同步多号码时shortUrls为list，每个号码一个上传照片短链）
     * mallPayUrl：支付短链，电商待支付订单时返回，供省份拉起支付系统用
     * mallPayLongUrl：支付长链，电商待支付订单时返回，供省份拉起支付系统用
     * woPayUrl：省份待支付订单时返回，供省份拉起支付系统用
     */
    private String body;

    public String getBody() {
        return body;
    }
    public void setBody(String body) {
        this.body = body;
    }

}
