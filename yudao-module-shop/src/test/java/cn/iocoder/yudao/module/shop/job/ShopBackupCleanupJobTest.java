package cn.iocoder.yudao.module.shop.job;

import cn.iocoder.yudao.framework.tenant.core.aop.TenantIgnore;
import cn.iocoder.yudao.module.shop.service.security.ShopBackupService;
import org.junit.jupiter.api.Test;
import org.springframework.test.util.ReflectionTestUtils;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

class ShopBackupCleanupJobTest {

    @Test
    void execute_runsOnceIgnoringTenantContext() throws Exception {
        assertTrue(ShopBackupCleanupJob.class.getMethod("execute", String.class).isAnnotationPresent(TenantIgnore.class));
    }

    @Test
    void execute_cleansExpiredBackupFiles() throws Exception {
        ShopBackupService backupService = mock(ShopBackupService.class);
        when(backupService.cleanupExpiredBackupFiles(2)).thenReturn(0);

        ShopBackupCleanupJob job = new ShopBackupCleanupJob();
        ReflectionTestUtils.setField(job, "backupService", backupService);

        String result = job.execute("retentionMonths=2");

        verify(backupService).cleanupExpiredBackupFiles(2);
        assertEquals("Shop 过期备份文件清理完成，删除文件数：0", result);
    }

}
