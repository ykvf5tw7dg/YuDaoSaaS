package cn.iocoder.yudao.module.shop.service.security;

import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;

class ShopBackupCryptoTest {

    @TempDir
    Path tempDir;

    private final ObjectMapper objectMapper = new ObjectMapper();

    @Test
    void encryptAndDecryptBackupSnapshot() throws Exception {
        ShopBackupServiceImpl.BackupSnapshot snapshot = new ShopBackupServiceImpl.BackupSnapshot();
        snapshot.setVersion("1.0");
        snapshot.setBackupTime("2026-06-09 09:00:00");
        ShopBackupServiceImpl.TableSnapshot table = new ShopBackupServiceImpl.TableSnapshot();
        table.setName("shop_product");
        table.setRows(List.of(Map.of("id", 1L, "name", "secret-product")));
        snapshot.setTables(List.of(table));
        Path backupPath = tempDir.resolve("shop-backup.shopbak");

        ShopBackupCrypto.encryptToFile(objectMapper, backupPath, snapshot, "db-password");

        String storedContent = Files.readString(backupPath);
        assertFalse(storedContent.contains("secret-product"));

        ShopBackupServiceImpl.BackupSnapshot restored = ShopBackupCrypto.decryptFromFile(
                objectMapper, backupPath, ShopBackupServiceImpl.BackupSnapshot.class, "db-password");
        assertEquals("secret-product", restored.getTables().get(0).getRows().get(0).get("name"));
        assertThrows(Exception.class, () -> ShopBackupCrypto.decryptFromFile(
                objectMapper, backupPath, ShopBackupServiceImpl.BackupSnapshot.class, "wrong-password"));
    }

}
