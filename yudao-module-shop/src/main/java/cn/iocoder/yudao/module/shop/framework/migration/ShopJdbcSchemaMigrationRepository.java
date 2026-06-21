package cn.iocoder.yudao.module.shop.framework.migration;

import org.springframework.core.io.ByteArrayResource;
import org.springframework.core.io.support.EncodedResource;
import org.springframework.jdbc.core.ConnectionCallback;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.jdbc.datasource.init.ScriptUtils;
import org.springframework.stereotype.Repository;

import java.nio.charset.StandardCharsets;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;

/**
 * Shop 数据库迁移 JDBC 仓储。
 */
@Repository
public class ShopJdbcSchemaMigrationRepository implements ShopSchemaMigrationRepository {

    private static final String LOCK_NAME = "shop_schema_migration";

    private final JdbcTemplate jdbcTemplate;

    public ShopJdbcSchemaMigrationRepository(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    @Override
    public void ensureVersionTable() {
        Integer versionTableCount = jdbcTemplate.queryForObject("""
                SELECT COUNT(*)
                FROM information_schema.tables
                WHERE table_schema = DATABASE()
                  AND table_name = 'shop_schema_version'
                """, Integer.class);
        Integer shopTableCount = jdbcTemplate.queryForObject("""
                SELECT COUNT(*)
                FROM information_schema.tables
                WHERE table_schema = DATABASE()
                  AND table_name LIKE 'shop_%'
                """, Integer.class);
        if (versionTableCount != null && versionTableCount == 0
                && shopTableCount != null && shopTableCount > 0) {
            throw new IllegalStateException("数据库已存在 Shop 表但没有 shop_schema_version，禁止自动初始化");
        }
        jdbcTemplate.execute("""
                CREATE TABLE IF NOT EXISTS shop_schema_version (
                  id bigint NOT NULL AUTO_INCREMENT COMMENT '版本记录编号',
                  version varchar(50) NOT NULL COMMENT '数据库版本号',
                  script_name varchar(200) NOT NULL COMMENT 'SQL脚本名称',
                  checksum varchar(64) NOT NULL COMMENT 'SQL脚本校验和',
                  status tinyint NOT NULL COMMENT '执行状态：10执行中 20成功 30失败',
                  executed_time datetime NOT NULL COMMENT '执行时间',
                  execution_millis bigint DEFAULT NULL COMMENT '执行耗时，毫秒',
                  error_message varchar(2000) DEFAULT NULL COMMENT '失败原因',
                  creator varchar(64) DEFAULT NULL COMMENT '创建者',
                  create_time datetime NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
                  updater varchar(64) DEFAULT NULL COMMENT '更新者',
                  update_time datetime NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
                  deleted bit NOT NULL DEFAULT b'0' COMMENT '是否删除',
                  PRIMARY KEY (id),
                  UNIQUE KEY uk_version (version),
                  UNIQUE KEY uk_script_name (script_name)
                ) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='Shop数据库版本表'
                """);
    }

    @Override
    public ShopSchemaVersionRecord getByVersion(String version) {
        List<ShopSchemaVersionRecord> records = jdbcTemplate.query("""
                        SELECT version, script_name, checksum, status, error_message
                        FROM shop_schema_version
                        WHERE version = ? AND deleted = b'0'
                        """,
                new ShopSchemaVersionRecordRowMapper(), version);
        return records.isEmpty() ? null : records.get(0);
    }

    @Override
    public boolean tryLock() {
        Integer result = jdbcTemplate.queryForObject("SELECT GET_LOCK(?, 30)", Integer.class, LOCK_NAME);
        return result != null && result == 1;
    }

    @Override
    public void unlock() {
        jdbcTemplate.queryForObject("SELECT RELEASE_LOCK(?)", Integer.class, LOCK_NAME);
    }

    @Override
    public void recordRunning(ShopMigrationScript script) {
        jdbcTemplate.update("""
                        INSERT INTO shop_schema_version(version, script_name, checksum, status, executed_time,
                            execution_millis, error_message, creator, create_time, updater, update_time, deleted)
                        VALUES (?, ?, ?, ?, NOW(), NULL, NULL, 'system', NOW(), 'system', NOW(), b'0')
                        ON DUPLICATE KEY UPDATE
                            script_name = VALUES(script_name),
                            checksum = VALUES(checksum),
                            status = VALUES(status),
                            executed_time = VALUES(executed_time),
                            execution_millis = NULL,
                            error_message = NULL,
                            updater = 'system',
                            update_time = NOW(),
                            deleted = b'0'
                        """,
                script.getVersion(), script.getScriptName(), script.getChecksum(),
                ShopSchemaMigrationStatus.RUNNING.getStatus());
    }

    @Override
    public void executeSql(ShopMigrationScript script) {
        jdbcTemplate.execute((ConnectionCallback<Void>) connection -> {
            ScriptUtils.executeSqlScript(connection, new EncodedResource(
                    new ByteArrayResource(script.getContent().getBytes(StandardCharsets.UTF_8)),
                    StandardCharsets.UTF_8));
            return null;
        });
    }

    @Override
    public void recordSuccess(ShopMigrationScript script, long executionMillis) {
        jdbcTemplate.update("""
                        UPDATE shop_schema_version
                        SET status = ?, execution_millis = ?, error_message = NULL,
                            updater = 'system', update_time = NOW()
                        WHERE version = ?
                        """,
                ShopSchemaMigrationStatus.SUCCESS.getStatus(), executionMillis, script.getVersion());
    }

    @Override
    public void recordFailure(ShopMigrationScript script, Exception exception) {
        jdbcTemplate.update("""
                        UPDATE shop_schema_version
                        SET status = ?, execution_millis = NULL, error_message = ?,
                            updater = 'system', update_time = NOW()
                        WHERE version = ?
                        """,
                ShopSchemaMigrationStatus.FAILURE.getStatus(), limitErrorMessage(exception), script.getVersion());
    }

    private String limitErrorMessage(Exception exception) {
        String message = exception.getMessage();
        if (message == null) {
            return exception.getClass().getName();
        }
        return message.length() <= 2000 ? message : message.substring(0, 2000);
    }

    private static class ShopSchemaVersionRecordRowMapper implements RowMapper<ShopSchemaVersionRecord> {

        @Override
        public ShopSchemaVersionRecord mapRow(ResultSet rs, int rowNum) throws SQLException {
            return new ShopSchemaVersionRecord(rs.getString("version"), rs.getString("script_name"),
                    rs.getString("checksum"), rs.getInt("status"), rs.getString("error_message"));
        }

    }

}
