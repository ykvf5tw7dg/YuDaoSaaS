package cn.iocoder.yudao.module.haoka.api.hainan.bean;


/**
 *
 * @author pengqiang
 * @date 2017/5/17
 */
public class IdentityCustReqParam {

    //省份编码
    private String province;
    //地市编码
    private String city;
    //
    private String certNum;
    private String certName;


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

    public String getCertNum() {
        return certNum;
    }

    public void setCertNum(String certNum) {
        this.certNum = certNum;
    }

    public String getCertName() {
        return certName;
    }

    public void setCertName(String certName) {
        this.certName = certName;
    }
}
