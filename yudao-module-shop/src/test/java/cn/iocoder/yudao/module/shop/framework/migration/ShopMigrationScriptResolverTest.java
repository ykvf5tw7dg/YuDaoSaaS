package cn.iocoder.yudao.module.shop.framework.migration;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class ShopMigrationScriptResolverTest {

    @TempDir
    private Path tempDir;

    @Test
    void resolveScripts_sortsByVersionAndCalculatesChecksum() throws Exception {
        Files.writeString(tempDir.resolve("V1.0.1__add_product.sql"),
                "ALTER TABLE shop_product ADD COLUMN test_col varchar(64);", StandardCharsets.UTF_8);
        Files.writeString(tempDir.resolve("V1.0.0__init_shop_schema.sql"),
                "CREATE TABLE IF NOT EXISTS shop_product (id bigint);", StandardCharsets.UTF_8);
        Files.writeString(tempDir.resolve("README.md"), "ignored", StandardCharsets.UTF_8);

        List<ShopMigrationScript> scripts = new ShopMigrationScriptResolver().resolveScripts(tempDir.toString());

        assertEquals(2, scripts.size());
        assertEquals("1.0.0", scripts.get(0).getVersion());
        assertEquals("V1.0.0__init_shop_schema.sql", scripts.get(0).getScriptName());
        assertEquals(64, scripts.get(0).getChecksum().length());
        assertEquals("1.0.1", scripts.get(1).getVersion());
    }

    @Test
    void resolveScripts_rejectsDuplicateVersion() throws Exception {
        Files.writeString(tempDir.resolve("V1.0.0__init_shop_schema.sql"),
                "CREATE TABLE IF NOT EXISTS shop_product (id bigint);", StandardCharsets.UTF_8);
        Files.writeString(tempDir.resolve("V1.0.0__duplicate.sql"),
                "CREATE TABLE IF NOT EXISTS shop_member (id bigint);", StandardCharsets.UTF_8);

        IllegalStateException exception = assertThrows(IllegalStateException.class,
                () -> new ShopMigrationScriptResolver().resolveScripts(tempDir.toString()));

        assertTrue(exception.getMessage().contains("重复"));
        assertTrue(exception.getMessage().contains("1.0.0"));
    }

    @Test
    void validateSql_rejectsDangerousStatements() {
        ShopDangerousSqlValidator validator = new ShopDangerousSqlValidator();

        assertThrows(IllegalStateException.class, () -> validator.validate("DROP TABLE shop_product;", true));
        assertThrows(IllegalStateException.class, () -> validator.validate("TRUNCATE TABLE shop_product;", true));
        assertThrows(IllegalStateException.class, () -> validator.validate("DELETE FROM shop_product;", true));
        assertThrows(IllegalStateException.class, () -> validator.validate("UPDATE shop_product SET name = 'x';", true));
    }

    @Test
    void validateSql_allowsSafeIncrementalStatements() {
        ShopDangerousSqlValidator validator = new ShopDangerousSqlValidator();

        validator.validate("CREATE TABLE IF NOT EXISTS shop_product (id bigint);", true);
        validator.validate("ALTER TABLE shop_product ADD COLUMN remark varchar(500);", true);
        validator.validate("UPDATE shop_product SET remark = 'x' WHERE id = 1;", true);
        validator.validate("DELETE FROM shop_product WHERE id = 1;", true);
    }

    @Test
    void resolveScripts_moduleInitialScriptPassesDangerousSqlValidation() throws Exception {
        List<ShopMigrationScript> scripts = new ShopMigrationScriptResolver()
                .resolveScripts(resolveModuleShopSqlDirectory().toString());

        assertFalse(scripts.isEmpty());
        ShopMigrationScript initScript = scripts.stream()
                .filter(script -> script.getScriptName().equals("V1.0.0__init_shop_schema.sql"))
                .findFirst()
                .orElseThrow();
        new ShopDangerousSqlValidator().validate(initScript.getContent(), true);
        assertTrue(initScript.getContent().contains("shop_member_point_record"));
        assertTrue(initScript.getContent().contains("rule_snapshot"));
        assertFalse(initScript.getContent().contains("CREATE TABLE IF NOT EXISTS `shop_schema_version`"));
    }

    private Path resolveModuleShopSqlDirectory() {
        Path current = Path.of(System.getProperty("user.dir")).toAbsolutePath();
        while (current != null) {
            Path candidate = current.resolve("yudao-module-shop/src/main/resources/db/shop/mysql");
            if (Files.exists(candidate.resolve("V1.0.0__init_shop_schema.sql"))) {
                return candidate;
            }
            current = current.getParent();
        }
        throw new IllegalStateException("找不到 Shop module resources 初始化 SQL 目录：yudao-module-shop/src/main/resources/db/shop/mysql");
    }

}
