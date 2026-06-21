package cn.iocoder.yudao.module.shop.enums.security;

import lombok.AllArgsConstructor;
import lombok.Getter;

/**
 * Shop 备份来源枚举。
 */
@Getter
@AllArgsConstructor
public enum ShopBackupSourceEnum {

    AUTO(10, "系统自动备份"),
    MANUAL(20, "用户手动备份"),
    BEFORE_RESTORE(30, "恢复前自动备份");

    private final Integer source;
    private final String name;

}
