package cn.iocoder.yudao.module.business.enums;

public enum SysRefundStatusEnum {
    NO_REFUND(1, "无退款"),
    WAIT_REFUND(2, "待退款"),
    REFUND_SUCCESS(3, "已退款");

    private final int code;
    private final String name;

    SysRefundStatusEnum(int code, String name) { 
        this.code = code;
        this.name = name;
    }

    public int getCode() {
        return code;
    }

    public String getName() {
        return name;
    }
}
