package cn.iocoder.yudao.module.haoka.api.guangdong.inner;


import java.util.*;

import cn.iocoder.yudao.module.haoka.api.guangdong.GdOrderCreateRequestParam;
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

    public static HttpResponse<String> createOrder(String url, String publicKey, GdOrderCreateRequestParam param) throws Exception {
        GdOrderCreateRequestParamCn gdOrderCreateRequestParamCn = OrderDataConverter.convertToCN(param);
        Map<String, GdOrderCreateRequestParamCn> map = new HashMap<>(1);

        map.put("order_data", gdOrderCreateRequestParamCn);

        String jsonString = JSON.toJSONString(map);
        String sign = GdDxApiSign.sign(jsonString, publicKey);
        return Unirest.post(url)
                .header("Content-Type", "application/json")
                .header("X-Sign", sign)
                .body(jsonString)
                .asString();
    }

    public static HttpResponse<String> queryOrder(String url, String publicKey, GdOrderQueryRequestParam param) throws Exception {
        String beforeSignStr = param.toBeforeSignStr();
        String sign = param.getSign(publicKey);
        return Unirest.get(url + beforeSignStr)
                .header("Content-Type", "application/json")
                .header("X-Sign", sign)
                .asString();
    }


    public static void main(String[] args) throws Exception {
        String data = "{\"order_data\":{\"代理商账号\":\"代理商账号\",\"使用人姓名\":\"使用人姓名\",\"使用人证件号\":\"370102199003072994\",\"业务类型\":\"移动业务\",\"办理类型\":\"新装主卡\",\"发票信息\":{\"发票投递方式\":\"不需要\",\"发票抬头\":\"\",\"电子邮箱\":\"\"},\"客户信息\":{\"客户类型\":\"普通客户\",\"客户证件号码\":\"445121199609133***\",\"客户证件姓名\":\"曾锦鑫\",\"客户证件类型\":\"身份证\",\"联系人\":\"曾锦鑫\",\"联系电话\":\"17807688***\"},\"接口下单分发账号\":\"\",\"接口下单分发账号名称\":\"\",\"接口下单账号\":\"pcesurf\",\"揽装信息\":{\"协销工号\":\"\",\"揽装工号\":\"30296079\"},\"一次性费用项\":{\"费用项列表\":[{\"缴费方式\":\"穗易付\",\"费用项名称\":\"预存50得100\",\"费用项类型\":\"\",\"费用项金额\":\"50\"}]},\"月租费用项\":{\"缴费方式\":\"现金支付\",\"费用项列表\":[{\"费用项名称\":\"(AI受理)19元星卡+3G+9元通行证\"}]},\"物流信息\":{\"发货类型\":\"同德仓发货\",\"受理类型\":\"后置受理\",\"回收资料\":\"\",\"配送公司\":\"EMS\",\"配送失败是否需要回退\":\"否\",\"配送类型\":\"高值服务\"},\"移动接入\":[{\"UIM实物串号\":\"\",\"号码类型\":\"主卡\",\"移动接入号\":\"随机\",\"订购类型\":\"新装\"}],\"订单备注\":\"\",\"订单来源单号\":\"\",\"订购产品\":{\"AI编码\":\"DE58674702734165B55F3BFE402813C5\",\"产品名称\":\"19元星卡+3G+9元通行证\",\"付费类型\":\"预付费\",\"属性列表\":[{\"属性值\":\"\",\"属性名\":\"\"}]},\"配送信息\":{\"区\":\"潮安县\",\"市\":\"潮州市\",\"省\":\"广东省\",\"联系人\":\"曾锦鑫\",\"联系电话\":\"17807688***\",\"详细地址\":\"凤塘镇南门村老农机对面惠信手机\",\"配送产品\":[{\"产品名称\":\"实名卡套YXS471\",\"产品数量\":\"1\",\"产品类型\":\"礼品\"}]}}}";
        System.out.println(data);
        System.out.println(data);
//        GdOrderCreateRequestParamCn create = JSON.parseObject(data, GdOrderCreateRequestParamCn.class);


        GdOrderCreateRequestParam param = getParam();
        HttpResponse<String> order = createOrder("https://applet.mini189.cn/pgprod/generate?turbo=1", publicKey,param);

//        HttpResponse<String> order = queryOrder("https://applet.mini189.cn/pgprod/query/query-order-info?", publicKey ,new GdOrderQueryRequestParam() );
//        System.out.println(publicKey);

        System.out.println("getStatus" + order.getStatus());
        System.out.println("getBody" + order.getBody());
        System.out.println("getStatusText" + order.getStatusText());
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
