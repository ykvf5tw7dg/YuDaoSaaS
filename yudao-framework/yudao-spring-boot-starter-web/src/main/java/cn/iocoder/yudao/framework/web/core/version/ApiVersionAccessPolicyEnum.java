package cn.iocoder.yudao.framework.web.core.version;

public enum ApiVersionAccessPolicyEnum {
    SAME_VERSION_ACCESS, // 版本号相同才能访问
    GREATER_OR_EQUAL_VERSION_ACCESS // 版本号大于或等于当前版本号才能访问
}