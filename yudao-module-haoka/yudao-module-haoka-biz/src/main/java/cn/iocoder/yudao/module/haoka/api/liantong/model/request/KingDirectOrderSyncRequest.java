package cn.iocoder.yudao.module.haoka.api.liantong.model.request;

import cn.iocoder.yudao.module.haoka.api.liantong.base.annotation.FieldValidate;
import cn.iocoder.yudao.module.haoka.api.liantong.model.ZopRequest;
import cn.iocoder.yudao.module.haoka.api.liantong.model.common.*;
import cn.iocoder.yudao.module.haoka.api.liantong.model.response.KingDirectOrderSyncResponse;
import cn.iocoder.yudao.module.haoka.api.liantong.model.response.KingPreOrderSyncResponse;

import javax.crypto.Mac;
import java.util.List;

/**
 * 省份移网订单接入请求类
 *
 * @author abin
 * @since 2022-09-14
 */
public class KingDirectOrderSyncRequest implements ZopRequest<KingDirectOrderSyncResponse> {

    @Override
    public String getPathName() {
        return "省份移网订单接入";
    }

    @Override
    public String getPath() {
        return "/link/king/card/order/directordersync";
    }

    @Override
    public Class<KingDirectOrderSyncResponse> getResponseClass() {
        return KingDirectOrderSyncResponse.class;
    }

    /**
     * 合作方订单号，建议使用合作方域名或简称+25位随机数拼接生成来保证ID的唯一性，25位随机数可以用时间戳+序列拼接生成 例如：didi20180101100200123451671809
     */
    @FieldValidate(notNull = true, maxLen = 30)
    private String orderId;

    /**
     * 触点编码：联通业务需求方指定分配,17位固定格式，如 08-1234-av23-89o6
     */
    @FieldValidate(notNull = true, matches = "^\\d{2}-\\w{4}-\\w{4}-\\w{4}$")
    private String channel;

    /**
     * 订单省份：注意是2位编码
     */
    @FieldValidate(notNull = true, fixLen = 2)
    private String provinceCode;

    /**
     * 订单地市：注意是3位编码
     */
    @FieldValidate(notNull = true, fixLen = 3)
    private String cityCode;

    /**
     * 省份非商城商品订单额外信息
     */
    private OutsideOrderInfoBean outsideOrderInfo;

    /**
     *订单属性，省份非商城商品特有节点
     */
    private List<OrderAttrBean> orderAttr ;

    /**
     *商品信息
     */
    @FieldValidate(notNull = true)
    private GoodsInfoBean goodsInfo;

    /**
     *入网人身份证号码 ，（身份证中的X要求大写）
     */
    @FieldValidate(notNull = true, fixLen = 18, cert = true, matches = "(^\\d{18}$)|(^\\d{17}(\\d|X)$)")
    private String certId;

    /**
     *入网人姓名
     */
    @FieldValidate(notNull = true, maxLen = 50)
    private String certName;

    /**
     *收货信息 物流配送及上门交付配送信息
     */
    @FieldValidate(notNull = true)
    private PostInfoBean postInfo;

    /**
     *附加产品信息（只传可选附加产品）
     */
    private List<OptProductListBean> optProductList;

    /**
     *合约信息
     */
    private List<ContractListBean> contractList	;

    /**
     *号码信息
     */
    private List<NumberListBean> numberList;

    /**
     *费用明细
     */
    private FeeInfoBean feeInfo;

    /**
     *费用信息明细（走中台流程传此节点）
     */
    private List<FeePriceDetailBean> feePriceDetail;

    /**
     *老用户必传，老用户调三户返回的信息
     */
    private OldUserInfoBean oldUserInfo;

    /**
     *支付信息， 软研院商品已支付订单专用（必须是调用公众中台支付服务的支付信息）
     */
    private List<PayInfoBean> payInfo;

    /**
     *支付参数， 软研院商品未支付订单专用，与payInfo节点不能同时存在（支付服务为公众中台支付接口）
     */
    private PayParamBean payParam;

    /**
     *发展人信息
     */
    private DeveloperInfoBean developerInfo;

    /**
     *金融渠道编码
     */
    @FieldValidate(maxLen = 10)
    private String financeChannelCode;

    /**
     *梦想合伙人号码
     */
    @FieldValidate(maxLen = 40)
    private String dreamPartnerPhone;

    /**
     *梦想合伙人名称
     */
    @FieldValidate(maxLen = 40)
    private String dreamPartnerName;

    /**
     *派送员手机号
     */
    @FieldValidate(fixLen = 11, matches = "^(1)\\d{10}$")
    private String referrerPhone;

    /**
     *备用字段,如有订单备注信息，可通过此字段传值
     */
    @FieldValidate(maxLen = 200)
    private String value1;

    /**
     *备用字段
     */
    @FieldValidate(maxLen = 200)
    private String value2;

    /**
     *备用字段
     */
    @FieldValidate(maxLen = 200)
    private String value3;

    /**
     *备用字段
     */
    @FieldValidate(maxLen = 200)
    private String value4;

    /**
     *备用字段
     */
    @FieldValidate(maxLen = 200)
    private String value5;

    /**
     *备用字段
     */
    @FieldValidate(maxLen = 200)
    private String value6;


    public String getOrderId() {
        return orderId;
    }

    public String getChannel() {
        return channel;
    }

    public String getProvinceCode() {
        return provinceCode;
    }

    public String getCityCode() {
        return cityCode;
    }

    public OutsideOrderInfoBean getOutsideOrderInfo() {
        return outsideOrderInfo;
    }

    public List<OrderAttrBean> getOrderAttr() {
        return orderAttr;
    }

    public GoodsInfoBean getGoodsInfo() {
        return goodsInfo;
    }

    public String getCertId() {
        return certId;
    }

    public String getCertName() {
        return certName;
    }

    public PostInfoBean getPostInfo() {
        return postInfo;
    }

    public List<OptProductListBean> getOptProductList() {
        return optProductList;
    }

    public List<ContractListBean> getContractList() {
        return contractList;
    }

    public List<NumberListBean> getNumberList() {
        return numberList;
    }

    public FeeInfoBean getFeeInfo() {
        return feeInfo;
    }

    public List<FeePriceDetailBean> getFeePriceDetail() {
        return feePriceDetail;
    }

    public OldUserInfoBean getOldUserInfo() {
        return oldUserInfo;
    }

    public List<PayInfoBean> getPayInfo() {
        return payInfo;
    }

    public PayParamBean getPayParam() {
        return payParam;
    }

    public DeveloperInfoBean getDeveloperInfo() {
        return developerInfo;
    }

    public String getFinanceChannelCode() {
        return financeChannelCode;
    }

    public String getDreamPartnerPhone() {
        return dreamPartnerPhone;
    }

    public String getDreamPartnerName() {
        return dreamPartnerName;
    }

    public String getReferrerPhone() {
        return referrerPhone;
    }

    public String getValue1() {
        return value1;
    }

    public String getValue2() {
        return value2;
    }

    public String getValue3() {
        return value3;
    }

    public String getValue4() {
        return value4;
    }

    public String getValue5() {
        return value5;
    }

    public String getValue6() {
        return value6;
    }

    public void setOrderId(String orderId) {
        this.orderId = orderId;
    }

    public void setChannel(String channel) {
        this.channel = channel;
    }

    public void setProvinceCode(String provinceCode) {
        this.provinceCode = provinceCode;
    }

    public void setCityCode(String cityCode) {
        this.cityCode = cityCode;
    }

    public void setOutsideOrderInfo(OutsideOrderInfoBean outsideOrderInfo) {
        this.outsideOrderInfo = outsideOrderInfo;
    }

    public void setOrderAttr(List<OrderAttrBean> orderAttr) {
        this.orderAttr = orderAttr;
    }

    public void setGoodsInfo(GoodsInfoBean goodsInfo) {
        this.goodsInfo = goodsInfo;
    }

    public void setCertId(String certId) {
        this.certId = certId;
    }

    public void setCertName(String certName) {
        this.certName = certName;
    }

    public void setPostInfo(PostInfoBean postInfo) {
        this.postInfo = postInfo;
    }

    public void setOptProductList(List<OptProductListBean> optProductList) {
        this.optProductList = optProductList;
    }

    public void setContractList(List<ContractListBean> contractList) {
        this.contractList = contractList;
    }

    public void setNumberList(List<NumberListBean> numberList) {
        this.numberList = numberList;
    }

    public void setFeeInfo(FeeInfoBean feeInfo) {
        this.feeInfo = feeInfo;
    }

    public void setFeePriceDetail(List<FeePriceDetailBean> feePriceDetail) {
        this.feePriceDetail = feePriceDetail;
    }

    public void setOldUserInfo(OldUserInfoBean oldUserInfo) {
        this.oldUserInfo = oldUserInfo;
    }

    public void setPayInfo(List<PayInfoBean> payInfo) {
        this.payInfo = payInfo;
    }

    public void setPayParam(PayParamBean payParam) {
        this.payParam = payParam;
    }

    public void setDeveloperInfo(DeveloperInfoBean developerInfo) {
        this.developerInfo = developerInfo;
    }

    public void setFinanceChannelCode(String financeChannelCode) {
        this.financeChannelCode = financeChannelCode;
    }

    public void setDreamPartnerPhone(String dreamPartnerPhone) {
        this.dreamPartnerPhone = dreamPartnerPhone;
    }

    public void setDreamPartnerName(String dreamPartnerName) {
        this.dreamPartnerName = dreamPartnerName;
    }

    public void setReferrerPhone(String referrerPhone) {
        this.referrerPhone = referrerPhone;
    }

    public void setValue1(String value1) {
        this.value1 = value1;
    }

    public void setValue2(String value2) {
        this.value2 = value2;
    }

    public void setValue3(String value3) {
        this.value3 = value3;
    }

    public void setValue4(String value4) {
        this.value4 = value4;
    }

    public void setValue5(String value5) {
        this.value5 = value5;
    }

    public void setValue6(String value6) {
        this.value6 = value6;
    }



    public static class OutsideOrderInfoBean {
        /**
         *订单资源标识：3-省份非商城商品订单，默认为3
         */
        @FieldValidate(notNull = true, fixLen = 1)
        private String orderSourceTag;

        /**
         *CB生产工号
         */
        @FieldValidate(notNull = true, maxLen = 60)
        private String produceStaffId;

        /**
         *商品角色：定制商品时需指定对应子商品的角色，有产商品中心返回，其中定制商品本身的商品角色填-1
         */
        @FieldValidate(maxLen = 10)
        private String goodsRoleId;

        /**
         *订单来源
         */
        @FieldValidate(notNull = true, maxLen = 30)
        private String inModeCode;

        /**
         *GSV标识组ID
         */
        @FieldValidate(maxLen = 30)
        private String gsvGroupId;

        /**
         *GSV标识组号码
         */
        @FieldValidate(maxLen = 60)
        private String gsvGroupNumber;

        /**
         *交付能人信息：一般为电话号码
         */
        @FieldValidate(maxLen = 30)
        private String superManId;

        /**
         *交付能人经理信息：一般为工号或者电话号码
         */
        @FieldValidate(maxLen = 60)
        private String superManagerId;

        /**
         *下单能人信息：一般为电话号码
         */
        @FieldValidate(maxLen = 30)
        private String orderSuperManId;

        /**
         *下单能人经理信息：一般为工号或者电话号码
         */
        @FieldValidate(maxLen = 60)
        private String orderSuperManagerId;

        /**
         *订单支付方式：01在线支付 03线下现场付款
         */
        @FieldValidate(matches = "^0[13]{1}$")
        private String chargeType;

        /**
         *订单支付状态：0未支付 1已支付
         */
        @FieldValidate(matches = "^[01]{1}$")
        private String isPay;


        public String getOrderSourceTag() {
            return orderSourceTag;
        }

        public String getProduceStaffId() {
            return produceStaffId;
        }

        public String getGoodsRoleId() {
            return goodsRoleId;
        }

        public String getInModeCode() {
            return inModeCode;
        }

        public String getGsvGroupId() {
            return gsvGroupId;
        }

        public String getGsvGroupNumber() {
            return gsvGroupNumber;
        }

        public String getSuperManId() {
            return superManId;
        }

        public String getSuperManagerId() {
            return superManagerId;
        }

        public String getOrderSuperManId() {
            return orderSuperManId;
        }

        public String getOrderSuperManagerId() {
            return orderSuperManagerId;
        }

        public String getChargeType() {
            return chargeType;
        }

        public String getIsPay() {
            return isPay;
        }

        public void setOrderSourceTag(String orderSourceTag) {
            this.orderSourceTag = orderSourceTag;
        }

        public void setProduceStaffId(String produceStaffId) {
            this.produceStaffId = produceStaffId;
        }

        public void setGoodsRoleId(String goodsRoleId) {
            this.goodsRoleId = goodsRoleId;
        }

        public void setInModeCode(String inModeCode) {
            this.inModeCode = inModeCode;
        }

        public void setGsvGroupId(String gsvGroupId) {
            this.gsvGroupId = gsvGroupId;
        }

        public void setGsvGroupNumber(String gsvGroupNumber) {
            this.gsvGroupNumber = gsvGroupNumber;
        }

        public void setSuperManId(String superManId) {
            this.superManId = superManId;
        }

        public void setSuperManagerId(String superManagerId) {
            this.superManagerId = superManagerId;
        }

        public void setOrderSuperManId(String orderSuperManId) {
            this.orderSuperManId = orderSuperManId;
        }

        public void setOrderSuperManagerId(String orderSuperManagerId) {
            this.orderSuperManagerId = orderSuperManagerId;
        }

        public void setChargeType(String chargeType) {
            this.chargeType = chargeType;
        }

        public void setIsPay(String isPay) {
            this.isPay = isPay;
        }
    }



    public static class OrderAttrBean {
        /**
         *属性编码，意向单号：BOOKING_ORDER_ID 四照上传标识：is4Phone
         */
        @FieldValidate(notNull = true, maxLen = 50)
        private String attrCode;

        /**
         *属性值 is4Phone-0否 1是
         */
        @FieldValidate(notNull = true, maxLen = 200)
        private String attrValue;

        public String getAttrCode() {
            return attrCode;
        }

        public String getAttrValue() {
            return attrValue;
        }

        public void setAttrCode(String attrCode) {
            this.attrCode = attrCode;
        }

        public void setAttrValue(String attrValue) {
            this.attrValue = attrValue;
        }
    }



    public static class GoodsInfoBean {
        /**
         *商品编码 ,或定制商品主商品编码
         */
        @FieldValidate(notNull = true, fixLen = 12, matches = "^\\d{12}$")
        private String goodsId;

        /**
         *商品名称
         */
        @FieldValidate(maxLen = 60)
        private String goodsName;

        /**
         *主产品id
         */
        @FieldValidate(maxLen = 20)
        private String productId;

        /**
         *主产品名称（软研院商品不限制[productName]值的长度，电商商品[productName]值的长度不得超过20）
         */
        @FieldValidate(maxLen = 20)
        private String productName;

        /**
         *首月资费方式id A000011V000001 （全月）A000011V000002（半月）A000011V000003（套外）A000011V000004(首月按天)
         */
        @FieldValidate(matches = "^A000011V00000[1234]{1}$")
        private String firstMonthId;

        /**
         *套外流量计费方式 A000282V000001 （日租宝）A000282V000002（月租宝）
         */
        @FieldValidate(matches = "^A000282V00000[12]{1}$")
        private String chargingMode;

        public String getGoodsId() {
            return goodsId;
        }

        public String getGoodsName() {
            return goodsName;
        }

        public String getProductId() {
            return productId;
        }

        public String getProductName() {
            return productName;
        }

        public String getFirstMonthId() {
            return firstMonthId;
        }

        public String getChargingMode() {
            return chargingMode;
        }

        public void setGoodsId(String goodsId) {
            this.goodsId = goodsId;
        }

        public void setGoodsName(String goodsName) {
            this.goodsName = goodsName;
        }

        public void setProductId(String productId) {
            this.productId = productId;
        }

        public void setProductName(String productName) {
            this.productName = productName;
        }

        public void setFirstMonthId(String firstMonthId) {
            this.firstMonthId = firstMonthId;
        }

        public void setChargingMode(String chargingMode) {
            this.chargingMode = chargingMode;
        }
    }



    public static class PostInfoBean {
        /**
         *收货省份，注意是6位编码
         */
        @FieldValidate(notNull = true, fixLen = 6)
        private String postProvinceCode;

        /**
         *收货地市，注意是6位编码
         */
        @FieldValidate(notNull = true, fixLen = 6)
        private String postCityCode;

        /**
         *收货区县，注意是6位编码
         */
        @FieldValidate(notNull = true, fixLen = 6)
        private String postDistrictCode;

        /**
         *详细地址
         */
        @FieldValidate(notNull = true, maxLen = 200)
        private String postAddr;

        /**
         *收货人姓名
         */
        @FieldValidate(maxLen = 50)
        private String postName;

        /**
         *联系电话
         */
        @FieldValidate(notNull = true, fixLen = 11, matches = "^(1)\\d{10}$")
        private String contactNum;

        /**
         *配送方式 01：物流交付 07：上门交付
         */
        @FieldValidate(matches = "^0[17]{1}$")
        private String postType;

        public String getPostProvinceCode() {
            return postProvinceCode;
        }

        public String getPostCityCode() {
            return postCityCode;
        }

        public String getPostDistrictCode() {
            return postDistrictCode;
        }

        public String getPostAddr() {
            return postAddr;
        }

        public String getPostName() {
            return postName;
        }

        public String getContactNum() {
            return contactNum;
        }

        public String getPostType() {
            return postType;
        }

        public void setPostProvinceCode(String postProvinceCode) {
            this.postProvinceCode = postProvinceCode;
        }

        public void setPostCityCode(String postCityCode) {
            this.postCityCode = postCityCode;
        }

        public void setPostDistrictCode(String postDistrictCode) {
            this.postDistrictCode = postDistrictCode;
        }

        public void setPostAddr(String postAddr) {
            this.postAddr = postAddr;
        }

        public void setPostName(String postName) {
            this.postName = postName;
        }

        public void setContactNum(String contactNum) {
            this.contactNum = contactNum;
        }

        public void setPostType(String postType) {
            this.postType = postType;
        }
    }



    public static class OptProductListBean {
        /**
         *附加产品id
         */
        @FieldValidate(notNull = true, maxLen = 10)
        private String optProductId;

        /**
         *附加产品名称
         */
        @FieldValidate(notNull = true, maxLen = 100)
        private String optProductName;

        /**
         *附加产品价格,单位：厘
         */
        private String optProductPrice;

        /**
         *可选产品包ID
         */
        @FieldValidate(maxLen = 8)
        private String packageId;

        /**
         *可选产品包名称
         */
        @FieldValidate(maxLen = 50)
        private String packageName;

        /**
         *元素ID
         */
        @FieldValidate(maxLen = 16)
        private String emId;

        /**
         *元素名称
         */
        @FieldValidate(maxLen = 50)
        private String emName;

        /**
         *元素类型:默认资费类D
         */
        @FieldValidate(maxLen = 2)
        private String emType;

        public String getOptProductId() {
            return optProductId;
        }

        public String getOptProductName() {
            return optProductName;
        }

        public String getOptProductPrice() {
            return optProductPrice;
        }

        public String getPackageId() {
            return packageId;
        }

        public String getPackageName() {
            return packageName;
        }

        public String getEmId() {
            return emId;
        }

        public String getEmName() {
            return emName;
        }

        public String getEmType() {
            return emType;
        }

        public void setOptProductId(String optProductId) {
            this.optProductId = optProductId;
        }

        public void setOptProductName(String optProductName) {
            this.optProductName = optProductName;
        }

        public void setOptProductPrice(String optProductPrice) {
            this.optProductPrice = optProductPrice;
        }

        public void setPackageId(String packageId) {
            this.packageId = packageId;
        }

        public void setPackageName(String packageName) {
            this.packageName = packageName;
        }

        public void setEmId(String emId) {
            this.emId = emId;
        }

        public void setEmName(String emName) {
            this.emName = emName;
        }

        public void setEmType(String emType) {
            this.emType = emType;
        }
    }



    public static class ContractListBean {
        /**
         * 合约id
         */
        @FieldValidate(notNull = true,maxLen = 20)
        private String contractId;

        /**
         * 合约名称
         */
        @FieldValidate(notNull = true, maxLen = 50)
        private String contractName;

        /**
         * 合约期
         */
        @FieldValidate(notNull = true, maxLen = 10)
        private String contractPeriod;

        /**
         * 合约描述
         */
        @FieldValidate(maxLen = 200)
        private String contractDesc;

        /**
         * 合约价格,单位：厘,默认为0
         */
        private String contractPrice;

        public String getContractId() {
            return contractId;
        }

        public String getContractName() {
            return contractName;
        }

        public String getContractPeriod() {
            return contractPeriod;
        }

        public String getContractDesc() {
            return contractDesc;
        }

        public String getContractPrice() {
            return contractPrice;
        }

        public void setContractId(String contractId) {
            this.contractId = contractId;
        }

        public void setContractName(String contractName) {
            this.contractName = contractName;
        }

        public void setContractPeriod(String contractPeriod) {
            this.contractPeriod = contractPeriod;
        }

        public void setContractDesc(String contractDesc) {
            this.contractDesc = contractDesc;
        }

        public void setContractPrice(String contractPrice) {
            this.contractPrice = contractPrice;
        }
    }



    public static class NumberListBean {
        /**
         *号码
         */
        @FieldValidate(notNull = true, fixLen = 11, matches = "^(1)\\d{10}$")
        private String number;

        /**
         *主卡标记 1 主卡 0 副卡
         */
        @FieldValidate(notNull = true, matches = "^[01]{1}$")
        private String mainFlag;

        /**
         *新老用户标记 1新用户 2老用户
         */
        @FieldValidate(notNull = true, matches = "^[12]{1}$")
        private String userTag;

        /**
         *身份证号码 ，（身份证中的X要求大写）
         */
        @FieldValidate(fixLen = 18, cert = true, matches = "(^\\d{18}$)|(^\\d{17}(\\d|X)$)")
        private String certId;

        /**
         *身份证姓名
         */
        @FieldValidate(maxLen = 50)
        private String certName;

        /**
         *商品编码，定制商品子商品
         */
        @FieldValidate(maxLen = 20)
        private String commId;

        /**
         *角色id，定制商品子商品
         */
        @FieldValidate(maxLen = 10)
        private String roleId;

        /**
         *号码组
         */
        @FieldValidate(maxLen = 20)
        private String numGroup;

        /**
         *号码预占关键字（与号码状态变更接口的号码预占关键字proKey保持传值一致）
         */
        @FieldValidate(maxLen = 100)
        private String proKey;

        /**
         *靓号标记 1靓号 0普号
         */
        @FieldValidate(matches = "^[01]{1}$")
        private String niceNumber;

        /**
         *靓号描述
         */
        @FieldValidate(maxLen = 200)
        private String returnDetails;

        /**
         *协议期(单位：月)
         */
        @FieldValidate(maxLen = 4)
        private String monthLimit;

        /**
         *号码价格(单位：厘)
         */
        private String numPreFee;

        /**
         *月最低消费 (单位：厘)
         */
        private String monthFeeLimit;

        /**
         *号码预占到期时间(格式：yyyyMMddHHmmss)
         */
        @FieldValidate(maxLen = 14)
        private String ocuppyTime;

        /**
         *开通呼转服务字段（非必填）：0-不开通，1-开通；畅听王卡必需选择1-开通
         */
        @FieldValidate(matches = "^[01]{1}$")
        private String isOpenCF;

        public String getCertId() {
            return certId;
        }

        public String getCertName() {
            return certName;
        }

        public String getMonthFeeLimit() {
            return monthFeeLimit;
        }

        public String getNumber() {
            return number;
        }

        public String getMainFlag() {
            return mainFlag;
        }

        public String getUserTag() {
            return userTag;
        }

        public String getCommId() {
            return commId;
        }

        public String getRoleId() {
            return roleId;
        }

        public String getNumGroup() {
            return numGroup;
        }

        public String getProKey() {
            return proKey;
        }

        public String getNiceNumber() {
            return niceNumber;
        }

        public String getReturnDetails() {
            return returnDetails;
        }

        public String getMonthLimit() {
            return monthLimit;
        }

        public String getNumPreFee() {
            return numPreFee;
        }

        public String getOcuppyTime() {
            return ocuppyTime;
        }

        public String getIsOpenCF() {
            return isOpenCF;
        }

        public void setNumber(String number) {
            this.number = number;
        }

        public void setMainFlag(String mainFlag) {
            this.mainFlag = mainFlag;
        }

        public void setUserTag(String userTag) {
            this.userTag = userTag;
        }

        public void setCertId(String certId) {
            this.certId = certId;
        }

        public void setCertName(String certName) {
            this.certName = certName;
        }

        public void setCommId(String commId) {
            this.commId = commId;
        }

        public void setRoleId(String roleId) {
            this.roleId = roleId;
        }

        public void setNumGroup(String numGroup) {
            this.numGroup = numGroup;
        }

        public void setProKey(String proKey) {
            this.proKey = proKey;
        }

        public void setNiceNumber(String niceNumber) {
            this.niceNumber = niceNumber;
        }

        public void setReturnDetails(String returnDetails) {
            this.returnDetails = returnDetails;
        }

        public void setMonthLimit(String monthLimit) {
            this.monthLimit = monthLimit;
        }

        public void setNumPreFee(String numPreFee) {
            this.numPreFee = numPreFee;
        }

        public void setMonthFeeLimit(String monthFeeLimit) {
            this.monthFeeLimit = monthFeeLimit;
        }

        public void setOcuppyTime(String ocuppyTime) {
            this.ocuppyTime = ocuppyTime;
        }

        public void setIsOpenCF(String isOpenCF) {
            this.isOpenCF = isOpenCF;
        }
    }



    public static class FeePriceDetailBean {
        /**
         *商品编码
         */
        @FieldValidate(notNull = true, maxLen = 16)
        private String commId;

        /**
         *费用类型 0营业费 1押金 2预存
         */
        @FieldValidate(notNull = true, matches = "^[012]{1}$")
        private String feeMode;

        /**
         *费用项
         */
        @FieldValidate(notNull = true, maxLen = 8)
        private String feeTypeCode;

        /**
         *应收价格(单位：厘)
         */
        @FieldValidate(notNull = true)
        private String oldPriceVal;

        /**
         *实收价格(单位：厘)
         */
        @FieldValidate(notNull = true)
        private String priceVal;

        /**
         *最大折扣金额(单位：厘)
         */
        private String maxDeratePrice;

        /**
         *费用项描述
         */
        @FieldValidate(maxLen = 200)
        private String feeTypeName;

        public String getCommId() {
            return commId;
        }

        public String getFeeMode() {
            return feeMode;
        }

        public String getFeeTypeCode() {
            return feeTypeCode;
        }

        public String getOldPriceVal() {
            return oldPriceVal;
        }

        public String getPriceVal() {
            return priceVal;
        }

        public String getMaxDeratePrice() {
            return maxDeratePrice;
        }

        public String getFeeTypeName() {
            return feeTypeName;
        }

        public void setCommId(String commId) {
            this.commId = commId;
        }

        public void setFeeMode(String feeMode) {
            this.feeMode = feeMode;
        }

        public void setFeeTypeCode(String feeTypeCode) {
            this.feeTypeCode = feeTypeCode;
        }

        public void setOldPriceVal(String oldPriceVal) {
            this.oldPriceVal = oldPriceVal;
        }

        public void setPriceVal(String priceVal) {
            this.priceVal = priceVal;
        }

        public void setMaxDeratePrice(String maxDeratePrice) {
            this.maxDeratePrice = maxDeratePrice;
        }

        public void setFeeTypeName(String feeTypeName) {
            this.feeTypeName = feeTypeName;
        }
    }



    public static class OldUserInfoBean {
        /**
         *三户返回主卡账户id
         */
        @FieldValidate(notNull = true, maxLen = 20)
        private String mainAcctId;

        /**
         *三户返回是否为主卡标识（1：是，0：不是）
         */
        @FieldValidate(notNull = true, matches = "^[01]{1}$")
        private String mainCardTag;

        /**
         *三户返回主卡客户ID
         */
        @FieldValidate(maxLen = 20)
        private String mainCustId;

        public String getMainAcctId() {
            return mainAcctId;
        }

        public String getMainCardTag() {
            return mainCardTag;
        }

        public String getMainCustId() {
            return mainCustId;
        }

        public void setMainAcctId(String mainAcctId) {
            this.mainAcctId = mainAcctId;
        }

        public void setMainCardTag(String mainCardTag) {
            this.mainCardTag = mainCardTag;
        }

        public void setMainCustId(String mainCustId) {
            this.mainCustId = mainCustId;
        }
    }



    public static class FeeInfoBean {
        /**
         *订单总费用(单位：厘)
         */
        @FieldValidate(notNull = true)
        private String orderTotalFee;

        /**
         *实收费用(单位：厘)
         */
        @FieldValidate(notNull = true)
        private String incomeFee;

        /**
         *邮寄费用(单位：厘)
         */
        private String postFee;

        /**
         *号码预存款(单位：厘，号码预存款需与numberList节点中的numPreFee保持同步)
         */
        private String numPreFee;

        /**
         *多缴预存价格(单位：厘)
         */
        private String moreFeePre;

        public String getOrderTotalFee() {
            return orderTotalFee;
        }

        public String getIncomeFee() {
            return incomeFee;
        }

        public String getPostFee() {
            return postFee;
        }

        public String getNumPreFee() {
            return numPreFee;
        }

        public String getMoreFeePre() {
            return moreFeePre;
        }

        public void setOrderTotalFee(String orderTotalFee) {
            this.orderTotalFee = orderTotalFee;
        }

        public void setIncomeFee(String incomeFee) {
            this.incomeFee = incomeFee;
        }

        public void setPostFee(String postFee) {
            this.postFee = postFee;
        }

        public void setNumPreFee(String numPreFee) {
            this.numPreFee = numPreFee;
        }

        public void setMoreFeePre(String moreFeePre) {
            this.moreFeePre = moreFeePre;
        }
    }



    public static class PayInfoBean {
        /**
         *支付流水号
         */
        @FieldValidate(notNull = true, maxLen = 50)
        private String payId;

        /**
         *支付方式（对应支付扣款接口的 payTypeCode）
         */
        @FieldValidate(notNull = true, maxLen = 4)
        private String payMoneyCode;

        /**
         *支付类型（对应支付扣款接口的payWayCode)
         */
        @FieldValidate(notNull = true, maxLen = 2)
        private String payMode;

        /**
         *支付金额 单位：厘
         */
        @FieldValidate(notNull = true)
        private String realPayMoney;

        /**
         *分期方式 0：商品中心分期 1：活动中心分期， 不传默认0，为1时，下面字段必传
         */
        @FieldValidate(matches = "^[01]{1}$")
        private String isStagedGoodsSet;

        /**
         *分期商品对应产品ID
         */
        @FieldValidate(maxLen = 32)
        private String productId;

        /**
         *分期期数
         */
        @FieldValidate(maxLen = 4)
        private String instNum;

        /**
         *贴息方式 100：卖家承担手续费 0：买家承担手续费
         */
        @FieldValidate(maxLen = 4)
        private String sellPerrcent;

        public String getPayId() {
            return payId;
        }

        public String getPayMoneyCode() {
            return payMoneyCode;
        }

        public String getPayMode() {
            return payMode;
        }

        public String getRealPayMoney() {
            return realPayMoney;
        }

        public String getIsStagedGoodsSet() {
            return isStagedGoodsSet;
        }

        public String getProductId() {
            return productId;
        }

        public String getInstNum() {
            return instNum;
        }

        public String getSellPerrcent() {
            return sellPerrcent;
        }

        public void setPayId(String payId) {
            this.payId = payId;
        }

        public void setPayMoneyCode(String payMoneyCode) {
            this.payMoneyCode = payMoneyCode;
        }

        public void setPayMode(String payMode) {
            this.payMode = payMode;
        }

        public void setRealPayMoney(String realPayMoney) {
            this.realPayMoney = realPayMoney;
        }

        public void setIsStagedGoodsSet(String isStagedGoodsSet) {
            this.isStagedGoodsSet = isStagedGoodsSet;
        }

        public void setProductId(String productId) {
            this.productId = productId;
        }

        public void setInstNum(String instNum) {
            this.instNum = instNum;
        }

        public void setSellPerrcent(String sellPerrcent) {
            this.sellPerrcent = sellPerrcent;
        }
    }



    public static class PayParamBean {
        /**
         *省份编码 （对应支付扣款接口的provinceCode）
         */
        @FieldValidate(notNull = true, maxLen = 8)
        private String provinceCode;

        /**
         *地市编码（对应支付扣款接口的eparchyCode）
         */
        @FieldValidate(notNull = true, maxLen = 8)
        private String eparchyCode	;

        /**
         *区县编码（对应支付扣款接口的cityCode)
         */
        @FieldValidate(notNull = true, maxLen = 8)
        private String cityCode;

        /**
         *部门编号
         */
        @FieldValidate(notNull = true, maxLen = 10)
        private String departId	;

        /**
         *员工编号
         */
        @FieldValidate(notNull = true, maxLen = 20)
        private String staffId;

        /**
         *订单金额 单位：厘
         */
        @FieldValidate(notNull = true)
        private String payFee;

        /**
         *场景编码 对应清算中心的支付下单接口的SCENE_TYPE
         */
        @FieldValidate(maxLen = 20)
        private String sceneId;

        /**
         *支付完成后跳转的地址
         */
        @FieldValidate(maxLen = 200)
        private String redirectUrl;

        public String getProvinceCode() {
            return provinceCode;
        }

        public String getEparchyCode() {
            return eparchyCode;
        }

        public String getCityCode() {
            return cityCode;
        }

        public String getDepartId() {
            return departId;
        }

        public String getStaffId() {
            return staffId;
        }

        public String getPayFee() {
            return payFee;
        }

        public String getSceneId() {
            return sceneId;
        }

        public String getRedirectUrl() {
            return redirectUrl;
        }

        public void setProvinceCode(String provinceCode) {
            this.provinceCode = provinceCode;
        }

        public void setEparchyCode(String eparchyCode) {
            this.eparchyCode = eparchyCode;
        }

        public void setCityCode(String cityCode) {
            this.cityCode = cityCode;
        }

        public void setDepartId(String departId) {
            this.departId = departId;
        }

        public void setStaffId(String staffId) {
            this.staffId = staffId;
        }

        public void setPayFee(String payFee) {
            this.payFee = payFee;
        }

        public void setSceneId(String sceneId) {
            this.sceneId = sceneId;
        }

        public void setRedirectUrl(String redirectUrl) {
            this.redirectUrl = redirectUrl;
        }
    }



    public static class DeveloperInfoBean {
        /**
         *发展人编码
         */
        @FieldValidate(notNull = true, maxLen = 20)
        private String developerId;

        /**
         *发展人省份
         */
        @FieldValidate(notNull = true, fixLen = 2)
        private String provinceCode;

        /**
         *发展人地市
         */
        @FieldValidate(notNull = true, fixLen = 3)
        private String cityCode;

        /**
         *发展人名称
         */
        @FieldValidate(notNull = true, maxLen = 50)
        private String developerName;

        /**
         *发展人渠道id
         */
        @FieldValidate(notNull = true, maxLen = 10)
        private String departCode;

        /**
         *发展人渠道名称
         */
        @FieldValidate(notNull = true, maxLen = 100)
        private String departName;

        /**
         *发展人联系电话
         */
        @FieldValidate(fixLen = 11, matches = "^(1)\\d{10}$")
        private String developerTel;

        public String getDeveloperId() {
            return developerId;
        }

        public String getProvinceCode() {
            return provinceCode;
        }

        public String getCityCode() {
            return cityCode;
        }

        public String getDeveloperName() {
            return developerName;
        }

        public String getDepartCode() {
            return departCode;
        }

        public String getDepartName() {
            return departName;
        }

        public String getDeveloperTel() {
            return developerTel;
        }

        public void setDeveloperId(String developerId) {
            this.developerId = developerId;
        }

        public void setProvinceCode(String provinceCode) {
            this.provinceCode = provinceCode;
        }

        public void setCityCode(String cityCode) {
            this.cityCode = cityCode;
        }

        public void setDeveloperName(String developerName) {
            this.developerName = developerName;
        }

        public void setDepartCode(String departCode) {
            this.departCode = departCode;
        }

        public void setDepartName(String departName) {
            this.departName = departName;
        }

        public void setDeveloperTel(String developerTel) {
            this.developerTel = developerTel;
        }
    }
}


