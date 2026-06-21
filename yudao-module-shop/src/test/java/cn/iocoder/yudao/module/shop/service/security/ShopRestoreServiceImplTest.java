package cn.iocoder.yudao.module.shop.service.security;

import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.security.core.service.SecurityFrameworkService;
import cn.iocoder.yudao.framework.tenant.core.context.TenantContextHolder;
import cn.iocoder.yudao.module.shop.controller.admin.security.vo.ShopRestoreCreateReqVO;
import cn.iocoder.yudao.module.shop.controller.admin.security.vo.ShopRestoreCreateRespVO;
import cn.iocoder.yudao.module.shop.controller.admin.security.vo.ShopRestorePageReqVO;
import cn.iocoder.yudao.module.shop.dal.dataobject.security.ShopBackupRecordDO;
import cn.iocoder.yudao.module.shop.dal.dataobject.security.ShopRestoreRecordDO;
import cn.iocoder.yudao.module.shop.dal.mysql.security.ShopRestoreRecordMapper;
import cn.iocoder.yudao.module.shop.enums.security.ShopSecurityTaskStatusEnum;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;
import org.mockito.ArgumentCaptor;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.test.util.ReflectionTestUtils;

import java.nio.file.Path;
import java.time.LocalDateTime;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.ArgumentMatchers.argThat;
import static org.mockito.ArgumentMatchers.contains;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.ArgumentMatchers.startsWith;
import static org.mockito.Mockito.atLeastOnce;
import static org.mockito.Mockito.doThrow;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

class ShopRestoreServiceImplTest {

    @TempDir
    Path tempDir;

    @AfterEach
    void clearTenantContext() {
        TenantContextHolder.clear();
    }

    @Test
    void getRestorePage_usesCurrentTenantVisibleScope() {
        TenantContextHolder.setTenantId(7L);
        ShopRestoreRecordMapper restoreRecordMapper = mock(ShopRestoreRecordMapper.class);
        ShopRestorePageReqVO reqVO = new ShopRestorePageReqVO();
        reqVO.setPageNo(1);
        reqVO.setPageSize(10);
        when(restoreRecordMapper.selectVisiblePage(reqVO, 7L)).thenReturn(new PageResult<>(List.of(), 0L));

        ShopRestoreServiceImpl restoreService = new ShopRestoreServiceImpl();
        ReflectionTestUtils.setField(restoreService, "restoreRecordMapper", restoreRecordMapper);

        PageResult<ShopRestoreRecordDO> page = restoreService.getRestorePage(reqVO);

        assertEquals(0L, page.getTotal());
        verify(restoreRecordMapper).selectVisiblePage(reqVO, 7L);
        verify(restoreRecordMapper, never()).selectPage(reqVO);
    }

    @Test
    void createRestore_whenBackupRecordMissing_recordsFailedRestore() {
        ShopBackupService backupService = mock(ShopBackupService.class);
        when(backupService.getBackup(404L)).thenReturn(null);
        ShopRestoreRecordMapper restoreRecordMapper = mock(ShopRestoreRecordMapper.class);
        when(restoreRecordMapper.insert(any(ShopRestoreRecordDO.class))).thenAnswer(invocation -> {
            ShopRestoreRecordDO restore = invocation.getArgument(0);
            restore.setId(99L);
            return 1;
        });

        ShopRestoreServiceImpl restoreService = new ShopRestoreServiceImpl();
        ReflectionTestUtils.setField(restoreService, "backupService", backupService);
        ReflectionTestUtils.setField(restoreService, "restoreRecordMapper", restoreRecordMapper);

        ShopRestoreCreateReqVO reqVO = new ShopRestoreCreateReqVO();
        reqVO.setBackupRecordId(404L);

        Exception exception = assertThrows(Exception.class, () -> restoreService.createRestore(reqVO));

        assertTrue(exception.getMessage().contains("备份记录不存在"));
        ArgumentCaptor<ShopRestoreRecordDO> insertCaptor = ArgumentCaptor.forClass(ShopRestoreRecordDO.class);
        verify(restoreRecordMapper).insert(insertCaptor.capture());
        assertEquals(404L, insertCaptor.getValue().getBackupRecordId());
        assertTrue(insertCaptor.getValue().getFilePath().contains("backup-record:404"));
        ArgumentCaptor<ShopRestoreRecordDO> updateCaptor = ArgumentCaptor.forClass(ShopRestoreRecordDO.class);
        verify(restoreRecordMapper).updateById(updateCaptor.capture());
        assertEquals(ShopSecurityTaskStatusEnum.FAILED.getStatus(), updateCaptor.getValue().getStatus());
        assertTrue(updateCaptor.getValue().getFailReason().contains("备份记录不存在"));
    }

    @Test
    void createRestore_whenPasswordWrong_recordsFailedRestore() throws Exception {
        ObjectMapper objectMapper = new ObjectMapper();
        Path backupPath = tempDir.resolve("shop-backup.shopbak");
        ShopBackupServiceImpl.BackupSnapshot snapshot = new ShopBackupServiceImpl.BackupSnapshot();
        snapshot.setVersion("1.0.0");
        snapshot.setSchemaVersion("1.0.0");
        snapshot.setBackupTime("2026-06-09 09:00:00");
        ShopBackupServiceImpl.TableSnapshot table = new ShopBackupServiceImpl.TableSnapshot();
        table.setName("shop_product");
        table.setRows(List.of(Map.of("id", 1L, "name", "商品")));
        snapshot.setTables(List.of(table));
        ShopBackupCrypto.encryptToFile(objectMapper, backupPath, snapshot, "right-password");

        ShopBackupRecordDO backup = new ShopBackupRecordDO();
        backup.setId(1L);
        backup.setFileName("shop-backup.shopbak");
        backup.setFilePath(backupPath.toString());
        backup.setEncrypted(true);
        backup.setStatus(ShopSecurityTaskStatusEnum.SUCCESS.getStatus());

        ShopBackupService backupService = mock(ShopBackupService.class);
        when(backupService.getBackup(1L)).thenReturn(backup);
        ShopRestoreRecordMapper restoreRecordMapper = mock(ShopRestoreRecordMapper.class);
        when(restoreRecordMapper.insert(any(ShopRestoreRecordDO.class))).thenAnswer(invocation -> {
            ShopRestoreRecordDO restore = invocation.getArgument(0);
            restore.setId(99L);
            return 1;
        });
        ShopRestoreServiceImpl restoreService = new ShopRestoreServiceImpl();
        ReflectionTestUtils.setField(restoreService, "backupService", backupService);
        ReflectionTestUtils.setField(restoreService, "restoreRecordMapper", restoreRecordMapper);
        ReflectionTestUtils.setField(restoreService, "objectMapper", objectMapper);

        ShopRestoreCreateReqVO reqVO = new ShopRestoreCreateReqVO();
        reqVO.setBackupRecordId(1L);
        reqVO.setDatabasePassword("wrong-password");

        Exception exception = assertThrows(Exception.class, () -> restoreService.createRestore(reqVO));
        assertTrue(exception.getMessage().contains("数据库密码错误或备份文件已损坏"));
        verify(backupService, never()).createBeforeRestoreBackupWithResult(anyString());

        ArgumentCaptor<ShopRestoreRecordDO> insertCaptor = ArgumentCaptor.forClass(ShopRestoreRecordDO.class);
        verify(restoreRecordMapper).insert(insertCaptor.capture());
        assertTrue(insertCaptor.getValue().getRestoreTime().isBefore(LocalDateTime.now().plusSeconds(1)));
        assertTrue(ShopSecurityTaskStatusEnum.PROCESSING.getStatus().equals(insertCaptor.getValue().getStatus()));

        ArgumentCaptor<ShopRestoreRecordDO> updateCaptor = ArgumentCaptor.forClass(ShopRestoreRecordDO.class);
        verify(restoreRecordMapper, atLeastOnce()).updateById(updateCaptor.capture());
        assertTrue(updateCaptor.getAllValues().stream().anyMatch(update ->
                ShopSecurityTaskStatusEnum.FAILED.getStatus().equals(update.getStatus())
                        && update.getFailReason().contains("数据库密码错误或备份文件已损坏")));
    }

    @Test
    void createRestore_replacesSnapshotTablesWithBackupRowsAfterStagingTablesReady() throws Exception {
        ObjectMapper objectMapper = new ObjectMapper();
        Path backupPath = tempDir.resolve("shop-backup.json");
        ShopBackupServiceImpl.BackupSnapshot snapshot = new ShopBackupServiceImpl.BackupSnapshot();
        snapshot.setVersion("1.0.0");
        snapshot.setSchemaVersion("1.0.0");
        snapshot.setBackupTime("2026-06-09 09:00:00");
        ShopBackupServiceImpl.TableSnapshot table = new ShopBackupServiceImpl.TableSnapshot();
        table.setName("shop_product");
        table.setCreateSql("CREATE TABLE `shop_product` (`id` bigint NOT NULL, `name` varchar(100) NOT NULL, PRIMARY KEY (`id`)) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4");
        Map<String, Object> row = new LinkedHashMap<>();
        row.put("id", 1L);
        row.put("name", "备份商品");
        table.setRows(List.of(row));
        snapshot.setTables(List.of(table));
        objectMapper.writeValue(backupPath.toFile(), snapshot);

        ShopBackupRecordDO backup = new ShopBackupRecordDO();
        backup.setId(1L);
        backup.setFileName("shop-backup.json");
        backup.setFilePath(backupPath.toString());
        backup.setEncrypted(false);
        backup.setStatus(ShopSecurityTaskStatusEnum.SUCCESS.getStatus());

        ShopBackupService backupService = mock(ShopBackupService.class);
        when(backupService.getBackup(1L)).thenReturn(backup);
        when(backupService.createBeforeRestoreBackupWithResult(anyString(), anyString(), any()))
                .thenReturn(new ShopBackupService.BeforeRestoreBackupResult(2L, false, "shop-backup-before.shopbak"));
        ShopRestoreRecordMapper restoreRecordMapper = mock(ShopRestoreRecordMapper.class);
        when(restoreRecordMapper.insert(any(ShopRestoreRecordDO.class))).thenAnswer(invocation -> {
            ShopRestoreRecordDO restore = invocation.getArgument(0);
            restore.setId(99L);
            return 1;
        });
        JdbcTemplate jdbcTemplate = mock(JdbcTemplate.class);

        ShopRestoreServiceImpl restoreService = new ShopRestoreServiceImpl();
        ReflectionTestUtils.setField(restoreService, "backupService", backupService);
        ReflectionTestUtils.setField(restoreService, "restoreRecordMapper", restoreRecordMapper);
        ReflectionTestUtils.setField(restoreService, "jdbcTemplate", jdbcTemplate);
        ReflectionTestUtils.setField(restoreService, "objectMapper", objectMapper);

        ShopRestoreCreateReqVO reqVO = new ShopRestoreCreateReqVO();
        reqVO.setBackupRecordId(1L);

        restoreService.createRestore(reqVO);

        verify(jdbcTemplate, never()).execute(eq("DROP TABLE IF EXISTS `shop_product`"));
        verify(jdbcTemplate).execute(argThat((String sql) -> sql.startsWith("CREATE TABLE `shop_restore_tmp_")
                && sql.contains("`id` bigint NOT NULL")
                && sql.contains("`name` varchar(100) NOT NULL")));
        verify(jdbcTemplate).update(startsWith("INSERT INTO `shop_restore_tmp_"), any(Object[].class));
        verify(jdbcTemplate).execute(argThat((String sql) -> sql.startsWith("RENAME TABLE")
                && sql.contains("`shop_product` TO `shop_restore_old_")
                && sql.contains("TO `shop_product`")));
        verify(restoreRecordMapper, atLeastOnce()).updateById(any(ShopRestoreRecordDO.class));
    }

    @Test
    void createRestore_whenUnselectedTableContainsReplacementText_ignoresIt() throws Exception {
        ObjectMapper objectMapper = new ObjectMapper();
        Path backupPath = tempDir.resolve("shop-backup.json");
        ShopBackupServiceImpl.BackupSnapshot snapshot = new ShopBackupServiceImpl.BackupSnapshot();
        snapshot.setVersion("1.0.0");
        snapshot.setSchemaVersion("1.0.0");
        snapshot.setBackupTime("2026-06-09 09:00:00");

        ShopBackupServiceImpl.TableSnapshot productTable = new ShopBackupServiceImpl.TableSnapshot();
        productTable.setName("shop_product");
        productTable.setModuleKey(ShopBackupServiceImpl.MODULE_SHOP_BUSINESS);
        productTable.setCreateSql("CREATE TABLE `shop_product` (`id` bigint NOT NULL, `name` varchar(100) NOT NULL, PRIMARY KEY (`id`)) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4");
        Map<String, Object> productRow = new LinkedHashMap<>();
        productRow.put("id", 1L);
        productRow.put("name", "backup-product");
        productTable.setRows(List.of(productRow));

        ShopBackupServiceImpl.TableSnapshot accessLogTable = new ShopBackupServiceImpl.TableSnapshot();
        accessLogTable.setName("infra_api_access_log");
        Map<String, Object> accessLogRow = new LinkedHashMap<>();
        accessLogRow.put("id", 100L);
        accessLogRow.put("request_params", "bad\uFFFDparams");
        accessLogTable.setRows(List.of(accessLogRow));
        snapshot.setTables(List.of(productTable, accessLogTable));
        objectMapper.writeValue(backupPath.toFile(), snapshot);

        ShopBackupRecordDO backup = new ShopBackupRecordDO();
        backup.setId(1L);
        backup.setFileName("shop-backup.json");
        backup.setFilePath(backupPath.toString());
        backup.setEncrypted(false);
        backup.setStatus(ShopSecurityTaskStatusEnum.SUCCESS.getStatus());

        ShopBackupService backupService = mock(ShopBackupService.class);
        when(backupService.getBackup(1L)).thenReturn(backup);
        when(backupService.createBeforeRestoreBackupWithResult(anyString(), anyString(), any()))
                .thenReturn(new ShopBackupService.BeforeRestoreBackupResult(2L, false, "shop-backup-before.shopbak"));
        ShopRestoreRecordMapper restoreRecordMapper = mock(ShopRestoreRecordMapper.class);
        when(restoreRecordMapper.insert(any(ShopRestoreRecordDO.class))).thenAnswer(invocation -> {
            ShopRestoreRecordDO restore = invocation.getArgument(0);
            restore.setId(99L);
            return 1;
        });
        JdbcTemplate jdbcTemplate = mock(JdbcTemplate.class);

        ShopRestoreServiceImpl restoreService = new ShopRestoreServiceImpl();
        ReflectionTestUtils.setField(restoreService, "backupService", backupService);
        ReflectionTestUtils.setField(restoreService, "restoreRecordMapper", restoreRecordMapper);
        ReflectionTestUtils.setField(restoreService, "jdbcTemplate", jdbcTemplate);
        ReflectionTestUtils.setField(restoreService, "objectMapper", objectMapper);

        ShopRestoreCreateReqVO reqVO = new ShopRestoreCreateReqVO();
        reqVO.setBackupRecordId(1L);
        reqVO.setModuleKeys(List.of(ShopBackupServiceImpl.MODULE_SHOP_BUSINESS));

        restoreService.createRestore(reqVO);

        verify(jdbcTemplate).execute(argThat((String sql) -> sql.startsWith("RENAME TABLE")
                && sql.contains("`shop_product`")));
        verify(jdbcTemplate, never()).execute(contains("infra_api_access_log"));
    }

    @Test
    void createRestore_fromExistingBackupFilePath_recordsRestoreWithoutDeletingBackupRecord() throws Exception {
        ObjectMapper objectMapper = new ObjectMapper();
        Path backupPath = tempDir.resolve("manual").resolve("2026-06").resolve("shop-backup-file.shopbak");
        java.nio.file.Files.createDirectories(backupPath.getParent());
        ShopBackupServiceImpl.BackupSnapshot snapshot = new ShopBackupServiceImpl.BackupSnapshot();
        snapshot.setVersion("1.0.0");
        snapshot.setBackupFormatVersion(ShopBackupServiceImpl.CURRENT_BACKUP_FORMAT_VERSION);
        snapshot.setSchemaVersion("1.0.0");
        snapshot.setBackupTime("2026-06-09 09:00:00");
        ShopBackupServiceImpl.TableSnapshot table = new ShopBackupServiceImpl.TableSnapshot();
        table.setName("shop_product");
        table.setCreateSql("CREATE TABLE `shop_product` (`id` bigint NOT NULL, `name` varchar(100) NOT NULL, PRIMARY KEY (`id`)) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4");
        Map<String, Object> row = new LinkedHashMap<>();
        row.put("id", 1L);
        row.put("name", "备份商品");
        table.setRows(List.of(row));
        snapshot.setTables(List.of(table));
        objectMapper.writeValue(backupPath.toFile(), snapshot);

        ShopBackupRecordDO backup = new ShopBackupRecordDO();
        backup.setId(7L);
        backup.setFileName("shop-backup-file.shopbak");
        backup.setFilePath(backupPath.toString());
        backup.setEncrypted(false);
        backup.setStatus(ShopSecurityTaskStatusEnum.SUCCESS.getStatus());

        ShopBackupService backupService = mock(ShopBackupService.class);
        when(backupService.resolveExistingBackupFile(backupPath.toString())).thenReturn(backupPath);
        when(backupService.getBackupByFilePath(backupPath.toString())).thenReturn(backup);
        when(backupService.createBeforeRestoreBackupWithResult(anyString(), anyString(), any()))
                .thenReturn(new ShopBackupService.BeforeRestoreBackupResult(8L, false, "shop-backup-before.shopbak"));
        ShopRestoreRecordMapper restoreRecordMapper = mock(ShopRestoreRecordMapper.class);
        when(restoreRecordMapper.insert(any(ShopRestoreRecordDO.class))).thenAnswer(invocation -> {
            ShopRestoreRecordDO restore = invocation.getArgument(0);
            restore.setId(99L);
            return 1;
        });
        JdbcTemplate jdbcTemplate = mock(JdbcTemplate.class);

        ShopRestoreServiceImpl restoreService = new ShopRestoreServiceImpl();
        ReflectionTestUtils.setField(restoreService, "backupService", backupService);
        ReflectionTestUtils.setField(restoreService, "restoreRecordMapper", restoreRecordMapper);
        ReflectionTestUtils.setField(restoreService, "jdbcTemplate", jdbcTemplate);
        ReflectionTestUtils.setField(restoreService, "objectMapper", objectMapper);

        ShopRestoreCreateReqVO reqVO = new ShopRestoreCreateReqVO();
        reqVO.setFilePath(backupPath.toString());

        restoreService.createRestore(reqVO);

        ArgumentCaptor<ShopRestoreRecordDO> insertCaptor = ArgumentCaptor.forClass(ShopRestoreRecordDO.class);
        verify(restoreRecordMapper).insert(insertCaptor.capture());
        assertTrue(insertCaptor.getValue().getFilePath().endsWith("shop-backup-file.shopbak"));
        ArgumentCaptor<ShopRestoreRecordDO> updateCaptor = ArgumentCaptor.forClass(ShopRestoreRecordDO.class);
        verify(restoreRecordMapper, atLeastOnce()).updateById(updateCaptor.capture());
        assertTrue(updateCaptor.getAllValues().stream().anyMatch(update ->
                Long.valueOf(7L).equals(update.getBackupRecordId())
                        && update.getFilePath() != null
                        && update.getFilePath().endsWith("shop-backup-file.shopbak")));
        verify(jdbcTemplate).execute(argThat((String sql) -> sql.startsWith("RENAME TABLE")));
    }

    @Test
    void createRestore_fromFilePathWithoutVisibleBackupRecord_recordsFailure() throws Exception {
        Path backupPath = tempDir.resolve("manual").resolve("2026-06").resolve("shop-backup-hidden.shopbak");
        java.nio.file.Files.createDirectories(backupPath.getParent());
        java.nio.file.Files.writeString(backupPath, "{}");

        ShopBackupService backupService = mock(ShopBackupService.class);
        when(backupService.resolveExistingBackupFile(backupPath.toString())).thenReturn(backupPath);
        when(backupService.getBackupByFilePath(backupPath.toString())).thenReturn(null);
        ShopRestoreRecordMapper restoreRecordMapper = mock(ShopRestoreRecordMapper.class);
        when(restoreRecordMapper.insert(any(ShopRestoreRecordDO.class))).thenAnswer(invocation -> {
            ShopRestoreRecordDO restore = invocation.getArgument(0);
            restore.setId(99L);
            return 1;
        });

        ShopRestoreServiceImpl restoreService = new ShopRestoreServiceImpl();
        ReflectionTestUtils.setField(restoreService, "backupService", backupService);
        ReflectionTestUtils.setField(restoreService, "restoreRecordMapper", restoreRecordMapper);

        ShopRestoreCreateReqVO reqVO = new ShopRestoreCreateReqVO();
        reqVO.setFilePath(backupPath.toString());

        Exception exception = assertThrows(Exception.class, () -> restoreService.createRestore(reqVO));

        assertTrue(String.valueOf(exception.getMessage()).length() > 0);
        verify(backupService, never()).createBeforeRestoreBackupWithResult(anyString(), anyString(), any());
        ArgumentCaptor<ShopRestoreRecordDO> updateCaptor = ArgumentCaptor.forClass(ShopRestoreRecordDO.class);
        verify(restoreRecordMapper).updateById(updateCaptor.capture());
        assertEquals(ShopSecurityTaskStatusEnum.FAILED.getStatus(), updateCaptor.getValue().getStatus());
        assertTrue(updateCaptor.getValue().getFailReason() != null);
    }

    @Test
    void createRestore_withShopSystemModeRestoresSelectedModulesAndScopesBeforeBackup() throws Exception {
        ObjectMapper objectMapper = new ObjectMapper();
        Path backupPath = tempDir.resolve("shop-full-backup.json");
        ShopBackupServiceImpl.BackupSnapshot snapshot = new ShopBackupServiceImpl.BackupSnapshot();
        snapshot.setVersion("1.0.0");
        snapshot.setBackupFormatVersion(ShopBackupServiceImpl.CURRENT_BACKUP_FORMAT_VERSION);
        snapshot.setSchemaVersion("1.0.0");
        snapshot.setBackupScope(ShopBackupServiceImpl.BACKUP_SCOPE_FULL_SYSTEM);
        snapshot.setModuleKeys(List.of(ShopBackupServiceImpl.MODULE_FULL_SYSTEM));
        snapshot.setBackupTime("2026-06-09 09:00:00");
        snapshot.setTables(List.of(
                table("shop_product", ShopBackupServiceImpl.MODULE_SHOP_BUSINESS,
                        "CREATE TABLE `shop_product` (`id` bigint NOT NULL, `name` varchar(100) NOT NULL, PRIMARY KEY (`id`)) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4",
                        row("id", 1L, "name", "备份商品")),
                table("system_menu", ShopBackupServiceImpl.MODULE_SHOP_SYSTEM,
                        "CREATE TABLE `system_menu` (`id` bigint NOT NULL, `permission` varchar(100), `component` varchar(100), `path` varchar(100), PRIMARY KEY (`id`)) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4",
                        row("id", 800000L, "permission", "", "component", "", "path", "shop")),
                table("system_users", ShopBackupServiceImpl.MODULE_SYSTEM_IDENTITY,
                        "CREATE TABLE `system_users` (`id` bigint NOT NULL, `username` varchar(100), PRIMARY KEY (`id`)) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4",
                        row("id", 1L, "username", "admin"))
        ));
        objectMapper.writeValue(backupPath.toFile(), snapshot);

        ShopBackupRecordDO backup = new ShopBackupRecordDO();
        backup.setId(1L);
        backup.setFileName("shop-full-backup.json");
        backup.setFilePath(backupPath.toString());
        backup.setEncrypted(false);
        backup.setStatus(ShopSecurityTaskStatusEnum.SUCCESS.getStatus());

        ShopBackupService backupService = mock(ShopBackupService.class);
        when(backupService.getBackup(1L)).thenReturn(backup);
        when(backupService.createBeforeRestoreBackupWithResult(anyString(), anyString(), any()))
                .thenReturn(new ShopBackupService.BeforeRestoreBackupResult(8L, false, "shop-before.shopbak"));
        ShopRestoreRecordMapper restoreRecordMapper = mock(ShopRestoreRecordMapper.class);
        when(restoreRecordMapper.insert(any(ShopRestoreRecordDO.class))).thenAnswer(invocation -> {
            ShopRestoreRecordDO restore = invocation.getArgument(0);
            restore.setId(99L);
            return 1;
        });
        JdbcTemplate jdbcTemplate = mock(JdbcTemplate.class);
        SecurityFrameworkService securityFrameworkService = mock(SecurityFrameworkService.class);
        when(securityFrameworkService.hasPermission("shop:restore:create-system")).thenReturn(true);

        ShopRestoreServiceImpl restoreService = new ShopRestoreServiceImpl();
        ReflectionTestUtils.setField(restoreService, "backupService", backupService);
        ReflectionTestUtils.setField(restoreService, "restoreRecordMapper", restoreRecordMapper);
        ReflectionTestUtils.setField(restoreService, "jdbcTemplate", jdbcTemplate);
        ReflectionTestUtils.setField(restoreService, "objectMapper", objectMapper);
        ReflectionTestUtils.setField(restoreService, "securityFrameworkService", securityFrameworkService);

        ShopRestoreCreateReqVO reqVO = new ShopRestoreCreateReqVO();
        reqVO.setBackupRecordId(1L);
        reqVO.setRestoreMode(ShopBackupServiceImpl.BACKUP_SCOPE_SHOP_SYSTEM);
        reqVO.setModuleKeys(List.of(ShopBackupServiceImpl.MODULE_SHOP_BUSINESS,
                ShopBackupServiceImpl.MODULE_SHOP_SYSTEM));

        restoreService.createRestore(reqVO);

        verify(jdbcTemplate).execute(contains("CREATE TABLE `shop_restore_tmp_"));
        verify(jdbcTemplate).update(startsWith("INSERT INTO `shop_restore_tmp_"), any(Object[].class));
        verify(jdbcTemplate).update(startsWith("DELETE FROM `system_menu` WHERE "));
        verify(jdbcTemplate).update(startsWith("INSERT INTO `system_menu`"), any(Object[].class));
        verify(jdbcTemplate, never()).execute(contains("system_users"));
        verify(jdbcTemplate, never()).update(startsWith("INSERT INTO `system_users`"), any(Object[].class));
        verify(backupService).createBeforeRestoreBackupWithResult(anyString(), anyString(), any());
        verify(backupService, never()).createBeforeRestoreBackupWithResult(anyString());
    }

    @Test
    void createRestore_fullSystemRequestWithoutPermissionRestoresOnlyCurrentTenantShopRows() throws Exception {
        TenantContextHolder.setTenantId(7L);
        ObjectMapper objectMapper = new ObjectMapper();
        Path backupPath = tempDir.resolve("shop-full-backup-tenant.json");
        ShopBackupServiceImpl.BackupSnapshot snapshot = new ShopBackupServiceImpl.BackupSnapshot();
        snapshot.setVersion("1.0.0");
        snapshot.setBackupFormatVersion(ShopBackupServiceImpl.CURRENT_BACKUP_FORMAT_VERSION);
        snapshot.setSchemaVersion("1.0.0");
        snapshot.setBackupScope(ShopBackupServiceImpl.BACKUP_SCOPE_FULL_SYSTEM);
        snapshot.setModuleKeys(List.of(ShopBackupServiceImpl.MODULE_FULL_SYSTEM));
        snapshot.setBackupTime("2026-06-09 09:00:00");
        ShopBackupServiceImpl.TableSnapshot productTable = new ShopBackupServiceImpl.TableSnapshot();
        productTable.setName("shop_product");
        productTable.setModuleKey(ShopBackupServiceImpl.MODULE_SHOP_BUSINESS);
        productTable.setCreateSql("CREATE TABLE `shop_product` (`id` bigint NOT NULL, `tenant_id` bigint NOT NULL, `name` varchar(100) NOT NULL, PRIMARY KEY (`id`)) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4");
        productTable.setRows(List.of(
                row("id", 1L, "tenant_id", 7L, "name", "tenant-7-product"),
                row("id", 2L, "tenant_id", 8L, "name", "tenant-8-product")
        ));
        snapshot.setTables(List.of(
                productTable,
                table("system_users", ShopBackupServiceImpl.MODULE_SYSTEM_IDENTITY,
                        "CREATE TABLE `system_users` (`id` bigint NOT NULL, `username` varchar(100), PRIMARY KEY (`id`)) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4",
                        row("id", 1L, "username", "admin"))
        ));
        objectMapper.writeValue(backupPath.toFile(), snapshot);

        ShopBackupRecordDO backup = new ShopBackupRecordDO();
        backup.setId(1L);
        backup.setFileName("shop-full-backup-tenant.json");
        backup.setFilePath(backupPath.toString());
        backup.setEncrypted(false);
        backup.setStatus(ShopSecurityTaskStatusEnum.SUCCESS.getStatus());

        ShopBackupService backupService = mock(ShopBackupService.class);
        when(backupService.getBackup(1L)).thenReturn(backup);
        when(backupService.createBeforeRestoreBackupWithResult(anyString(), anyString(), any()))
                .thenReturn(new ShopBackupService.BeforeRestoreBackupResult(8L, false, "shop-before.shopbak"));
        when(backupService.createBeforeRestoreBackupWithResult(anyString(), eq(ShopBackupServiceImpl.BACKUP_SCOPE_SHOP_SYSTEM),
                eq(List.of(ShopBackupServiceImpl.MODULE_SHOP_BUSINESS, ShopBackupServiceImpl.MODULE_SHOP_SECURITY))))
                .thenReturn(new ShopBackupService.BeforeRestoreBackupResult(8L, false, "shop-before.shopbak"));
        ShopRestoreRecordMapper restoreRecordMapper = mock(ShopRestoreRecordMapper.class);
        when(restoreRecordMapper.insert(any(ShopRestoreRecordDO.class))).thenAnswer(invocation -> {
            ShopRestoreRecordDO restore = invocation.getArgument(0);
            restore.setId(99L);
            return 1;
        });
        JdbcTemplate jdbcTemplate = mock(JdbcTemplate.class);
        SecurityFrameworkService securityFrameworkService = mock(SecurityFrameworkService.class);
        when(securityFrameworkService.hasPermission("shop:restore:create-system")).thenReturn(false);

        ShopRestoreServiceImpl restoreService = new ShopRestoreServiceImpl();
        ReflectionTestUtils.setField(restoreService, "backupService", backupService);
        ReflectionTestUtils.setField(restoreService, "restoreRecordMapper", restoreRecordMapper);
        ReflectionTestUtils.setField(restoreService, "jdbcTemplate", jdbcTemplate);
        ReflectionTestUtils.setField(restoreService, "objectMapper", objectMapper);
        ReflectionTestUtils.setField(restoreService, "securityFrameworkService", securityFrameworkService);

        ShopRestoreCreateReqVO reqVO = new ShopRestoreCreateReqVO();
        reqVO.setBackupRecordId(1L);
        reqVO.setRestoreMode(ShopBackupServiceImpl.BACKUP_SCOPE_FULL_SYSTEM);

        restoreService.createRestore(reqVO);

        verify(backupService).createBeforeRestoreBackupWithResult(anyString(), eq(ShopBackupServiceImpl.BACKUP_SCOPE_SHOP_SYSTEM),
                eq(List.of(ShopBackupServiceImpl.MODULE_SHOP_BUSINESS, ShopBackupServiceImpl.MODULE_SHOP_SECURITY)));
        verify(jdbcTemplate).update("DELETE FROM `shop_product` WHERE `tenant_id` = 7");
        ArgumentCaptor<Object[]> insertArgsCaptor = ArgumentCaptor.forClass(Object[].class);
        verify(jdbcTemplate).update(startsWith("INSERT INTO `shop_product`"), insertArgsCaptor.capture());
        assertEquals(7L, ((Number) insertArgsCaptor.getValue()[1]).longValue());
        verify(jdbcTemplate, never()).execute(contains("system_users"));
        verify(jdbcTemplate, never()).update(startsWith("INSERT INTO `system_users`"), any(Object[].class));
    }

    @Test
    void createRestore_shopModeWithSystemPermissionIgnoresRestoreTenantIdAndUsesCurrentTenant() throws Exception {
        TenantContextHolder.setTenantId(7L);
        ObjectMapper objectMapper = new ObjectMapper();
        Path backupPath = tempDir.resolve("shop-custom-backup-tenant.json");
        ShopBackupServiceImpl.BackupSnapshot snapshot = new ShopBackupServiceImpl.BackupSnapshot();
        snapshot.setVersion("1.0.0");
        snapshot.setBackupFormatVersion(ShopBackupServiceImpl.CURRENT_BACKUP_FORMAT_VERSION);
        snapshot.setSchemaVersion("1.0.0");
        snapshot.setBackupScope(ShopBackupServiceImpl.BACKUP_SCOPE_FULL_SYSTEM);
        snapshot.setModuleKeys(List.of(ShopBackupServiceImpl.MODULE_FULL_SYSTEM));
        snapshot.setBackupTime("2026-06-09 09:00:00");
        ShopBackupServiceImpl.TableSnapshot productTable = new ShopBackupServiceImpl.TableSnapshot();
        productTable.setName("shop_product");
        productTable.setModuleKey(ShopBackupServiceImpl.MODULE_SHOP_BUSINESS);
        productTable.setCreateSql("CREATE TABLE `shop_product` (`id` bigint NOT NULL, `tenant_id` bigint NOT NULL, `name` varchar(100) NOT NULL, PRIMARY KEY (`id`)) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4");
        productTable.setRows(List.of(
                row("id", 1L, "tenant_id", 7L, "name", "tenant-7-product"),
                row("id", 2L, "tenant_id", 8L, "name", "tenant-8-product")
        ));
        snapshot.setTables(List.of(productTable));
        objectMapper.writeValue(backupPath.toFile(), snapshot);

        ShopBackupRecordDO backup = new ShopBackupRecordDO();
        backup.setId(1L);
        backup.setFileName("shop-custom-backup-tenant.json");
        backup.setFilePath(backupPath.toString());
        backup.setEncrypted(false);
        backup.setStatus(ShopSecurityTaskStatusEnum.SUCCESS.getStatus());

        ShopBackupService backupService = mock(ShopBackupService.class);
        when(backupService.getBackup(1L)).thenReturn(backup);
        when(backupService.createBeforeRestoreBackupWithResult(anyString(), anyString(), any()))
                .thenReturn(new ShopBackupService.BeforeRestoreBackupResult(8L, false, "shop-before.shopbak"));
        ShopRestoreRecordMapper restoreRecordMapper = mock(ShopRestoreRecordMapper.class);
        when(restoreRecordMapper.insert(any(ShopRestoreRecordDO.class))).thenAnswer(invocation -> {
            ShopRestoreRecordDO restore = invocation.getArgument(0);
            restore.setId(99L);
            return 1;
        });
        JdbcTemplate jdbcTemplate = mock(JdbcTemplate.class);
        SecurityFrameworkService securityFrameworkService = mock(SecurityFrameworkService.class);
        when(securityFrameworkService.hasPermission("shop:restore:create-system")).thenReturn(true);

        ShopRestoreServiceImpl restoreService = new ShopRestoreServiceImpl();
        ReflectionTestUtils.setField(restoreService, "backupService", backupService);
        ReflectionTestUtils.setField(restoreService, "restoreRecordMapper", restoreRecordMapper);
        ReflectionTestUtils.setField(restoreService, "jdbcTemplate", jdbcTemplate);
        ReflectionTestUtils.setField(restoreService, "objectMapper", objectMapper);
        ReflectionTestUtils.setField(restoreService, "securityFrameworkService", securityFrameworkService);

        ShopRestoreCreateReqVO reqVO = new ShopRestoreCreateReqVO();
        reqVO.setBackupRecordId(1L);
        reqVO.setRestoreMode(ShopBackupServiceImpl.BACKUP_SCOPE_SHOP_SYSTEM);
        reqVO.setRestoreTenantId(8L);
        reqVO.setModuleKeys(List.of(ShopBackupServiceImpl.MODULE_SHOP_BUSINESS));

        restoreService.createRestore(reqVO);

        verify(jdbcTemplate).update("DELETE FROM `shop_product` WHERE `tenant_id` = 7");
        ArgumentCaptor<Object[]> insertArgsCaptor = ArgumentCaptor.forClass(Object[].class);
        verify(jdbcTemplate).update(startsWith("INSERT INTO `shop_product`"), insertArgsCaptor.capture());
        assertEquals(7L, ((Number) insertArgsCaptor.getValue()[1]).longValue());
        verify(jdbcTemplate, never()).update("DELETE FROM `shop_product` WHERE `tenant_id` = 8");
    }

    @Test
    void createRestore_customModeWithSystemPermissionUsesSelectedRestoreTenant() throws Exception {
        TenantContextHolder.setTenantId(7L);
        ObjectMapper objectMapper = new ObjectMapper();
        Path backupPath = tempDir.resolve("shop-custom-backup-selected-tenant.json");
        ShopBackupServiceImpl.BackupSnapshot snapshot = new ShopBackupServiceImpl.BackupSnapshot();
        snapshot.setVersion("1.0.0");
        snapshot.setBackupFormatVersion(ShopBackupServiceImpl.CURRENT_BACKUP_FORMAT_VERSION);
        snapshot.setSchemaVersion("1.0.0");
        snapshot.setBackupScope(ShopBackupServiceImpl.BACKUP_SCOPE_CUSTOM);
        snapshot.setModuleKeys(List.of(ShopBackupServiceImpl.MODULE_SHOP_BUSINESS));
        snapshot.setBackupTime("2026-06-09 09:00:00");
        ShopBackupServiceImpl.TableSnapshot productTable = new ShopBackupServiceImpl.TableSnapshot();
        productTable.setName("shop_product");
        productTable.setModuleKey(ShopBackupServiceImpl.MODULE_SHOP_BUSINESS);
        productTable.setCreateSql("CREATE TABLE `shop_product` (`id` bigint NOT NULL, `tenant_id` bigint NOT NULL, `name` varchar(100) NOT NULL, PRIMARY KEY (`id`)) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4");
        productTable.setRows(List.of(
                row("id", 1L, "tenant_id", 7L, "name", "tenant-7-product"),
                row("id", 2L, "tenant_id", 8L, "name", "tenant-8-product")
        ));
        snapshot.setTables(List.of(productTable));
        objectMapper.writeValue(backupPath.toFile(), snapshot);

        ShopBackupRecordDO backup = new ShopBackupRecordDO();
        backup.setId(1L);
        backup.setFileName("shop-custom-backup-selected-tenant.json");
        backup.setFilePath(backupPath.toString());
        backup.setEncrypted(false);
        backup.setStatus(ShopSecurityTaskStatusEnum.SUCCESS.getStatus());

        ShopBackupService backupService = mock(ShopBackupService.class);
        when(backupService.getBackup(1L)).thenReturn(backup);
        when(backupService.createBeforeRestoreBackupWithResult(anyString(), anyString(), any()))
                .thenReturn(new ShopBackupService.BeforeRestoreBackupResult(8L, false, "shop-before-selected.shopbak"));
        ShopRestoreRecordMapper restoreRecordMapper = mock(ShopRestoreRecordMapper.class);
        when(restoreRecordMapper.insert(any(ShopRestoreRecordDO.class))).thenAnswer(invocation -> {
            ShopRestoreRecordDO restore = invocation.getArgument(0);
            restore.setId(99L);
            return 1;
        });
        JdbcTemplate jdbcTemplate = mock(JdbcTemplate.class);
        SecurityFrameworkService securityFrameworkService = mock(SecurityFrameworkService.class);
        when(securityFrameworkService.hasPermission("shop:restore:create-system")).thenReturn(true);

        ShopRestoreServiceImpl restoreService = new ShopRestoreServiceImpl();
        ReflectionTestUtils.setField(restoreService, "backupService", backupService);
        ReflectionTestUtils.setField(restoreService, "restoreRecordMapper", restoreRecordMapper);
        ReflectionTestUtils.setField(restoreService, "jdbcTemplate", jdbcTemplate);
        ReflectionTestUtils.setField(restoreService, "objectMapper", objectMapper);
        ReflectionTestUtils.setField(restoreService, "securityFrameworkService", securityFrameworkService);

        ShopRestoreCreateReqVO reqVO = new ShopRestoreCreateReqVO();
        reqVO.setBackupRecordId(1L);
        reqVO.setRestoreMode(ShopBackupServiceImpl.BACKUP_SCOPE_CUSTOM);
        reqVO.setRestoreTenantId(8L);
        reqVO.setModuleKeys(List.of(ShopBackupServiceImpl.MODULE_SHOP_BUSINESS));

        restoreService.createRestore(reqVO);

        verify(jdbcTemplate).update("DELETE FROM `shop_product` WHERE `tenant_id` = 8");
        ArgumentCaptor<Object[]> insertArgsCaptor = ArgumentCaptor.forClass(Object[].class);
        verify(jdbcTemplate).update(startsWith("INSERT INTO `shop_product`"), insertArgsCaptor.capture());
        assertEquals(8L, ((Number) insertArgsCaptor.getValue()[1]).longValue());
        verify(jdbcTemplate, never()).update("DELETE FROM `shop_product` WHERE `tenant_id` = 7");
    }

    @Test
    void createRestore_customModeWithSystemPermissionAndAllTenantsRestoresAllShopTenantRows() throws Exception {
        TenantContextHolder.setTenantId(7L);
        ObjectMapper objectMapper = new ObjectMapper();
        Path backupPath = tempDir.resolve("shop-custom-backup-all-tenants.json");
        ShopBackupServiceImpl.BackupSnapshot snapshot = new ShopBackupServiceImpl.BackupSnapshot();
        snapshot.setVersion("1.0.0");
        snapshot.setBackupFormatVersion(ShopBackupServiceImpl.CURRENT_BACKUP_FORMAT_VERSION);
        snapshot.setSchemaVersion("1.0.0");
        snapshot.setBackupScope(ShopBackupServiceImpl.BACKUP_SCOPE_CUSTOM);
        snapshot.setModuleKeys(List.of(ShopBackupServiceImpl.MODULE_SHOP_BUSINESS));
        snapshot.setBackupTime("2026-06-09 09:00:00");
        snapshot.setTables(List.of(table("shop_product", ShopBackupServiceImpl.MODULE_SHOP_BUSINESS,
                "CREATE TABLE `shop_product` (`id` bigint NOT NULL, `tenant_id` bigint NOT NULL, `name` varchar(100) NOT NULL, PRIMARY KEY (`id`)) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4",
                row("id", 1L, "tenant_id", 7L, "name", "tenant-7-product"),
                row("id", 2L, "tenant_id", 8L, "name", "tenant-8-product"))));
        objectMapper.writeValue(backupPath.toFile(), snapshot);

        ShopBackupRecordDO backup = new ShopBackupRecordDO();
        backup.setId(1L);
        backup.setFileName("shop-custom-backup-all-tenants.json");
        backup.setFilePath(backupPath.toString());
        backup.setEncrypted(false);
        backup.setStatus(ShopSecurityTaskStatusEnum.SUCCESS.getStatus());

        ShopBackupService backupService = mock(ShopBackupService.class);
        when(backupService.getBackup(1L)).thenReturn(backup);
        when(backupService.createBeforeRestoreBackupWithResult(anyString(), anyString(), any()))
                .thenReturn(new ShopBackupService.BeforeRestoreBackupResult(8L, false, "shop-before-all-custom.shopbak"));
        ShopRestoreRecordMapper restoreRecordMapper = mock(ShopRestoreRecordMapper.class);
        when(restoreRecordMapper.insert(any(ShopRestoreRecordDO.class))).thenAnswer(invocation -> {
            ShopRestoreRecordDO restore = invocation.getArgument(0);
            restore.setId(99L);
            return 1;
        });
        JdbcTemplate jdbcTemplate = mock(JdbcTemplate.class);
        SecurityFrameworkService securityFrameworkService = mock(SecurityFrameworkService.class);
        when(securityFrameworkService.hasPermission("shop:restore:create-system")).thenReturn(true);

        ShopRestoreServiceImpl restoreService = new ShopRestoreServiceImpl();
        ReflectionTestUtils.setField(restoreService, "backupService", backupService);
        ReflectionTestUtils.setField(restoreService, "restoreRecordMapper", restoreRecordMapper);
        ReflectionTestUtils.setField(restoreService, "jdbcTemplate", jdbcTemplate);
        ReflectionTestUtils.setField(restoreService, "objectMapper", objectMapper);
        ReflectionTestUtils.setField(restoreService, "securityFrameworkService", securityFrameworkService);

        ShopRestoreCreateReqVO reqVO = new ShopRestoreCreateReqVO();
        reqVO.setBackupRecordId(1L);
        reqVO.setRestoreMode(ShopBackupServiceImpl.BACKUP_SCOPE_CUSTOM);
        reqVO.setRestoreAllTenants(true);
        reqVO.setModuleKeys(List.of(ShopBackupServiceImpl.MODULE_SHOP_BUSINESS));

        restoreService.createRestore(reqVO);

        verify(jdbcTemplate, never()).update("DELETE FROM `shop_product` WHERE `tenant_id` = 7");
        verify(jdbcTemplate, never()).update("DELETE FROM `shop_product` WHERE `tenant_id` = 8");
        ArgumentCaptor<Object[]> insertArgsCaptor = ArgumentCaptor.forClass(Object[].class);
        verify(jdbcTemplate, times(2)).update(startsWith("INSERT INTO `shop_restore_tmp_"), insertArgsCaptor.capture());
        List<Object[]> insertedRows = insertArgsCaptor.getAllValues();
        assertTrue(insertedRows.stream().anyMatch(row -> ((Number) row[1]).longValue() == 7L));
        assertTrue(insertedRows.stream().anyMatch(row -> ((Number) row[1]).longValue() == 8L));
    }

    @Test
    void createRestore_fullSystemRequestWithPermissionRequiresRestoreTenant() throws Exception {
        ObjectMapper objectMapper = new ObjectMapper();
        Path backupPath = tempDir.resolve("shop-full-backup-require-tenant.json");
        ShopBackupServiceImpl.BackupSnapshot snapshot = new ShopBackupServiceImpl.BackupSnapshot();
        snapshot.setVersion("1.0.0");
        snapshot.setBackupFormatVersion(ShopBackupServiceImpl.CURRENT_BACKUP_FORMAT_VERSION);
        snapshot.setSchemaVersion("1.0.0");
        snapshot.setBackupScope(ShopBackupServiceImpl.BACKUP_SCOPE_FULL_SYSTEM);
        snapshot.setModuleKeys(List.of(ShopBackupServiceImpl.MODULE_FULL_SYSTEM));
        snapshot.setBackupTime("2026-06-09 09:00:00");
        snapshot.setTables(List.of(table("shop_product", ShopBackupServiceImpl.MODULE_SHOP_BUSINESS,
                "CREATE TABLE `shop_product` (`id` bigint NOT NULL, `tenant_id` bigint NOT NULL, `name` varchar(100) NOT NULL, PRIMARY KEY (`id`)) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4",
                row("id", 1L, "tenant_id", 7L, "name", "tenant-7-product"))));
        objectMapper.writeValue(backupPath.toFile(), snapshot);

        ShopBackupRecordDO backup = new ShopBackupRecordDO();
        backup.setId(1L);
        backup.setFileName("shop-full-backup-require-tenant.json");
        backup.setFilePath(backupPath.toString());
        backup.setEncrypted(false);
        backup.setStatus(ShopSecurityTaskStatusEnum.SUCCESS.getStatus());

        ShopBackupService backupService = mock(ShopBackupService.class);
        when(backupService.getBackup(1L)).thenReturn(backup);
        ShopRestoreRecordMapper restoreRecordMapper = mock(ShopRestoreRecordMapper.class);
        when(restoreRecordMapper.insert(any(ShopRestoreRecordDO.class))).thenAnswer(invocation -> {
            ShopRestoreRecordDO restore = invocation.getArgument(0);
            restore.setId(99L);
            return 1;
        });
        SecurityFrameworkService securityFrameworkService = mock(SecurityFrameworkService.class);
        when(securityFrameworkService.hasPermission("shop:restore:create-system")).thenReturn(true);

        ShopRestoreServiceImpl restoreService = new ShopRestoreServiceImpl();
        ReflectionTestUtils.setField(restoreService, "backupService", backupService);
        ReflectionTestUtils.setField(restoreService, "restoreRecordMapper", restoreRecordMapper);
        ReflectionTestUtils.setField(restoreService, "objectMapper", objectMapper);
        ReflectionTestUtils.setField(restoreService, "securityFrameworkService", securityFrameworkService);

        ShopRestoreCreateReqVO reqVO = new ShopRestoreCreateReqVO();
        reqVO.setBackupRecordId(1L);
        reqVO.setRestoreMode(ShopBackupServiceImpl.BACKUP_SCOPE_FULL_SYSTEM);

        Exception exception = assertThrows(Exception.class, () -> restoreService.createRestore(reqVO));

        assertTrue(exception.getMessage().contains("Shop restore tenant or all tenant selection is required"));
        verify(backupService, never()).createBeforeRestoreBackupWithResult(anyString(), anyString(), any());
    }

    @Test
    void createRestore_fullSystemRequestWithPermissionAndAllTenantsRestoresAllShopTenantRows() throws Exception {
        ObjectMapper objectMapper = new ObjectMapper();
        Path backupPath = tempDir.resolve("shop-full-backup-all-tenants.json");
        ShopBackupServiceImpl.BackupSnapshot snapshot = new ShopBackupServiceImpl.BackupSnapshot();
        snapshot.setVersion("1.0.0");
        snapshot.setBackupFormatVersion(ShopBackupServiceImpl.CURRENT_BACKUP_FORMAT_VERSION);
        snapshot.setSchemaVersion("1.0.0");
        snapshot.setBackupScope(ShopBackupServiceImpl.BACKUP_SCOPE_FULL_SYSTEM);
        snapshot.setModuleKeys(List.of(ShopBackupServiceImpl.MODULE_FULL_SYSTEM));
        snapshot.setBackupTime("2026-06-09 09:00:00");
        snapshot.setTables(List.of(table("shop_product", ShopBackupServiceImpl.MODULE_SHOP_BUSINESS,
                "CREATE TABLE `shop_product` (`id` bigint NOT NULL, `tenant_id` bigint NOT NULL, `name` varchar(100) NOT NULL, PRIMARY KEY (`id`)) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4",
                row("id", 1L, "tenant_id", 7L, "name", "tenant-7-product"),
                row("id", 2L, "tenant_id", 8L, "name", "tenant-8-product"))));
        objectMapper.writeValue(backupPath.toFile(), snapshot);

        ShopBackupRecordDO backup = new ShopBackupRecordDO();
        backup.setId(1L);
        backup.setFileName("shop-full-backup-all-tenants.json");
        backup.setFilePath(backupPath.toString());
        backup.setEncrypted(false);
        backup.setStatus(ShopSecurityTaskStatusEnum.SUCCESS.getStatus());

        ShopBackupService backupService = mock(ShopBackupService.class);
        when(backupService.getBackup(1L)).thenReturn(backup);
        when(backupService.createBeforeRestoreBackupWithResult(anyString(), eq(ShopBackupServiceImpl.BACKUP_SCOPE_FULL_SYSTEM),
                eq(List.of(ShopBackupServiceImpl.MODULE_FULL_SYSTEM))))
                .thenReturn(new ShopBackupService.BeforeRestoreBackupResult(8L, false, "shop-before-all.shopbak"));
        ShopRestoreRecordMapper restoreRecordMapper = mock(ShopRestoreRecordMapper.class);
        when(restoreRecordMapper.insert(any(ShopRestoreRecordDO.class))).thenAnswer(invocation -> {
            ShopRestoreRecordDO restore = invocation.getArgument(0);
            restore.setId(99L);
            return 1;
        });
        JdbcTemplate jdbcTemplate = mock(JdbcTemplate.class);
        SecurityFrameworkService securityFrameworkService = mock(SecurityFrameworkService.class);
        when(securityFrameworkService.hasPermission("shop:restore:create-system")).thenReturn(true);

        ShopRestoreServiceImpl restoreService = new ShopRestoreServiceImpl();
        ReflectionTestUtils.setField(restoreService, "backupService", backupService);
        ReflectionTestUtils.setField(restoreService, "restoreRecordMapper", restoreRecordMapper);
        ReflectionTestUtils.setField(restoreService, "jdbcTemplate", jdbcTemplate);
        ReflectionTestUtils.setField(restoreService, "objectMapper", objectMapper);
        ReflectionTestUtils.setField(restoreService, "securityFrameworkService", securityFrameworkService);

        ShopRestoreCreateReqVO reqVO = new ShopRestoreCreateReqVO();
        reqVO.setBackupRecordId(1L);
        reqVO.setRestoreMode(ShopBackupServiceImpl.BACKUP_SCOPE_FULL_SYSTEM);
        reqVO.setRestoreAllTenants(true);

        restoreService.createRestore(reqVO);

        verify(jdbcTemplate, never()).update("DELETE FROM `shop_product` WHERE `tenant_id` = 7");
        verify(jdbcTemplate, never()).update("DELETE FROM `shop_product` WHERE `tenant_id` = 8");
        ArgumentCaptor<Object[]> insertArgsCaptor = ArgumentCaptor.forClass(Object[].class);
        verify(jdbcTemplate, times(2)).update(startsWith("INSERT INTO `shop_restore_tmp_"), insertArgsCaptor.capture());
        List<Object[]> insertedRows = insertArgsCaptor.getAllValues();
        assertTrue(insertedRows.stream().anyMatch(row -> ((Number) row[1]).longValue() == 7L));
        assertTrue(insertedRows.stream().anyMatch(row -> ((Number) row[1]).longValue() == 8L));
        verify(jdbcTemplate).execute(argThat((String sql) -> sql.startsWith("RENAME TABLE")
                && sql.contains("`shop_product` TO `shop_restore_old_")
                && sql.contains("TO `shop_product`")));
    }

    @Test
    void createRestore_whenBeforeRestoreBackupReused_returnsReusedFileName() throws Exception {
        ObjectMapper objectMapper = new ObjectMapper();
        Path backupPath = tempDir.resolve("shop-backup.json");
        ShopBackupServiceImpl.BackupSnapshot snapshot = new ShopBackupServiceImpl.BackupSnapshot();
        snapshot.setVersion("1.0.0");
        snapshot.setSchemaVersion("1.0.0");
        snapshot.setBackupTime("2026-06-09 09:00:00");
        ShopBackupServiceImpl.TableSnapshot table = new ShopBackupServiceImpl.TableSnapshot();
        table.setName("shop_product");
        table.setCreateSql("CREATE TABLE `shop_product` (`id` bigint NOT NULL, `name` varchar(100) NOT NULL, PRIMARY KEY (`id`)) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4");
        Map<String, Object> row = new LinkedHashMap<>();
        row.put("id", 1L);
        row.put("name", "备份商品");
        table.setRows(List.of(row));
        snapshot.setTables(List.of(table));
        objectMapper.writeValue(backupPath.toFile(), snapshot);

        ShopBackupRecordDO backup = new ShopBackupRecordDO();
        backup.setId(1L);
        backup.setFileName("shop-backup.json");
        backup.setFilePath(backupPath.toString());
        backup.setEncrypted(false);
        backup.setStatus(ShopSecurityTaskStatusEnum.SUCCESS.getStatus());

        ShopBackupService backupService = mock(ShopBackupService.class);
        when(backupService.getBackup(1L)).thenReturn(backup);
        when(backupService.createBeforeRestoreBackupWithResult(anyString(), anyString(), any()))
                .thenReturn(new ShopBackupService.BeforeRestoreBackupResult(7L, true, "shop-backup-same-data.shopbak"));
        ShopRestoreRecordMapper restoreRecordMapper = mock(ShopRestoreRecordMapper.class);
        when(restoreRecordMapper.insert(any(ShopRestoreRecordDO.class))).thenAnswer(invocation -> {
            ShopRestoreRecordDO restore = invocation.getArgument(0);
            restore.setId(99L);
            return 1;
        });
        JdbcTemplate jdbcTemplate = mock(JdbcTemplate.class);

        ShopRestoreServiceImpl restoreService = new ShopRestoreServiceImpl();
        ReflectionTestUtils.setField(restoreService, "backupService", backupService);
        ReflectionTestUtils.setField(restoreService, "restoreRecordMapper", restoreRecordMapper);
        ReflectionTestUtils.setField(restoreService, "jdbcTemplate", jdbcTemplate);
        ReflectionTestUtils.setField(restoreService, "objectMapper", objectMapper);

        ShopRestoreCreateReqVO reqVO = new ShopRestoreCreateReqVO();
        reqVO.setBackupRecordId(1L);

        ShopRestoreCreateRespVO result = restoreService.createRestore(reqVO);

        assertEquals(99L, result.getId());
        assertEquals(7L, result.getBeforeBackupRecordId());
        assertTrue(result.getBeforeBackupReused());
        assertEquals("shop-backup-same-data.shopbak", result.getBeforeBackupFileName());
        ArgumentCaptor<ShopRestoreRecordDO> updateCaptor = ArgumentCaptor.forClass(ShopRestoreRecordDO.class);
        verify(restoreRecordMapper, atLeastOnce()).updateById(updateCaptor.capture());
        assertTrue(updateCaptor.getAllValues().stream().anyMatch(update ->
                update.getRemark() != null && update.getRemark().contains("已复用恢复前备份文件：shop-backup-same-data.shopbak")));
    }

    @Test
    void createRestore_whenBackupFormatVersionUnsupported_recordsFailureBeforeBackup() throws Exception {
        ObjectMapper objectMapper = new ObjectMapper();
        Path backupPath = tempDir.resolve("shop-backup-new-format.json");
        ShopBackupServiceImpl.BackupSnapshot snapshot = new ShopBackupServiceImpl.BackupSnapshot();
        snapshot.setVersion("1.0.0");
        snapshot.setBackupFormatVersion(999);
        snapshot.setSchemaVersion("1.0.0");
        snapshot.setBackupTime("2026-06-09 09:00:00");
        snapshot.setTables(List.of());
        objectMapper.writeValue(backupPath.toFile(), snapshot);

        ShopBackupService backupService = mock(ShopBackupService.class);
        ShopBackupRecordDO backup = new ShopBackupRecordDO();
        backup.setId(1L);
        backup.setFileName("shop-backup-new-format.json");
        backup.setFilePath(backupPath.toString());
        backup.setStatus(ShopSecurityTaskStatusEnum.SUCCESS.getStatus());
        when(backupService.resolveExistingBackupFile(backupPath.toString())).thenReturn(backupPath);
        when(backupService.getBackupByFilePath(backupPath.toString())).thenReturn(backup);
        ShopRestoreRecordMapper restoreRecordMapper = mock(ShopRestoreRecordMapper.class);
        when(restoreRecordMapper.insert(any(ShopRestoreRecordDO.class))).thenAnswer(invocation -> {
            ShopRestoreRecordDO restore = invocation.getArgument(0);
            restore.setId(99L);
            return 1;
        });

        ShopRestoreServiceImpl restoreService = new ShopRestoreServiceImpl();
        ReflectionTestUtils.setField(restoreService, "backupService", backupService);
        ReflectionTestUtils.setField(restoreService, "restoreRecordMapper", restoreRecordMapper);
        ReflectionTestUtils.setField(restoreService, "objectMapper", objectMapper);

        ShopRestoreCreateReqVO reqVO = new ShopRestoreCreateReqVO();
        reqVO.setFilePath(backupPath.toString());

        Exception exception = assertThrows(Exception.class, () -> restoreService.createRestore(reqVO));

        assertTrue(exception.getMessage().contains("备份文件格式版本不支持"));
        verify(backupService, never()).createBeforeRestoreBackupWithResult(anyString());
        ArgumentCaptor<ShopRestoreRecordDO> updateCaptor = ArgumentCaptor.forClass(ShopRestoreRecordDO.class);
        verify(restoreRecordMapper, atLeastOnce()).updateById(updateCaptor.capture());
        assertTrue(updateCaptor.getAllValues().stream().anyMatch(update ->
                update.getFailReason() != null && update.getFailReason().contains("备份文件格式版本不支持")));
    }

    @Test
    void createRestore_whenBackupSchemaVersionDiffers_recordsFailureBeforeBackup() throws Exception {
        ObjectMapper objectMapper = new ObjectMapper();
        Path backupPath = tempDir.resolve("shop-backup-old-schema.json");
        ShopBackupServiceImpl.BackupSnapshot snapshot = new ShopBackupServiceImpl.BackupSnapshot();
        snapshot.setVersion("1.0.0");
        snapshot.setBackupFormatVersion(ShopBackupServiceImpl.CURRENT_BACKUP_FORMAT_VERSION);
        snapshot.setSchemaVersion("1.0.0");
        snapshot.setBackupTime("2026-06-09 09:00:00");
        snapshot.setTables(List.of());
        objectMapper.writeValue(backupPath.toFile(), snapshot);

        ShopBackupService backupService = mock(ShopBackupService.class);
        ShopBackupRecordDO backup = new ShopBackupRecordDO();
        backup.setId(1L);
        backup.setFileName("shop-backup-old-schema.json");
        backup.setFilePath(backupPath.toString());
        backup.setStatus(ShopSecurityTaskStatusEnum.SUCCESS.getStatus());
        when(backupService.resolveExistingBackupFile(backupPath.toString())).thenReturn(backupPath);
        when(backupService.getBackupByFilePath(backupPath.toString())).thenReturn(backup);
        when(backupService.getCurrentSchemaVersion()).thenReturn("1.1.0");
        ShopRestoreRecordMapper restoreRecordMapper = mock(ShopRestoreRecordMapper.class);
        when(restoreRecordMapper.insert(any(ShopRestoreRecordDO.class))).thenAnswer(invocation -> {
            ShopRestoreRecordDO restore = invocation.getArgument(0);
            restore.setId(99L);
            return 1;
        });

        ShopRestoreServiceImpl restoreService = new ShopRestoreServiceImpl();
        ReflectionTestUtils.setField(restoreService, "backupService", backupService);
        ReflectionTestUtils.setField(restoreService, "restoreRecordMapper", restoreRecordMapper);
        ReflectionTestUtils.setField(restoreService, "objectMapper", objectMapper);

        ShopRestoreCreateReqVO reqVO = new ShopRestoreCreateReqVO();
        reqVO.setFilePath(backupPath.toString());

        Exception exception = assertThrows(Exception.class, () -> restoreService.createRestore(reqVO));

        assertTrue(exception.getMessage().contains("备份版本与当前 Shop 版本不一致"));
        verify(backupService, never()).createBeforeRestoreBackupWithResult(anyString());
        ArgumentCaptor<ShopRestoreRecordDO> updateCaptor = ArgumentCaptor.forClass(ShopRestoreRecordDO.class);
        verify(restoreRecordMapper, atLeastOnce()).updateById(updateCaptor.capture());
        assertTrue(updateCaptor.getAllValues().stream().anyMatch(update ->
                update.getFailReason() != null
                        && update.getFailReason().contains("备份版本与当前 Shop 版本不一致")));
    }

    @Test
    void createRestore_whenSnapshotContainsReplacementGarbledText_recordsFailureBeforeBackup() throws Exception {
        ObjectMapper objectMapper = new ObjectMapper();
        Path backupPath = tempDir.resolve("shop-backup.json");
        ShopBackupServiceImpl.BackupSnapshot snapshot = new ShopBackupServiceImpl.BackupSnapshot();
        snapshot.setVersion("1.0.0");
        snapshot.setSchemaVersion("1.0.0");
        snapshot.setBackupTime("2026-06-09 09:00:00");
        ShopBackupServiceImpl.TableSnapshot table = new ShopBackupServiceImpl.TableSnapshot();
        table.setName("shop_point_rule");
        Map<String, Object> row = new LinkedHashMap<>();
        row.put("id", 1L);
        row.put("name", "损坏�文本");
        table.setRows(List.of(row));
        snapshot.setTables(List.of(table));
        objectMapper.writeValue(backupPath.toFile(), snapshot);

        ShopBackupRecordDO backup = new ShopBackupRecordDO();
        backup.setId(1L);
        backup.setFileName("shop-backup.json");
        backup.setFilePath(backupPath.toString());
        backup.setEncrypted(false);
        backup.setStatus(ShopSecurityTaskStatusEnum.SUCCESS.getStatus());

        ShopBackupService backupService = mock(ShopBackupService.class);
        when(backupService.getBackup(1L)).thenReturn(backup);
        ShopRestoreRecordMapper restoreRecordMapper = mock(ShopRestoreRecordMapper.class);
        when(restoreRecordMapper.insert(any(ShopRestoreRecordDO.class))).thenAnswer(invocation -> {
            ShopRestoreRecordDO restore = invocation.getArgument(0);
            restore.setId(99L);
            return 1;
        });

        ShopRestoreServiceImpl restoreService = new ShopRestoreServiceImpl();
        ReflectionTestUtils.setField(restoreService, "backupService", backupService);
        ReflectionTestUtils.setField(restoreService, "restoreRecordMapper", restoreRecordMapper);
        ReflectionTestUtils.setField(restoreService, "objectMapper", objectMapper);

        ShopRestoreCreateReqVO reqVO = new ShopRestoreCreateReqVO();
        reqVO.setBackupRecordId(1L);

        Exception exception = assertThrows(Exception.class, () -> restoreService.createRestore(reqVO));
        assertTrue(exception.getMessage().contains("备份文件疑似字符集损坏"));
        verify(backupService, never()).createBeforeRestoreBackupWithResult(anyString());

        ArgumentCaptor<ShopRestoreRecordDO> updateCaptor = ArgumentCaptor.forClass(ShopRestoreRecordDO.class);
        verify(restoreRecordMapper, atLeastOnce()).updateById(updateCaptor.capture());
        assertTrue(updateCaptor.getAllValues().stream().anyMatch(update ->
                ShopSecurityTaskStatusEnum.FAILED.getStatus().equals(update.getStatus())
                        && update.getFailReason().contains("备份文件疑似字符集损坏")));
    }

    @Test
    void createRestore_whenStagingInsertFails_keepsFormalTableAndDeletesBeforeBackup() throws Exception {
        ObjectMapper objectMapper = new ObjectMapper();
        Path backupPath = tempDir.resolve("shop-backup.json");
        ShopBackupServiceImpl.BackupSnapshot snapshot = new ShopBackupServiceImpl.BackupSnapshot();
        snapshot.setVersion("1.0.0");
        snapshot.setSchemaVersion("1.0.0");
        snapshot.setBackupTime("2026-06-09 09:00:00");
        ShopBackupServiceImpl.TableSnapshot table = new ShopBackupServiceImpl.TableSnapshot();
        table.setName("shop_category");
        table.setCreateSql("CREATE TABLE `shop_category` (`id` bigint NOT NULL, `create_time` datetime NOT NULL, PRIMARY KEY (`id`)) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4");
        Map<String, Object> row = new LinkedHashMap<>();
        row.put("id", 1L);
        row.put("create_time", 1781143970000L);
        table.setRows(List.of(row));
        snapshot.setTables(List.of(table));
        objectMapper.writeValue(backupPath.toFile(), snapshot);

        ShopBackupRecordDO backup = new ShopBackupRecordDO();
        backup.setId(1L);
        backup.setFileName("shop-backup.json");
        backup.setFilePath(backupPath.toString());
        backup.setEncrypted(false);
        backup.setStatus(ShopSecurityTaskStatusEnum.SUCCESS.getStatus());

        ShopBackupService backupService = mock(ShopBackupService.class);
        when(backupService.getBackup(1L)).thenReturn(backup);
        when(backupService.createBeforeRestoreBackupWithResult(anyString(), anyString(), any()))
                .thenReturn(new ShopBackupService.BeforeRestoreBackupResult(2L, false, "shop-backup-before.shopbak"));
        ShopRestoreRecordMapper restoreRecordMapper = mock(ShopRestoreRecordMapper.class);
        when(restoreRecordMapper.insert(any(ShopRestoreRecordDO.class))).thenAnswer(invocation -> {
            ShopRestoreRecordDO restore = invocation.getArgument(0);
            restore.setId(99L);
            return 1;
        });
        JdbcTemplate jdbcTemplate = mock(JdbcTemplate.class);
        doThrow(new DataIntegrityViolationException("bad date"))
                .when(jdbcTemplate).update(startsWith("INSERT INTO `"), any(Object[].class));

        ShopRestoreServiceImpl restoreService = new ShopRestoreServiceImpl();
        ReflectionTestUtils.setField(restoreService, "backupService", backupService);
        ReflectionTestUtils.setField(restoreService, "restoreRecordMapper", restoreRecordMapper);
        ReflectionTestUtils.setField(restoreService, "jdbcTemplate", jdbcTemplate);
        ReflectionTestUtils.setField(restoreService, "objectMapper", objectMapper);

        ShopRestoreCreateReqVO reqVO = new ShopRestoreCreateReqVO();
        reqVO.setBackupRecordId(1L);

        assertThrows(Exception.class, () -> restoreService.createRestore(reqVO));

        verify(jdbcTemplate, never()).execute(eq("DROP TABLE IF EXISTS `shop_category`"));
        verify(jdbcTemplate, never()).update(eq("DELETE FROM `shop_category`"));
        verify(backupService).deleteBeforeRestoreBackup(2L);
    }

    private static ShopBackupServiceImpl.TableSnapshot table(String name, String moduleKey, String createSql,
                                                             Map<String, Object>... rows) {
        ShopBackupServiceImpl.TableSnapshot table = new ShopBackupServiceImpl.TableSnapshot();
        table.setName(name);
        table.setModuleKey(moduleKey);
        table.setCreateSql(createSql);
        table.setRows(List.of(rows));
        return table;
    }

    private static Map<String, Object> row(Object... values) {
        Map<String, Object> row = new LinkedHashMap<>();
        for (int i = 0; i < values.length; i += 2) {
            row.put(String.valueOf(values[i]), values[i + 1]);
        }
        return row;
    }

}
