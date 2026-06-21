package cn.iocoder.yudao.module.shop.job;

import cn.iocoder.yudao.framework.quartz.core.handler.JobHandler;
import cn.iocoder.yudao.framework.tenant.core.aop.TenantIgnore;
import cn.iocoder.yudao.module.shop.dal.dataobject.setting.ShopSettingDO;
import cn.iocoder.yudao.module.shop.dal.mysql.setting.ShopSettingMapper;
import cn.iocoder.yudao.module.shop.service.security.ShopBackupService;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Component;

/**
 * Shop 定时自动备份任务。
 */
@Component
public class ShopAutoBackupJob implements JobHandler {

    private static final String DEFAULT_REMARK = "定时自动备份";
    private static final String AUTO_BACKUP_ENABLED_KEY = "shop.backup.auto-enabled";

    @Resource
    private ShopBackupService backupService;
    @Resource
    private ShopSettingMapper settingMapper;

    @Override
    @TenantIgnore
    public String execute(String param) {
        if (!isAutoBackupEnabled()) {
            return "Shop 数据定时备份已关闭，本次未执行";
        }
        Long backupId = backupService.createAutoBackup(DEFAULT_REMARK);
        return "定时自动备份成功，备份记录编号：" + backupId;
    }

    private boolean isAutoBackupEnabled() {
        ShopSettingDO setting = settingMapper.selectByKeyName(AUTO_BACKUP_ENABLED_KEY);
        return setting == null || !"false".equalsIgnoreCase(setting.getSettingValue());
    }

}
