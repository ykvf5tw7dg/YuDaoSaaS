package cn.iocoder.yudao.module.haoka.api.guangdong.inner;


import java.util.*;

import cn.iocoder.yudao.module.haoka.api.guangdong.GdOrderCreateRequestParam;
import cn.iocoder.yudao.module.haoka.controller.admin.superiorapilog.vo.SuperiorApiLogSaveReqVO;
import com.alibaba.fastjson.JSON;
import com.mashape.unirest.http.HttpResponse;
import com.mashape.unirest.http.Unirest;


/**
 * 广东电信API
 */
public class GdDxApi {
    public static final String publicKey =
            "MIIBIjANBgkqhkiG9w0BAQEFAAOCAQ8AMIIBCgKCAQEAok8DnvM2OBwtzNoJb4nA" +
                    "jn4lgCkSxLyRw5lLiUfsi+40h00CGAC1arvbinTTbtrSnm4YDYlaJwveiOeDKdk0" +
                    "f2Yglb/8loEbNTqb1OqNxUeM1wYLRBXvAkkZ5fZllajWzFMkoNU/JQ4+T8sMATxm" +
                    "1d1XRcgM6zlgVwX6siDoLZ5Dm23CTS7SXhyMLtS9cgLefHcOckPQyXoB/IJqb0K1" +
                    "P0Sk0PE1OSRzpsI9JVzhsSW164fwYpxEbygj9O9JAmAszixwItt2j5zLJ6zRnK3R" +
                    "OrcAVMN/vpXTN2dCLGZXQrsTK9sAWASzIWTiQRzmnwxsQY7y4u2h+k41n8Z5tw03" +
                    "wwIDAQAB";

    public static HttpResponse<String> createOrder(final SuperiorApiLogSaveReqVO logVO,
                                                   String url, String publicKey, GdOrderCreateRequestParam param) throws Exception {
        GdOrderCreateRequestParamCn gdOrderCreateRequestParamCn = OrderDataConverter.convertToCN(param);
        Map<String, GdOrderCreateRequestParamCn> map = new HashMap<>(1);

        map.put("order_data", gdOrderCreateRequestParamCn);

        String jsonString = JSON.toJSONString(map);
        String sign = GdDxApiSign.sign(jsonString, publicKey);

        logVO.setParam(jsonString);
        logVO.setUrl(url);

        HttpResponse<String> string = Unirest.post(url)
                .header("Content-Type", "application/json")
                .header("X-Sign", sign)
                .body(jsonString)
                .asString();
        logVO.setResponse(string.getBody());
        return string;
    }

    public static HttpResponse<String> queryOrder(final SuperiorApiLogSaveReqVO logVO,String url, String publicKey, GdOrderQueryRequestParam param) throws Exception {
        String beforeSignStr = param.toBeforeSignStr();
        String sign = param.getSign(publicKey);
        logVO.setParam(beforeSignStr);
        String url1 = url + beforeSignStr;
        logVO.setUrl(url);
        HttpResponse<String> string = Unirest.get(url1)
                .header("Content-Type", "application/json")
                .header("X-Sign", sign)
                .asString();
        logVO.setResponse(string.getBody());
        return string;
    }


    public static GdOrderCreateRequestParam getParam() {
        // 创建 OrderDataEN 对象
        GdOrderCreateRequestParam orderData = new GdOrderCreateRequestParam();

        // 填充字段
        orderData.agentAccount = "代理商账号";
        orderData.userName = "使用人姓名";
        orderData.userIDNumber = "370102199003072994";
        orderData.businessType = "移动业务";
        orderData.handlingType = "新装主卡";

        // 填充发票信息
        GdOrderCreateRequestParam.InvoiceInfo invoiceInfo = new GdOrderCreateRequestParam.InvoiceInfo();
        invoiceInfo.invoiceDeliveryMethod = "不需要";
        invoiceInfo.invoiceTitle = "";
        invoiceInfo.email = "";
        orderData.invoiceInfo = invoiceInfo;

        // 填充客户信息
        GdOrderCreateRequestParam.CustomerInfo customerInfo = new GdOrderCreateRequestParam.CustomerInfo();
        customerInfo.customerType = "普通客户";
        customerInfo.customerIDNumber = "445121199609133***";
        customerInfo.customerName = "曾锦鑫";
        customerInfo.customerIDType = "身份证";
        customerInfo.contactPerson = "曾锦鑫";
        customerInfo.contactPhone = "17807688***";
        orderData.customerInfo = customerInfo;

        // 填充接口下单分发账号
        orderData.interfaceDispatchAccount = "";
        orderData.interfaceDispatchAccountName = "";
        orderData.interfaceOrderAccount = "pcesurf";

        // 填充揽装信息
        GdOrderCreateRequestParam.LiftingInfo liftingInfo = new GdOrderCreateRequestParam.LiftingInfo();
        liftingInfo.liftingStaffNumber = "30296079";
        liftingInfo.assistantStaffNumber = "";
        orderData.liftingInfo = liftingInfo;

        // 填充一次性费用项
        GdOrderCreateRequestParam.OneTimeFee oneTimeFee = new GdOrderCreateRequestParam.OneTimeFee();
        GdOrderCreateRequestParam.OneTimeFee.FeeItem feeItem = new GdOrderCreateRequestParam.OneTimeFee.FeeItem();
        feeItem.paymentMethod = "穗易付";
        feeItem.feeItemName = "预存50得100";
        feeItem.feeItemAmount = "50";
        oneTimeFee.feeItemList = Collections.singletonList(feeItem);
        orderData.oneTimeFee = oneTimeFee;

        // 填充月租费用项
        GdOrderCreateRequestParam.MonthlyFee monthlyFee = new GdOrderCreateRequestParam.MonthlyFee();
        GdOrderCreateRequestParam.MonthlyFee.FeeItem monthlyFeeItem = new GdOrderCreateRequestParam.MonthlyFee.FeeItem();
        monthlyFeeItem.feeItemName = "(AI受理)19元星卡+3G+9元通行证";
        monthlyFee.paymentMethod = "现金支付";
        monthlyFee.feeItemList = Collections.singletonList(monthlyFeeItem);
        orderData.monthlyFee = monthlyFee;

        // 填充物流信息
        GdOrderCreateRequestParam.LogisticsInfo logisticsInfo = new GdOrderCreateRequestParam.LogisticsInfo();
        logisticsInfo.shippingType = "同德仓发货";
        logisticsInfo.deliveryCompany = "EMS";
        logisticsInfo.deliveryType = "高值服务";
        logisticsInfo.returnOnDeliveryFailure = "否";
        orderData.logisticsInfo = logisticsInfo;

        // 填充移动接入
        GdOrderCreateRequestParam.MobileAccess mobileAccess = new GdOrderCreateRequestParam.MobileAccess();
        mobileAccess.mobileAccessNumber = "随机";
        mobileAccess.uimPhysicalSerialNumber = "";
        mobileAccess.numberType = "主卡";
        mobileAccess.orderType = "新装";
        orderData.mobileAccess = Collections.singletonList(mobileAccess);

        // 填充订单备注
        orderData.orderRemark = "";
        orderData.orderSourceNumber = "";

        // 填充订购产品
        GdOrderCreateRequestParam.OrderProduct orderProduct = new GdOrderCreateRequestParam.OrderProduct();
        orderProduct.productName = "19元星卡+3G+9元通行证";
        orderProduct.aiCode = "DE58674702734165B55F3BFE402813C5";
        orderProduct.paymentType = "预付费";
        GdOrderCreateRequestParam.OrderProduct.ProductProperty productProperty = new GdOrderCreateRequestParam.OrderProduct.ProductProperty();
        productProperty.propertyName = "";
        productProperty.propertyValue = "";
        orderProduct.propertyList = Collections.singletonList(productProperty);
        orderData.orderProduct = orderProduct;

        // 填充配送信息
        GdOrderCreateRequestParam.DeliveryInfo deliveryInfo = new GdOrderCreateRequestParam.DeliveryInfo();
        deliveryInfo.province = "广东省";
        deliveryInfo.city = "潮州市";
        deliveryInfo.district = "潮安县";
        deliveryInfo.detailedAddress = "凤塘镇南门村老农机对面惠信手机";
        deliveryInfo.contactPerson = "曾锦鑫";
        deliveryInfo.contactPhone = "17807688***";
        GdOrderCreateRequestParam.DeliveryInfo.DeliveryProduct deliveryProduct = new GdOrderCreateRequestParam.DeliveryInfo.DeliveryProduct();
        deliveryProduct.productName = "实名卡套YXS471";
        deliveryProduct.productQuantity = "1";
        deliveryProduct.productType = "礼品";
        deliveryInfo.deliveryProduct = Collections.singletonList(deliveryProduct);
        orderData.deliveryInfo = deliveryInfo;


        return orderData;
    }
}
