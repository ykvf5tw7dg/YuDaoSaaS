package cn.iocoder.yudao.module.shop.framework.job;

import cn.iocoder.yudao.framework.mybatis.core.query.LambdaQueryWrapperX;
import cn.iocoder.yudao.framework.quartz.core.scheduler.SchedulerManager;
import cn.iocoder.yudao.module.infra.dal.dataobject.job.JobDO;
import cn.iocoder.yudao.module.infra.dal.mysql.job.JobMapper;
import cn.iocoder.yudao.module.infra.enums.job.JobStatusEnum;
import org.junit.jupiter.api.Test;
import org.mockito.ArgumentCaptor;
import org.springframework.boot.DefaultApplicationArguments;
import org.springframework.test.util.ReflectionTestUtils;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

class ShopJobStartupSchedulerTest {

    @Test
    void run_insertsMissingDefaultShopJobsBeforeSyncingQuartz() throws Exception {
        JobMapper jobMapper = mock(JobMapper.class);
        SchedulerManager schedulerManager = mock(SchedulerManager.class);
        when(jobMapper.selectByHandlerName("shopAutoBackupJob")).thenReturn(existingAutoBackupJob());
        when(jobMapper.selectByHandlerName("shopAccessLogCleanJob")).thenReturn(existingJob("shopAccessLogCleanJob"));
        when(jobMapper.selectByHandlerName("shopErrorLogCleanJob")).thenReturn(existingJob("shopErrorLogCleanJob"));
        when(jobMapper.selectByHandlerName("shopBackupCleanupJob")).thenReturn(null);
        when(jobMapper.selectByHandlerName("shopOperateLogCleanJob")).thenReturn(null);
        when(jobMapper.selectByHandlerName("shopLoginLogCleanJob")).thenReturn(null);
        when(jobMapper.selectByHandlerName("shopBackupRecordCleanJob")).thenReturn(null);
        when(jobMapper.selectByHandlerName("shopBackupDeleteRecordCleanJob")).thenReturn(null);
        when(jobMapper.selectByHandlerName("shopRestoreRecordCleanJob")).thenReturn(null);
        when(jobMapper.insert(any(JobDO.class))).thenAnswer(invocation -> {
            JobDO job = invocation.getArgument(0);
            job.setId(42L);
            return 1;
        });
        when(jobMapper.selectList(any(LambdaQueryWrapperX.class))).thenReturn(List.of(cleanupJob(42L)));

        ShopJobStartupScheduler scheduler = new ShopJobStartupScheduler();
        ReflectionTestUtils.setField(scheduler, "jobMapper", jobMapper);
        ReflectionTestUtils.setField(scheduler, "schedulerManager", schedulerManager);

        scheduler.run(new DefaultApplicationArguments());

        ArgumentCaptor<JobDO> jobCaptor = ArgumentCaptor.forClass(JobDO.class);
        verify(jobMapper, org.mockito.Mockito.times(6)).insert(jobCaptor.capture());
        Map<String, JobDO> insertedJobs = jobCaptor.getAllValues().stream()
                .collect(Collectors.toMap(JobDO::getHandlerName, job -> job));
        assertDefaultJob(insertedJobs.get("shopBackupCleanupJob"), "Shop 过期备份文件清理", "0 0 0 1 * ?");
        assertDefaultJob(insertedJobs.get("shopOperateLogCleanJob"), "Shop 操作日志清理", "0 10 0 1 * ?");
        assertDefaultJob(insertedJobs.get("shopLoginLogCleanJob"), "Shop 登录日志清理", "0 20 0 1 * ?");
        assertDefaultJob(insertedJobs.get("shopBackupRecordCleanJob"), "Shop 备份记录日志清理", "0 30 0 1 * ?");
        assertDefaultJob(insertedJobs.get("shopBackupDeleteRecordCleanJob"), "Shop 备份文件删除记录清理", "0 40 0 1 * ?");
        assertDefaultJob(insertedJobs.get("shopRestoreRecordCleanJob"), "Shop 恢复记录日志清理", "0 50 0 1 * ?");

        verify(schedulerManager).deleteJob("shopBackupCleanupJob");
        verify(schedulerManager).addJob(42L, "shopBackupCleanupJob", "", "0 0 0 1 * ?", 0, 0);
    }

    private void assertDefaultJob(JobDO insertedJob, String name, String cronExpression) {
        assertNotNull(insertedJob);
        assertEquals(name, insertedJob.getName());
        assertEquals(JobStatusEnum.NORMAL.getStatus(), insertedJob.getStatus());
        assertEquals(cronExpression, insertedJob.getCronExpression());
        assertEquals(0, insertedJob.getRetryCount());
        assertEquals(0, insertedJob.getRetryInterval());
        assertEquals(0, insertedJob.getMonitorTimeout());
    }

    private JobDO existingAutoBackupJob() {
        JobDO job = new JobDO();
        job.setId(41L);
        job.setName("Shop 数据定时备份");
        job.setStatus(JobStatusEnum.NORMAL.getStatus());
        job.setHandlerName("shopAutoBackupJob");
        job.setHandlerParam("");
        job.setCronExpression("0 0 0 * * ?");
        job.setRetryCount(0);
        job.setRetryInterval(0);
        job.setMonitorTimeout(0);
        return job;
    }

    private JobDO cleanupJob(Long id) {
        JobDO job = new JobDO();
        job.setId(id);
        job.setName("Shop 过期备份文件清理");
        job.setStatus(JobStatusEnum.NORMAL.getStatus());
        job.setHandlerName("shopBackupCleanupJob");
        job.setHandlerParam("");
        job.setCronExpression("0 0 0 1 * ?");
        job.setRetryCount(0);
        job.setRetryInterval(0);
        job.setMonitorTimeout(0);
        assertNotNull(job.getId());
        return job;
    }

    private JobDO existingJob(String handlerName) {
        JobDO job = new JobDO();
        job.setId(40L);
        job.setName(handlerName);
        job.setStatus(JobStatusEnum.NORMAL.getStatus());
        job.setHandlerName(handlerName);
        job.setHandlerParam("");
        job.setCronExpression("0 0 0 * * ?");
        job.setRetryCount(0);
        job.setRetryInterval(0);
        job.setMonitorTimeout(0);
        return job;
    }

}
