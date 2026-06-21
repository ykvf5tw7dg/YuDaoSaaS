package cn.iocoder.yudao.module.shop.job;

import cn.iocoder.yudao.framework.quartz.core.handler.JobHandler;
import cn.iocoder.yudao.framework.tenant.core.aop.TenantIgnore;
import cn.iocoder.yudao.module.shop.framework.job.ShopJobParamUtils;
import cn.iocoder.yudao.module.shop.service.security.ShopBackupService;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Component;

/**
 * Shop 过期备份文件清理任务。
 */
@Component
public class ShopBackupCleanupJob implements JobHandler {

    @Resource
    private ShopBackupService backupService;

    @Override
    @TenantIgnore
    public String execute(String param) {
        Integer retentionMonths = ShopJobParamUtils.getPositiveInt(param, "retentionMonths");
        int deleteCount = backupService.cleanupExpiredBackupFiles(retentionMonths);
        return "Shop 过期备份文件清理完成，删除文件数：" + deleteCount;
    }

}
