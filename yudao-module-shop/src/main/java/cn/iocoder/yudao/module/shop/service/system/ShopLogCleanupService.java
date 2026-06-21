package cn.iocoder.yudao.module.shop.service.system;

/**
 * Shop 日志清理 Service。
 */
public interface ShopLogCleanupService {

    /**
     * 清理 Shop 操作日志。
     *
     * @return 删除记录数
     */
    int cleanOperateLogs();

    /**
     * 清理 Shop 操作日志。
     *
     * @param retentionDays 保留天数；为空时读取 Shop 配置
     * @return 删除记录数
     */
    int cleanOperateLogs(Integer retentionDays);

    /**
     * 清理 Shop 登录日志。
     *
     * @return 删除记录数
     */
    int cleanLoginLogs();

    /**
     * 清理 Shop 登录日志。
     *
     * @param retentionDays 保留天数；为空时读取 Shop 配置
     * @return 删除记录数
     */
    int cleanLoginLogs(Integer retentionDays);

    /**
     * 清理 Shop 备份记录日志。
     *
     * @return 删除记录数
     */
    int cleanBackupRecords();

    /**
     * 清理 Shop 备份记录日志。
     *
     * @param retentionMonths 保留月份；为空时读取 Shop 配置
     * @return 删除记录数
     */
    int cleanBackupRecords(Integer retentionMonths);

    /**
     * 清理 Shop 备份文件删除日志。
     *
     * @return 删除记录数
     */
    int cleanBackupDeleteRecords();

    /**
     * 清理 Shop 备份文件删除日志。
     *
     * @param retentionMonths 保留月份；为空时读取 Shop 配置
     * @return 删除记录数
     */
    int cleanBackupDeleteRecords(Integer retentionMonths);

    /**
     * 清理 Shop 恢复记录日志。
     *
     * @return 删除记录数
     */
    int cleanRestoreRecords();

    /**
     * 清理 Shop 恢复记录日志。
     *
     * @param retentionMonths 保留月份；为空时读取 Shop 配置
     * @return 删除记录数
     */
    int cleanRestoreRecords(Integer retentionMonths);

}
