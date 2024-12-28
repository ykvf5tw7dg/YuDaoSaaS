package cn.iocoder.yudao.module.haoka.api.hunandianxin;

import com.alibaba.fastjson.JSONObject;
import lombok.Data;

@Data
public class HaiNanDxInfo {
    @Data
    public static class ConfigInfo {
        private String accessToken; // access_token
        private String secret;      // 密钥
        private String channel;     // 渠道ID
        private String baseUrl;
    }

    @Data
    public static class ResponseInfo<T> {
        private String res_code;
        private String res_message;
        private JSONObject result;
        private T data;
    }

    /**
     * 接口1、校验互联网卡下单资格_新(BPS)：chk.ordercheck.InternetCardQualifica
     */
    @Data
    public static class InternetCardQualificationParam {
        private String cartNo;                  // 入网身份证
        private String serviceOrderSource;      // 渠道ID
        private String serviceOrderSalesNumber; // 产品ID
        private String buyerName;               // 入网姓名
        private String mobilePhone;             // 联系电话
        private String receiverName;            // 收货人姓名
        private String receiverProv;            // 收货人所在省
        private String receiverCity;            // 收货人所在市
        private String receiverDistrict;        // 收货人所在区
        private String receiverAdress;          // 收货人详细地址 Adress}
    }

    /**
     * 接口1、校验互联网卡下单资格_新(BPS)：chk.ordercheck.InternetCardQualifica
     * 响应类
     */
    @Data
    public static class InternetCardQualificationResp {
        private String code;
        private String message;
    }
}
