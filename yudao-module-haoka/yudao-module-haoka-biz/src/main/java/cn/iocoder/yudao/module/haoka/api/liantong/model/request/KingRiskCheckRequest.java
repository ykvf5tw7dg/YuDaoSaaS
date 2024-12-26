package cn.iocoder.yudao.module.haoka.api.liantong.model.request;

import cn.iocoder.yudao.module.haoka.api.liantong.base.annotation.FieldValidate;
import cn.iocoder.yudao.module.haoka.api.liantong.model.ZopRequest;
import cn.iocoder.yudao.module.haoka.api.liantong.model.response.KingRiskCheckResponse;

/**
 * 风控校验接口请求类
 *
 * @author yandq
 * @since 2022-04-06
 */
public class KingRiskCheckRequest implements ZopRequest<KingRiskCheckResponse> {

    @Override
    public String getPathName() {
        return "风控校验接口";
    }

    @Override
    public String getPath() {
        return "/link/king/risk/check/v1";
    }

    @Override
    public Class<KingRiskCheckResponse> getResponseClass() {
        return KingRiskCheckResponse.class;
    }

    /**
     * 入网人身份证号码 （身份证中的X要求大写）
     */
    @FieldValidate(notNull = true, fixLen = 18, cert = true, matches = "(^\\d{18}$)|(^\\d{17}(\\d|X)$)")
    private String certId;
    /**
     * 入网人身份证姓名
     */
    @FieldValidate(notNull = true)
    private String certName;
    /**
     * 联系电话
     */
    @FieldValidate(notNull = true, fixLen = 11, matches = "^(1)\\d{10}$")
    private String contactPhone;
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
     * 详细地址
     */
    @FieldValidate(notNull = true)
    private String postAddr;
    /**
     * 触点编码：联通业务需求方指定分配,17位固定格式，如 08-1234-av23-89o6
     */
    @FieldValidate(notNull = true, matches = "^\\d{2}-\\w{4}-\\w{4}-\\w{4}$")
    private String channel;
    /**
     * 省份编码 ，如 北京：11
     */
    @FieldValidate(fixLen = 2, matches = "^\\d{2}$")
    private String provinceCode;
    /**
     * 号码地市编码，如 北京市110
     */
    @FieldValidate(fixLen = 3, matches = "^\\d{3}$")
    private String cityCode;

    /**
     * 业务类型字段：01 移网订单 02 宽融订单 ，该字段可不传，不传的情况下默认为移网订单
     */
    @FieldValidate(fixLen = 2, matches = "^(01|02)$")
    private String businessType;
    /**
     * 号卡类型：常用值ZK-主卡
     */
    private String tradeType;
    /**
     * 渠道编码
     */
    private String chnlCode;

    public String getCertId() {
        return certId;
    }

    public void setCertId(String certId) {
        this.certId = certId;
    }

    public String getCertName() {
        return certName;
    }

    public void setCertName(String certName) {
        this.certName = certName;
    }

    public String getContactPhone() {
        return contactPhone;
    }

    public void setContactPhone(String contactPhone) {
        this.contactPhone = contactPhone;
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

    public String getProvinceCode() {
        return provinceCode;
    }

    public void setProvinceCode(String provinceCode) {
        this.provinceCode = provinceCode;
    }

    public String getCityCode() {
        return cityCode;
    }

    public void setCityCode(String cityCode) {
        this.cityCode = cityCode;
    }

    public String getBusinessType() {
        return businessType;
    }

    public void setBusinessType(String businessType) {
        this.businessType = businessType;
    }

    public String getTradeType() {
        return tradeType;
    }

    public void setTradeType(String tradeType) {
        this.tradeType = tradeType;
    }

    public String getChnlCode() {
        return chnlCode;
    }

    public void setChnlCode(String chnlCode) {
        this.chnlCode = chnlCode;
    }
}
