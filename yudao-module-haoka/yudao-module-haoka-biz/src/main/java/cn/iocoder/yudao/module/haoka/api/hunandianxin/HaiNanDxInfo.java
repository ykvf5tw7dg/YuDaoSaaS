package cn.iocoder.yudao.module.haoka.api.hunandianxin;

import com.alibaba.fastjson.JSONObject;
import lombok.AllArgsConstructor;
import lombok.Data;

import java.text.SimpleDateFormat;
import java.util.Date;

@Data
public class HaiNanDxInfo {
    @Data
    @AllArgsConstructor
    public static class ConfigInfo {
        private String accessToken; // access_token
//        private String secret;      // 密钥
        private String channel;     // 渠道ID
        private String baseUrl;     // 接口基础URL
    }

    @Data
    public static class ResponseInfo<T> {
        private String code;
        private String res_code;    // 返回状态码
        private String res_message; // 返回消息
        private String error_msg;
        private JSONObject result;  // 返回结果数据
        private T data;             // 返回的业务数据
    }

    // 接口1、校验互联网卡下单资格_新(BPS)：chk.ordercheck.InternetCardQualifica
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
        private String receiverAdress;          // 收货人详细地址 Adress
    }

    @Data
    public static class InternetCardQualificationResp {
        private String code;        // 状态码
        private String message;     // 消息
    }

    // 接口4、BPS互联网卡订单状态同步接口     被调接口
    @Data
    public static class BpsOrderStatusSyncParam {
        private String webOrder;          // 订单号
        private String orderStatus;       // 订单状态
        private String otherStatus;       // 激活状态
        private String sendNo;            // 物流单号
        private String logisticsName;     // 物流公司
        private String logisticsStatus;   // 物流状态
        private String cp1;               // CPS1
        private String isAccNumber;       // 是否换号（针对靓号宽带）
        private String orderStatusDesc;   // 订单状态/作废原因
        private String isInvest;          // 激活前充值，1是充值
    }

    @Data
    public static class BpsOrderStatusSyncResp {
        private String rspCode;           // 接口返回状态码（0 成功，其他失败）
        private String rspDesc;           // 接口返回信息
    }

    // 接口2、同步订单信息给BPS：syn.orderinfo.SynJdServiceOrder
    @Data
    public static class SyncOrderParam {
        private String serviceOrderOutOrderId = ""; // 提交订单ID
        private String serviceOrderSubmitTime = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss").format(new Date()); // 提交时间
        private String serviceOrderCusName = ""; // 客户入网姓名
        private String serviceOrderCusCardNo = ""; // 客户入网身份证
        private String serviceOrderCusAccPhone = ""; // 客户预占号码
        private String serviceOrderSalesNumber = ""; // 入网所选套餐ID
        private String serviceOrderCusContactPhone = ""; // 客户联系电话
        private String serviceOrderIccid = ""; // ICCID
        private String serviceOrderPhoneCellcore = ""; // 号码归属地
        private String serviceOrderReceiverName = ""; // 收货人姓名
        private String serviceOrderReceiverProvCode = ""; // 收货人省份
        private String serviceOrderReceiverCityCode = ""; // 收货人城市
        private String serviceOrderReceiverDistrictCode = ""; // 收货人区县
        private String serviceOrderReceiverAddress = ""; // 收货人详细地址
        private String serviceOrderType = ""; // 订单类型
        private String serviceOrderSource = ""; // 订单来源
        private String serviceOrderCpsRefereePeople = ""; // CPS1
        private String serviceOrderRefereePeople = ""; // CPS2
        private String serviceOrderPayMethod = ""; // 支付方式
        private String serviceOrderPayStatus = ""; // 支付状态:1 已支付, -1 未支付
        private String serviceOrderPayTranid = ""; // 短信验证流水号
        private String serviceOrderPayOrderid = ""; // 支付订单号（号百流水号）
        private String serviceOrderCardPic1 = ""; // 入网身份图片信息
        private String serviceOrderActivationReferee = ""; // 推荐人工号
        private String fingerNum = ""; // 指纹编码，由js前端获取
        private String installAddress = ""; // 装机地址
        private String tbBusOppBroadBusAcc = ""; // 预受理单号 （或销售员编码，校园编码）
        private String serviceOrderRemark = ""; // 专属优惠g	专属优惠

    }

    @Data
    public static class SyncOrderResp {
        private String code;        // 状态码
        private String message;     // 消息
    }

    // 接口3、查询BPS业务订单详情：qry.order.QryBpsOrderInfo
    @Data
    public static class QueryOrderParam {
        private String outId;       // 订单号
    }

    @Data
    public static class QueryOrderResp {
        private String code;        // 状态码
        private String message;     // 消息
        private JSONObject data;    // 订单详情
    }

    // 接口5、短信渠道短信验证码发送：push.sms.sendsmsCode
    @Data
    public static class SendSmsCodeParam {
        private String phoneNumber; // 手机号码
        private String source;      // 渠道来源
        private String flag;        // 验证标示
    }

    @Data
    public static class SendSmsCodeResp {
        private String retErrorInfo; // 返回信息
        private String retFlag;      // 结果是否成功（0 成功，1 失败）
    }

    // 接口6、短信渠道下发短信验证码是否验证通过：push.sms.sendsmsCodeYz
    @Data
    public static class VerifySmsCodeParam {
        private String phoneNumber; // 手机号码
        private String flag;        // 验证标示
        private String source;      // 渠道来源
        private String pwd;         // 短信验证码
    }

    @Data
    public static class VerifySmsCodeResp {
        private String retErrorInfo; // 返回信息
        private String retFlag;      // 结果是否成功（0 成功，1 失败）
    }
    // 接口7、号码查询：qry.nmall.phoneNumberlList
    @Data
    public static class QueryPhoneNumberParam {
        private Long haokaSuperiorApiId;
        private String poolId;      // 号池ID
        private String pageSize;    // 每页记录数
        private String isMain;      // 主副卡标识
        private String currentPage; // 当前页数
        private String lastNumbers; // 尾号4位
        private String beginNum;    // 号段
        private String numMonthFee; // 月租
        private String numPreDeposit; // 预存款
        private String regionRange; // 全省设置
        private String areaCode;    // 地市编码
    }

    // 接口7、号码查询：qry.nmall.phoneNumberlList
    @Data
    public static class NeedSignQueryParam<T> {
        private String apiName;
        private String channel;
        private String sign;
        private String timestamp;
        private T data;
    }

    @Data
    public static class QueryPhoneNumberResp {
        private String respCode;    // 返回状态码
        private String respDesc;    // 返回描述
        private JSONObject data;    // 号码数据
    }

    // 接口8、占用号码：qry.nmall.possessPhoneNumber
    @Data
    public static class PossessPhoneNumberParam {
        private String poolId;      // 号池ID
        private String numberId;    // 号码编号
        private String apiName;     // 请求服务名
    }

    @Data
    public static class PossessPhoneNumberResp {
        private String respCode;    // 返回状态码
        private String respDesc;    // 返回描述
    }

    // 接口9、联系电话黑名单接口：getBlackDataByPhone
    @Data
    public static class BlackListCheckParam {
        private String phone;       // 手机号码
    }

    @Data
    public static class BlackListCheckResp {
        private String code;        // 返回状态码
        private String message;     // 返回消息
    }
}
