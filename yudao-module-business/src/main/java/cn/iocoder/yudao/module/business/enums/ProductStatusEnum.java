package cn.iocoder.yudao.module.business.enums;

public enum ProductStatusEnum {
    ONLINE(1, "上架"),
    OFFLINE(2, "下架"),
    WAIT_AUDIT(3, "待审核"),
    DISABLE(4, "禁用");

    private final int status;
    private final String name;

    ProductStatusEnum(int status, String name) {
        this.status = status;
        this.name = name;
    }

    public int getStatus() {
        return status;
    }

    public String getName() {
        return name;
    }
}
