package cn.iocoder.yudao.module.shop.framework.job;

import cn.iocoder.yudao.framework.mybatis.core.query.LambdaQueryWrapperX;
import cn.iocoder.yudao.framework.quartz.core.scheduler.SchedulerManager;
import cn.iocoder.yudao.module.infra.dal.dataobject.job.JobDO;
import cn.iocoder.yudao.module.infra.dal.mysql.job.JobMapper;
import cn.iocoder.yudao.module.infra.enums.job.JobStatusEnum;
import jakarta.annotation.Resource;
import lombok.extern.slf4j.Slf4j;
import org.quartz.SchedulerException;
import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.ApplicationRunner;
import org.springframework.core.Ordered;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;
import org.springframework.util.StringUtils;

import java.util.List;
import java.util.Objects;

/**
 * Synchronizes only Shop-owned jobs into Quartz after Shop schema initialization.
 */
@Slf4j
@Component
@Order(Ordered.HIGHEST_PRECEDENCE + 100)
public class ShopJobStartupScheduler implements ApplicationRunner {

    private static final String SHOP_JOB_HANDLER_PREFIX = "shop";
    private static final List<DefaultShopJob> DEFAULT_SHOP_JOBS = List.of(
            new DefaultShopJob("Shop 数据定时备份", "shopAutoBackupJob", "", "0 0 2 * * ?"),
            new DefaultShopJob("Shop API 访问日志清理", "shopAccessLogCleanJob", "retentionDays=30", "0 30 3 * * ?"),
            new DefaultShopJob("Shop API 错误日志清理", "shopErrorLogCleanJob", "retentionDays=90", "0 45 3 * * ?"),
            new DefaultShopJob("Shop 过期备份文件清理", "shopBackupCleanupJob", "retentionMonths=2", "0 0 0 1 * ?"),
            new DefaultShopJob("Shop 操作日志清理", "shopOperateLogCleanJob", "retentionDays=180", "0 10 0 1 * ?"),
            new DefaultShopJob("Shop 登录日志清理", "shopLoginLogCleanJob", "retentionDays=180", "0 20 0 1 * ?"),
            new DefaultShopJob("Shop 备份记录日志清理", "shopBackupRecordCleanJob", "retentionMonths=12", "0 30 0 1 * ?"),
            new DefaultShopJob("Shop 备份文件删除记录清理", "shopBackupDeleteRecordCleanJob", "retentionMonths=12", "0 40 0 1 * ?"),
            new DefaultShopJob("Shop 恢复记录日志清理", "shopRestoreRecordCleanJob", "retentionMonths=12", "0 50 0 1 * ?")
    );

    @Resource
    private JobMapper jobMapper;
    @Resource
    private SchedulerManager schedulerManager;

    @Override
    public void run(ApplicationArguments args) {
        ensureDefaultShopJobs();
        List<JobDO> jobs = jobMapper.selectList(new LambdaQueryWrapperX<JobDO>()
                .likeRight(JobDO::getHandlerName, SHOP_JOB_HANDLER_PREFIX));
        for (JobDO job : jobs) {
            try {
                syncShopJob(job);
            } catch (SchedulerException ex) {
                log.error("[run][Shop job({}) sync to Quartz failed]", job.getHandlerName(), ex);
            }
        }
        log.info("[run][Shop jobs synced to Quartz, count({})]", jobs.size());
    }

    private void ensureDefaultShopJobs() {
        for (DefaultShopJob defaultJob : DEFAULT_SHOP_JOBS) {
            JobDO existingJob = jobMapper.selectByHandlerName(defaultJob.handlerName());
            if (existingJob != null) {
                fillMissingHandlerParam(existingJob, defaultJob);
                continue;
            }
            JobDO job = new JobDO();
            job.setName(defaultJob.name());
            job.setStatus(JobStatusEnum.NORMAL.getStatus());
            job.setHandlerName(defaultJob.handlerName());
            job.setHandlerParam(defaultJob.handlerParam());
            job.setCronExpression(defaultJob.cronExpression());
            job.setRetryCount(0);
            job.setRetryInterval(0);
            job.setMonitorTimeout(0);
            jobMapper.insert(job);
            log.info("[ensureDefaultShopJobs][insert missing Shop job({})]", defaultJob.handlerName());
        }
    }

    private void fillMissingHandlerParam(JobDO existingJob, DefaultShopJob defaultJob) {
        if (!StringUtils.hasText(defaultJob.handlerParam()) || StringUtils.hasText(existingJob.getHandlerParam())) {
            return;
        }
        JobDO updateObj = new JobDO();
        updateObj.setId(existingJob.getId());
        updateObj.setHandlerParam(defaultJob.handlerParam());
        jobMapper.updateById(updateObj);
        log.info("[fillMissingHandlerParam][Shop job({}) handler param initialized]", defaultJob.handlerName());
    }

    private void syncShopJob(JobDO job) throws SchedulerException {
        schedulerManager.deleteJob(job.getHandlerName());
        schedulerManager.addJob(job.getId(), job.getHandlerName(), job.getHandlerParam(), job.getCronExpression(),
                job.getRetryCount(), job.getRetryInterval());
        if (Objects.equals(job.getStatus(), JobStatusEnum.STOP.getStatus())) {
            schedulerManager.pauseJob(job.getHandlerName());
        }
    }

    private record DefaultShopJob(String name, String handlerName, String handlerParam, String cronExpression) {
    }

}
