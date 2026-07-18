package cn.iocoder.yudao.framework.common.enums;

/**
 * 系统枚举
 *
 * @author gnomeshgh
 */
public enum SystemEnum {
    SYSTEM("SY", "系统管理"),
    INFRA("IN", "基础设施"),
    OA("OA", "OA系统"),
    HRM("HR", "人力资源系统");

    private final String code;
    private final String name;

    SystemEnum(String code, String name) {
        this.code = code;
        this.name = name;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }
}
