package cn.iocoder.yudao.module.shop.service.system;

import cn.iocoder.yudao.module.shop.dal.dataobject.setting.ShopSettingDO;
import cn.iocoder.yudao.module.shop.dal.mysql.setting.ShopSettingMapper;
import jakarta.annotation.Resource;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;

import java.time.LocalDateTime;
import java.time.YearMonth;

/**
 * Shop 日志清理 Service 实现。
 */
@Service
public class ShopLogCleanupServiceImpl implements ShopLogCleanupService {

    private static final int DELETE_LIMIT = 100;
    private static final String SHOP_URL_PATTERN = "%/shop/%";

    private static final String OPERATE_LOG_RETENTION_DAYS_KEY = "shop.operate-log.retention-days";
    private static final String LOGIN_LOG_RETENTION_DAYS_KEY = "shop.login-log.retention-days";
    private static final String BACKUP_RECORD_RETENTION_MONTHS_KEY = "shop.backup-record.retention-months";
    private static final String BACKUP_DELETE_RECORD_RETENTION_MONTHS_KEY = "shop.backup-delete-record.retention-months";
    private static final String RESTORE_RECORD_RETENTION_MONTHS_KEY = "shop.restore-record.retention-months";

    private static final int DEFAULT_OPERATE_LOG_RETENTION_DAYS = 180;
    private static final int DEFAULT_LOGIN_LOG_RETENTION_DAYS = 180;
    private static final int DEFAULT_BACKUP_RECORD_RETENTION_MONTHS = 12;
    private static final int DEFAULT_BACKUP_DELETE_RECORD_RETENTION_MONTHS = 12;
    private static final int DEFAULT_RESTORE_RECORD_RETENTION_MONTHS = 12;

    @Resource
    private JdbcTemplate jdbcTemplate;
    @Resource
    private ShopSettingMapper settingMapper;

    @Override
    public int cleanOperateLogs() {
        return cleanOperateLogs(null);
    }

    @Override
    public int cleanOperateLogs(Integer retentionDays) {
        int retainDays = getPositiveIntSetting(retentionDays, OPERATE_LOG_RETENTION_DAYS_KEY,
                DEFAULT_OPERATE_LOG_RETENTION_DAYS);
        LocalDateTime expireDate = LocalDateTime.now().minusDays(retainDays);
        return cleanShopOperateLogs(expireDate);
    }

    @Override
    public int cleanLoginLogs() {
        return cleanLoginLogs(null);
    }

    @Override
    public int cleanLoginLogs(Integer retentionDays) {
        int retainDays = getPositiveIntSetting(retentionDays, LOGIN_LOG_RETENTION_DAYS_KEY,
                DEFAULT_LOGIN_LOG_RETENTION_DAYS);
        LocalDateTime expireDate = LocalDateTime.now().minusDays(retainDays);
        return cleanByTime("system_login_log", "create_time", expireDate);
    }

    @Override
    public int cleanBackupRecords() {
        return cleanBackupRecords(null);
    }

    @Override
    public int cleanBackupRecords(Integer retentionMonths) {
        int retainMonths = getPositiveIntSetting(retentionMonths, BACKUP_RECORD_RETENTION_MONTHS_KEY,
                DEFAULT_BACKUP_RECORD_RETENTION_MONTHS);
        return cleanByTime("shop_backup_record", "backup_time", monthCutoff(retainMonths));
    }

    @Override
    public int cleanBackupDeleteRecords() {
        return cleanBackupDeleteRecords(null);
    }

    @Override
    public int cleanBackupDeleteRecords(Integer retentionMonths) {
        int retainMonths = getPositiveIntSetting(retentionMonths, BACKUP_DELETE_RECORD_RETENTION_MONTHS_KEY,
                DEFAULT_BACKUP_DELETE_RECORD_RETENTION_MONTHS);
        return cleanByTime("shop_backup_delete_record", "delete_time", monthCutoff(retainMonths));
    }

    @Override
    public int cleanRestoreRecords() {
        return cleanRestoreRecords(null);
    }

    @Override
    public int cleanRestoreRecords(Integer retentionMonths) {
        int retainMonths = getPositiveIntSetting(retentionMonths, RESTORE_RECORD_RETENTION_MONTHS_KEY,
                DEFAULT_RESTORE_RECORD_RETENTION_MONTHS);
        return cleanByTime("shop_restore_record", "restore_time", monthCutoff(retainMonths));
    }

    private int cleanShopOperateLogs(LocalDateTime expireDate) {
        int count = 0;
        for (int i = 0; i < Short.MAX_VALUE; i++) {
            int deleteCount = jdbcTemplate.update("""
                    DELETE FROM system_operate_log
                     WHERE create_time < ?
                       AND request_url LIKE ?
                     LIMIT ?
                    """, expireDate, SHOP_URL_PATTERN, DELETE_LIMIT);
            count += deleteCount;
            if (deleteCount < DELETE_LIMIT) {
                break;
            }
        }
        return count;
    }

    private int cleanByTime(String tableName, String timeColumn, LocalDateTime expireDate) {
        int count = 0;
        for (int i = 0; i < Short.MAX_VALUE; i++) {
            int deleteCount = jdbcTemplate.update("""
                    DELETE FROM %s
                     WHERE %s < ?
                     LIMIT ?
                    """.formatted(tableName, timeColumn), expireDate, DELETE_LIMIT);
            count += deleteCount;
            if (deleteCount < DELETE_LIMIT) {
                break;
            }
        }
        return count;
    }

    private LocalDateTime monthCutoff(int retainMonths) {
        return YearMonth.now().minusMonths(retainMonths - 1L).atDay(1).atStartOfDay();
    }

    private int getPositiveIntSetting(Integer overrideValue, String keyName, int defaultValue) {
        if (overrideValue != null && overrideValue > 0) {
            return overrideValue;
        }
        ShopSettingDO setting = settingMapper.selectByKeyName(keyName);
        if (setting == null || !StringUtils.hasText(setting.getSettingValue())) {
            return defaultValue;
        }
        try {
            return Math.max(1, Integer.parseInt(setting.getSettingValue()));
        } catch (NumberFormatException ex) {
            return defaultValue;
        }
    }

}
