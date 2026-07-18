package cn.iocoder.yudao.module.report.job.goview;

import cn.iocoder.yudao.framework.quartz.core.handler.JobHandler;
import cn.iocoder.yudao.framework.tenant.core.aop.TenantIgnore;
import cn.iocoder.yudao.module.report.service.goview.recycle.GoViewRecycleService;
import jakarta.annotation.Resource;
import lombok.extern.slf4j.Slf4j;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;

/**
 * 每日清理保留期超过 7 天的 GoView 回收站数据，也支持在基础设施定时任务中手动配置。
 */
@Component
@Slf4j
public class GoViewRecycleCleanJob implements JobHandler {

    @Resource
    private GoViewRecycleService goViewRecycleService;

    @Scheduled(cron = "${yudao.report.go-view.recycle-clean-cron:0 15 2 * * ?}")
    @TenantIgnore
    public void scheduledClean() {
        clean();
    }

    @Override
    @TenantIgnore
    public String execute(String param) {
        return String.format("清理 GoView 回收站数据 %s 条", clean());
    }

    private int clean() {
        LocalDateTime expiredBefore = LocalDateTime.now().minusDays(GoViewRecycleService.RETENTION_DAYS);
        int count = goViewRecycleService.cleanExpired(expiredBefore);
        log.info("[clean][清理七天前 GoView 回收站数据 ({}) 条]", count);
        return count;
    }
}
