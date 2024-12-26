package cn.iocoder.yudao.module.haoka.api.liantong.model.request;

import cn.iocoder.yudao.module.haoka.api.liantong.base.annotation.FieldValidate;
import cn.iocoder.yudao.module.haoka.api.liantong.model.ZopRequest;
import cn.iocoder.yudao.module.haoka.api.liantong.model.response.KingNumSelectResponse;

/**
 * token选号接口请求类
 *
 * @author yandq
 * @since 2022-04-06
 */
public class KingNumTokenSelectRequest implements ZopRequest<KingNumSelectResponse> {

    @Override
    public String getPathName() {
        return "token选号接口";
    }

    @Override
    public String getPath() {
        return "/link/num/token/select/v1";
    }

    @Override
    public Class<KingNumSelectResponse> getResponseClass() {
        return KingNumSelectResponse.class;
    }

    /**
     * 商城商品id（一般是98开头），商品id由联通需求人员配置联通商品，并提供给调用方
     */
    @FieldValidate(notNull = true, fixLen = 12, matches = "^\\d{12}$")
    private String goodsId;
    /**
     * 预约单同步服务返回参数
     */
    @FieldValidate(notNull = true)
    private String token;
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
     * 查询类型：02：组内号码查询 (一般传02)
     */
    @FieldValidate(notNull = true, fixLen = 2, matches = "^\\d{2}$")
    private String qryType;
    /**
     * 查询类型 1、普通选号 2、靓号选号 3、全部（普通、靓号都包括）
     */
    @FieldValidate(notNull = true, fixLen = 1, matches = "^\\d{1}$")
    private String searchCategory;
    /**
     * 尾号查询 02: 匹配最后四位
     */
    private String searchType;
    /**
     * 尾号查询关键字：2-4位数字（和searchType配对出现，searchType有值的话，searchValue不可为空）
     */
    private String searchValue;
    /**
     * 支持10 ，100 默认为100
     */
    private String amounts;

    public String getGoodsId() {
        return goodsId;
    }

    public void setGoodsId(String goodsId) {
        this.goodsId = goodsId;
    }

    public String getToken() {
        return token;
    }

    public void setToken(String token) {
        this.token = token;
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

    public String getQryType() {
        return qryType;
    }

    public void setQryType(String qryType) {
        this.qryType = qryType;
    }

    public String getSearchCategory() {
        return searchCategory;
    }

    public void setSearchCategory(String searchCategory) {
        this.searchCategory = searchCategory;
    }

    public String getSearchType() {
        return searchType;
    }

    public void setSearchType(String searchType) {
        this.searchType = searchType;
    }

    public String getSearchValue() {
        return searchValue;
    }

    public void setSearchValue(String searchValue) {
        this.searchValue = searchValue;
    }

    public String getAmounts() {
        return amounts;
    }

    public void setAmounts(String amounts) {
        this.amounts = amounts;
    }
}
