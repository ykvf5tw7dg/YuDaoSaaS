package cn.iocoder.yudao.module.shop.framework.migration;

import lombok.RequiredArgsConstructor;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/**
 * Shop 数据库结构校验器。
 */
@Component
@RequiredArgsConstructor
public class ShopSchemaStructureValidator {

    private static final Pattern CREATE_TABLE_PATTERN = Pattern.compile(
            "(?is)CREATE\\s+TABLE\\s+IF\\s+NOT\\s+EXISTS\\s+`([^`]+)`\\s*\\((.*?)\\)\\s*ENGINE");
    private static final Pattern COLUMN_PATTERN = Pattern.compile("(?m)^\\s*`([^`]+)`\\s+");
    private static final Pattern ADD_COLUMN_PATTERN = Pattern.compile(
            "(?is)ALTER\\s+TABLE\\s+`([^`]+)`\\s+ADD\\s+(?:COLUMN\\s+)?`([^`]+)`");

    private final JdbcTemplate jdbcTemplate;

    public void validate(List<ShopMigrationScript> scripts) {
        Map<String, Set<String>> expectedStructure = parseExpectedStructure(scripts);
        if (expectedStructure.isEmpty()) {
            return;
        }
        validateTables(expectedStructure.keySet());
        for (Map.Entry<String, Set<String>> entry : expectedStructure.entrySet()) {
            validateColumns(entry.getKey(), entry.getValue());
        }
    }

    private Map<String, Set<String>> parseExpectedStructure(List<ShopMigrationScript> scripts) {
        Map<String, Set<String>> result = new LinkedHashMap<>();
        for (ShopMigrationScript script : scripts) {
            parseCreateTables(script.getContent(), result);
            parseAddColumns(script.getContent(), result);
        }
        return result;
    }

    private void parseCreateTables(String sql, Map<String, Set<String>> result) {
        Matcher tableMatcher = CREATE_TABLE_PATTERN.matcher(sql);
        while (tableMatcher.find()) {
            String tableName = tableMatcher.group(1);
            if (!isShopTable(tableName)) {
                continue;
            }
            Set<String> columns = result.computeIfAbsent(tableName, key -> new LinkedHashSet<>());
            Matcher columnMatcher = COLUMN_PATTERN.matcher(tableMatcher.group(2));
            while (columnMatcher.find()) {
                columns.add(columnMatcher.group(1));
            }
        }
    }

    private void parseAddColumns(String sql, Map<String, Set<String>> result) {
        Matcher matcher = ADD_COLUMN_PATTERN.matcher(sql);
        while (matcher.find()) {
            String tableName = matcher.group(1);
            if (!isShopTable(tableName)) {
                continue;
            }
            result.computeIfAbsent(tableName, key -> new LinkedHashSet<>()).add(matcher.group(2));
        }
    }

    private boolean isShopTable(String tableName) {
        return tableName != null && tableName.toLowerCase(Locale.ROOT).startsWith("shop_");
    }

    private void validateTables(Set<String> expectedTables) {
        List<String> actualTables = jdbcTemplate.queryForList("""
                SELECT table_name
                FROM information_schema.tables
                WHERE table_schema = DATABASE()
                  AND table_name LIKE 'shop\\_%'
                """, String.class);
        Set<String> actualTableSet = new LinkedHashSet<>(actualTables);
        List<String> missingTables = expectedTables.stream()
                .filter(table -> !actualTableSet.contains(table))
                .toList();
        if (!missingTables.isEmpty()) {
            throw new IllegalStateException("Shop 数据库结构和版本记录不一致，缺少表：" + String.join(", ", missingTables));
        }
    }

    private void validateColumns(String tableName, Set<String> expectedColumns) {
        if (expectedColumns.isEmpty()) {
            return;
        }
        List<String> actualColumns = jdbcTemplate.queryForList("""
                SELECT column_name
                FROM information_schema.columns
                WHERE table_schema = DATABASE()
                  AND table_name = ?
                """, String.class, tableName);
        Set<String> actualColumnSet = new LinkedHashSet<>(actualColumns);
        List<String> missingColumns = new ArrayList<>();
        for (String expectedColumn : expectedColumns) {
            if (!actualColumnSet.contains(expectedColumn)) {
                missingColumns.add(expectedColumn);
            }
        }
        if (!missingColumns.isEmpty()) {
            throw new IllegalStateException("Shop 数据库结构和版本记录不一致，表 " + tableName
                    + " 缺少字段：" + String.join(", ", missingColumns));
        }
    }

}
