package cn.iocoder.yudao.module.haoka.api.guangdong;

import java.util.List;
import java.util.stream.Collectors;

public class OrderDataConverter {

    public static OrderDataCN convertToCN(OrderDataEN enOrder) {
        OrderDataCN cnOrder = new OrderDataCN();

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

    private static OrderDataCN.发票信息 convertInvoiceInfo(OrderDataEN.InvoiceInfo enInvoiceInfo) {
        if (enInvoiceInfo == null) {
            return null;
        }
        OrderDataCN.发票信息 cnInvoiceInfo = new OrderDataCN.发票信息();
        cnInvoiceInfo.发票投递方式 = enInvoiceInfo.invoiceDeliveryMethod;
        cnInvoiceInfo.发票抬头 = enInvoiceInfo.invoiceTitle;
        cnInvoiceInfo.电子邮箱 = enInvoiceInfo.email;
        return cnInvoiceInfo;
    }

    private static OrderDataCN.客户信息 convertCustomerInfo(OrderDataEN.CustomerInfo enCustomerInfo) {
        if (enCustomerInfo == null) {
            return null;
        }
        OrderDataCN.客户信息 cnCustomerInfo = new OrderDataCN.客户信息();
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

    private static OrderDataCN.揽装信息 convertLiftingInfo(OrderDataEN.LiftingInfo enLiftingInfo) {
        if (enLiftingInfo == null) {
            return null;
        }
        OrderDataCN.揽装信息 cnLiftingInfo = new OrderDataCN.揽装信息();
        cnLiftingInfo.揽装工号 = enLiftingInfo.liftingStaffNumber;
        cnLiftingInfo.协销工号 = enLiftingInfo.assistantStaffNumber;
        return cnLiftingInfo;
    }

    private static OrderDataCN.一次性费用项 convertOneTimeFee(OrderDataEN.OneTimeFee enOneTimeFee) {
        if (enOneTimeFee == null) {
            return null;
        }
        OrderDataCN.一次性费用项 cnOneTimeFee = new OrderDataCN.一次性费用项();
        cnOneTimeFee.费用项列表 = enOneTimeFee.feeItemList.stream()
                .map(OrderDataConverter::convertFeeItem)
                .collect(Collectors.toList());
        return cnOneTimeFee;
    }

    private static OrderDataCN.一次性费用项.费用项 convertFeeItem(OrderDataEN.OneTimeFee.FeeItem enFeeItem) {
        if (enFeeItem == null) {
            return null;
        }
        OrderDataCN.一次性费用项.费用项 cnFeeItem = new OrderDataCN.一次性费用项.费用项();
        cnFeeItem.缴费方式 = enFeeItem.paymentMethod;
        cnFeeItem.费用项名称 = enFeeItem.feeItemName;
        cnFeeItem.费用项金额 = enFeeItem.feeItemAmount;
        return cnFeeItem;
    }

    private static OrderDataCN.月租费用项 convertMonthlyFee(OrderDataEN.MonthlyFee enMonthlyFee) {
        if (enMonthlyFee == null) {
            return null;
        }
        OrderDataCN.月租费用项 cnMonthlyFee = new OrderDataCN.月租费用项();
        cnMonthlyFee.缴费方式 = enMonthlyFee.paymentMethod;
        cnMonthlyFee.费用项列表 = enMonthlyFee.feeItemList.stream()
                .map(OrderDataConverter::convertMonthlyFeeItem)
                .collect(Collectors.toList());
        return cnMonthlyFee;
    }

    private static OrderDataCN.月租费用项.费用项 convertMonthlyFeeItem(OrderDataEN.MonthlyFee.FeeItem enFeeItem) {
        if (enFeeItem == null) {
            return null;
        }
        OrderDataCN.月租费用项.费用项 cnFeeItem = new OrderDataCN.月租费用项.费用项();
        cnFeeItem.费用项名称 = enFeeItem.feeItemName;
        return cnFeeItem;
    }

    private static OrderDataCN.物流信息 convertLogisticsInfo(OrderDataEN.LogisticsInfo enLogisticsInfo) {
        if (enLogisticsInfo == null) {
            return null;
        }
        OrderDataCN.物流信息 cnLogisticsInfo = new OrderDataCN.物流信息();
        cnLogisticsInfo.发货类型 = enLogisticsInfo.shippingType;
        cnLogisticsInfo.配送公司 = enLogisticsInfo.deliveryCompany;
        cnLogisticsInfo.配送类型 = enLogisticsInfo.deliveryType;
        cnLogisticsInfo.配送失败是否需要回退 = enLogisticsInfo.returnOnDeliveryFailure;
        return cnLogisticsInfo;
    }

    private static List<OrderDataCN.移动接入> convertMobileAccessList(List<OrderDataEN.MobileAccess> enMobileAccessList) {
        if (enMobileAccessList == null) {
            return null;
        }
        return enMobileAccessList.stream()
                .map(OrderDataConverter::convertMobileAccess)
                .collect(Collectors.toList());
    }

    private static OrderDataCN.移动接入 convertMobileAccess(OrderDataEN.MobileAccess enMobileAccess) {
        if (enMobileAccess == null) {
            return null;
        }
        OrderDataCN.移动接入 cnMobileAccess = new OrderDataCN.移动接入();
        cnMobileAccess.移动接入号 = enMobileAccess.mobileAccessNumber;
        cnMobileAccess.UIM实物串号 = enMobileAccess.uimPhysicalSerialNumber;
        cnMobileAccess.号码类型 = enMobileAccess.numberType;
        cnMobileAccess.订购类型 = enMobileAccess.orderType;
        return cnMobileAccess;
    }

    private static OrderDataCN.订购产品 convertOrderProduct(OrderDataEN.OrderProduct enOrderProduct) {
        if (enOrderProduct == null) {
            return null;
        }
        OrderDataCN.订购产品 cnOrderProduct = new OrderDataCN.订购产品();
        cnOrderProduct.产品名称 = enOrderProduct.productName;
        cnOrderProduct.AI编码 = enOrderProduct.aiCode;
        cnOrderProduct.付费类型 = enOrderProduct.paymentType;
        cnOrderProduct.属性列表 = enOrderProduct.propertyList.stream()
                .map(OrderDataConverter::convertProductProperty)
                .collect(Collectors.toList());
        return cnOrderProduct;
    }

    private static OrderDataCN.订购产品.属性 convertProductProperty(OrderDataEN.OrderProduct.ProductProperty enProperty) {
        if (enProperty == null) {
            return null;
        }
        OrderDataCN.订购产品.属性 cnProperty = new OrderDataCN.订购产品.属性();
        cnProperty.属性名 = enProperty.propertyName;
        cnProperty.属性值 = enProperty.propertyValue;
        return cnProperty;
    }

    private static OrderDataCN.配送信息 convertDeliveryInfo(OrderDataEN.DeliveryInfo enDeliveryInfo) {
        if (enDeliveryInfo == null) {
            return null;
        }
        OrderDataCN.配送信息 cnDeliveryInfo = new OrderDataCN.配送信息();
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

    private static OrderDataCN.配送信息.配送产品 convertDeliveryProduct(OrderDataEN.DeliveryInfo.DeliveryProduct enDeliveryProduct) {
        if (enDeliveryProduct == null) {
            return null;
        }
        OrderDataCN.配送信息.配送产品 cnDeliveryProduct = new OrderDataCN.配送信息.配送产品();
        cnDeliveryProduct.产品名称 = enDeliveryProduct.productName;
        cnDeliveryProduct.产品数量 = enDeliveryProduct.productQuantity;
        cnDeliveryProduct.产品类型 = enDeliveryProduct.productType;
        return cnDeliveryProduct;
    }
}
