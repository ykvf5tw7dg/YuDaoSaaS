package cn.iocoder.yudao.module.shop.framework.migration;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Objects;

/**
 * Shop 数据库迁移 Service 实现类。
 */
@Slf4j
@Service
@RequiredArgsConstructor
public class ShopSchemaMigrationServiceImpl {

    private final ShopMigrationScriptResolver scriptResolver;
    private final ShopDangerousSqlValidator dangerousSqlValidator;
    private final ShopSchemaMigrationRepository repository;
    private final ShopSchemaStructureValidator structureValidator;

    /**
     * 执行数据库迁移。
     *
     * @param sqlLocation SQL 目录
     * @param failOnDangerousSql 是否拦截危险 SQL
     */
    public void migrate(String sqlLocation, boolean failOnDangerousSql) {
        repository.ensureVersionTable();
        List<ShopMigrationScript> scripts = scriptResolver.resolveScripts(sqlLocation);
        if (scripts.isEmpty()) {
            return;
        }
        if (!repository.tryLock()) {
            throw new IllegalStateException("获取 Shop 数据库迁移锁失败");
        }
        try {
            for (ShopMigrationScript script : scripts) {
                migrateScript(script, failOnDangerousSql);
            }
            structureValidator.validate(scripts);
        } finally {
            repository.unlock();
        }
    }

    private void migrateScript(ShopMigrationScript script, boolean failOnDangerousSql) {
        ShopSchemaVersionRecord record = repository.getByVersion(script.getVersion());
        if (record != null) {
            validateExecutedRecord(script, record);
            return;
        }

        long startMillis = System.currentTimeMillis();
        repository.recordRunning(script);
        try {
            dangerousSqlValidator.validate(script.getContent(), failOnDangerousSql);
            repository.executeSql(script);
            repository.recordSuccess(script, System.currentTimeMillis() - startMillis);
        } catch (Exception ex) {
            repository.recordFailure(script, ex);
            throw ex;
        }
    }

    private void validateExecutedRecord(ShopMigrationScript script, ShopSchemaVersionRecord record) {
        if (Objects.equals(record.getStatus(), ShopSchemaMigrationStatus.FAILURE.getStatus())) {
            throw new IllegalStateException("Shop 数据库存在失败迁移版本：" + script.getVersion()
                    + "，原因：" + record.getErrorMessage());
        }
        if (Objects.equals(record.getStatus(), ShopSchemaMigrationStatus.RUNNING.getStatus())) {
            throw new IllegalStateException("Shop 数据库存在执行中的迁移版本：" + script.getVersion());
        }
        if (!Objects.equals(record.getChecksum(), script.getChecksum())) {
            throw new IllegalStateException("Shop 数据库版本 " + script.getVersion()
                    + " 的 checksum 与当前脚本不一致：" + script.getScriptName());
        }
    }

}
