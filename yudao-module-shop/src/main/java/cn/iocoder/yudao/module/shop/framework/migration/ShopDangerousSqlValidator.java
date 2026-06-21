package cn.iocoder.yudao.module.shop.framework.migration;

import java.util.Locale;

import org.springframework.stereotype.Component;

/**
 * Shop 自动迁移危险 SQL 校验器。
 */
@Component
public class ShopDangerousSqlValidator {

    /**
     * 校验自动迁移 SQL 是否包含高风险语句。
     *
     * @param sql                  SQL 内容
     * @param failOnDangerousSql   是否发现危险 SQL 后直接失败
     */
    public void validate(String sql, boolean failOnDangerousSql) {
        if (!failOnDangerousSql || sql == null) {
            return;
        }
        for (String statement : sql.split(";")) {
            validateStatement(statement);
        }
    }

    private void validateStatement(String rawStatement) {
        String statement = normalize(rawStatement);
        if (statement.isEmpty()) {
            return;
        }
        if (statement.startsWith("DROP TABLE") || statement.startsWith("DROP DATABASE")) {
            throw new IllegalStateException("Shop 自动迁移禁止执行 DROP 语句：" + rawStatement.trim());
        }
        if (statement.startsWith("TRUNCATE TABLE")) {
            throw new IllegalStateException("Shop 自动迁移禁止执行 TRUNCATE 语句：" + rawStatement.trim());
        }
        if (statement.startsWith("ALTER TABLE") && statement.contains(" DROP ")) {
            throw new IllegalStateException("Shop 自动迁移禁止自动删除字段或索引：" + rawStatement.trim());
        }
        if (statement.startsWith("DELETE FROM") && !containsWhere(statement)) {
            throw new IllegalStateException("Shop 自动迁移禁止无 WHERE 的 DELETE：" + rawStatement.trim());
        }
        if (statement.startsWith("UPDATE ") && !containsWhere(statement)) {
            throw new IllegalStateException("Shop 自动迁移禁止无 WHERE 的 UPDATE：" + rawStatement.trim());
        }
    }

    private String normalize(String statement) {
        return statement.replaceAll("(?m)--.*$", "")
                .replaceAll("\\s+", " ")
                .trim()
                .toUpperCase(Locale.ROOT);
    }

    private boolean containsWhere(String statement) {
        return statement.matches(".*\\sWHERE\\s.+");
    }

}
