package cn.iocoder.yudao.module.shop.job;

import cn.iocoder.yudao.framework.quartz.core.handler.JobHandler;
import cn.iocoder.yudao.framework.tenant.core.aop.TenantIgnore;
import cn.iocoder.yudao.module.shop.framework.job.ShopJobParamUtils;
import cn.iocoder.yudao.module.shop.service.system.ShopLogCleanupService;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Component;

/**
 * Shop 备份文件删除日志清理任务。
 */
@Component
public class ShopBackupDeleteRecordCleanJob implements JobHandler {

    @Resource
    private ShopLogCleanupService cleanupService;

    @Override
    @TenantIgnore
    public String execute(String param) {
        int count = cleanupService.cleanBackupDeleteRecords(ShopJobParamUtils.getPositiveInt(param, "retentionMonths"));
        return "Shop 备份文件删除日志清理完成，删除记录数：" + count;
    }

}
