package cn.iocoder.yudao.module.haoka.api.liantong.model.request;

import cn.iocoder.yudao.module.haoka.api.liantong.base.annotation.FieldValidate;
import cn.iocoder.yudao.module.haoka.api.liantong.model.ZopRequest;
import cn.iocoder.yudao.module.haoka.api.liantong.model.response.KingNumStateChangeResponse;

/**
 * 号码状态变更接口请求类
 *
 * @author yandq
 * @since 2022-04-06
 */
public class KingNumStateChangeRequest implements ZopRequest<KingNumStateChangeResponse> {

    @Override
    public String getPathName() {
        return "号码状态变更接口";
    }

    @Override
    public String getPath() {
        return "/link/num/state/change/v1";
    }

    @Override
    public Class<KingNumStateChangeResponse> getResponseClass() {
        return KingNumStateChangeResponse.class;
    }

    /**
     * 请求参数里优化去掉了proKey参数，如果不传proKey参数，则订单同步接口（包括非选号后置-订单同步、选号后置-正式单同步）也不传custId参数
     * 资源预占关键字: 99999+随机数（共16位正整数）；如果配合订单同步接口使用，订单同步接口custId传值与prokey保持一致
     */
    @Deprecated
    private String proKey;

    /**
     * 省份编码 ，如 北京：11
     */
    @FieldValidate(notNull = true, fixLen = 2, matches = "^\\d{2}$")
    private String provinceCode;
    /**
     * 地市编码，如 北京市110
     */
    @FieldValidate(notNull = true, fixLen = 3, matches = "^\\d{3}$")
    private String cityCode;

    /**
     * 号码
     */
    @FieldValidate(notNull = true, fixLen = 11, matches = "^(1)\\d{10}$")
    private String serialNumber;
    /**
     * 号码状态标识：默认值 S
     */
    @FieldValidate(notNull = true, fixLen = 1, matches = "^[SD]{1}$")
    private String occupiedFlag;
    /**
     * 预占时间标记
     * S1  : 选占30分钟
     * S2  : 选占一小时
     * S3  : 选占3天
     */
    @FieldValidate(notNull = true, fixLen = 2, matches = "^[SD]{1}[123]{1}$")
    private String occupiedTimeTag;
    /**
     * 身份证号码
     */
    @FieldValidate(notNull = true, fixLen = 18, cert = true)
    private String certCode;

    public String getProKey() {
        return proKey;
    }

    public void setProKey(String proKey) {
        this.proKey = proKey;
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

    public String getSerialNumber() {
        return serialNumber;
    }

    public void setSerialNumber(String serialNumber) {
        this.serialNumber = serialNumber;
    }

    public String getOccupiedFlag() {
        return occupiedFlag;
    }

    public void setOccupiedFlag(String occupiedFlag) {
        this.occupiedFlag = occupiedFlag;
    }

    public String getOccupiedTimeTag() {
        return occupiedTimeTag;
    }

    public void setOccupiedTimeTag(String occupiedTimeTag) {
        this.occupiedTimeTag = occupiedTimeTag;
    }

    public String getCertCode() {
        return certCode;
    }

    public void setCertCode(String certCode) {
        this.certCode = certCode;
    }
}
