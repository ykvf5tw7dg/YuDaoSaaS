package cn.iocoder.yudao.module.shop.framework.migration;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.*;

class ShopSchemaMigrationServiceImplTest {

    @TempDir
    private Path tempDir;

    @Test
    void migrate_executesNewScriptsInVersionOrder() throws Exception {
        writeSql("V1.0.1__add_product.sql", "CREATE TABLE IF NOT EXISTS shop_product_picture (id bigint);");
        writeSql("V1.0.0__init_shop_schema.sql", "CREATE TABLE IF NOT EXISTS shop_product (id bigint);");
        FakeRepository repository = new FakeRepository();
        ShopSchemaMigrationServiceImpl service = buildService(repository);

        service.migrate(tempDir.toString(), true);

        assertEquals(List.of("V1.0.0__init_shop_schema.sql", "V1.0.1__add_product.sql"), repository.executedScripts);
        assertEquals(ShopSchemaMigrationStatus.SUCCESS.getStatus(),
                repository.records.get("1.0.0").getStatus());
        assertEquals(ShopSchemaMigrationStatus.SUCCESS.getStatus(),
                repository.records.get("1.0.1").getStatus());
    }

    @Test
    void migrate_skipsAlreadySuccessfulScriptWithSameChecksum() throws Exception {
        writeSql("V1.0.0__init_shop_schema.sql", "CREATE TABLE IF NOT EXISTS shop_product (id bigint);");
        ShopMigrationScript script = new ShopMigrationScriptResolver().resolveScripts(tempDir.toString()).get(0);
        FakeRepository repository = new FakeRepository();
        repository.records.put("1.0.0", ShopSchemaVersionRecord.success(script));
        ShopSchemaMigrationServiceImpl service = buildService(repository);

        service.migrate(tempDir.toString(), true);

        assertTrue(repository.executedScripts.isEmpty());
    }

    @Test
    void migrate_rejectsChecksumMismatch() throws Exception {
        writeSql("V1.0.0__init_shop_schema.sql", "CREATE TABLE IF NOT EXISTS shop_product (id bigint);");
        FakeRepository repository = new FakeRepository();
        repository.records.put("1.0.0", new ShopSchemaVersionRecord("1.0.0",
                "V1.0.0__init_shop_schema.sql", "old-checksum",
                ShopSchemaMigrationStatus.SUCCESS.getStatus(), null));
        ShopSchemaMigrationServiceImpl service = buildService(repository);

        IllegalStateException exception = assertThrows(IllegalStateException.class,
                () -> service.migrate(tempDir.toString(), true));

        assertTrue(exception.getMessage().contains("checksum"));
        assertTrue(repository.executedScripts.isEmpty());
    }

    @Test
    void migrate_recordsFailureWhenSqlIsDangerous() throws Exception {
        writeSql("V1.0.0__init_shop_schema.sql", "DROP TABLE shop_product;");
        FakeRepository repository = new FakeRepository();
        ShopSchemaMigrationServiceImpl service = buildService(repository);

        assertThrows(IllegalStateException.class, () -> service.migrate(tempDir.toString(), true));

        assertTrue(repository.executedScripts.isEmpty());
        assertEquals(ShopSchemaMigrationStatus.FAILURE.getStatus(),
                repository.records.get("1.0.0").getStatus());
        assertTrue(repository.records.get("1.0.0").getErrorMessage().contains("DROP"));
    }

    private ShopSchemaMigrationServiceImpl buildService(FakeRepository repository) {
        return new ShopSchemaMigrationServiceImpl(new ShopMigrationScriptResolver(),
                new ShopDangerousSqlValidator(), repository, new NoopStructureValidator());
    }

    private void writeSql(String fileName, String content) throws Exception {
        Files.writeString(tempDir.resolve(fileName), content, StandardCharsets.UTF_8);
    }

    private static class NoopStructureValidator extends ShopSchemaStructureValidator {

        NoopStructureValidator() {
            super(null);
        }

        @Override
        public void validate(List<ShopMigrationScript> scripts) {
        }

    }

    private static class FakeRepository implements ShopSchemaMigrationRepository {

        private final Map<String, ShopSchemaVersionRecord> records = new LinkedHashMap<>();
        private final List<String> executedScripts = new ArrayList<>();

        @Override
        public void ensureVersionTable() {
        }

        @Override
        public ShopSchemaVersionRecord getByVersion(String version) {
            return records.get(version);
        }

        @Override
        public boolean tryLock() {
            return true;
        }

        @Override
        public void unlock() {
        }

        @Override
        public void recordRunning(ShopMigrationScript script) {
            records.put(script.getVersion(), new ShopSchemaVersionRecord(script.getVersion(), script.getScriptName(),
                    script.getChecksum(), ShopSchemaMigrationStatus.RUNNING.getStatus(), null));
        }

        @Override
        public void executeSql(ShopMigrationScript script) {
            executedScripts.add(script.getScriptName());
        }

        @Override
        public void recordSuccess(ShopMigrationScript script, long executionMillis) {
            records.put(script.getVersion(), ShopSchemaVersionRecord.success(script));
        }

        @Override
        public void recordFailure(ShopMigrationScript script, Exception exception) {
            records.put(script.getVersion(), new ShopSchemaVersionRecord(script.getVersion(), script.getScriptName(),
                    script.getChecksum(), ShopSchemaMigrationStatus.FAILURE.getStatus(), exception.getMessage()));
        }

    }

}
