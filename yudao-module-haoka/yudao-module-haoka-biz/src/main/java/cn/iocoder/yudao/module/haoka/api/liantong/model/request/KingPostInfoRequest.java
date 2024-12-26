package cn.iocoder.yudao.module.haoka.api.liantong.model.request;

import cn.iocoder.yudao.module.haoka.api.liantong.base.annotation.FieldValidate;
import cn.iocoder.yudao.module.haoka.api.liantong.model.ZopRequest;
import cn.iocoder.yudao.module.haoka.api.liantong.model.response.KingPostInfoResponse;

/**
 * 收货地址省市区和号码省市信息查询接口请求类
 *
 * @author yandq
 * @since 2022-03-28
 */
public class KingPostInfoRequest implements ZopRequest<KingPostInfoResponse> {

    @Override
    public String getPathName() {
        return "收货地址省市区和号码省市信息查询接口";
    }

    @Override
    public String getPath() {
        return "link/king/postInfo/qry";
    }

    @Override
    public Class<KingPostInfoResponse> getResponseClass() {
        return KingPostInfoResponse.class;
    }

    /**
     * 省份编码 2 位
     */
    @FieldValidate(notNull=true, fixLen = 2, matches = "^\\d{2}$")
    private String provinceCode;

    public String getProvinceCode() {
        return provinceCode;
    }

    public void setProvinceCode(String provinceCode) {
        this.provinceCode = provinceCode;
    }



}
