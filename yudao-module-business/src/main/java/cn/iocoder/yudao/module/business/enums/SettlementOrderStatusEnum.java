package cn.iocoder.yudao.module.business.enums;

public enum SettlementOrderStatusEnum {
    NORMAL(1, "正常"),
    WAIT_REFUND(2, "待退款"),
    REFUNDED(3, "已退款");

    private Integer code;

    private String name;

    SettlementOrderStatusEnum(int code, String name) { 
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
