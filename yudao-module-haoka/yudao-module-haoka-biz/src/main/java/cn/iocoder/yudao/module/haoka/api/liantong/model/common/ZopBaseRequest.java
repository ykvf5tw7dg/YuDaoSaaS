package cn.iocoder.yudao.module.haoka.api.liantong.model.common;

/**
 * 请求实体
 *
 * @author yandq
 * @since 2022-03-28
 */
public class ZopBaseRequest<T> {

    public ZopBaseRequest(String appCode) {
        this.appCode = appCode;
    }

    private String appCode;
    private T reqObj;

    public String getAppCode() {
        return appCode;
    }

    public void setAppCode(String appCode) {
        this.appCode = appCode;
    }

    public T getReqObj() {
        return reqObj;
    }

    public void setReqObj(T reqObj) {
        this.reqObj = reqObj;
    }
}
