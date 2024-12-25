package cn.iocoder.yudao.module.haoka.api.guangdong;

import lombok.Data;

import java.util.List;

@Data
public class GdOrderCreateRequestParam {
    /**
     * 代理商账号
     * 是否必填：N
     */
    public String agentAccount;

    /**
     * 使用人姓名
     * 是否必填：N
     */
    public String userName;

    /**
     * 使用人证件号
     * 是否必填：N
     */
    public String userIDNumber;

    /**
     * 业务类型
     * 是否必填：Y
     * 说明：固定传值，现支持业务类型有:
     * 融合业务, 单宽业务, 移动业务, 老用户更换套餐业务, 杂项甩单业务, 政企模板甩单业务, 政企融合业务, 政企移动业务,
     * 政企建档业务, 增值业务, 预付费派卡业务, 后付费派卡业务, 老用户续约业务, 预付费礼包业务,
     * 礼品配送业务, 登录业务, 赋能产品业务, 一户一案业务, 政企一户一案业务
     */
    public String businessType;

    /**
     * 办理类型
     * 是否必填：N
     * 说明：新宽新移, 新宽旧移, 旧宽新移, 旧宽旧移, 新装主卡, 话费充值
     */
    public String handlingType;

    /**
     * 发票信息
     * 是否必填：N
     */
    public InvoiceInfo invoiceInfo;

    /**
     * 客户信息
     * 是否必填：N
     */
    public CustomerInfo customerInfo;

    /**
     * 接口下单分发账号
     * 是否必填：N
     */
    public String interfaceDispatchAccount;

    /**
     * 接口下单分发账号名称
     * 是否必填：N
     */
    public String interfaceDispatchAccountName;

    /**
     * 接口下单账号
     * 是否必填：Y
     * 说明：系统的下单账号，私下提供
     */
    public String interfaceOrderAccount;

    /**
     * 揽装信息
     * 是否必填：Y
     */
    public LiftingInfo liftingInfo;

    /**
     * 一次性费用项
     * 是否必填：N
     */
    public OneTimeFee oneTimeFee;

    /**
     * 月租费用项
     * 是否必填：N
     */
    public MonthlyFee monthlyFee;

    /**
     * 物流信息
     * 是否必填：N
     */
    public LogisticsInfo logisticsInfo;

    /**
     * 移动接入
     * 是否必填：N
     * 说明：移动接入为数组，可以为多个。号码新装时传入，其他时候传空值
     */
    public List<MobileAccess> mobileAccess;

    /**
     * 订单备注
     * 是否必填：N
     */
    public String orderRemark;

    /**
     * 订单来源单号
     * 是否必填：N
     */
    public String orderSourceNumber;

    /**
     * 订购产品
     * 是否必填：Y
     */
    public OrderProduct orderProduct;

    /**
     * 配送信息
     * 是否必填：N
     */
    public DeliveryInfo deliveryInfo;

    // 嵌套类定义

    @Data
    public static class InvoiceInfo {
        /**
         * 发票投递方式
         * 是否必填：Y
         * 说明：[一次性发票]，[分月发票]，[不需要]
         */
        public String invoiceDeliveryMethod;

        /**
         * 发票抬头
         * 是否必填：N
         * 说明：发票投递方式=不需要的时候不需要传，其他情况必传
         */
        public String invoiceTitle;

        /**
         * 电子邮箱
         * 是否必填：N
         * 说明：发票投递方式=不需要的时候不需要传，其他情况必传
         */
        public String email;
    }

    @Data
    public static class CustomerInfo {
        /**
         * 客户类型
         * 是否必填：N
         * 说明：政企客户或普通客户，默认为普通客户
         */
        public String customerType;

        /**
         * 客户证件号码
         * 是否必填：Y
         */
        public String customerIDNumber;

        /**
         * 客户证件姓名
         * 是否必填：Y
         */
        public String customerName;

        /**
         * 客户证件类型
         * 是否必填：Y
         * 说明：[身份证]，[工商营业执照]
         */
        public String customerIDType;

        /**
         * 联系人
         * 是否必填：Y
         * 说明：订单联系人
         */
        public String contactPerson;

        /**
         * 联系电话
         * 是否必填：Y
         * 说明：订单联系电话
         */
        public String contactPhone;

        /**
         * 客户证件地址
         * 是否必填：N
         */
        public String customerAddress;

        /**
         * 通讯地址
         * 是否必填：N
         */
        public String mailingAddress;
    }

    @Data
    public static class LiftingInfo {
        /**
         * 揽装工号
         * 是否必填：Y
         */
        public String liftingStaffNumber;

        /**
         * 协销工号
         * 是否必填：N
         */
        public String assistantStaffNumber;
    }
    @Data

    public static class OneTimeFee {
        /**
         * 费用项列表
         * 是否必填：Y
         */
        public List<FeeItem> feeItemList;

        @Data
        public static class FeeItem {
            /**
             * 缴费方式
             * 是否必填：N
             */
            public String paymentMethod;

            /**
             * 费用项名称
             * 是否必填：Y
             */
            public String feeItemName;

            /**
             * 费用项金额
             * 是否必填：Y
             */
            public String feeItemAmount;
        }
    }

    @Data
    public static class MonthlyFee {
        /**
         * 缴费方式
         * 是否必填：Y
         * 说明：银行划扣, 穗易付, 现金支付, 托收签约, 与已有接入号一致, 原套餐缴费方式
         */
        public String paymentMethod;

        /**
         * 费用项列表
         * 是否必填：Y
         */
        public List<FeeItem> feeItemList;

        @Data
        public static class FeeItem {
            /**
             * 费用项名称
             * 是否必填：Y
             */
            public String feeItemName;
        }
    }

    @Data
    public static class LogisticsInfo {
        /**
         * 发货类型
         * 是否必填：N
         * 说明：同德仓发货/代理商自行发货/面对面交付/京东仓发货/京东上门实名，默认：面对面交付
         */
        public String shippingType;

//        public String 发货类型;
//
//        public String 受理类型;
//
//        public String 回收资料;

        /**
         * 配送公司
         * 是否必填：N
         * 说明：同德仓发货时必传，可选：EMS/京东快递/极兔，非同德仓发货时不传
         */
        public String deliveryCompany;

        /**
         * 配送类型
         * 是否必填：N
         * 说明：同德仓发货时必传，普通服务/高值服务，默认：普通服务
         */
        public String deliveryType;

        /**
         * 配送失败是否需要回退
         * 是否必填：N
         * 说明：同德仓发货时必传，是/否，默认：是，非同德仓发货时不传
         */
        public String returnOnDeliveryFailure;
    }

    @Data
    public static class MobileAccess {
        /**
         * 移动接入号
         * 是否必填：Y
         */
        public String mobileAccessNumber;

        /**
         * UIM实物串号
         * 是否必填：N
         * 说明：旧宽新移，旧宽旧移需要填写
         */
        public String uimPhysicalSerialNumber;

        /**
         * 号码类型
         * 是否必填：N
         * 说明：[主卡]，[副卡1]，[副卡2]...，不填默认主卡
         */
        public String numberType;

        /**
         * 订购类型
         * 是否必填：N
         * 说明：[新装]，[已有]，[携转]，默认为新装
         */
        public String orderType;
    }

    @Data
    public static class OrderProduct {
        /**
         * 产品名称
         * 是否必填：Y
         */
        public String productName;

        /**
         * AI编码
         * 是否必填：N
         * 说明：多个用,分隔，下单产品使用 AI 受理时，必传，产品对应 AI 编码找机器人组确认
         */
        public String aiCode;

        /**
         * 付费类型
         * 是否必填：N
         * 说明：预付费、后付费、其他
         */
        public String paymentType;

        /**
         * 属性列表
         * 是否必填：N
         */
        public List<ProductProperty> propertyList;

        @Data
        public static class ProductProperty {
            /**
             * 属性名
             * 是否必填：Y
             * 说明：产品属性的中文名，现不需要传属性英文名，会根据中文名查找英文名
             */
            public String propertyName;

            /**
             * 属性值
             * 是否必填：Y
             * 说明：如果有多个值用,分隔
             */
            public String propertyValue;
        }
    }

    @Data
    public static class DeliveryInfo {
        /**
         * 省
         * 是否必填：Y
         */
        public String province;

        /**
         * 市
         * 是否必填：Y
         */
        public String city;

        /**
         * 区
         * 是否必填：Y
         */
        public String district;

        /**
         * 详细地址
         * 是否必填：Y
         * 说明：不含省、市、区，会导致配送地址校验失败
         */
        public String detailedAddress;

        /**
         * 联系人
         * 是否必填：Y
         */
        public String contactPerson;

        /**
         * 联系电话
         * 是否必填：Y
         */
        public String contactPhone;

        /**
         * 配送产品
         * 是否必填：N
         */
        public List<DeliveryProduct> deliveryProduct;

        @Data
        public static class DeliveryProduct {
            /**
             * 产品名称
             * 是否必填：Y
             */
            public String productName;

            /**
             * 产品数量
             * 是否必填：Y
             */
            public String productQuantity;

            /**
             * 产品类型
             * 是否必填：Y
             * 说明：礼品, 终端, 号卡
             */
            public String productType;
        }
    }
}
