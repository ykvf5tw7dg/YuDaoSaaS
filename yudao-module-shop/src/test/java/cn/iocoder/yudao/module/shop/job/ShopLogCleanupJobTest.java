package cn.iocoder.yudao.module.shop.job;

import cn.iocoder.yudao.framework.tenant.core.aop.TenantIgnore;
import cn.iocoder.yudao.module.shop.service.system.ShopLogCleanupService;
import org.junit.jupiter.api.Test;
import org.springframework.test.util.ReflectionTestUtils;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

class ShopLogCleanupJobTest {

    @Test
    void executeOperateLogCleanJob_ignoresTenantAndCleansShopOperateLogs() throws Exception {
        assertTrue(ShopOperateLogCleanJob.class.getMethod("execute", String.class).isAnnotationPresent(TenantIgnore.class));
        ShopLogCleanupService cleanupService = mock(ShopLogCleanupService.class);
        when(cleanupService.cleanOperateLogs(7)).thenReturn(3);
        ShopOperateLogCleanJob job = new ShopOperateLogCleanJob();
        ReflectionTestUtils.setField(job, "cleanupService", cleanupService);

        String result = job.execute("retentionDays=7");

        verify(cleanupService).cleanOperateLogs(7);
        assertEquals("Shop 操作日志清理完成，删除记录数：3", result);
    }

    @Test
    void executeLoginLogCleanJob_ignoresTenantAndCleansLoginLogs() throws Exception {
        assertTrue(ShopLoginLogCleanJob.class.getMethod("execute", String.class).isAnnotationPresent(TenantIgnore.class));
        ShopLogCleanupService cleanupService = mock(ShopLogCleanupService.class);
        when(cleanupService.cleanLoginLogs(8)).thenReturn(2);
        ShopLoginLogCleanJob job = new ShopLoginLogCleanJob();
        ReflectionTestUtils.setField(job, "cleanupService", cleanupService);

        String result = job.execute("retentionDays=8");

        verify(cleanupService).cleanLoginLogs(8);
        assertEquals("Shop 登录日志清理完成，删除记录数：2", result);
    }

    @Test
    void executeBackupRecordCleanJob_ignoresTenantAndCleansBackupRecords() throws Exception {
        assertTrue(ShopBackupRecordCleanJob.class.getMethod("execute", String.class).isAnnotationPresent(TenantIgnore.class));
        ShopLogCleanupService cleanupService = mock(ShopLogCleanupService.class);
        when(cleanupService.cleanBackupRecords(9)).thenReturn(4);
        ShopBackupRecordCleanJob job = new ShopBackupRecordCleanJob();
        ReflectionTestUtils.setField(job, "cleanupService", cleanupService);

        String result = job.execute("retentionMonths=9");

        verify(cleanupService).cleanBackupRecords(9);
        assertEquals("Shop 备份记录日志清理完成，删除记录数：4", result);
    }

    @Test
    void executeBackupDeleteRecordCleanJob_ignoresTenantAndCleansBackupDeleteRecords() throws Exception {
        assertTrue(ShopBackupDeleteRecordCleanJob.class.getMethod("execute", String.class).isAnnotationPresent(TenantIgnore.class));
        ShopLogCleanupService cleanupService = mock(ShopLogCleanupService.class);
        when(cleanupService.cleanBackupDeleteRecords(10)).thenReturn(5);
        ShopBackupDeleteRecordCleanJob job = new ShopBackupDeleteRecordCleanJob();
        ReflectionTestUtils.setField(job, "cleanupService", cleanupService);

        String result = job.execute("retentionMonths=10");

        verify(cleanupService).cleanBackupDeleteRecords(10);
        assertEquals("Shop 备份文件删除日志清理完成，删除记录数：5", result);
    }

    @Test
    void executeRestoreRecordCleanJob_ignoresTenantAndCleansRestoreRecords() throws Exception {
        assertTrue(ShopRestoreRecordCleanJob.class.getMethod("execute", String.class).isAnnotationPresent(TenantIgnore.class));
        ShopLogCleanupService cleanupService = mock(ShopLogCleanupService.class);
        when(cleanupService.cleanRestoreRecords(11)).thenReturn(6);
        ShopRestoreRecordCleanJob job = new ShopRestoreRecordCleanJob();
        ReflectionTestUtils.setField(job, "cleanupService", cleanupService);

        String result = job.execute("retentionMonths=11");

        verify(cleanupService).cleanRestoreRecords(11);
        assertEquals("Shop 恢复记录日志清理完成，删除记录数：6", result);
    }

}
