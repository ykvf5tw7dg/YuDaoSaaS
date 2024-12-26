package cn.iocoder.yudao.module.haoka.api.liantong.model.request;

import cn.iocoder.yudao.module.haoka.api.liantong.base.annotation.FieldValidate;
import cn.iocoder.yudao.module.haoka.api.liantong.model.ZopRequest;
import cn.iocoder.yudao.module.haoka.api.liantong.model.response.KingProtocolQueryResponse;

/**
 * 协议信息查询接口请求类
 *
 * @author yandq
 * @since 2022-04-18
 */
public class KingProtocolQueryRequest implements ZopRequest<KingProtocolQueryResponse> {

    @Override
    public String getPathName() {
        return "协议信息查询接口";
    }

    @Override
    public String getPath() {
        return "/link/card/protocol/query";
    }

    @Override
    public Class<KingProtocolQueryResponse> getResponseClass() {
        return KingProtocolQueryResponse.class;
    }


    /**
     * 商品编码：咨询联通商城管理员
     */
    @FieldValidate(notNull = true, fixLen = 12, matches = "^\\d{12}$")
    private String goodsId;
    /**
     * 号码省份编码 2 位
     */
    @FieldValidate(notNull = true, fixLen = 2, matches = "^\\d{2}$")
    private String provinceCode;
    /**
     * 号码地市编码，如 北京市110
     */
    @FieldValidate(notNull = true, fixLen = 3, matches = "^\\d{3}$")
    private String cityCode;
    /**
     * 选占号码（非联系电话）
     */
    @FieldValidate(notNull = true, fixLen = 11, matches = "^(1)\\d{10}$")
    private String phoneNum;
    /**
     * 18位身份证号码
     */
    @FieldValidate(notNull = true, fixLen = 18, cert = true, matches = "(^\\d{18}$)|(^\\d{17}(\\d|X)$)")
    private String certId;
    /**
     * 证件姓名
     */
    private String certName;
    /**
     * 首月资费方式id A000011V000001 （全月）A000011V000002（半月）A000011V000003（套外）A000011V000004(非商城商品订单-首月按天)
     */
    private String firstMonthId;
    /**
     * 主产品id
     */
    private String productId;

    public String getGoodsId() {
        return goodsId;
    }

    public void setGoodsId(String goodsId) {
        this.goodsId = goodsId;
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

    public String getPhoneNum() {
        return phoneNum;
    }

    public void setPhoneNum(String phoneNum) {
        this.phoneNum = phoneNum;
    }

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

    public String getFirstMonthId() {
        return firstMonthId;
    }

    public void setFirstMonthId(String firstMonthId) {
        this.firstMonthId = firstMonthId;
    }

    public String getProductId() {
        return productId;
    }

    public void setProductId(String productId) {
        this.productId = productId;
    }
}
