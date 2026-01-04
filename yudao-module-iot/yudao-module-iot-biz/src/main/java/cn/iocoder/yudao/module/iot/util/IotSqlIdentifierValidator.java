package cn.iocoder.yudao.module.iot.util;

import cn.hutool.core.util.StrUtil;

import java.util.Set;
import java.util.regex.Pattern;

/**
 * IoT SQL 标识符验证工具类
 * <p>
 * 用于验证和转义 SQL 标识符（表名、列名），防止 SQL 注入攻击
 *
 * @author 芋道源码
 */
public class IotSqlIdentifierValidator {

    /**
     * SQL 标识符的正则表达式
     * <p>
     * 规则：以字母或下划线开头，后续可包含字母、数字、下划线
     */
    private static final Pattern IDENTIFIER_PATTERN = Pattern.compile("^[a-zA-Z_][a-zA-Z0-9_]*$");

    /**
     * SQL 标识符最大长度（MySQL 限制）
     */
    private static final int MAX_IDENTIFIER_LENGTH = 64;

    /**
     * SQL 保留关键字集合（常见的危险关键字）
     */
    private static final Set<String> RESERVED_KEYWORDS = Set.of(
            // DDL 语句
            "CREATE", "DROP", "ALTER", "TRUNCATE", "RENAME",
            // DML 语句
            "SELECT", "INSERT", "UPDATE", "DELETE", "MERGE",
            // DCL 语句
            "GRANT", "REVOKE",
            // TCL 语句
            "COMMIT", "ROLLBACK", "SAVEPOINT",
            // 其他危险关键字
            "EXEC", "EXECUTE", "UNION", "JOIN", "WHERE", "HAVING",
            "ORDER", "GROUP", "LIMIT", "OFFSET", "INTO", "FROM",
            "SET", "VALUES", "TABLE", "DATABASE", "SCHEMA", "INDEX",
            "VIEW", "PROCEDURE", "FUNCTION", "TRIGGER", "EVENT"
    );

    /**
     * 验证表名是否合法
     *
     * @param tableName 表名
     * @throws IllegalArgumentException 如果表名不合法
     */
    public static void validateTableName(String tableName) {
        validateIdentifier(tableName, "表名");
    }

    /**
     * 验证列名是否合法
     *
     * @param columnName 列名
     * @throws IllegalArgumentException 如果列名不合法
     */
    public static void validateColumnName(String columnName) {
        validateIdentifier(columnName, "列名");
    }

    /**
     * 验证 SQL 标识符是否合法
     *
     * @param identifier 标识符
     * @param type       标识符类型（用于错误提示）
     * @throws IllegalArgumentException 如果标识符不合法
     */
    private static void validateIdentifier(String identifier, String type) {
        // 1. 检查是否为空
        if (StrUtil.isBlank(identifier)) {
            throw new IllegalArgumentException(type + "不能为空");
        }

        // 2. 检查长度
        if (identifier.length() > MAX_IDENTIFIER_LENGTH) {
            throw new IllegalArgumentException(
                    String.format("%s长度不能超过 %d 个字符，当前长度：%d",
                            type, MAX_IDENTIFIER_LENGTH, identifier.length()));
        }

        // 3. 检查格式（正则表达式）
        if (!IDENTIFIER_PATTERN.matcher(identifier).matches()) {
            throw new IllegalArgumentException(
                    String.format("%s格式不合法：%s。必须以字母或下划线开头，只能包含字母、数字、下划线",
                            type, identifier));
        }

        // 4. 检查是否为 SQL 保留关键字
        if (RESERVED_KEYWORDS.contains(identifier.toUpperCase())) {
            throw new IllegalArgumentException(
                    String.format("%s不能使用 SQL 保留关键字：%s", type, identifier));
        }
    }

    /**
     * 检查标识符是否合法（不抛出异常）
     *
     * @param identifier 标识符
     * @return true 合法，false 不合法
     */
    public static boolean isValidIdentifier(String identifier) {
        if (StrUtil.isBlank(identifier) || identifier.length() > MAX_IDENTIFIER_LENGTH) {
            return false;
        }
        if (!IDENTIFIER_PATTERN.matcher(identifier).matches()) {
            return false;
        }
        return !RESERVED_KEYWORDS.contains(identifier.toUpperCase());
    }

    /**
     * 转义 SQL 标识符（使用反引号）
     * <p>
     * 注意：此方法假设标识符已经通过验证，不包含恶意字符
     *
     * @param identifier 标识符
     * @return 转义后的标识符
     */
    public static String escapeIdentifier(String identifier) {
        // 使用反引号包裹标识符，并转义内部的反引号
        return "`" + identifier.replace("`", "``") + "`";
    }

    /**
     * 验证标识符是否在白名单中
     *
     * @param identifier 标识符
     * @param whitelist  白名单集合
     * @param type       标识符类型（用于错误提示）
     * @throws IllegalArgumentException 如果标识符不在白名单中
     */
    public static void validateWhitelist(String identifier, Set<String> whitelist, String type) {
        if (whitelist != null && !whitelist.isEmpty() && !whitelist.contains(identifier)) {
            throw new IllegalArgumentException(
                    String.format("%s '%s' 不在允许的白名单中", type, identifier));
        }
    }

}
