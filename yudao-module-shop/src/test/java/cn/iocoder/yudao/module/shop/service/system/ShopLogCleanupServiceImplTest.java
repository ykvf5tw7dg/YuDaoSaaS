package cn.iocoder.yudao.module.shop.service.system;

import cn.iocoder.yudao.module.shop.dal.dataobject.setting.ShopSettingDO;
import cn.iocoder.yudao.module.shop.dal.mysql.setting.ShopSettingMapper;
import org.junit.jupiter.api.Test;
import org.mockito.ArgumentCaptor;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.test.util.ReflectionTestUtils;

import java.time.LocalDateTime;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

class ShopLogCleanupServiceImplTest {

    @Test
    void cleanOperateLogs_deletesOnlyShopRequestUrlsBeforeRetentionDays() {
        JdbcTemplate jdbcTemplate = mock(JdbcTemplate.class);
        ShopSettingMapper settingMapper = mock(ShopSettingMapper.class);
        ShopSettingDO setting = setting("shop.operate-log.retention-days", "7");
        when(settingMapper.selectByKeyName("shop.operate-log.retention-days")).thenReturn(setting);
        when(jdbcTemplate.update(any(String.class), any(LocalDateTime.class), eq("%/shop/%"), eq(100)))
                .thenReturn(100)
                .thenReturn(2);
        ShopLogCleanupServiceImpl service = buildService(jdbcTemplate, settingMapper);

        int count = service.cleanOperateLogs();

        assertEquals(102, count);
        ArgumentCaptor<String> sqlCaptor = ArgumentCaptor.forClass(String.class);
        verify(jdbcTemplate, org.mockito.Mockito.times(2))
                .update(sqlCaptor.capture(), any(LocalDateTime.class), eq("%/shop/%"), eq(100));
        assertTrue(sqlCaptor.getValue().contains("DELETE FROM system_operate_log"));
        assertTrue(sqlCaptor.getValue().contains("request_url LIKE ?"));
    }

    @Test
    void cleanLoginLogs_usesConfiguredRetentionDays() {
        JdbcTemplate jdbcTemplate = mock(JdbcTemplate.class);
        ShopSettingMapper settingMapper = mock(ShopSettingMapper.class);
        when(settingMapper.selectByKeyName("shop.login-log.retention-days"))
                .thenReturn(setting("shop.login-log.retention-days", "15"));
        when(jdbcTemplate.update(any(String.class), any(LocalDateTime.class), eq(100))).thenReturn(8);
        ShopLogCleanupServiceImpl service = buildService(jdbcTemplate, settingMapper);

        int count = service.cleanLoginLogs();

        assertEquals(8, count);
        ArgumentCaptor<String> sqlCaptor = ArgumentCaptor.forClass(String.class);
        verify(jdbcTemplate).update(sqlCaptor.capture(), any(LocalDateTime.class), eq(100));
        assertTrue(sqlCaptor.getValue().contains("DELETE FROM system_login_log"));
    }

    @Test
    void cleanBackupAndRestoreRecords_useMonthRetentionSettings() {
        JdbcTemplate jdbcTemplate = mock(JdbcTemplate.class);
        ShopSettingMapper settingMapper = mock(ShopSettingMapper.class);
        when(settingMapper.selectByKeyName("shop.backup-record.retention-months"))
                .thenReturn(setting("shop.backup-record.retention-months", "6"));
        when(settingMapper.selectByKeyName("shop.backup-delete-record.retention-months"))
                .thenReturn(setting("shop.backup-delete-record.retention-months", "7"));
        when(settingMapper.selectByKeyName("shop.restore-record.retention-months"))
                .thenReturn(setting("shop.restore-record.retention-months", "8"));
        when(jdbcTemplate.update(any(String.class), any(LocalDateTime.class), eq(100))).thenReturn(1);
        ShopLogCleanupServiceImpl service = buildService(jdbcTemplate, settingMapper);

        assertEquals(1, service.cleanBackupRecords());
        assertEquals(1, service.cleanBackupDeleteRecords());
        assertEquals(1, service.cleanRestoreRecords());

        ArgumentCaptor<String> sqlCaptor = ArgumentCaptor.forClass(String.class);
        verify(jdbcTemplate, org.mockito.Mockito.times(3)).update(sqlCaptor.capture(), any(LocalDateTime.class), eq(100));
        assertTrue(sqlCaptor.getAllValues().stream().anyMatch(sql -> sql.contains("DELETE FROM shop_backup_record")
                && sql.contains("backup_time < ?")));
        assertTrue(sqlCaptor.getAllValues().stream().anyMatch(sql -> sql.contains("DELETE FROM shop_backup_delete_record")
                && sql.contains("delete_time < ?")));
        assertTrue(sqlCaptor.getAllValues().stream().anyMatch(sql -> sql.contains("DELETE FROM shop_restore_record")
                && sql.contains("restore_time < ?")));
    }

    private ShopLogCleanupServiceImpl buildService(JdbcTemplate jdbcTemplate, ShopSettingMapper settingMapper) {
        ShopLogCleanupServiceImpl service = new ShopLogCleanupServiceImpl();
        ReflectionTestUtils.setField(service, "jdbcTemplate", jdbcTemplate);
        ReflectionTestUtils.setField(service, "settingMapper", settingMapper);
        return service;
    }

    private ShopSettingDO setting(String key, String value) {
        ShopSettingDO setting = new ShopSettingDO();
        setting.setKeyName(key);
        setting.setSettingValue(value);
        return setting;
    }

}
