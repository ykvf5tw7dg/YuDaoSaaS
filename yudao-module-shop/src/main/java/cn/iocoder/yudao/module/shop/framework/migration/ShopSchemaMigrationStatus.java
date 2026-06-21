package cn.iocoder.yudao.module.shop.framework.migration;

import lombok.AllArgsConstructor;
import lombok.Getter;

/**
 * Shop 数据库迁移状态。
 */
@Getter
@AllArgsConstructor
public enum ShopSchemaMigrationStatus {

    RUNNING(10, "执行中"),
    SUCCESS(20, "成功"),
    FAILURE(30, "失败");

    /**
     * 状态值。
     */
    private final Integer status;
    /**
     * 状态说明。
     */
    private final String name;

}
