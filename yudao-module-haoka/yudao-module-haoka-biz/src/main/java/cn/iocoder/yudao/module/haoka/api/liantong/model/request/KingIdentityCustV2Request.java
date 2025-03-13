package cn.iocoder.yudao.module.haoka.api.liantong.model.request;

import cn.iocoder.yudao.module.haoka.api.liantong.base.annotation.FieldValidate;
import cn.iocoder.yudao.module.haoka.api.liantong.model.ZopRequest;
import cn.iocoder.yudao.module.haoka.api.liantong.model.response.KingIdentityCustV2Response;

/**
 * 客户资料校验 和 身份证认证通用接口2.0版请求类
 *
 * @author yandq
 * @since 2022-04-07
 */
public class KingIdentityCustV2Request implements ZopRequest<KingIdentityCustV2Response> {

    @Override
    public String getPathName() {
        return "客户资料校验和身份证认证通用接口";
    }

    @Override
    public String getPath() {
        return "/link/king/identity/cust/v2";
    }

    @Override
    public Class<KingIdentityCustV2Response> getResponseClass() {
        return KingIdentityCustV2Response.class;
    }

    /**
     * 省份编码 ，如 北京：11
     */
    @FieldValidate(notNull = true, fixLen = 2, matches = "^\\d{2}$")
    private String province;
    /**
     * 地市编码，如 北京市110
     */
    @FieldValidate(notNull = true, fixLen = 3, matches = "^\\d{3}$")
    private String city;

    /**
     * 证件姓名
     */
    @FieldValidate(notNull = true)
    private String certName;

    /**
     * 证件编码
     */
    @FieldValidate(notNull = true, fixLen = 18, cert = true, matches = "(^\\d{18}$)|(^\\d{17}(\\d|X)$)")
    private String certNum;

    /**
     * 自然人认证类型：03 本地(默认03) ；也可不传该节点
     */
    private String certType;

    public String getProvince() {
        return province;
    }

    public void setProvince(String province) {
        this.province = province;
    }

    public String getCity() {
        return city;
    }

    public void setCity(String city) {
        this.city = city;
    }

    public String getCertName() {
        return certName;
    }

    public void setCertName(String certName) {
        this.certName = certName;
    }

    public String getCertNum() {
        return certNum;
    }

    public void setCertNum(String certNum) {
        this.certNum = certNum;
    }

    public String getCertType() {
        return certType;
    }

    public void setCertType(String certType) {
        this.certType = certType;
    }
}
