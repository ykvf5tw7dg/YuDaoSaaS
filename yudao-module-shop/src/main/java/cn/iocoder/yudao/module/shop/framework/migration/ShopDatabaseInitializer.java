package cn.iocoder.yudao.module.shop.framework.migration;

import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.ApplicationRunner;
import org.springframework.core.Ordered;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;

/**
 * Shop 模块数据库启动自检初始化器。
 */
@Slf4j
@Component
@Order(Ordered.HIGHEST_PRECEDENCE)
public class ShopDatabaseInitializer implements ApplicationRunner {

    private final ShopSchemaMigrationServiceImpl migrationService;

    @Value("${shop.database.auto-init.enabled:true}")
    private boolean enabled;
    @Value("${shop.database.auto-init.sql-location:classpath:db/shop/mysql}")
    private String sqlLocation;
    @Value("${shop.database.auto-init.fail-on-dangerous-sql:true}")
    private boolean failOnDangerousSql;

    public ShopDatabaseInitializer(ShopSchemaMigrationServiceImpl migrationService) {
        this.migrationService = migrationService;
    }

    @Override
    public void run(ApplicationArguments args) {
        if (!enabled) {
            log.info("[run][Shop 数据库自动初始化已关闭]");
            return;
        }
        migrationService.migrate(sqlLocation, failOnDangerousSql);
    }

}
