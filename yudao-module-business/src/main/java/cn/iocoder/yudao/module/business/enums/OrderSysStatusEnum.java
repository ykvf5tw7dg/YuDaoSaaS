package cn.iocoder.yudao.module.business.enums;

public enum OrderSysStatusEnum {
    UNSETTLED(0, "未结算"),
    SETTLED(1, "已结算"),
    WAIT_REFUND(2, "待退款"),
    REFUND_SUCCESS(3, "退款成功");

    private final int code;
    private final String name;

    OrderSysStatusEnum(int code, String name) { 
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
