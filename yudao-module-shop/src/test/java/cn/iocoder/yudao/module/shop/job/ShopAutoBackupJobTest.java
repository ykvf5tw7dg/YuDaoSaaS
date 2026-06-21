package cn.iocoder.yudao.module.shop.job;

import cn.iocoder.yudao.framework.tenant.core.aop.TenantIgnore;
import cn.iocoder.yudao.module.shop.dal.dataobject.setting.ShopSettingDO;
import cn.iocoder.yudao.module.shop.dal.mysql.setting.ShopSettingMapper;
import cn.iocoder.yudao.module.shop.service.security.ShopBackupService;
import org.junit.jupiter.api.Test;
import org.springframework.test.util.ReflectionTestUtils;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

class ShopAutoBackupJobTest {

    @Test
    void execute_runsOnceIgnoringTenantContext() throws Exception {
        assertTrue(ShopAutoBackupJob.class.getMethod("execute", String.class).isAnnotationPresent(TenantIgnore.class));
    }

    @Test
    void execute_createsAutoBackupAndReturnsRecordId() throws Exception {
        ShopBackupService backupService = mock(ShopBackupService.class);
        ShopSettingMapper settingMapper = mock(ShopSettingMapper.class);
        when(backupService.createAutoBackup("定时自动备份")).thenReturn(88L);
        when(settingMapper.selectByKeyName("shop.backup.auto-enabled")).thenReturn(null);

        ShopAutoBackupJob job = new ShopAutoBackupJob();
        ReflectionTestUtils.setField(job, "backupService", backupService);
        ReflectionTestUtils.setField(job, "settingMapper", settingMapper);

        String result = job.execute("");

        verify(backupService).createAutoBackup("定时自动备份");
        assertEquals("定时自动备份成功，备份记录编号：88", result);
    }

    @Test
    void execute_skipsAutoBackupWhenDisabled() throws Exception {
        ShopBackupService backupService = mock(ShopBackupService.class);
        ShopSettingMapper settingMapper = mock(ShopSettingMapper.class);
        ShopSettingDO setting = new ShopSettingDO();
        setting.setSettingValue("false");
        when(settingMapper.selectByKeyName("shop.backup.auto-enabled")).thenReturn(setting);

        ShopAutoBackupJob job = new ShopAutoBackupJob();
        ReflectionTestUtils.setField(job, "backupService", backupService);
        ReflectionTestUtils.setField(job, "settingMapper", settingMapper);

        String result = job.execute("");

        verify(backupService, never()).createAutoBackup("定时自动备份");
        assertEquals("Shop 数据定时备份已关闭，本次未执行", result);
    }

}
