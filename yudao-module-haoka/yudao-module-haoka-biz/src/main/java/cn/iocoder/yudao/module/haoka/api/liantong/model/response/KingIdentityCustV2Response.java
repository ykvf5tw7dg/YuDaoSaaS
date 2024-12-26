package cn.iocoder.yudao.module.haoka.api.liantong.model.response;

import cn.iocoder.yudao.module.haoka.api.liantong.model.ZopResponse;

/**
 * 客户资料校验 和 身份证认证通用接口2.0版响应类
 *
 * @author yandq
 * @since 2022-04−21
 */
public class KingIdentityCustV2Response extends ZopResponse {
    /**
     * 客户资料接口返回编码
     */
    private String aCode;
    /**
     * 客户资料接口描述
     */
    private String aDesc;
    /**
     * 自然人接口返回编码
     */
    private String bCode;
    /**
     * 自然人接口返回描述
     */
    private String bDesc;

    public String getaCode() {
        return aCode;
    }

    public void setaCode(String aCode) {
        this.aCode = aCode;
    }

    public String getaDesc() {
        return aDesc;
    }

    public void setaDesc(String aDesc) {
        this.aDesc = aDesc;
    }

    public String getbCode() {
        return bCode;
    }

    public void setbCode(String bCode) {
        this.bCode = bCode;
    }

    public String getbDesc() {
        return bDesc;
    }

    public void setbDesc(String bDesc) {
        this.bDesc = bDesc;
    }
}
