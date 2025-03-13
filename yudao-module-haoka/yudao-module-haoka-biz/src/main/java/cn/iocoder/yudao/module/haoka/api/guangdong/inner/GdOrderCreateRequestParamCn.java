package cn.iocoder.yudao.module.haoka.api.guangdong.inner;

import java.util.List;

public class GdOrderCreateRequestParamCn {
    /**
     * 代理商账号
     * 是否必填：N
     */
    public String 代理商账号;

    /**
     * 使用人姓名
     * 是否必填：N
     */
    public String 使用人姓名;

    /**
     * 使用人证件号
     * 是否必填：N
     */
    public String 使用人证件号;

    /**
     * 业务类型
     * 是否必填：Y
     * 说明：固定传值，现支持业务类型有:
     * 融合业务, 单宽业务, 移动业务, 老用户更换套餐业务, 杂项甩单业务, 政企模板甩单业务, 政企融合业务, 政企移动业务, 政企建档业务, 增值业务, 预付费派卡业务, 后付费派卡业务, 老用户续约业务, 预付费礼包业务, 礼品配送业务, 登录业务, 赋能产品业务, 一户一案业务, 政企一户一案业务
     */
    public String 业务类型;

    /**
     * 办理类型
     * 是否必填：N
     * 说明：新宽新移, 新宽旧移, 旧宽新移, 旧宽旧移, 新装主卡, 话费充值
     */
    public String 办理类型;

    /**
     * 发票信息
     * 是否必填：N
     */
    public 发票信息 发票信息;

    /**
     * 客户信息
     * 是否必填：N
     */
    public 客户信息 客户信息;

    /**
     * 接口下单分发账号
     * 是否必填：N
     */
    public String 接口下单分发账号;

    /**
     * 接口下单分发账号名称
     * 是否必填：N
     */
    public String 接口下单分发账号名称;

    /**
     * 接口下单账号
     * 是否必填：Y
     * 说明：系统的下单账号，私下提供
     */
    public String 接口下单账号;

    /**
     * 揽装信息
     * 是否必填：Y
     */
    public 揽装信息 揽装信息;

    /**
     * 一次性费用项
     * 是否必填：N
     */
    public 一次性费用项 一次性费用项;

    /**
     * 月租费用项
     * 是否必填：N
     */
    public 月租费用项 月租费用项;

    /**
     * 物流信息
     * 是否必填：N
     */
    public 物流信息 物流信息;

    /**
     * 移动接入
     * 是否必填：N
     * 说明：移动接入为数组，可以为多个。号码新装时传入，其他时候传空值
     */
    public List<移动接入> 移动接入;

    /**
     * 订单备注
     * 是否必填：N
     */
    public String 订单备注;

    /**
     * 订单来源单号
     * 是否必填：N
     */
    public String 订单来源单号;

    /**
     * 订购产品
     * 是否必填：Y
     */
    public 订购产品 订购产品;

    /**
     * 配送信息
     * 是否必填：N
     */
    public 配送信息 配送信息;

    // 嵌套类定义

    public static class 发票信息 {
        /**
         * 发票投递方式
         * 是否必填：Y
         * 说明：[一次性发票]，[分月发票]，[不需要]
         */
        public String 发票投递方式;

        /**
         * 发票抬头
         * 是否必填：N
         * 说明：发票投递方式=不需要的时候不需要传，其他情况必传
         */
        public String 发票抬头;

        /**
         * 电子邮箱
         * 是否必填：N
         * 说明：发票投递方式=不需要的时候不需要传，其他情况必传
         */
        public String 电子邮箱;
    }

    public static class 客户信息 {
        /**
         * 客户类型
         * 是否必填：N
         * 说明：政企客户或普通客户，默认为普通客户
         */
        public String 客户类型;

        /**
         * 客户证件号码
         * 是否必填：Y
         */
        public String 客户证件号码;

        /**
         * 客户证件姓名
         * 是否必填：Y
         */
        public String 客户证件姓名;

        /**
         * 客户证件类型
         * 是否必填：Y
         * 说明：[身份证]，[工商营业执照]
         */
        public String 客户证件类型;

        /**
         * 联系人
         * 是否必填：Y
         * 说明：订单联系人
         */
        public String 联系人;

        /**
         * 联系电话
         * 是否必填：Y
         * 说明：订单联系电话
         */
        public String 联系电话;

        /**
         * 客户证件地址
         * 是否必填：N
         */
        public String 客户证件地址;

        /**
         * 通讯地址
         * 是否必填：N
         */
        public String 通讯地址;
    }

    public static class 揽装信息 {
        /**
         * 揽装工号
         * 是否必填：Y
         */
        public String 揽装工号;

        /**
         * 协销工号
         * 是否必填：N
         */
        public String 协销工号;
    }

    public static class 一次性费用项 {
        /**
         * 费用项列表
         * 是否必填：Y
         */
        public List<费用项> 费用项列表;

        public static class 费用项 {
            /**
             * 缴费方式
             * 是否必填：N
             */
            public String 缴费方式;

            /**
             * 费用项名称
             * 是否必填：Y
             */
            public String 费用项名称;

            /**
             * 费用项金额
             * 是否必填：Y
             */
            public String 费用项金额;

            /**
             * 缴费方式
             * 是否必填：N
             */
            public String 费用项类型;
        }
    }

    public static class 月租费用项 {
        /**
         * 缴费方式
         * 是否必填：Y
         * 说明：银行划扣, 穗易付, 现金支付, 托收签约, 与已有接入号一致, 原套餐缴费方式
         */
        public String 缴费方式;

        /**
         * 费用项列表
         * 是否必填：Y
         */
        public List<费用项> 费用项列表;

        public static class 费用项 {
            /**
             * 费用项名称
             * 是否必填：Y
             */
            public String 费用项名称;
        }
    }

    public static class 物流信息 {
        /**
         * 发货类型
         * 是否必填：N
         * 说明：同德仓发货/代理商自行发货/面对面交付/京东仓发货/京东上门实名，默认：面对面交付
         */
        public String 发货类型;

        public String 受理类型;

        public String 回收资料;


        /**
         * 配送公司
         * 是否必填：N
         * 说明：同德仓发货时必传，可选：EMS/京东快递/极兔，非同德仓发货时不传
         */
        public String 配送公司;

        /**
         * 配送类型
         * 是否必填：N
         * 说明：同德仓发货时必传，普通服务/高值服务，默认：普通服务
         */
        public String 配送类型;

        /**
         * 配送失败是否需要回退
         * 是否必填：N
         * 说明：同德仓发货时必传，是/否，默认：是，非同德仓发货时不传
         */
        public String 配送失败是否需要回退;
    }

    public static class 移动接入 {
        /**
         * 移动接入号
         * 是否必填：Y
         */
        public String 移动接入号;

        /**
         * UIM实物串号
         * 是否必填：N
         * 说明：旧宽新移，旧宽旧移需要填写
         */
        public String UIM实物串号;

        /**
         * 号码类型
         * 是否必填：N
         * 说明：[主卡]，[副卡1]，[副卡2]...，不填默认主卡
         */
        public String 号码类型;

        /**
         * 订购类型
         * 是否必填：N
         * 说明：[新装]，[已有]，[携转]，默认为新装
         */
        public String 订购类型;
    }

    public static class 订购产品 {
        /**
         * 产品名称
         * 是否必填：Y
         */
        public String 产品名称;

        /**
         * AI编码
         * 是否必填：N
         * 说明：多个用,分隔，下单产品使用 AI 受理时，必传，产品对应 AI 编码找机器人组确认
         */
        public String AI编码;

        /**
         * 付费类型
         * 是否必填：N
         * 说明：预付费、后付费、其他
         */
        public String 付费类型;

        /**
         * 属性列表
         * 是否必填：N
         */
        public List<属性> 属性列表;

        public static class 属性 {
            /**
             * 属性名
             * 是否必填：Y
             * 说明：产品属性的中文名，现不需要传属性英文名，会根据中文名查找英文名
             */
            public String 属性名;

            /**
             * 属性值
             * 是否必填：Y
             * 说明：如果有多个值用,分隔
             */
            public String 属性值;
        }
    }

    public static class 配送信息 {
        /**
         * 省
         * 是否必填：Y
         */
        public String 省;

        /**
         * 市
         * 是否必填：Y
         */
        public String 市;

        /**
         * 区
         * 是否必填：Y
         */
        public String 区;

        /**
         * 详细地址
         * 是否必填：Y
         * 说明：不含省、市、区，会导致配送地址校验失败
         */
        public String 详细地址;

        /**
         * 联系人
         * 是否必填：Y
         */
        public String 联系人;

        /**
         * 联系电话
         * 是否必填：Y
         */
        public String 联系电话;

        /**
         * 配送产品
         * 是否必填：N
         */
        public List<配送产品> 配送产品;

        public static class 配送产品 {
            /**
             * 产品名称
             * 是否必填：Y
             */
            public String 产品名称;

            /**
             * 产品数量
             * 是否必填：Y
             */
            public String 产品数量;

            /**
             * 产品类型
             * 是否必填：Y
             * 说明：礼品, 终端, 号卡
             */
            public String 产品类型;
        }
    }
}
