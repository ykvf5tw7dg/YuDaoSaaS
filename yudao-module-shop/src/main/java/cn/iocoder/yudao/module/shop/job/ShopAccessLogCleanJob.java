package cn.iocoder.yudao.module.shop.job;

import cn.iocoder.yudao.framework.quartz.core.handler.JobHandler;
import cn.iocoder.yudao.framework.tenant.core.aop.TenantIgnore;
import cn.iocoder.yudao.module.shop.dal.dataobject.setting.ShopSettingDO;
import cn.iocoder.yudao.module.shop.dal.mysql.setting.ShopSettingMapper;
import cn.iocoder.yudao.module.shop.framework.job.ShopJobParamUtils;
import jakarta.annotation.Resource;
import lombok.extern.slf4j.Slf4j;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;

/**
 * 只清理 Shop API 访问日志，不影响底座或其它业务模块日志。
 */
@Slf4j
@Component
public class ShopAccessLogCleanJob implements JobHandler {

    private static final String RETAIN_DAYS_KEY = "shop.api-log.retention-days";
    private static final int DEFAULT_RETAIN_DAY = 30;
    private static final int DELETE_LIMIT = 100;

    @Resource
    private JdbcTemplate jdbcTemplate;
    @Resource
    private ShopSettingMapper settingMapper;

    @Override
    @TenantIgnore
    public String execute(String param) {
        Integer paramRetainDays = ShopJobParamUtils.getPositiveInt(param, "retentionDays");
        int retainDays = paramRetainDays != null ? paramRetainDays : getRetainDays();
        LocalDateTime expireDate = LocalDateTime.now().minusDays(retainDays);
        int count = clean("infra_api_access_log", expireDate);
        log.info("[execute][清理 Shop API 访问日志数量 ({}) 条]", count);
        return String.format("清理 Shop API 访问日志数量 %s 条，保留天数 %s 天", count, retainDays);
    }

    private int clean(String tableName, LocalDateTime expireDate) {
        int count = 0;
        for (int i = 0; i < Short.MAX_VALUE; i++) {
            int deleteCount = jdbcTemplate.update("""
                    DELETE FROM %s
                     WHERE create_time < ?
                       AND request_url LIKE ?
                     LIMIT ?
                    """.formatted(tableName), expireDate, "%/shop/%", DELETE_LIMIT);
            count += deleteCount;
            if (deleteCount < DELETE_LIMIT) {
                break;
            }
        }
        return count;
    }

    private int getRetainDays() {
        ShopSettingDO setting = settingMapper.selectByKeyName(RETAIN_DAYS_KEY);
        if (setting == null || setting.getSettingValue() == null) {
            return DEFAULT_RETAIN_DAY;
        }
        try {
            return Math.max(1, Integer.parseInt(setting.getSettingValue()));
        } catch (NumberFormatException ex) {
            return DEFAULT_RETAIN_DAY;
        }
    }

}
