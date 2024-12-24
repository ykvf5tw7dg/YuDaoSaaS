package cn.iocoder.yudao.module.haoka.api.guangdong;


import java.util.*;

import com.alibaba.fastjson.JSON;
import com.mashape.unirest.http.Unirest;


public class CreateOrder {
    public static  String getStr() {
        // 创建 OrderDataEN 对象
        OrderDataEN orderData = new OrderDataEN();

        // 填充字段
        orderData.agentAccount = "代理商账号";
        orderData.userName = "使用人姓名";
        orderData.userIDNumber = "370102199003072994";
        orderData.businessType = "移动业务";
        orderData.handlingType = "新装主卡";

        // 填充发票信息
        OrderDataEN.InvoiceInfo invoiceInfo = new OrderDataEN.InvoiceInfo();
        invoiceInfo.invoiceDeliveryMethod = "不需要";
        invoiceInfo.invoiceTitle = "";
        invoiceInfo.email = "";
        orderData.invoiceInfo = invoiceInfo;

        // 填充客户信息
        OrderDataEN.CustomerInfo customerInfo = new OrderDataEN.CustomerInfo();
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
        OrderDataEN.LiftingInfo liftingInfo = new OrderDataEN.LiftingInfo();
        liftingInfo.liftingStaffNumber = "30296079";
        liftingInfo.assistantStaffNumber = "";
        orderData.liftingInfo = liftingInfo;

        // 填充一次性费用项
        OrderDataEN.OneTimeFee oneTimeFee = new OrderDataEN.OneTimeFee();
        OrderDataEN.OneTimeFee.FeeItem feeItem = new OrderDataEN.OneTimeFee.FeeItem();
        feeItem.paymentMethod = "穗易付";
        feeItem.feeItemName = "预存50得100";
        feeItem.feeItemAmount = "50";
        oneTimeFee.feeItemList = Collections.singletonList(feeItem);
        orderData.oneTimeFee = oneTimeFee;

        // 填充月租费用项
        OrderDataEN.MonthlyFee monthlyFee = new OrderDataEN.MonthlyFee();
        OrderDataEN.MonthlyFee.FeeItem monthlyFeeItem = new OrderDataEN.MonthlyFee.FeeItem();
        monthlyFeeItem.feeItemName = "(AI受理)19元星卡+3G+9元通行证";
        monthlyFee.paymentMethod = "现金支付";
        monthlyFee.feeItemList = Collections.singletonList(monthlyFeeItem);
        orderData.monthlyFee = monthlyFee;

        // 填充物流信息
        OrderDataEN.LogisticsInfo logisticsInfo = new OrderDataEN.LogisticsInfo();
        logisticsInfo.shippingType = "同德仓发货";
        logisticsInfo.deliveryCompany = "EMS";
        logisticsInfo.deliveryType = "高值服务";
        logisticsInfo.returnOnDeliveryFailure = "否";
        orderData.logisticsInfo = logisticsInfo;

        // 填充移动接入
        OrderDataEN.MobileAccess mobileAccess = new OrderDataEN.MobileAccess();
        mobileAccess.mobileAccessNumber = "随机";
        mobileAccess.uimPhysicalSerialNumber = "";
        mobileAccess.numberType = "主卡";
        mobileAccess.orderType = "新装";
        orderData.mobileAccess = Collections.singletonList(mobileAccess);

        // 填充订单备注
        orderData.orderRemark = "";
        orderData.orderSourceNumber = "";

        // 填充订购产品
        OrderDataEN.OrderProduct orderProduct = new OrderDataEN.OrderProduct();
        orderProduct.productName = "19元星卡+3G+9元通行证";
        orderProduct.aiCode = "DE58674702734165B55F3BFE402813C5";
        orderProduct.paymentType = "预付费";
        OrderDataEN.OrderProduct.ProductProperty productProperty = new OrderDataEN.OrderProduct.ProductProperty();
        productProperty.propertyName = "";
        productProperty.propertyValue = "";
        orderProduct.propertyList = Collections.singletonList(productProperty);
        orderData.orderProduct = orderProduct;

        // 填充配送信息
        OrderDataEN.DeliveryInfo deliveryInfo = new OrderDataEN.DeliveryInfo();
        deliveryInfo.province = "广东省";
        deliveryInfo.city = "潮州市";
        deliveryInfo.district = "潮安县";
        deliveryInfo.detailedAddress = "凤塘镇南门村老农机对面惠信手机";
        deliveryInfo.contactPerson = "曾锦鑫";
        deliveryInfo.contactPhone = "17807688***";
        OrderDataEN.DeliveryInfo.DeliveryProduct deliveryProduct = new OrderDataEN.DeliveryInfo.DeliveryProduct();
        deliveryProduct.productName = "实名卡套YXS471";
        deliveryProduct.productQuantity = "1";
        deliveryProduct.productType = "礼品";
        deliveryInfo.deliveryProduct = Collections.singletonList(deliveryProduct);
        orderData.deliveryInfo = deliveryInfo;

        // 打印结果
        System.out.println(orderData);

        OrderDataCN orderDataCN = OrderDataConverter.convertToCN(orderData);
        String jsonString = JSON.toJSONString(orderDataCN);
        System.out.println(jsonString);

        return  jsonString;
    }
 
	public static int idSn = 0;

	public static void main(String[] args) throws Exception {
		
        String publicKey =
                "MIIBIjANBgkqhkiG9w0BAQEFAAOCAQ8AMIIBCgKCAQEAok8DnvM2OBwtzNoJb4nA" +
                "jn4lgCkSxLyRw5lLiUfsi+40h00CGAC1arvbinTTbtrSnm4YDYlaJwveiOeDKdk0" +
                "f2Yglb/8loEbNTqb1OqNxUeM1wYLRBXvAkkZ5fZllajWzFMkoNU/JQ4+T8sMATxm" +
                "1d1XRcgM6zlgVwX6siDoLZ5Dm23CTS7SXhyMLtS9cgLefHcOckPQyXoB/IJqb0K1" +
                "P0Sk0PE1OSRzpsI9JVzhsSW164fwYpxEbygj9O9JAmAszixwItt2j5zLJ6zRnK3R" +
                "OrcAVMN/vpXTN2dCLGZXQrsTK9sAWASzIWTiQRzmnwxsQY7y4u2h+k41n8Z5tw03" +
                "wwIDAQAB";
        System.out.println(publicKey);
		String data = "{\"order_data\":{\"代理商账号\":\"代理商账号\",\"使用人姓名\":\"使用人姓名\",\"使用人证件号\":\"370102199003072994\",\"业务类型\":\"移动业务\",\"办理类型\":\"新装主卡\",\"发票信息\":{\"发票投递方式\":\"不需要\",\"发票抬头\":\"\",\"电子邮箱\":\"\"},\"客户信息\":{\"客户类型\":\"普通客户\",\"客户证件号码\":\"445121199609133***\",\"客户证件姓名\":\"曾锦鑫\",\"客户证件类型\":\"身份证\",\"联系人\":\"曾锦鑫\",\"联系电话\":\"17807688***\"},\"接口下单分发账号\":\"\",\"接口下单分发账号名称\":\"\",\"接口下单账号\":\"pcesurf\",\"揽装信息\":{\"协销工号\":\"\",\"揽装工号\":\"30296079\"},\"一次性费用项\":{\"费用项列表\":[{\"缴费方式\":\"穗易付\",\"费用项名称\":\"预存50得100\",\"费用项类型\":\"\",\"费用项金额\":\"50\"}]},\"月租费用项\":{\"缴费方式\":\"现金支付\",\"费用项列表\":[{\"费用项名称\":\"(AI受理)19元星卡+3G+9元通行证\"}]},\"物流信息\":{\"发货类型\":\"同德仓发货\",\"受理类型\":\"后置受理\",\"回收资料\":\"\",\"配送公司\":\"EMS\",\"配送失败是否需要回退\":\"否\",\"配送类型\":\"高值服务\"},\"移动接入\":[{\"UIM实物串号\":\"\",\"号码类型\":\"主卡\",\"移动接入号\":\"随机\",\"订购类型\":\"新装\"}],\"订单备注\":\"\",\"订单来源单号\":\"\",\"订购产品\":{\"AI编码\":\"DE58674702734165B55F3BFE402813C5\",\"产品名称\":\"19元星卡+3G+9元通行证\",\"付费类型\":\"预付费\",\"属性列表\":[{\"属性值\":\"\",\"属性名\":\"\"}]},\"配送信息\":{\"区\":\"潮安县\",\"市\":\"潮州市\",\"省\":\"广东省\",\"联系人\":\"曾锦鑫\",\"联系电话\":\"17807688***\",\"详细地址\":\"凤塘镇南门村老农机对面惠信手机\",\"配送产品\":[{\"产品名称\":\"实名卡套YXS471\",\"产品数量\":\"1\",\"产品类型\":\"礼品\"}]}}}";
        // String dataOLD = getStr();
        // System.out.println(dataOLD);
        System.out.println("---"+data);
        // 获得md5串
        String sign = MD5Utils.md5Digest(data); // OK
        System.out.println("MD5--"+sign);
        // 获得小写md5串
        sign = sign.toLowerCase();
        System.out.println(sign);
        // RSA加密
        byte[] encodedData = RSAUtils.encryptByPublicKey(sign, publicKey);
        sign = Base64.getEncoder().encodeToString(encodedData);
        System.out.println("签名："+sign);
        //去除换行
        sign = sign.replaceAll("[\\r\\n]", "");
        // sign = getSign(data,publicKey);
        System.out.println("签名2  ："+sign);
		try {
			com.mashape.unirest.http.HttpResponse<String> response = Unirest.post("https://applet.mini189.cn/pgprod/generate?turbo=1")
					  .header("Content-Type", "application/json")
					  .header("X-Sign", sign)
					  .body(data)
					  .asString();
			System.out.println("调用下单接口[https://applet.mini189.cn/dev/generate?turbo=1]入参："+data);
            System.out.println(" 返回："+response.getStatus());
            System.out.println(" 返回："+response.getBody());
		} catch (Exception e) {
			System.out.println("调用下单接口异常"+e.getMessage());
		}
	}


}
