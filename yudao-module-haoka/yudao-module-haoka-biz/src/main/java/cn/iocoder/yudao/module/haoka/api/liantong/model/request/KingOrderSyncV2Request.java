package cn.iocoder.yudao.module.haoka.api.liantong.model.request;

import cn.iocoder.yudao.module.haoka.api.liantong.base.annotation.FieldValidate;
import cn.iocoder.yudao.module.haoka.api.liantong.model.ZopRequest;
import cn.iocoder.yudao.module.haoka.api.liantong.model.response.KingOrderSyncResponse;

/**
 * 选号后置-正式单同步(非提前预占版)请求类
 *
 * @author yandq
 * @since 2022-04-06
 */
public class KingOrderSyncV2Request implements ZopRequest<KingOrderSyncResponse> {

    @Override
    public String getPathName() {
        return "选号后置-正式单同步(非提前预占版)接口";
    }

    @Override
    public String getPath() {
        return "/link/king/card/preOrder/ordersync/v2";
    }

    @Override
    public Class<KingOrderSyncResponse> getResponseClass() {
        return KingOrderSyncResponse.class;
    }

    /**
     * 商品编码：咨询联通商城管理员；此处商品ID以省份编码开头，意为商城省份商品ID，比如北京的商品ID为11XXXXXXXXXX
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
     * 号码
     */
    @FieldValidate(notNull = true, fixLen = 11, matches = "^(1)\\d{10}$")
    private String phoneNum;
    /**
     * 预约单同步服务返回参数
     */
    @FieldValidate(notNull = true)
    private String token;
    /**
     * 订单创建时间，格式：yyyy-MM-dd HH:mm:ss
     */
    @FieldValidate(notNull = true, matches = "^\\d{4}-\\d{2}-\\d{2} \\d{2}:\\d{2}:\\d{2}$")
    private String createTime;

    /**
     * 是否开通呼叫转移服务: 0不开通 1开通（2C业务必传）
     */
    private String isOpenCF;
    /**
     * 合约id—如果是金融分期必选
     */
    private String actId;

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

    public String getToken() {
        return token;
    }

    public void setToken(String token) {
        this.token = token;
    }

    public String getCreateTime() {
        return createTime;
    }

    public void setCreateTime(String createTime) {
        this.createTime = createTime;
    }

    public String getIsOpenCF() {
        return isOpenCF;
    }

    public void setIsOpenCF(String isOpenCF) {
        this.isOpenCF = isOpenCF;
    }

    public String getActId() {
        return actId;
    }

    public void setActId(String actId) {
        this.actId = actId;
    }
}
