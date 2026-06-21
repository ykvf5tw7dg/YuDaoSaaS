package cn.iocoder.yudao.module.shop.framework.migration;

/**
 * Shop 数据库迁移仓储接口。
 */
public interface ShopSchemaMigrationRepository {

    /**
     * 确保版本表存在。
     */
    void ensureVersionTable();

    /**
     * 根据版本号查询版本记录。
     *
     * @param version 版本号
     * @return 版本记录
     */
    ShopSchemaVersionRecord getByVersion(String version);

    /**
     * 获取迁移锁。
     *
     * @return 是否获取成功
     */
    boolean tryLock();

    /**
     * 释放迁移锁。
     */
    void unlock();

    /**
     * 记录脚本开始执行。
     *
     * @param script 迁移脚本
     */
    void recordRunning(ShopMigrationScript script);

    /**
     * 执行 SQL 脚本。
     *
     * @param script 迁移脚本
     */
    void executeSql(ShopMigrationScript script);

    /**
     * 记录脚本执行成功。
     *
     * @param script 迁移脚本
     * @param executionMillis 执行耗时，毫秒
     */
    void recordSuccess(ShopMigrationScript script, long executionMillis);

    /**
     * 记录脚本执行失败。
     *
     * @param script 迁移脚本
     * @param exception 失败异常
     */
    void recordFailure(ShopMigrationScript script, Exception exception);

}
