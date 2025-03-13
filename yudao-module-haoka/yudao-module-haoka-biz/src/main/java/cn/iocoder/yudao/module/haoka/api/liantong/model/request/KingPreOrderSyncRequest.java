package cn.iocoder.yudao.module.haoka.api.liantong.model.request;

import cn.iocoder.yudao.module.haoka.api.liantong.base.annotation.FieldValidate;
import cn.iocoder.yudao.module.haoka.api.liantong.model.ZopRequest;
import cn.iocoder.yudao.module.haoka.api.liantong.model.common.OptProduct;
import cn.iocoder.yudao.module.haoka.api.liantong.model.response.KingPreOrderSyncResponse;

import java.util.List;

/**
 * 选号后置-意向单同步接口请求类
 *
 * @author yandq
 * @since 2022-04-06
 */
public class KingPreOrderSyncRequest implements ZopRequest<KingPreOrderSyncResponse> {

    @Override
    public String getPathName() {
        return "选号后置-意向单同步接口";
    }

    @Override
    public String getPath() {
        return "/link/king/card/preOrder/preOrdersync";
    }

    @Override
    public Class<KingPreOrderSyncResponse> getResponseClass() {
        return KingPreOrderSyncResponse.class;
    }

    /**
     * 合作方订单号，建议使用合作方域名或简称+25位随机数拼接生成来保证ID的唯一性，25位随机数可以用时间戳+序列拼接生成 例如：didi20180101100200123451671809
     */
    private String orderId;
    /**
     * 商品编码：咨询联通商城管理员；此处商品ID以98开头，代表商城总部商品ID ,如98XXXXXXXXXX
     */
    @FieldValidate(notNull = true, fixLen = 12, matches = "^\\d{12}$")
    private String goodsId;
    /**
     * 入网人姓名
     */
    @FieldValidate(notNull = true)
    private String certName;
    /**
     * 入网人身份证号码 （身份证中的X要求大写）
     */
    @FieldValidate(notNull = true, fixLen = 18, cert = true, matches = "(^\\d{18}$)|(^\\d{17}(\\d|X)$)")
    private String certNo;
    /**
     * 联系电话
     */
    @FieldValidate(notNull = true, fixLen = 11, matches = "^(1)\\d{10}$")
    private String contactNum;
    /**
     * 收货省份，注：收货地址为新疆和西藏时，选号省份必须为本省；收货地址不为新疆和西藏时，选号省份也不能是新疆和西藏
     * 例如：北京 110000
     */
    @FieldValidate(notNull = true, fixLen = 6, matches = "^\\d{6}$")
    private String postProvinceCode;
    /**
     * 收货地市，物流配送订单必传
     * 例如：北京市 110100
     */
    @FieldValidate(notNull = true, fixLen = 6, matches = "^\\d{6}$")
    private String postCityCode;
    /**
     * 收货区县，物流配送订单必传
     * 例如：西城区 110102
     */
    @FieldValidate(notNull = true, fixLen = 6, matches = "^\\d{6}$")
    private String postDistrictCode;
    /**
     * 详细地址，物流配送订单必传
     */
    @FieldValidate(notNull = true)
    private String postAddr;
    /**
     * 触点编码：联通业务需求方指定分配,17位固定格式，如 08-1234-av23-89o6
     */
    @FieldValidate(notNull = true, matches = "^\\d{2}-\\w{4}-\\w{4}-\\w{4}$")
    private String channel;
    /**
     * 订单创建时间，格式：yyyy-MM-dd HH:mm:ss
     */
    @FieldValidate(notNull = true, matches = "^\\d{4}-\\d{2}-\\d{2} \\d{2}:\\d{2}:\\d{2}$")
    private String createTime;
    /**
     * 订单更新时间，格式：yyyy-MM-dd HH:mm:ss
     */
    @FieldValidate(notNull = true, matches = "^\\d{4}-\\d{2}-\\d{2} \\d{2}:\\d{2}:\\d{2}$")
    private String updateTime;
    /**
     * 发展人编码
     */
    private String referrerCode;
    /**
     * 在线导购信息，“saleTurn”cookie的value值
     */
    private String saleTurn;
    /**
     * 政策ID
     */
    private String policyId;
    /**
     * 政策名
     */
    private String policyName;
    /**
     * 短信验证码校验流水（短信验证码校验接口返回值）
     */
    private String captchaId;
    /**
     * 阿里滑块验证码校验流水（滑块验证码校验接口返回值），黄牌触点（需求侧通知）必传
     */
    private String aliCaptchaId;
    /**
     * 通用参数1
     */
    private String commParam1;
    /**
     * 通用参数2
     */
    private String commParam2;
    /**
     * 通用参数3
     */
    private String commParam3;
    /**
     * 通用参数4
     */
    private String commParam4;
    /**
     * 通用参数5
     */
    private String commParam5;
    /**
     * 日租宝/月租宝 （0-日租宝,1-月租宝）
     */
    @FieldValidate(matches = "^[01]{1}$")
    private String dailyMonthlyRent;
    /**
     * 首月资费方式：A000011V000001-全月资费；A000011V000002-半月资费；A000011V000003-标准资费；A000011V000004-首月按天
     */
    @FieldValidate(matches = "^A000011V00000[1234]{1}$")
    private String firstMonthFee;
    /**
     * 附加产品列表
     */
    private List<OptProduct> optProduct;

    /**
     * 广点通推广参数，需要将广点通推广链接中的qz_gdt原样提交
     */
    private String qz_gdt;
    /**
     * 广点通推广参数，需要将广点通推广链接中的gdt_vid原样提交
     */
    private String gdt_vid;
    /**
     * 预约配送开始时间，格式yyyy-MM-dd ；
     * 示例：以2021年1月13号为当天时间，预约配送开始时间和预约配送结束时间传值：三天内：传值2021-01-13和2021-01-15；
     * 选择2021-01-17号：传值2021-01-17和2021-01-17；选择2021-01-20号及以后：传值2021-01-20和空值（或者不传expectPostTimeEnd）
     */
    @FieldValidate(matches = "^\\d{4}-\\d{2}-\\d{2}$")
    private String expectPostTime;
    /**
     * 预约配送结束时间，格式yyyy-MM-dd ；
     * 示例：以2021年1月13号为当天时间，预约配送开始时间和预约配送结束时间传值：三天内：传值2021-01-13和2021-01-15；
     * 选择2021-01-17号：传值2021-01-17和2021-01-17；选择2021-01-20号及以后：传值2021-01-20和空值（或者不传expectPostTimeEnd）
     */
    @FieldValidate(matches = "^\\d{4}-\\d{2}-\\d{2}$")
    private String expectPostTimeEnd;
    /**
     * 网盟广告ID
     */
    private String wtMcId;
    /**
     * 配送人员联系电话
     */
    private String referrerPhone;
    /**
     * 订单总费用(单位：厘)（2c业务必传）
     */
    private String orderTotalFee;
    /**
     * 开通呼转服务字段（非必填）：0-不开通，1-开通；畅听王卡必需选择1-开通
     */
    @FieldValidate(matches = "^[01]{1}$")
    private String isOpenCF;
    /**
     * financeFlag=4 表示花呗分期2.0码上购上门付
     */
    private String financeFlag;
    /**
     * 金融渠道编码（2c业务字段）
     */
    private String financeChannelCode;
    /**
     * 合约id（2c业务字段）
     */
    private String contractId;
    /**
     * 合约id—如果是金融分期必选
     */
    private String actId;

    /**
     * 流转平台嵌码
     */
    private String unicomMallUid;

    /**
     * 客户IP
     */
    @FieldValidate(matches = "^((([0-9A-Fa-f]{1,4}:){7}(([0-9A-Fa-f]{1,4})|:))|(([0-9A-Fa-f]{1,4}:){6}(:|((25[0-5]|2[0-4]\\d|[01]?\\d{1,2})(\\.(25[0-5]|2[0-4]\\d|[01]?\\d{1,2})){3})|(:[0-9A-Fa-f]{1,4})))|(([0-9A-Fa-f]{1,4}:){5}((:((25[0-5]|2[0-4]\\d|[01]?\\d{1,2})(\\.(25[0-5]|2[0-4]\\d|[01]?\\d{1,2})){3})?)|((:[0-9A-Fa-f]{1,4}){1,2})))|(([0-9A-Fa-f]{1,4}:){4}(:[0-9A-Fa-f]{1,4}){0,1}((:((25[0-5]|2[0-4]\\d|[01]?\\d{1,2})(\\.(25[0-5]|2[0-4]\\d|[01]?\\d{1,2})){3})?)|((:[0-9A-Fa-f]{1,4}){1,2})))|(([0-9A-Fa-f]{1,4}:){3}(:[0-9A-Fa-f]{1,4}){0,2}((:((25[0-5]|2[0-4]\\d|[01]?\\d{1,2})(\\.(25[0-5]|2[0-4]\\d|[01]?\\d{1,2})){3})?)|((:[0-9A-Fa-f]{1,4}){1,2})))|(([0-9A-Fa-f]{1,4}:){2}(:[0-9A-Fa-f]{1,4}){0,3}((:((25[0-5]|2[0-4]\\d|[01]?\\d{1,2})(\\.(25[0-5]|2[0-4]\\d|[01]?\\d{1,2})){3})?)|((:[0-9A-Fa-f]{1,4}){1,2})))|(([0-9A-Fa-f]{1,4}:)(:[0-9A-Fa-f]{1,4}){0,4}((:((25[0-5]|2[0-4]\\d|[01]?\\d{1,2})(\\.(25[0-5]|2[0-4]\\d|[01]?\\d{1,2})){3})?)|((:[0-9A-Fa-f]{1,4}){1,2})))|(:(:[0-9A-Fa-f]{1,4}){0,5}((:((25[0-5]|2[0-4]\\d|[01]?\\d{1,2})(\\.(25[0-5]|2[0-4]\\d|[01]?\\d{1,2})){3})?)|((:[0-9A-Fa-f]{1,4}){1,2})))|(((25[0-5]|2[0-4]\\d|[01]?\\d{1,2})(\\.(25[0-5]|2[0-4]\\d|[01]?\\d{1,2})){3})))$")
    private String custIp;

    /**
     * 宽带标识
     */
    private String broadbandIntentionFlag;

    /**
     * 资源ID
     */
    private String resourceId;

    /**
     * 下单链接
     */
    private String pageUrl;

    /**
     * 投放平台
     * 枚举值如下：抖音APP、快手APP、拼多多APP、腾讯视频APP、手淘APP、百度APP、美团APP、拼团微信小程序、生态合作、广点通、巨量引擎、
     * 其他（可以自己填写，需以APP/微信小程序/微信公众号/支付宝小程序/支付宝生活号/SEM/广告平台结尾）
     */
    private String launchPlatform;

    public String getOrderId() {
        return orderId;
    }

    public void setOrderId(String orderId) {
        this.orderId = orderId;
    }

    public String getGoodsId() {
        return goodsId;
    }

    public void setGoodsId(String goodsId) {
        this.goodsId = goodsId;
    }

    public String getCertName() {
        return certName;
    }

    public void setCertName(String certName) {
        this.certName = certName;
    }

    public String getCertNo() {
        return certNo;
    }

    public void setCertNo(String certNo) {
        this.certNo = certNo;
    }

    public String getContactNum() {
        return contactNum;
    }

    public void setContactNum(String contactNum) {
        this.contactNum = contactNum;
    }

    public String getPostProvinceCode() {
        return postProvinceCode;
    }

    public void setPostProvinceCode(String postProvinceCode) {
        this.postProvinceCode = postProvinceCode;
    }

    public String getPostCityCode() {
        return postCityCode;
    }

    public void setPostCityCode(String postCityCode) {
        this.postCityCode = postCityCode;
    }

    public String getPostDistrictCode() {
        return postDistrictCode;
    }

    public void setPostDistrictCode(String postDistrictCode) {
        this.postDistrictCode = postDistrictCode;
    }

    public String getPostAddr() {
        return postAddr;
    }

    public void setPostAddr(String postAddr) {
        this.postAddr = postAddr;
    }

    public String getChannel() {
        return channel;
    }

    public void setChannel(String channel) {
        this.channel = channel;
    }

    public String getCreateTime() {
        return createTime;
    }

    public void setCreateTime(String createTime) {
        this.createTime = createTime;
    }

    public String getUpdateTime() {
        return updateTime;
    }

    public void setUpdateTime(String updateTime) {
        this.updateTime = updateTime;
    }

    public String getReferrerCode() {
        return referrerCode;
    }

    public void setReferrerCode(String referrerCode) {
        this.referrerCode = referrerCode;
    }

    public String getSaleTurn() {
        return saleTurn;
    }

    public void setSaleTurn(String saleTurn) {
        this.saleTurn = saleTurn;
    }

    public String getPolicyId() {
        return policyId;
    }

    public void setPolicyId(String policyId) {
        this.policyId = policyId;
    }

    public String getPolicyName() {
        return policyName;
    }

    public void setPolicyName(String policyName) {
        this.policyName = policyName;
    }

    public String getCaptchaId() {
        return captchaId;
    }

    public void setCaptchaId(String captchaId) {
        this.captchaId = captchaId;
    }

    public String getAliCaptchaId() {
        return aliCaptchaId;
    }

    public void setAliCaptchaId(String aliCaptchaId) {
        this.aliCaptchaId = aliCaptchaId;
    }

    public String getCommParam1() {
        return commParam1;
    }

    public void setCommParam1(String commParam1) {
        this.commParam1 = commParam1;
    }

    public String getCommParam2() {
        return commParam2;
    }

    public void setCommParam2(String commParam2) {
        this.commParam2 = commParam2;
    }

    public String getCommParam3() {
        return commParam3;
    }

    public void setCommParam3(String commParam3) {
        this.commParam3 = commParam3;
    }

    public String getCommParam4() {
        return commParam4;
    }

    public void setCommParam4(String commParam4) {
        this.commParam4 = commParam4;
    }

    public String getCommParam5() {
        return commParam5;
    }

    public void setCommParam5(String commParam5) {
        this.commParam5 = commParam5;
    }

    public String getDailyMonthlyRent() {
        return dailyMonthlyRent;
    }

    public void setDailyMonthlyRent(String dailyMonthlyRent) {
        this.dailyMonthlyRent = dailyMonthlyRent;
    }

    public String getFirstMonthFee() {
        return firstMonthFee;
    }

    public void setFirstMonthFee(String firstMonthFee) {
        this.firstMonthFee = firstMonthFee;
    }

    public List<OptProduct> getOptProduct() {
        return optProduct;
    }

    public void setOptProduct(List<OptProduct> optProduct) {
        this.optProduct = optProduct;
    }

    public String getQz_gdt() {
        return qz_gdt;
    }

    public void setQz_gdt(String qz_gdt) {
        this.qz_gdt = qz_gdt;
    }

    public String getGdt_vid() {
        return gdt_vid;
    }

    public void setGdt_vid(String gdt_vid) {
        this.gdt_vid = gdt_vid;
    }

    public String getExpectPostTime() {
        return expectPostTime;
    }

    public void setExpectPostTime(String expectPostTime) {
        this.expectPostTime = expectPostTime;
    }

    public String getExpectPostTimeEnd() {
        return expectPostTimeEnd;
    }

    public void setExpectPostTimeEnd(String expectPostTimeEnd) {
        this.expectPostTimeEnd = expectPostTimeEnd;
    }

    public String getWtMcId() {
        return wtMcId;
    }

    public void setWtMcId(String wtMcId) {
        this.wtMcId = wtMcId;
    }

    public String getReferrerPhone() {
        return referrerPhone;
    }

    public void setReferrerPhone(String referrerPhone) {
        this.referrerPhone = referrerPhone;
    }

    public String getOrderTotalFee() {
        return orderTotalFee;
    }

    public void setOrderTotalFee(String orderTotalFee) {
        this.orderTotalFee = orderTotalFee;
    }

    public String getIsOpenCF() {
        return isOpenCF;
    }

    public void setIsOpenCF(String isOpenCF) {
        this.isOpenCF = isOpenCF;
    }

    public String getFinanceFlag() {
        return financeFlag;
    }

    public void setFinanceFlag(String financeFlag) {
        this.financeFlag = financeFlag;
    }

    public String getFinanceChannelCode() {
        return financeChannelCode;
    }

    public void setFinanceChannelCode(String financeChannelCode) {
        this.financeChannelCode = financeChannelCode;
    }

    public String getContractId() {
        return contractId;
    }

    public void setContractId(String contractId) {
        this.contractId = contractId;
    }

    public String getActId() {
        return actId;
    }

    public void setActId(String actId) {
        this.actId = actId;
    }

    public String getUnicomMallUid() {
        return unicomMallUid;
    }

    public void setUnicomMallUid(String unicomMallUid) {
        this.unicomMallUid = unicomMallUid;
    }

    public String getCustIp() {
        return custIp;
    }

    public void setCustIp(String custIp) {
        this.custIp = custIp;
    }

    public String getBroadbandIntentionFlag() {
        return broadbandIntentionFlag;
    }

    public void setBroadbandIntentionFlag(String broadbandIntentionFlag) {
        this.broadbandIntentionFlag = broadbandIntentionFlag;
    }

    public String getResourceId() {
        return resourceId;
    }

    public void setResourceId(String resourceId) {
        this.resourceId = resourceId;
    }

    public String getPageUrl() {
        return pageUrl;
    }

    public void setPageUrl(String pageUrl) {
        this.pageUrl = pageUrl;
    }

    public String getLaunchPlatform() {
        return launchPlatform;
    }

    public void setLaunchPlatform(String launchPlatform) {
        this.launchPlatform = launchPlatform;
    }
}
