package cn.iocoder.yudao.module.haoka.qetesh;

public class ServiceResponse<T> {
    private int code;
    private String msg;
    private T data;


    public int getCode() {
        return this.code;
    }

    public ServiceResponse<T> setCode(int code) {
        this.code = code;
        return this;
    }

    public String getMsg() {
        return this.msg;
    }

    public ServiceResponse<T> setMsg(String msg) {
        this.msg = msg;
        return this;
    }

    public T getData() {
        return this.data;
    }

    public ServiceResponse<T> setData(T data) {
        this.data = data;
        return this;
    }



    public ServiceResponse(int code, String msg, T data) {
        this.code = code;
        this.msg = msg;
        this.data = data;
    }

    public ServiceResponse() {
    }

    public ServiceResponse(int code, String msg) {
        this.code = code;
        this.msg = msg;
    }


}

