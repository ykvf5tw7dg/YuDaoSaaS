package cn.iocoder.yudao.module.haoka.service.api;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
public class ApiDealResp<T> {
    private Boolean success;
    private String msg;
    private Boolean isSupport;
    private T data;
    private Boolean isBlack =false;

    private ApiDealResp(Boolean success, String msg, Boolean isSupport, T data) {
        this.success = success;
        this.msg = msg;
        this.isSupport = isSupport;
        this.data = data;
    }

    public static <T> ApiDealResp<T> ok(String msg, T data) {
        return new ApiDealResp<>(true, msg, true, data);
    }

    public static <T> ApiDealResp<T> ok(T data) {
        return ok("成功", data);
    }

    public static <T> ApiDealResp<T> failed(String msg, T data) {
        return new ApiDealResp<>(false, msg, true, data);
    }

    public static <T> ApiDealResp<T> failed(String msg) {
        return failed(msg, null);
    }

    public static <T> ApiDealResp<T> ontSupport(String msg) {
        return new ApiDealResp<>(false, msg, false, null);
    }

    public static <T> ApiDealResp<T> ontSupport() {
        return ontSupport("上游不支持该接口");
    }

}
