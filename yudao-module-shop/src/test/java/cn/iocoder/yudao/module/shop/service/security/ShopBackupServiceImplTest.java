package cn.iocoder.yudao.module.shop.service.security;

import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.common.exception.ServiceException;
import cn.iocoder.yudao.framework.security.core.service.SecurityFrameworkService;
import cn.iocoder.yudao.framework.tenant.core.context.TenantContextHolder;
import cn.iocoder.yudao.module.shop.controller.admin.security.vo.ShopBackupCreateReqVO;
import cn.iocoder.yudao.module.shop.controller.admin.security.vo.ShopBackupFilePageReqVO;
import cn.iocoder.yudao.module.shop.controller.admin.security.vo.ShopBackupFileRespVO;
import cn.iocoder.yudao.module.shop.controller.admin.security.vo.ShopBackupModuleRespVO;
import cn.iocoder.yudao.module.shop.dal.dataobject.security.ShopBackupDeleteRecordDO;
import cn.iocoder.yudao.module.shop.dal.dataobject.security.ShopBackupRecordDO;
import cn.iocoder.yudao.module.shop.dal.dataobject.setting.ShopSettingDO;
import cn.iocoder.yudao.module.shop.dal.mysql.security.ShopBackupDeleteRecordMapper;
import cn.iocoder.yudao.module.shop.dal.mysql.security.ShopBackupRecordMapper;
import cn.iocoder.yudao.module.shop.dal.mysql.setting.ShopSettingMapper;
import cn.iocoder.yudao.module.shop.enums.security.ShopBackupSourceEnum;
import cn.iocoder.yudao.module.shop.enums.security.ShopSecurityTaskStatusEnum;
import org.springframework.jdbc.core.JdbcTemplate;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;
import org.mockito.ArgumentCaptor;
import org.springframework.mock.env.MockEnvironment;
import org.springframework.test.util.ReflectionTestUtils;

import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

import static cn.iocoder.yudao.module.shop.enums.ErrorCodeConstants.SHOP_BACKUP_DELETE_ONLY_MANUAL;
import static cn.iocoder.yudao.module.shop.enums.ErrorCodeConstants.SHOP_BACKUP_RECENT_MANUAL_NEEDS_PASSWORD;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyLong;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

class ShopBackupServiceImplTest {

    @TempDir
    private Path tempDir;

    @AfterEach
    void clearTenantContext() {
        TenantContextHolder.clear();
    }

    @Test
    void resolveBackupPassword_prefersCurrentDatasourcePassword() {
        ShopBackupServiceImpl backupService = new ShopBackupServiceImpl();
        MockEnvironment environment = new MockEnvironment()
                .withProperty("spring.datasource.dynamic.datasource.master.password", "db-secret")
                .withProperty("shop.security.backup-password", "fallback-secret");
        ReflectionTestUtils.setField(backupService, "environment", environment);

        assertEquals("db-secret", backupService.resolveBackupPassword());
    }

    @Test
    void getBackupModules_exposesModuleKeysAndTableNames() {
        ShopBackupServiceImpl backupService = new ShopBackupServiceImpl();

        List<ShopBackupModuleRespVO> modules = backupService.getBackupModules();

        assertTrue(modules.stream().anyMatch(module -> "shop_business".equals(module.getKey())
                && module.getTables().contains("shop_product")
                && module.getTables().contains("shop_sale_order")));
        assertTrue(modules.stream().anyMatch(module -> "shop_system".equals(module.getKey())
                && module.getTables().contains("system_menu")
                && module.getTables().contains("infra_job")));
        assertTrue(modules.stream().anyMatch(module -> "system_identity".equals(module.getKey())
                && module.getTables().contains("system_users")
                && module.getTables().contains("system_role")));
    }

    @Test
    void getBackupModules_withoutSystemPermissionsOnlyExposesTenantShopModules() {
        SecurityFrameworkService securityFrameworkService = mock(SecurityFrameworkService.class);
        when(securityFrameworkService.hasPermission(anyString())).thenReturn(false);
        ShopBackupServiceImpl backupService = new ShopBackupServiceImpl();
        ReflectionTestUtils.setField(backupService, "securityFrameworkService", securityFrameworkService);

        List<ShopBackupModuleRespVO> modules = backupService.getBackupModules();

        assertTrue(modules.stream().anyMatch(module -> "shop_business".equals(module.getKey())));
        assertTrue(modules.stream().anyMatch(module -> "shop_security".equals(module.getKey())));
        assertTrue(modules.stream().noneMatch(module -> "full_system".equals(module.getKey())));
        assertTrue(modules.stream().noneMatch(module -> "shop_system".equals(module.getKey())));
        assertTrue(modules.stream().noneMatch(module -> "system_identity".equals(module.getKey())));
    }

    @Test
    void createBackup_defaultsToCurrentTenantShopSnapshotAndStoresModuleManifest() throws Exception {
        TenantContextHolder.setTenantId(7L);
        ShopBackupRecordMapper backupRecordMapper = mock(ShopBackupRecordMapper.class);
        when(backupRecordMapper.selectRecentManualList(any(LocalDateTime.class))).thenReturn(List.of());
        when(backupRecordMapper.insert(any(ShopBackupRecordDO.class))).thenAnswer(invocation -> {
            ShopBackupRecordDO backup = invocation.getArgument(0);
            backup.setId(12L);
            return 1;
        });
        JdbcTemplate jdbcTemplate = mock(JdbcTemplate.class);
        when(jdbcTemplate.queryForObject(anyString(), eq(String.class))).thenReturn("1.0.0");
        when(jdbcTemplate.queryForList("SHOW TABLES")).thenReturn(List.of(
                Map.of("Tables_in_yudao", "shop_product"),
                Map.of("Tables_in_yudao", "system_menu"),
                Map.of("Tables_in_yudao", "infra_job")
        ));
        when(jdbcTemplate.queryForMap(anyString())).thenAnswer(invocation -> {
            String sql = invocation.getArgument(0);
            String tableName = sql.substring(sql.indexOf('`') + 1, sql.lastIndexOf('`'));
            return Map.of("Table", tableName, "Create Table",
                    "CREATE TABLE `" + tableName + "` (`id` bigint NOT NULL, PRIMARY KEY (`id`))");
        });
        when(jdbcTemplate.queryForList("SELECT * FROM `shop_product`")).thenReturn(List.of(row("id", 1L, "name", "商品")));
        when(jdbcTemplate.queryForList("SELECT * FROM `system_menu`")).thenReturn(List.of(row("id", 800000L, "name", "Shop")));
        when(jdbcTemplate.queryForList("SELECT * FROM `infra_job`")).thenReturn(List.of(row("id", 1L, "handler_name", "shopAutoBackupJob")));
        when(jdbcTemplate.queryForList("SELECT * FROM `shop_product` WHERE `tenant_id` = 7"))
                .thenReturn(List.of(row("id", 1L, "tenant_id", 7L, "name", "product")));

        ShopBackupServiceImpl backupService = new ShopBackupServiceImpl();
        ReflectionTestUtils.setField(backupService, "backupRecordMapper", backupRecordMapper);
        ReflectionTestUtils.setField(backupService, "jdbcTemplate", jdbcTemplate);
        ReflectionTestUtils.setField(backupService, "objectMapper", new com.fasterxml.jackson.databind.ObjectMapper());
        ReflectionTestUtils.setField(backupService, "environment", new MockEnvironment()
                .withProperty("shop.security.backup-dir", tempDir.toString())
                .withProperty("spring.datasource.dynamic.datasource.master.password", "db-secret"));

        Long backupId = backupService.createBackup(new ShopBackupCreateReqVO());

        assertEquals(12L, backupId);
        ArgumentCaptor<ShopBackupRecordDO> updateCaptor = ArgumentCaptor.forClass(ShopBackupRecordDO.class);
        verify(backupRecordMapper).updateById(updateCaptor.capture());
        Path backupPath = tempDir.resolve("manual")
                .resolve(LocalDate.now().format(DateTimeFormatter.ofPattern("yyyy-MM")))
                .resolve(updateCaptor.getValue().getFileName());
        ShopBackupServiceImpl.BackupSnapshot snapshot = ShopBackupCrypto.decryptFromFile(
                new com.fasterxml.jackson.databind.ObjectMapper(), backupPath,
                ShopBackupServiceImpl.BackupSnapshot.class, "db-secret");
        assertEquals("shop_system", snapshot.getBackupScope());
        assertFalse(snapshot.getModuleKeys().contains("full_system"));
        assertTrue(snapshot.getModuleKeys().contains("shop_business"));
        assertTrue(snapshot.getTables().stream().anyMatch(table -> "shop_product".equals(table.getName())));
        assertTrue(snapshot.getTables().stream().noneMatch(table -> "system_menu".equals(table.getName())));
        assertTrue(snapshot.getTables().stream().noneMatch(table -> "infra_job".equals(table.getName())));
        assertTrue(snapshot.getTables().stream().allMatch(table -> table.getModuleKey() != null));
        assertTrue(snapshot.getContentHash().length() > 0);
    }

    @Test
    void createBackup_fullSystemRequiresRolePermission() {
        TenantContextHolder.setTenantId(7L);
        ShopBackupRecordMapper backupRecordMapper = mock(ShopBackupRecordMapper.class);
        when(backupRecordMapper.selectRecentManualList(any(LocalDateTime.class))).thenReturn(List.of());
        SecurityFrameworkService securityFrameworkService = mock(SecurityFrameworkService.class);
        when(securityFrameworkService.hasPermission("shop:backup:create-system")).thenReturn(false);

        ShopBackupServiceImpl backupService = new ShopBackupServiceImpl();
        ReflectionTestUtils.setField(backupService, "backupRecordMapper", backupRecordMapper);
        ReflectionTestUtils.setField(backupService, "securityFrameworkService", securityFrameworkService);

        ShopBackupCreateReqVO reqVO = new ShopBackupCreateReqVO();
        reqVO.setBackupScope("full_system");
        reqVO.setModuleKeys(List.of("full_system"));

        assertThrows(ServiceException.class, () -> backupService.createBackup(reqVO));
    }

    @Test
    void createBeforeRestoreBackupWithResult_defaultUsesFullSystemSnapshot() throws Exception {
        ShopBackupRecordMapper backupRecordMapper = mock(ShopBackupRecordMapper.class);
        when(backupRecordMapper.insert(any(ShopBackupRecordDO.class))).thenAnswer(invocation -> {
            ShopBackupRecordDO backup = invocation.getArgument(0);
            backup.setId(16L);
            return 1;
        });
        JdbcTemplate jdbcTemplate = mock(JdbcTemplate.class);
        when(jdbcTemplate.queryForObject(anyString(), eq(String.class))).thenReturn("1.0.0");
        when(jdbcTemplate.queryForList("SHOW TABLES")).thenReturn(List.of(
                Map.of("Tables_in_yudao", "shop_product"),
                Map.of("Tables_in_yudao", "infra_job")
        ));
        when(jdbcTemplate.queryForMap(anyString())).thenAnswer(invocation -> {
            String sql = invocation.getArgument(0);
            String tableName = sql.substring(sql.indexOf('`') + 1, sql.lastIndexOf('`'));
            return Map.of("Table", tableName, "Create Table",
                    "CREATE TABLE `" + tableName + "` (`id` bigint NOT NULL, PRIMARY KEY (`id`))");
        });
        when(jdbcTemplate.queryForList("SELECT * FROM `shop_product`"))
                .thenReturn(List.of(row("id", 1L, "name", "product")));
        when(jdbcTemplate.queryForList("SELECT * FROM `infra_job`"))
                .thenReturn(List.of(row("id", 2L, "handler_name", "shopAutoBackupJob")));

        ShopBackupServiceImpl backupService = new ShopBackupServiceImpl();
        ReflectionTestUtils.setField(backupService, "backupRecordMapper", backupRecordMapper);
        ReflectionTestUtils.setField(backupService, "jdbcTemplate", jdbcTemplate);
        ReflectionTestUtils.setField(backupService, "objectMapper", new com.fasterxml.jackson.databind.ObjectMapper());
        ReflectionTestUtils.setField(backupService, "environment", new MockEnvironment()
                .withProperty("shop.security.backup-dir", tempDir.toString())
                .withProperty("spring.datasource.dynamic.datasource.master.password", "db-secret"));

        ShopBackupService.BeforeRestoreBackupResult result =
                backupService.createBeforeRestoreBackupWithResult("before restore");

        assertEquals(16L, result.id());
        ArgumentCaptor<ShopBackupRecordDO> updateCaptor = ArgumentCaptor.forClass(ShopBackupRecordDO.class);
        verify(backupRecordMapper).updateById(updateCaptor.capture());
        Path backupPath = tempDir.resolve("before-restore")
                .resolve(LocalDate.now().format(DateTimeFormatter.ofPattern("yyyy-MM")))
                .resolve(updateCaptor.getValue().getFileName());
        ShopBackupServiceImpl.BackupSnapshot snapshot = ShopBackupCrypto.decryptFromFile(
                new com.fasterxml.jackson.databind.ObjectMapper(), backupPath,
                ShopBackupServiceImpl.BackupSnapshot.class, "db-secret");
        assertEquals("full_system", snapshot.getBackupScope());
        assertEquals(List.of("full_system"), snapshot.getModuleKeys());
        assertTrue(snapshot.getTables().stream().anyMatch(table -> "infra_job".equals(table.getName())));
    }

    @Test
    void createBackup_customScopeOnlyBacksUpEnabledModules() throws Exception {
        ShopBackupRecordMapper backupRecordMapper = mock(ShopBackupRecordMapper.class);
        when(backupRecordMapper.selectRecentManualList(any(LocalDateTime.class))).thenReturn(List.of());
        when(backupRecordMapper.insert(any(ShopBackupRecordDO.class))).thenAnswer(invocation -> {
            ShopBackupRecordDO backup = invocation.getArgument(0);
            backup.setId(18L);
            return 1;
        });
        JdbcTemplate jdbcTemplate = mock(JdbcTemplate.class);
        when(jdbcTemplate.queryForObject(anyString(), eq(String.class))).thenReturn("1.0.0");
        when(jdbcTemplate.queryForList("SHOW TABLES")).thenReturn(List.of(
                Map.of("Tables_in_yudao", "shop_product"),
                Map.of("Tables_in_yudao", "infra_job")
        ));
        when(jdbcTemplate.queryForMap(anyString())).thenReturn(Map.of("Create Table",
                "CREATE TABLE `shop_product` (`id` bigint NOT NULL, PRIMARY KEY (`id`))"));
        when(jdbcTemplate.queryForList("SELECT * FROM `shop_product`"))
                .thenReturn(List.of(row("id", 1L, "name", "product")));

        ShopBackupServiceImpl backupService = new ShopBackupServiceImpl();
        ReflectionTestUtils.setField(backupService, "backupRecordMapper", backupRecordMapper);
        ReflectionTestUtils.setField(backupService, "jdbcTemplate", jdbcTemplate);
        ReflectionTestUtils.setField(backupService, "objectMapper", new com.fasterxml.jackson.databind.ObjectMapper());
        ReflectionTestUtils.setField(backupService, "environment", new MockEnvironment()
                .withProperty("shop.security.backup-dir", tempDir.toString())
                .withProperty("spring.datasource.dynamic.datasource.master.password", "db-secret"));
        ShopBackupCreateReqVO reqVO = new ShopBackupCreateReqVO();
        reqVO.setBackupScope("custom");
        reqVO.setModuleKeys(List.of("shop_business"));

        backupService.createBackup(reqVO);

        verify(jdbcTemplate).queryForList("SELECT * FROM `shop_product`");
        verify(jdbcTemplate, never()).queryForList("SELECT * FROM `infra_job`");
        ArgumentCaptor<ShopBackupRecordDO> updateCaptor = ArgumentCaptor.forClass(ShopBackupRecordDO.class);
        verify(backupRecordMapper).updateById(updateCaptor.capture());
        Path backupPath = tempDir.resolve("manual")
                .resolve(LocalDate.now().format(DateTimeFormatter.ofPattern("yyyy-MM")))
                .resolve(updateCaptor.getValue().getFileName());
        ShopBackupServiceImpl.BackupSnapshot snapshot = ShopBackupCrypto.decryptFromFile(
                new com.fasterxml.jackson.databind.ObjectMapper(), backupPath,
                ShopBackupServiceImpl.BackupSnapshot.class, "db-secret");
        assertEquals("custom", snapshot.getBackupScope());
        assertEquals(List.of("shop_business"), snapshot.getModuleKeys());
        assertTrue(snapshot.getTables().stream().anyMatch(table -> "shop_product".equals(table.getName())));
        assertTrue(snapshot.getTables().stream().noneMatch(table -> "infra_job".equals(table.getName())));
    }

    @Test
    void getBackupFilePage_readsScopeAndContentFromEncryptedBackup() throws Exception {
        Path manualMonthDir = tempDir.resolve("manual").resolve("2026-06");
        Path backupFile = manualMonthDir.resolve("shop-backup-manual.shopbak");
        Files.createDirectories(manualMonthDir);
        com.fasterxml.jackson.databind.ObjectMapper objectMapper = new com.fasterxml.jackson.databind.ObjectMapper();
        ShopBackupServiceImpl.BackupSnapshot snapshot = new ShopBackupServiceImpl.BackupSnapshot();
        snapshot.setBackupScope("custom");
        snapshot.setModuleKeys(List.of("shop_business"));
        ShopBackupServiceImpl.TableSnapshot table = new ShopBackupServiceImpl.TableSnapshot();
        table.setName("shop_product");
        table.setModuleKey("shop_business");
        table.setScoped(false);
        table.setRows(List.of(row("id", 1L)));
        snapshot.setTables(List.of(table));
        ShopBackupCrypto.encryptToFile(objectMapper, backupFile, snapshot, "db-secret");

        ShopBackupServiceImpl backupService = new ShopBackupServiceImpl();
        ReflectionTestUtils.setField(backupService, "objectMapper", objectMapper);
        ReflectionTestUtils.setField(backupService, "environment", new MockEnvironment()
                .withProperty("shop.security.backup-dir", tempDir.toString())
                .withProperty("spring.datasource.dynamic.datasource.master.password", "db-secret"));
        ShopBackupFilePageReqVO reqVO = new ShopBackupFilePageReqVO();
        reqVO.setPageNo(1);
        reqVO.setPageSize(10);

        PageResult<ShopBackupFileRespVO> page = backupService.getBackupFilePage(reqVO);

        assertEquals(1L, page.getTotal());
        ShopBackupFileRespVO file = page.getList().get(0);
        assertEquals("custom", file.getBackupScope());
        assertEquals(List.of("shop_business"), file.getModuleKeys());
        assertEquals(1, file.getBackupContents().size());
        assertEquals("shop_business", file.getBackupContents().get(0).getModuleKey());
        assertEquals(List.of("shop_product"), file.getBackupContents().get(0).getTables());
        assertEquals(1L, file.getBackupContents().get(0).getRowCount());
    }

    @Test
    void getBackupFilePage_listsSourceMonthDirectoriesAndLegacyRootOnly() throws Exception {
        Path manualMonthDir = tempDir.resolve("manual").resolve("2026-06");
        Path autoMonthDir = tempDir.resolve("auto").resolve("2026-05");
        Files.createDirectories(manualMonthDir);
        Files.createDirectories(autoMonthDir);
        Files.writeString(manualMonthDir.resolve("shop-backup-manual.shopbak"), "{}", StandardCharsets.UTF_8);
        Files.writeString(autoMonthDir.resolve("shop-backup-auto.shopbak"), "{}", StandardCharsets.UTF_8);
        Files.writeString(tempDir.resolve("shop-backup-legacy.shopbak"), "{}", StandardCharsets.UTF_8);
        Files.writeString(tempDir.resolve("note.txt"), "ignored", StandardCharsets.UTF_8);
        Files.writeString(tempDir.resolve("repair-questionmark-data.sql"), "ignored", StandardCharsets.UTF_8);

        ShopBackupServiceImpl backupService = new ShopBackupServiceImpl();
        ReflectionTestUtils.setField(backupService, "environment",
                new MockEnvironment().withProperty("shop.security.backup-dir", tempDir.toString()));
        ShopBackupFilePageReqVO reqVO = new ShopBackupFilePageReqVO();
        reqVO.setPageNo(1);
        reqVO.setPageSize(10);

        PageResult<ShopBackupFileRespVO> page = backupService.getBackupFilePage(reqVO);

        assertEquals(3L, page.getTotal());
        assertTrue(page.getList().stream().anyMatch(file -> "shop-backup-manual.shopbak".equals(file.getFileName())
                && ShopBackupSourceEnum.MANUAL.getSource().equals(file.getSource())
                && "2026-06".equals(file.getMonth())));
        assertTrue(page.getList().stream().anyMatch(file -> "shop-backup-auto.shopbak".equals(file.getFileName())
                && ShopBackupSourceEnum.AUTO.getSource().equals(file.getSource())
                && "2026-05".equals(file.getMonth())));
        assertTrue(page.getList().stream().anyMatch(file -> "shop-backup-legacy.shopbak".equals(file.getFileName())
                && file.getSource() == null));
    }

    @Test
    void getBackupFilePage_filtersBySourceMonthAndVersion() throws Exception {
        Path manualMonthDir = tempDir.resolve("manual").resolve("2026-06");
        Path restoreMonthDir = tempDir.resolve("before-restore").resolve("2026-06");
        Files.createDirectories(manualMonthDir);
        Files.createDirectories(restoreMonthDir);
        Files.writeString(manualMonthDir.resolve("shop-backup-manual.shopbak"), "{}", StandardCharsets.UTF_8);
        Files.writeString(restoreMonthDir.resolve("shop-backup-restore.shopbak"), "{}", StandardCharsets.UTF_8);

        ShopBackupServiceImpl backupService = new ShopBackupServiceImpl();
        ReflectionTestUtils.setField(backupService, "environment",
                new MockEnvironment().withProperty("shop.security.backup-dir", tempDir.toString()));
        ShopBackupFilePageReqVO reqVO = new ShopBackupFilePageReqVO();
        reqVO.setPageNo(1);
        reqVO.setPageSize(10);
        reqVO.setSource(ShopBackupSourceEnum.MANUAL.getSource());
        reqVO.setMonth("2026-06");

        PageResult<ShopBackupFileRespVO> page = backupService.getBackupFilePage(reqVO);

        assertEquals(1L, page.getTotal());
        assertEquals("shop-backup-manual.shopbak", page.getList().get(0).getFileName());
        assertEquals(ShopBackupSourceEnum.MANUAL.getSource(), page.getList().get(0).getSource());
    }

    @Test
    void getBackupFilePage_matchesRecordBySourceMonthAndFileNameWhenAbsolutePathDiffers() throws Exception {
        Path autoMonthDir = tempDir.resolve("auto").resolve("2026-06");
        Path backupFile = autoMonthDir.resolve("shop-backup-auto.shopbak");
        Files.createDirectories(autoMonthDir);
        Files.writeString(backupFile, "{}", StandardCharsets.UTF_8);
        ShopBackupRecordMapper backupRecordMapper = mock(ShopBackupRecordMapper.class);
        ShopBackupRecordDO backup = new ShopBackupRecordDO();
        backup.setId(8L);
        backup.setSource(ShopBackupSourceEnum.AUTO.getSource());
        backup.setBackupTime(LocalDateTime.of(2026, 6, 13, 15, 54));
        backup.setFileName("shop-backup-auto.shopbak");
        backup.setFilePath("D:\\different-root\\auto\\2026-06\\shop-backup-auto.shopbak");
        backup.setSchemaVersion("1.0.0");
        backup.setBackupFormatVersion(2);
        backup.setContentHash("abc");
        backup.setAssetCount(3);
        backup.setAssetMissingCount(0);
        when(backupRecordMapper.selectByFilePathVisible(backupFile.toAbsolutePath().normalize().toString(), null)).thenReturn(null);
        when(backupRecordMapper.selectByFileIdentityVisible("shop-backup-auto.shopbak",
                ShopBackupSourceEnum.AUTO.getSource(), 2026, 6, null)).thenReturn(backup);

        ShopBackupServiceImpl backupService = new ShopBackupServiceImpl();
        ReflectionTestUtils.setField(backupService, "backupRecordMapper", backupRecordMapper);
        ReflectionTestUtils.setField(backupService, "environment",
                new MockEnvironment().withProperty("shop.security.backup-dir", tempDir.toString()));
        ShopBackupFilePageReqVO reqVO = new ShopBackupFilePageReqVO();
        reqVO.setPageNo(1);
        reqVO.setPageSize(10);

        PageResult<ShopBackupFileRespVO> page = backupService.getBackupFilePage(reqVO);

        assertEquals(1L, page.getTotal());
        ShopBackupFileRespVO file = page.getList().get(0);
        assertEquals(8L, file.getRecordId());
        assertEquals(ShopBackupSourceEnum.AUTO.getSource(), file.getSource());
        assertEquals("1.0.0", file.getSchemaVersion());
        assertEquals(2, file.getBackupFormatVersion());
        assertEquals("abc", file.getContentHash());
        assertEquals(3, file.getAssetCount());
        assertEquals(0, file.getAssetMissingCount());
    }

    @Test
    void getBackupFilePage_onlyListsCurrentTenantRecordBackedFiles() throws Exception {
        TenantContextHolder.setTenantId(7L);
        Path currentMonthDir = tempDir.resolve("manual").resolve("2026-06");
        Path otherTenantMonthDir = tempDir.resolve("manual").resolve("2026-07");
        Path systemMonthDir = tempDir.resolve("auto").resolve("2026-06");
        Path currentFile = currentMonthDir.resolve("shop-backup-current.shopbak");
        Path otherTenantFile = otherTenantMonthDir.resolve("shop-backup-other.shopbak");
        Path systemFile = systemMonthDir.resolve("shop-backup-system.shopbak");
        Files.createDirectories(currentMonthDir);
        Files.createDirectories(otherTenantMonthDir);
        Files.createDirectories(systemMonthDir);
        Files.writeString(currentFile, "{}", StandardCharsets.UTF_8);
        Files.writeString(otherTenantFile, "{}", StandardCharsets.UTF_8);
        Files.writeString(systemFile, "{}", StandardCharsets.UTF_8);

        ShopBackupRecordMapper backupRecordMapper = mock(ShopBackupRecordMapper.class);
        ShopBackupRecordDO currentBackup = new ShopBackupRecordDO();
        currentBackup.setId(21L);
        currentBackup.setTenantId(7L);
        currentBackup.setSource(ShopBackupSourceEnum.MANUAL.getSource());
        currentBackup.setBackupTime(LocalDateTime.of(2026, 6, 16, 10, 0));
        currentBackup.setFileName("shop-backup-current.shopbak");
        currentBackup.setFilePath(currentFile.toAbsolutePath().normalize().toString());
        currentBackup.setSchemaVersion("1.0.0");
        currentBackup.setBackupFormatVersion(2);
        when(backupRecordMapper.selectByFilePathVisible(currentFile.toAbsolutePath().normalize().toString(), 7L))
                .thenReturn(currentBackup);

        ShopBackupServiceImpl backupService = new ShopBackupServiceImpl();
        ReflectionTestUtils.setField(backupService, "backupRecordMapper", backupRecordMapper);
        ReflectionTestUtils.setField(backupService, "environment",
                new MockEnvironment().withProperty("shop.security.backup-dir", tempDir.toString()));
        ShopBackupFilePageReqVO reqVO = new ShopBackupFilePageReqVO();
        reqVO.setPageNo(1);
        reqVO.setPageSize(10);

        PageResult<ShopBackupFileRespVO> page = backupService.getBackupFilePage(reqVO);

        assertEquals(1L, page.getTotal());
        assertEquals(21L, page.getList().get(0).getRecordId());
        assertEquals("shop-backup-current.shopbak", page.getList().get(0).getFileName());
        assertTrue(page.getList().stream().noneMatch(file -> "shop-backup-other.shopbak".equals(file.getFileName())));
        assertTrue(page.getList().stream().noneMatch(file -> "shop-backup-system.shopbak".equals(file.getFileName())));
    }

    @Test
    void deleteBackup_rejectsNonManualBackup() {
        ShopBackupRecordMapper backupRecordMapper = mock(ShopBackupRecordMapper.class);
        ShopBackupRecordDO backup = new ShopBackupRecordDO();
        backup.setId(1L);
        backup.setSource(ShopBackupSourceEnum.BEFORE_RESTORE.getSource());
        when(backupRecordMapper.selectById(1L)).thenReturn(backup);

        ShopBackupServiceImpl backupService = new ShopBackupServiceImpl();
        ReflectionTestUtils.setField(backupService, "backupRecordMapper", backupRecordMapper);

        ServiceException exception = assertThrows(ServiceException.class, () -> backupService.deleteBackup(1L));

        assertEquals(SHOP_BACKUP_DELETE_ONLY_MANUAL.getCode(), exception.getCode());
    }

    @Test
    void createBackup_whenRecentManualBackupFileExistsWithoutPassword_requiresPassword() throws Exception {
        Path backupFile = tempDir.resolve("shop-backup-recent.shopbak");
        Files.writeString(backupFile, "{}", StandardCharsets.UTF_8);
        ShopBackupRecordMapper backupRecordMapper = mock(ShopBackupRecordMapper.class);
        ShopBackupRecordDO recentBackup = new ShopBackupRecordDO();
        recentBackup.setId(1L);
        recentBackup.setSource(ShopBackupSourceEnum.MANUAL.getSource());
        recentBackup.setStatus(ShopSecurityTaskStatusEnum.SUCCESS.getStatus());
        recentBackup.setBackupTime(LocalDateTime.now().minusHours(5));
        recentBackup.setFileName("shop-backup-recent.shopbak");
        recentBackup.setFilePath(backupFile.toString());
        when(backupRecordMapper.selectRecentManualList(any(LocalDateTime.class))).thenReturn(List.of(recentBackup));

        ShopBackupServiceImpl backupService = new ShopBackupServiceImpl();
        ReflectionTestUtils.setField(backupService, "backupRecordMapper", backupRecordMapper);
        ReflectionTestUtils.setField(backupService, "environment",
                new MockEnvironment().withProperty("spring.datasource.dynamic.datasource.master.password", "db-secret"));

        ServiceException exception = assertThrows(ServiceException.class,
                () -> backupService.createBackup(new cn.iocoder.yudao.module.shop.controller.admin.security.vo.ShopBackupCreateReqVO()));

        assertEquals(SHOP_BACKUP_RECENT_MANUAL_NEEDS_PASSWORD.getCode(), exception.getCode());
        assertTrue(exception.getMessage().contains("shop-backup-recent.shopbak"));
        ArgumentCaptor<LocalDateTime> beginTimeCaptor = ArgumentCaptor.forClass(LocalDateTime.class);
        verify(backupRecordMapper).selectRecentManualList(beginTimeCaptor.capture());
        assertTrue(beginTimeCaptor.getValue().isBefore(LocalDateTime.now().minusHours(5)));
        verify(backupRecordMapper, never()).insert(any(ShopBackupRecordDO.class));
    }

    @Test
    void createBackup_whenRecentManualBackupFileExistsWithWrongPassword_recordsFailureWithoutCreatingFile() throws Exception {
        Path backupFile = tempDir.resolve("shop-backup-recent.shopbak");
        Files.writeString(backupFile, "{}", StandardCharsets.UTF_8);
        ShopBackupRecordMapper backupRecordMapper = mock(ShopBackupRecordMapper.class);
        ShopBackupRecordDO recentBackup = new ShopBackupRecordDO();
        recentBackup.setId(1L);
        recentBackup.setSource(ShopBackupSourceEnum.MANUAL.getSource());
        recentBackup.setStatus(ShopSecurityTaskStatusEnum.SUCCESS.getStatus());
        recentBackup.setBackupTime(LocalDateTime.now().minusHours(1));
        recentBackup.setFileName("shop-backup-recent.shopbak");
        recentBackup.setFilePath(backupFile.toString());
        when(backupRecordMapper.selectRecentManualList(any(LocalDateTime.class))).thenReturn(List.of(recentBackup));
        when(backupRecordMapper.insert(any(ShopBackupRecordDO.class))).thenAnswer(invocation -> {
            ShopBackupRecordDO backup = invocation.getArgument(0);
            backup.setId(99L);
            return 1;
        });

        ShopBackupServiceImpl backupService = new ShopBackupServiceImpl();
        ReflectionTestUtils.setField(backupService, "backupRecordMapper", backupRecordMapper);
        ReflectionTestUtils.setField(backupService, "environment",
                new MockEnvironment().withProperty("spring.datasource.dynamic.datasource.master.password", "db-secret"));

        cn.iocoder.yudao.module.shop.controller.admin.security.vo.ShopBackupCreateReqVO reqVO =
                new cn.iocoder.yudao.module.shop.controller.admin.security.vo.ShopBackupCreateReqVO();
        reqVO.setDatabasePassword("wrong-secret");
        ServiceException exception = assertThrows(ServiceException.class,
                () -> backupService.createBackup(reqVO));

        assertTrue(exception.getMessage().contains("数据库密码错误"));
        ArgumentCaptor<ShopBackupRecordDO> backupCaptor = ArgumentCaptor.forClass(ShopBackupRecordDO.class);
        verify(backupRecordMapper).insert(backupCaptor.capture());
        assertEquals(ShopBackupSourceEnum.MANUAL.getSource(), backupCaptor.getValue().getSource());
        assertEquals(ShopSecurityTaskStatusEnum.FAILED.getStatus(), backupCaptor.getValue().getStatus());
        assertTrue(backupCaptor.getValue().getFailReason().contains("数据库密码错误"));
        assertTrue(backupCaptor.getValue().getFailReason().contains("shop-backup-recent.shopbak"));
        verify(backupRecordMapper, never()).updateById(any(ShopBackupRecordDO.class));
        verify(backupRecordMapper, never()).deleteById(anyLong());
    }

    @Test
    void deleteBackup_deletesFileButKeepsBackupRecord() throws Exception {
        Path backupFile = tempDir.resolve("shop-backup-manual.shopbak");
        Files.writeString(backupFile, "{}", StandardCharsets.UTF_8);
        ShopBackupRecordMapper backupRecordMapper = mock(ShopBackupRecordMapper.class);
        ShopBackupDeleteRecordMapper deleteRecordMapper = mock(ShopBackupDeleteRecordMapper.class);
        ShopBackupRecordDO backup = new ShopBackupRecordDO();
        backup.setId(1L);
        backup.setSource(ShopBackupSourceEnum.MANUAL.getSource());
        backup.setFileName("shop-backup-manual.shopbak");
        backup.setFilePath(backupFile.toString());
        when(backupRecordMapper.selectById(1L)).thenReturn(backup);

        ShopBackupServiceImpl backupService = new ShopBackupServiceImpl();
        ReflectionTestUtils.setField(backupService, "backupRecordMapper", backupRecordMapper);
        ReflectionTestUtils.setField(backupService, "backupDeleteRecordMapper", deleteRecordMapper);
        ReflectionTestUtils.setField(backupService, "objectMapper", new com.fasterxml.jackson.databind.ObjectMapper());
        ReflectionTestUtils.setField(backupService, "environment",
                new MockEnvironment().withProperty("shop.security.backup-dir", tempDir.toString()));

        backupService.deleteBackup(1L);

        ArgumentCaptor<ShopBackupDeleteRecordDO> captor = ArgumentCaptor.forClass(ShopBackupDeleteRecordDO.class);
        verify(deleteRecordMapper).insert(captor.capture());
        assertEquals(1, captor.getValue().getFileCount());
        assertEquals("[\"shop-backup-manual.shopbak\"]", captor.getValue().getFileList());
        assertFalse(Files.exists(backupFile));
        verify(backupRecordMapper, never()).deleteById(1L);
    }

    @Test
    void deleteBackupList_recordsDeletedFilesInOneDeleteRecord() throws Exception {
        Path firstFile = tempDir.resolve("shop-backup-first.shopbak");
        Path secondFile = tempDir.resolve("shop-backup-second.shopbak");
        Files.writeString(firstFile, "{}", StandardCharsets.UTF_8);
        Files.writeString(secondFile, "{}", StandardCharsets.UTF_8);
        ShopBackupRecordMapper backupRecordMapper = mock(ShopBackupRecordMapper.class);
        ShopBackupDeleteRecordMapper deleteRecordMapper = mock(ShopBackupDeleteRecordMapper.class);

        ShopBackupRecordDO firstBackup = new ShopBackupRecordDO();
        firstBackup.setId(1L);
        firstBackup.setSource(ShopBackupSourceEnum.MANUAL.getSource());
        firstBackup.setFileName("shop-backup-first.shopbak");
        firstBackup.setFilePath(firstFile.toString());
        ShopBackupRecordDO secondBackup = new ShopBackupRecordDO();
        secondBackup.setId(2L);
        secondBackup.setSource(ShopBackupSourceEnum.MANUAL.getSource());
        secondBackup.setFileName("shop-backup-second.shopbak");
        secondBackup.setFilePath(secondFile.toString());
        when(backupRecordMapper.selectById(1L)).thenReturn(firstBackup);
        when(backupRecordMapper.selectById(2L)).thenReturn(secondBackup);

        ShopBackupServiceImpl backupService = new ShopBackupServiceImpl();
        ReflectionTestUtils.setField(backupService, "backupRecordMapper", backupRecordMapper);
        ReflectionTestUtils.setField(backupService, "backupDeleteRecordMapper", deleteRecordMapper);
        ReflectionTestUtils.setField(backupService, "objectMapper", new com.fasterxml.jackson.databind.ObjectMapper());
        ReflectionTestUtils.setField(backupService, "environment",
                new MockEnvironment().withProperty("shop.security.backup-dir", tempDir.toString()));

        backupService.deleteBackupList(List.of(1L, 2L));

        ArgumentCaptor<ShopBackupDeleteRecordDO> captor = ArgumentCaptor.forClass(ShopBackupDeleteRecordDO.class);
        verify(deleteRecordMapper).insert(captor.capture());
        assertEquals(2, captor.getValue().getFileCount());
        assertEquals("[\"shop-backup-first.shopbak\",\"shop-backup-second.shopbak\"]", captor.getValue().getFileList());
        assertFalse(Files.exists(firstFile));
        assertFalse(Files.exists(secondFile));
        verify(backupRecordMapper, never()).deleteById(1L);
        verify(backupRecordMapper, never()).deleteById(2L);
        verify(backupRecordMapper, never()).deleteById(3L);
    }

    @Test
    void deleteBackupFile_deletesExistingLegacyFileWithoutBackupRecord() throws Exception {
        Path backupFile = tempDir.resolve("shop-backup-legacy.shopbak");
        Files.writeString(backupFile, "{}", StandardCharsets.UTF_8);
        ShopBackupRecordMapper backupRecordMapper = mock(ShopBackupRecordMapper.class);
        ShopBackupDeleteRecordMapper deleteRecordMapper = mock(ShopBackupDeleteRecordMapper.class);

        ShopBackupServiceImpl backupService = new ShopBackupServiceImpl();
        ReflectionTestUtils.setField(backupService, "backupRecordMapper", backupRecordMapper);
        ReflectionTestUtils.setField(backupService, "backupDeleteRecordMapper", deleteRecordMapper);
        ReflectionTestUtils.setField(backupService, "objectMapper", new com.fasterxml.jackson.databind.ObjectMapper());
        ReflectionTestUtils.setField(backupService, "environment",
                new MockEnvironment().withProperty("shop.security.backup-dir", tempDir.toString()));

        backupService.deleteBackupFile(backupFile.toString());

        ArgumentCaptor<ShopBackupDeleteRecordDO> captor = ArgumentCaptor.forClass(ShopBackupDeleteRecordDO.class);
        verify(deleteRecordMapper).insert(captor.capture());
        assertEquals(1, captor.getValue().getFileCount());
        assertEquals("[\"shop-backup-legacy.shopbak\"]", captor.getValue().getFileList());
        assertFalse(Files.exists(backupFile));
        verify(backupRecordMapper, never()).deleteById(any(Long.class));
    }

    @Test
    void deleteBackupFile_rejectsAutoBackupFileWithRecord() throws Exception {
        Path backupFile = tempDir.resolve("auto").resolve("2026-06").resolve("shop-backup-auto.shopbak");
        Files.createDirectories(backupFile.getParent());
        Files.writeString(backupFile, "{}", StandardCharsets.UTF_8);
        ShopBackupRecordMapper backupRecordMapper = mock(ShopBackupRecordMapper.class);
        ShopBackupDeleteRecordMapper deleteRecordMapper = mock(ShopBackupDeleteRecordMapper.class);
        ShopBackupRecordDO backup = new ShopBackupRecordDO();
        backup.setId(1L);
        backup.setSource(ShopBackupSourceEnum.AUTO.getSource());
        backup.setFileName("shop-backup-auto.shopbak");
        backup.setFilePath(backupFile.toString());
        when(backupRecordMapper.selectByFilePathVisible(backupFile.toAbsolutePath().normalize().toString(), null)).thenReturn(backup);

        ShopBackupServiceImpl backupService = new ShopBackupServiceImpl();
        ReflectionTestUtils.setField(backupService, "backupRecordMapper", backupRecordMapper);
        ReflectionTestUtils.setField(backupService, "backupDeleteRecordMapper", deleteRecordMapper);
        ReflectionTestUtils.setField(backupService, "objectMapper", new com.fasterxml.jackson.databind.ObjectMapper());
        ReflectionTestUtils.setField(backupService, "environment",
                new MockEnvironment().withProperty("shop.security.backup-dir", tempDir.toString()));

        ServiceException exception = assertThrows(ServiceException.class,
                () -> backupService.deleteBackupFile(backupFile.toString()));

        assertEquals(SHOP_BACKUP_DELETE_ONLY_MANUAL.getCode(), exception.getCode());
        assertTrue(Files.exists(backupFile));
        verify(deleteRecordMapper, never()).insert(any(ShopBackupDeleteRecordDO.class));
    }

    @Test
    void deleteBackupFile_rejectsAutoBackupFileWithoutRecord() throws Exception {
        Path backupFile = tempDir.resolve("auto").resolve("2026-06").resolve("shop-backup-auto-orphan.shopbak");
        Files.createDirectories(backupFile.getParent());
        Files.writeString(backupFile, "{}", StandardCharsets.UTF_8);
        ShopBackupRecordMapper backupRecordMapper = mock(ShopBackupRecordMapper.class);
        ShopBackupDeleteRecordMapper deleteRecordMapper = mock(ShopBackupDeleteRecordMapper.class);

        ShopBackupServiceImpl backupService = new ShopBackupServiceImpl();
        ReflectionTestUtils.setField(backupService, "backupRecordMapper", backupRecordMapper);
        ReflectionTestUtils.setField(backupService, "backupDeleteRecordMapper", deleteRecordMapper);
        ReflectionTestUtils.setField(backupService, "objectMapper", new com.fasterxml.jackson.databind.ObjectMapper());
        ReflectionTestUtils.setField(backupService, "environment",
                new MockEnvironment().withProperty("shop.security.backup-dir", tempDir.toString()));

        ServiceException exception = assertThrows(ServiceException.class,
                () -> backupService.deleteBackupFile(backupFile.toString()));

        assertEquals(SHOP_BACKUP_DELETE_ONLY_MANUAL.getCode(), exception.getCode());
        assertTrue(Files.exists(backupFile));
        verify(deleteRecordMapper, never()).insert(any(ShopBackupDeleteRecordDO.class));
    }

    @Test
    void deleteBackupFile_rejectsSourceDirectoryFileWithoutRecord() throws Exception {
        Path backupFile = tempDir.resolve("manual").resolve("2026-06").resolve("shop-backup-manual-orphan.shopbak");
        Files.createDirectories(backupFile.getParent());
        Files.writeString(backupFile, "{}", StandardCharsets.UTF_8);
        ShopBackupRecordMapper backupRecordMapper = mock(ShopBackupRecordMapper.class);
        ShopBackupDeleteRecordMapper deleteRecordMapper = mock(ShopBackupDeleteRecordMapper.class);

        ShopBackupServiceImpl backupService = new ShopBackupServiceImpl();
        ReflectionTestUtils.setField(backupService, "backupRecordMapper", backupRecordMapper);
        ReflectionTestUtils.setField(backupService, "backupDeleteRecordMapper", deleteRecordMapper);
        ReflectionTestUtils.setField(backupService, "objectMapper", new com.fasterxml.jackson.databind.ObjectMapper());
        ReflectionTestUtils.setField(backupService, "environment",
                new MockEnvironment().withProperty("shop.security.backup-dir", tempDir.toString()));

        ServiceException exception = assertThrows(ServiceException.class,
                () -> backupService.deleteBackupFile(backupFile.toString()));

        assertEquals(SHOP_BACKUP_DELETE_ONLY_MANUAL.getCode(), exception.getCode());
        assertTrue(Files.exists(backupFile));
        verify(deleteRecordMapper, never()).insert(any(ShopBackupDeleteRecordDO.class));
    }

    @Test
    void createAutoBackup_persistsAutoRecordWithVersionAndSuccessStatus() throws Exception {
        ShopBackupRecordMapper backupRecordMapper = mock(ShopBackupRecordMapper.class);
        JdbcTemplate jdbcTemplate = mock(JdbcTemplate.class);
        when(backupRecordMapper.insert(any(ShopBackupRecordDO.class))).thenAnswer(invocation -> {
            ShopBackupRecordDO backup = invocation.getArgument(0);
            backup.setId(88L);
            return 1;
        });
        when(jdbcTemplate.queryForObject(anyString(), eq(String.class))).thenReturn("1.0.0");
        when(jdbcTemplate.queryForMap(anyString()))
                .thenReturn(Map.of("Create Table", "CREATE TABLE `shop_mock` (`id` bigint)"));
        when(jdbcTemplate.queryForList(anyString())).thenReturn(List.of());

        ShopBackupServiceImpl backupService = new ShopBackupServiceImpl();
        ReflectionTestUtils.setField(backupService, "backupRecordMapper", backupRecordMapper);
        ReflectionTestUtils.setField(backupService, "jdbcTemplate", jdbcTemplate);
        ReflectionTestUtils.setField(backupService, "objectMapper", new com.fasterxml.jackson.databind.ObjectMapper());
        ReflectionTestUtils.setField(backupService, "environment", new MockEnvironment()
                .withProperty("shop.security.backup-dir", tempDir.toString())
                .withProperty("spring.datasource.dynamic.datasource.master.password", "db-secret"));

        Long backupId = backupService.createAutoBackup("定时自动备份");

        assertEquals(88L, backupId);
        ArgumentCaptor<ShopBackupRecordDO> insertCaptor = ArgumentCaptor.forClass(ShopBackupRecordDO.class);
        verify(backupRecordMapper).insert(insertCaptor.capture());
        ShopBackupRecordDO insertedBackup = insertCaptor.getValue();
        assertEquals(ShopBackupSourceEnum.AUTO.getSource(), insertedBackup.getSource());
        assertEquals("1.0.0", insertedBackup.getSchemaVersion());
        assertEquals(ShopBackupServiceImpl.CURRENT_BACKUP_FORMAT_VERSION, insertedBackup.getBackupFormatVersion());
        assertEquals(ShopSecurityTaskStatusEnum.PROCESSING.getStatus(), insertedBackup.getStatus());
        assertTrue(insertedBackup.getFilePath().contains("auto"));
        assertTrue(Files.exists(Path.of(insertedBackup.getFilePath())));

        ArgumentCaptor<ShopBackupRecordDO> updateCaptor = ArgumentCaptor.forClass(ShopBackupRecordDO.class);
        verify(backupRecordMapper).updateById(updateCaptor.capture());
        ShopBackupRecordDO updatedBackup = updateCaptor.getValue();
        assertEquals(88L, updatedBackup.getId());
        assertEquals("1.0.0", updatedBackup.getSchemaVersion());
        assertEquals(ShopBackupServiceImpl.CURRENT_BACKUP_FORMAT_VERSION, updatedBackup.getBackupFormatVersion());
        assertEquals(ShopSecurityTaskStatusEnum.SUCCESS.getStatus(), updatedBackup.getStatus());
        assertTrue(updatedBackup.getFileSize() > 0);
        assertTrue(updatedBackup.getContentHash().length() > 0);
    }

    @Test
    void cleanupExpiredBackupFiles_keepsCurrentAndPreviousMonthAndRecordsDeletedFiles() throws Exception {
        String oldMonth = LocalDate.now().minusMonths(2).format(DateTimeFormatter.ofPattern("yyyy-MM"));
        String currentMonth = LocalDate.now().format(DateTimeFormatter.ofPattern("yyyy-MM"));
        Path oldFile = tempDir.resolve("manual").resolve(oldMonth).resolve("shop-backup-old.shopbak");
        Path currentFile = tempDir.resolve("manual").resolve(currentMonth).resolve("shop-backup-current.shopbak");
        Files.createDirectories(oldFile.getParent());
        Files.createDirectories(currentFile.getParent());
        Files.writeString(oldFile, "{}", StandardCharsets.UTF_8);
        Files.writeString(currentFile, "{}", StandardCharsets.UTF_8);

        ShopBackupRecordMapper backupRecordMapper = mock(ShopBackupRecordMapper.class);
        ShopBackupDeleteRecordMapper deleteRecordMapper = mock(ShopBackupDeleteRecordMapper.class);
        ShopBackupServiceImpl backupService = new ShopBackupServiceImpl();
        ReflectionTestUtils.setField(backupService, "backupRecordMapper", backupRecordMapper);
        ReflectionTestUtils.setField(backupService, "backupDeleteRecordMapper", deleteRecordMapper);
        ReflectionTestUtils.setField(backupService, "objectMapper", new com.fasterxml.jackson.databind.ObjectMapper());
        ReflectionTestUtils.setField(backupService, "environment",
                new MockEnvironment().withProperty("shop.security.backup-dir", tempDir.toString()));

        backupService.cleanupExpiredBackupFiles(null);

        assertFalse(Files.exists(oldFile));
        assertTrue(Files.exists(currentFile));
        ArgumentCaptor<ShopBackupDeleteRecordDO> captor = ArgumentCaptor.forClass(ShopBackupDeleteRecordDO.class);
        verify(deleteRecordMapper).insert(captor.capture());
        assertEquals(1, captor.getValue().getFileCount());
        assertEquals("[\"shop-backup-old.shopbak\"]", captor.getValue().getFileList());
        verify(backupRecordMapper, never()).deleteById(any(Long.class));
    }

    @Test
    void cleanupExpiredBackupFiles_recordsZeroDeleteWhenNoExpiredFileExists() {
        ShopBackupRecordMapper backupRecordMapper = mock(ShopBackupRecordMapper.class);
        ShopBackupDeleteRecordMapper deleteRecordMapper = mock(ShopBackupDeleteRecordMapper.class);
        ShopBackupServiceImpl backupService = new ShopBackupServiceImpl();
        ReflectionTestUtils.setField(backupService, "backupRecordMapper", backupRecordMapper);
        ReflectionTestUtils.setField(backupService, "backupDeleteRecordMapper", deleteRecordMapper);
        ReflectionTestUtils.setField(backupService, "objectMapper", new com.fasterxml.jackson.databind.ObjectMapper());
        ReflectionTestUtils.setField(backupService, "environment",
                new MockEnvironment().withProperty("shop.security.backup-dir", tempDir.toString()));

        int count = backupService.cleanupExpiredBackupFiles(null);

        assertEquals(0, count);
        ArgumentCaptor<ShopBackupDeleteRecordDO> captor = ArgumentCaptor.forClass(ShopBackupDeleteRecordDO.class);
        verify(deleteRecordMapper).insert(captor.capture());
        assertEquals(20, captor.getValue().getSource());
        assertEquals(0, captor.getValue().getFileCount());
        assertEquals("[]", captor.getValue().getFileList());
        assertTrue(captor.getValue().getRemark().contains("未发现过期备份文件"));
        verify(backupRecordMapper, never()).deleteById(any(Long.class));
    }

    @Test
    void cleanupExpiredBackupFiles_usesConfiguredRetentionMonths() throws Exception {
        String twoMonthsAgo = LocalDate.now().minusMonths(2).format(DateTimeFormatter.ofPattern("yyyy-MM"));
        String threeMonthsAgo = LocalDate.now().minusMonths(3).format(DateTimeFormatter.ofPattern("yyyy-MM"));
        Path keptFile = tempDir.resolve("manual").resolve(twoMonthsAgo).resolve("shop-backup-kept.shopbak");
        Path expiredFile = tempDir.resolve("manual").resolve(threeMonthsAgo).resolve("shop-backup-expired.shopbak");
        Files.createDirectories(keptFile.getParent());
        Files.createDirectories(expiredFile.getParent());
        Files.writeString(keptFile, "{}", StandardCharsets.UTF_8);
        Files.writeString(expiredFile, "{}", StandardCharsets.UTF_8);

        ShopBackupRecordMapper backupRecordMapper = mock(ShopBackupRecordMapper.class);
        ShopBackupDeleteRecordMapper deleteRecordMapper = mock(ShopBackupDeleteRecordMapper.class);
        ShopSettingMapper settingMapper = mock(ShopSettingMapper.class);
        ShopSettingDO retentionSetting = new ShopSettingDO();
        retentionSetting.setKeyName("shop.backup.retention-months");
        retentionSetting.setSettingValue("3");
        when(settingMapper.selectByKeyName("shop.backup.retention-months")).thenReturn(retentionSetting);

        ShopBackupServiceImpl backupService = new ShopBackupServiceImpl();
        ReflectionTestUtils.setField(backupService, "backupRecordMapper", backupRecordMapper);
        ReflectionTestUtils.setField(backupService, "backupDeleteRecordMapper", deleteRecordMapper);
        ReflectionTestUtils.setField(backupService, "settingMapper", settingMapper);
        ReflectionTestUtils.setField(backupService, "objectMapper", new com.fasterxml.jackson.databind.ObjectMapper());
        ReflectionTestUtils.setField(backupService, "environment",
                new MockEnvironment().withProperty("shop.security.backup-dir", tempDir.toString()));

        backupService.cleanupExpiredBackupFiles(null);

        assertTrue(Files.exists(keptFile));
        assertFalse(Files.exists(expiredFile));
        ArgumentCaptor<ShopBackupDeleteRecordDO> captor = ArgumentCaptor.forClass(ShopBackupDeleteRecordDO.class);
        verify(deleteRecordMapper).insert(captor.capture());
        assertEquals(1, captor.getValue().getFileCount());
        assertEquals("[\"shop-backup-expired.shopbak\"]", captor.getValue().getFileList());
        assertTrue(captor.getValue().getRemark().contains("3 个月"));
    }

    private static Map<String, Object> row(Object... values) {
        Map<String, Object> row = new LinkedHashMap<>();
        for (int i = 0; i < values.length; i += 2) {
            row.put(String.valueOf(values[i]), values[i + 1]);
        }
        return row;
    }

}
