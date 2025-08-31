package cn.iocoder.yudao.module.business.enums;

public enum SysSettlementStatusEnum {
    UNSETTLED(1, "未结算"),
    SETTLED_IN_PROGRESS(2, "结算中"),
    SETTLED(3, "已结算");

    private final int code;
    private final String name;

    SysSettlementStatusEnum(int code, String name) { 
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
