package cn.iocoder.yudao.module.haoka.api.guangdong.inner;

import cn.iocoder.yudao.module.haoka.api.guangdong.GdOrderCreateRequestParam;

import java.util.List;
import java.util.stream.Collectors;

public class OrderDataConverter {

    public static GdOrderCreateRequestParamCn convertToCN(GdOrderCreateRequestParam enOrder) {
        GdOrderCreateRequestParamCn cnOrder = new GdOrderCreateRequestParamCn();

        // 直接赋值字段
        cnOrder.代理商账号 = enOrder.agentAccount;
        cnOrder.使用人姓名 = enOrder.userName;
        cnOrder.使用人证件号 = enOrder.userIDNumber;
        cnOrder.业务类型 = enOrder.businessType;
        cnOrder.办理类型 = enOrder.handlingType;
        cnOrder.发票信息 = convertInvoiceInfo(enOrder.invoiceInfo);
        cnOrder.客户信息 = convertCustomerInfo(enOrder.customerInfo);
        cnOrder.接口下单分发账号 = enOrder.interfaceDispatchAccount;
        cnOrder.接口下单分发账号名称 = enOrder.interfaceDispatchAccountName;
        cnOrder.接口下单账号 = enOrder.interfaceOrderAccount;
        cnOrder.揽装信息 = convertLiftingInfo(enOrder.liftingInfo);
        cnOrder.一次性费用项 = convertOneTimeFee(enOrder.oneTimeFee);
        cnOrder.月租费用项 = convertMonthlyFee(enOrder.monthlyFee);
        cnOrder.物流信息 = convertLogisticsInfo(enOrder.logisticsInfo);
        cnOrder.移动接入 = convertMobileAccessList(enOrder.mobileAccess);
        cnOrder.订单备注 = enOrder.orderRemark;
        cnOrder.订单来源单号 = enOrder.orderSourceNumber;
        cnOrder.订购产品 = convertOrderProduct(enOrder.orderProduct);
        cnOrder.配送信息 = convertDeliveryInfo(enOrder.deliveryInfo);

        return cnOrder;
    }

    private static GdOrderCreateRequestParamCn.发票信息 convertInvoiceInfo(GdOrderCreateRequestParam.InvoiceInfo enInvoiceInfo) {
        if (enInvoiceInfo == null) {
            return null;
        }
        GdOrderCreateRequestParamCn.发票信息 cnInvoiceInfo = new GdOrderCreateRequestParamCn.发票信息();
        cnInvoiceInfo.发票投递方式 = enInvoiceInfo.invoiceDeliveryMethod;
        cnInvoiceInfo.发票抬头 = enInvoiceInfo.invoiceTitle;
        cnInvoiceInfo.电子邮箱 = enInvoiceInfo.email;
        return cnInvoiceInfo;
    }

    private static GdOrderCreateRequestParamCn.客户信息 convertCustomerInfo(GdOrderCreateRequestParam.CustomerInfo enCustomerInfo) {
        if (enCustomerInfo == null) {
            return null;
        }
        GdOrderCreateRequestParamCn.客户信息 cnCustomerInfo = new GdOrderCreateRequestParamCn.客户信息();
        cnCustomerInfo.客户类型 = enCustomerInfo.customerType;
        cnCustomerInfo.客户证件号码 = enCustomerInfo.customerIDNumber;
        cnCustomerInfo.客户证件姓名 = enCustomerInfo.customerName;
        cnCustomerInfo.客户证件类型 = enCustomerInfo.customerIDType;
        cnCustomerInfo.联系人 = enCustomerInfo.contactPerson;
        cnCustomerInfo.联系电话 = enCustomerInfo.contactPhone;
        cnCustomerInfo.客户证件地址 = enCustomerInfo.customerAddress;
        cnCustomerInfo.通讯地址 = enCustomerInfo.mailingAddress;
        return cnCustomerInfo;
    }

    private static GdOrderCreateRequestParamCn.揽装信息 convertLiftingInfo(GdOrderCreateRequestParam.LiftingInfo enLiftingInfo) {
        if (enLiftingInfo == null) {
            return null;
        }
        GdOrderCreateRequestParamCn.揽装信息 cnLiftingInfo = new GdOrderCreateRequestParamCn.揽装信息();
        cnLiftingInfo.揽装工号 = enLiftingInfo.liftingStaffNumber;
        cnLiftingInfo.协销工号 = enLiftingInfo.assistantStaffNumber;
        return cnLiftingInfo;
    }

    private static GdOrderCreateRequestParamCn.一次性费用项 convertOneTimeFee(GdOrderCreateRequestParam.OneTimeFee enOneTimeFee) {
        if (enOneTimeFee == null) {
            return null;
        }
        GdOrderCreateRequestParamCn.一次性费用项 cnOneTimeFee = new GdOrderCreateRequestParamCn.一次性费用项();
        cnOneTimeFee.费用项列表 = enOneTimeFee.feeItemList.stream()
                .map(OrderDataConverter::convertFeeItem)
                .collect(Collectors.toList());
        return cnOneTimeFee;
    }

    private static GdOrderCreateRequestParamCn.一次性费用项.费用项 convertFeeItem(GdOrderCreateRequestParam.OneTimeFee.FeeItem enFeeItem) {
        if (enFeeItem == null) {
            return null;
        }
        GdOrderCreateRequestParamCn.一次性费用项.费用项 cnFeeItem = new GdOrderCreateRequestParamCn.一次性费用项.费用项();
        cnFeeItem.缴费方式 = enFeeItem.paymentMethod;
        cnFeeItem.费用项名称 = enFeeItem.feeItemName;
        cnFeeItem.费用项金额 = enFeeItem.feeItemAmount;
        return cnFeeItem;
    }

    private static GdOrderCreateRequestParamCn.月租费用项 convertMonthlyFee(GdOrderCreateRequestParam.MonthlyFee enMonthlyFee) {
        if (enMonthlyFee == null) {
            return null;
        }
        GdOrderCreateRequestParamCn.月租费用项 cnMonthlyFee = new GdOrderCreateRequestParamCn.月租费用项();
        cnMonthlyFee.缴费方式 = enMonthlyFee.paymentMethod;
        cnMonthlyFee.费用项列表 = enMonthlyFee.feeItemList.stream()
                .map(OrderDataConverter::convertMonthlyFeeItem)
                .collect(Collectors.toList());
        return cnMonthlyFee;
    }

    private static GdOrderCreateRequestParamCn.月租费用项.费用项 convertMonthlyFeeItem(GdOrderCreateRequestParam.MonthlyFee.FeeItem enFeeItem) {
        if (enFeeItem == null) {
            return null;
        }
        GdOrderCreateRequestParamCn.月租费用项.费用项 cnFeeItem = new GdOrderCreateRequestParamCn.月租费用项.费用项();
        cnFeeItem.费用项名称 = enFeeItem.feeItemName;
        return cnFeeItem;
    }

    private static GdOrderCreateRequestParamCn.物流信息 convertLogisticsInfo(GdOrderCreateRequestParam.LogisticsInfo enLogisticsInfo) {
        if (enLogisticsInfo == null) {
            return null;
        }
        GdOrderCreateRequestParamCn.物流信息 cnLogisticsInfo = new GdOrderCreateRequestParamCn.物流信息();
        cnLogisticsInfo.发货类型 = enLogisticsInfo.shippingType;
        cnLogisticsInfo.配送公司 = enLogisticsInfo.deliveryCompany;
        cnLogisticsInfo.配送类型 = enLogisticsInfo.deliveryType;
        cnLogisticsInfo.配送失败是否需要回退 = enLogisticsInfo.returnOnDeliveryFailure;
        return cnLogisticsInfo;
    }

    private static List<GdOrderCreateRequestParamCn.移动接入> convertMobileAccessList(List<GdOrderCreateRequestParam.MobileAccess> enMobileAccessList) {
        if (enMobileAccessList == null) {
            return null;
        }
        return enMobileAccessList.stream()
                .map(OrderDataConverter::convertMobileAccess)
                .collect(Collectors.toList());
    }

    private static GdOrderCreateRequestParamCn.移动接入 convertMobileAccess(GdOrderCreateRequestParam.MobileAccess enMobileAccess) {
        if (enMobileAccess == null) {
            return null;
        }
        GdOrderCreateRequestParamCn.移动接入 cnMobileAccess = new GdOrderCreateRequestParamCn.移动接入();
        cnMobileAccess.移动接入号 = enMobileAccess.mobileAccessNumber;
        cnMobileAccess.UIM实物串号 = enMobileAccess.uimPhysicalSerialNumber;
        cnMobileAccess.号码类型 = enMobileAccess.numberType;
        cnMobileAccess.订购类型 = enMobileAccess.orderType;
        return cnMobileAccess;
    }

    private static GdOrderCreateRequestParamCn.订购产品 convertOrderProduct(GdOrderCreateRequestParam.OrderProduct enOrderProduct) {
        if (enOrderProduct == null) {
            return null;
        }
        GdOrderCreateRequestParamCn.订购产品 cnOrderProduct = new GdOrderCreateRequestParamCn.订购产品();
        cnOrderProduct.产品名称 = enOrderProduct.productName;
        cnOrderProduct.AI编码 = enOrderProduct.aiCode;
        cnOrderProduct.付费类型 = enOrderProduct.paymentType;
        cnOrderProduct.属性列表 = enOrderProduct.propertyList.stream()
                .map(OrderDataConverter::convertProductProperty)
                .collect(Collectors.toList());
        return cnOrderProduct;
    }

    private static GdOrderCreateRequestParamCn.订购产品.属性 convertProductProperty(GdOrderCreateRequestParam.OrderProduct.ProductProperty enProperty) {
        if (enProperty == null) {
            return null;
        }
        GdOrderCreateRequestParamCn.订购产品.属性 cnProperty = new GdOrderCreateRequestParamCn.订购产品.属性();
        cnProperty.属性名 = enProperty.propertyName;
        cnProperty.属性值 = enProperty.propertyValue;
        return cnProperty;
    }

    private static GdOrderCreateRequestParamCn.配送信息 convertDeliveryInfo(GdOrderCreateRequestParam.DeliveryInfo enDeliveryInfo) {
        if (enDeliveryInfo == null) {
            return null;
        }
        GdOrderCreateRequestParamCn.配送信息 cnDeliveryInfo = new GdOrderCreateRequestParamCn.配送信息();
        cnDeliveryInfo.省 = enDeliveryInfo.province;
        cnDeliveryInfo.市 = enDeliveryInfo.city;
        cnDeliveryInfo.区 = enDeliveryInfo.district;
        cnDeliveryInfo.详细地址 = enDeliveryInfo.detailedAddress;
        cnDeliveryInfo.联系人 = enDeliveryInfo.contactPerson;
        cnDeliveryInfo.联系电话 = enDeliveryInfo.contactPhone;
        cnDeliveryInfo.配送产品 = enDeliveryInfo.deliveryProduct.stream()
                .map(OrderDataConverter::convertDeliveryProduct)
                .collect(Collectors.toList());
        return cnDeliveryInfo;
    }

    private static GdOrderCreateRequestParamCn.配送信息.配送产品 convertDeliveryProduct(GdOrderCreateRequestParam.DeliveryInfo.DeliveryProduct enDeliveryProduct) {
        if (enDeliveryProduct == null) {
            return null;
        }
        GdOrderCreateRequestParamCn.配送信息.配送产品 cnDeliveryProduct = new GdOrderCreateRequestParamCn.配送信息.配送产品();
        cnDeliveryProduct.产品名称 = enDeliveryProduct.productName;
        cnDeliveryProduct.产品数量 = enDeliveryProduct.productQuantity;
        cnDeliveryProduct.产品类型 = enDeliveryProduct.productType;
        return cnDeliveryProduct;
    }
}
