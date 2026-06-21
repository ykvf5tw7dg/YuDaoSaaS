package cn.iocoder.yudao.module.shop.service.security;

import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.security.core.service.SecurityFrameworkService;
import cn.iocoder.yudao.framework.security.core.util.SecurityFrameworkUtils;
import cn.iocoder.yudao.framework.tenant.core.context.TenantContextHolder;
import cn.iocoder.yudao.framework.tenant.core.util.TenantUtils;
import cn.iocoder.yudao.module.shop.controller.admin.security.vo.ShopRestoreCreateReqVO;
import cn.iocoder.yudao.module.shop.controller.admin.security.vo.ShopRestoreCreateRespVO;
import cn.iocoder.yudao.module.shop.controller.admin.security.vo.ShopRestorePageReqVO;
import cn.iocoder.yudao.module.shop.dal.dataobject.security.ShopBackupRecordDO;
import cn.iocoder.yudao.module.shop.dal.dataobject.security.ShopRestoreRecordDO;
import cn.iocoder.yudao.module.shop.dal.mysql.security.ShopRestoreRecordMapper;
import cn.iocoder.yudao.module.shop.enums.security.ShopSecurityTaskStatusEnum;
import cn.iocoder.yudao.module.shop.service.product.ShopProductPictureStorage;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.mzt.logapi.context.LogRecordContext;
import com.mzt.logapi.starter.annotation.LogRecord;
import jakarta.annotation.Resource;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Service;
import org.springframework.transaction.PlatformTransactionManager;
import org.springframework.transaction.support.TransactionTemplate;
import org.springframework.util.StringUtils;

import java.io.IOException;
import java.nio.file.StandardCopyOption;
import java.nio.file.Files;
import java.nio.file.Path;
import java.security.MessageDigest;
import java.time.Instant;
import java.time.LocalDateTime;
import java.time.YearMonth;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Base64;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.UUID;
import java.util.HexFormat;
import java.util.regex.Pattern;
import java.util.stream.Collectors;

import static cn.iocoder.yudao.framework.common.exception.util.ServiceExceptionUtil.exception;
import static cn.iocoder.yudao.module.shop.enums.ErrorCodeConstants.*;
import static cn.iocoder.yudao.module.shop.enums.ShopLogRecordConstants.*;

/**
 * Shop 数据恢复 Service 实现类。
 */
@Service
public class ShopRestoreServiceImpl implements ShopRestoreService {

    private static final Pattern SQL_IDENTIFIER = Pattern.compile("^[a-zA-Z0-9_]+$");
    private static final DateTimeFormatter SQL_TIME_FORMATTER = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
    private static final List<String> RESTORE_TABLES = ShopBackupModuleRegistry.SHOP_BUSINESS_TABLES;
    private static final List<String> DEFAULT_SHOP_RESTORE_MODULE_KEYS = List.of(
            ShopBackupServiceImpl.MODULE_SHOP_BUSINESS,
            ShopBackupServiceImpl.MODULE_SHOP_SECURITY
    );
    private static final Set<String> SUPPORTED_RESTORE_MODULE_KEYS = Set.of(
            ShopBackupServiceImpl.MODULE_SHOP_BUSINESS,
            ShopBackupServiceImpl.MODULE_SHOP_SECURITY,
            ShopBackupServiceImpl.MODULE_SHOP_SYSTEM,
            ShopBackupServiceImpl.MODULE_SYSTEM_IDENTITY,
            ShopBackupServiceImpl.MODULE_SYSTEM_DICT,
            ShopBackupServiceImpl.MODULE_INFRA_BASE,
            ShopBackupServiceImpl.MODULE_SYSTEM_AUDIT
    );
    public static final String PERMISSION_RESTORE_CREATE_SYSTEM = "shop:restore:create-system";

    @Resource
    private ShopBackupService backupService;
    @Resource
    private ShopRestoreRecordMapper restoreRecordMapper;
    @Resource
    private JdbcTemplate jdbcTemplate;
    @Resource
    private ObjectMapper objectMapper;
    @Resource
    private PlatformTransactionManager transactionManager;
    @Resource
    private ShopProductPictureStorage productPictureStorage;
    @Resource
    private SecurityFrameworkService securityFrameworkService;

    @Override
    @LogRecord(type = SHOP_RESTORE_TYPE, subType = SHOP_RESTORE_CREATE_SUB_TYPE, bizNo = "{{#restore.id}}",
            success = "创建数据恢复 {{#restore.id}}")
    public ShopRestoreCreateRespVO createRestore(ShopRestoreCreateReqVO createReqVO) {
        ShopRestoreRecordDO restore = new ShopRestoreRecordDO();
        restore.setBackupRecordId(createReqVO.getBackupRecordId());
        restore.setFilePath(initialRestoreFilePath(createReqVO));
        restore.setRestoreTime(LocalDateTime.now());
        restore.setStatus(ShopSecurityTaskStatusEnum.PROCESSING.getStatus());
        restore.setOperatorId(getOperatorId());
        restore.setRemark(createReqVO.getRemark());
        restoreRecordMapper.insert(restore);
        LogRecordContext.putVariable("restore", restore);

        ShopBackupRecordDO backup = null;
        ShopBackupServiceImpl.BackupSnapshot snapshot = null;
        ShopBackupService.BeforeRestoreBackupResult beforeBackupResult = null;
        try {
            RestoreBackupSource restoreSource = resolveRestoreBackupSource(createReqVO);
            backup = restoreSource.backup();
            Path backupPath = restoreSource.path();
            updateRestoreSourceInfo(restore.getId(), backup, backupPath);

            snapshot = readBackupSnapshot(backup, backupPath, createReqVO.getDatabasePassword());
            String schemaVersion = snapshotSchemaVersion(snapshot, backup);
            validateBackupFormatVersion(snapshot);
            validateBackupSchemaVersion(schemaVersion);
            RestoreSelection restoreSelection = resolveRestoreSelection(createReqVO);
            validateSnapshotTextReadable(selectRestoreTables(snapshot, restoreSelection));
            beforeBackupResult = createBeforeRestoreBackup(createReqVO,
                    "恢复前自动备份：" + backupFileName(backup, backupPath), restoreSelection);
            updateRestoreProcessingInfo(restore.getId(), beforeBackupResult.id(), schemaVersion);

            RestoreAssetResult assetResult = shouldRestoreProductPictures(restoreSelection)
                    ? restoreImageAssets(snapshot, restore.getId())
                    : new RestoreAssetResult(0, 0, 0);
            RestoreResult result = executeRestoreData(snapshot, restoreSelection);
            int quarantinedCount = shouldRestoreProductPictures(restoreSelection)
                    ? quarantineUnusedProductPictures(snapshot, restore.getId())
                    : 0;
            ShopRestoreRecordDO updateObj = new ShopRestoreRecordDO();
            updateObj.setId(restore.getId());
            updateObj.setStatus(ShopSecurityTaskStatusEnum.SUCCESS.getStatus());
            updateObj.setSchemaVersion(schemaVersion);
            updateObj.setRemark(buildSuccessRemark(createReqVO.getRemark(), result, assetResult, quarantinedCount,
                    beforeBackupResult));
            restoreRecordMapper.updateById(updateObj);
            return buildCreateResp(restore.getId(), beforeBackupResult);
        } catch (Exception ex) {
            deleteBeforeRestoreBackupQuietly(beforeBackupResult);
            ShopRestoreRecordDO updateObj = new ShopRestoreRecordDO();
            updateObj.setId(restore.getId());
            updateObj.setStatus(ShopSecurityTaskStatusEnum.FAILED.getStatus());
            updateObj.setSchemaVersion(snapshot != null ? snapshotSchemaVersion(snapshot, backup)
                    : (backup != null ? backup.getSchemaVersion() : null));
            String failureReason = toChineseFailureReason(ex);
            updateObj.setFailReason(limit(failureReason, 1000));
            restoreRecordMapper.updateById(updateObj);
            throw exception(SHOP_RESTORE_FAILED, failureReason);
        }
    }

    @Override
    public PageResult<ShopRestoreRecordDO> getRestorePage(ShopRestorePageReqVO pageReqVO) {
        Long tenantId = TenantContextHolder.getTenantId();
        return TenantUtils.executeIgnore(() -> restoreRecordMapper.selectVisiblePage(pageReqVO, tenantId));
    }

    @Override
    public void validateRestorePassword(ShopRestoreCreateReqVO createReqVO) {
        RestoreBackupSource restoreSource = resolveRestoreBackupSource(createReqVO);
        try {
            ShopBackupServiceImpl.BackupSnapshot snapshot = readBackupSnapshot(restoreSource.backup(), restoreSource.path(),
                    createReqVO.getDatabasePassword());
            validateBackupFormatVersion(snapshot);
            validateBackupSchemaVersion(snapshotSchemaVersion(snapshot, restoreSource.backup()));
        } catch (Exception ex) {
            throw exception(SHOP_RESTORE_FAILED, toChineseFailureReason(ex));
        }
    }

    private RestoreSelection resolveRestoreSelection(ShopRestoreCreateReqVO createReqVO) {
        boolean systemRestoreAllowed = hasSystemRestorePermission();
        String restoreMode = StringUtils.hasText(createReqVO.getRestoreMode())
                ? createReqVO.getRestoreMode()
                : ShopBackupServiceImpl.BACKUP_SCOPE_SHOP_SYSTEM;
        if (ShopBackupServiceImpl.BACKUP_SCOPE_FULL_SYSTEM.equals(restoreMode) && systemRestoreAllowed) {
            boolean restoreAllTenants = Boolean.TRUE.equals(createReqVO.getRestoreAllTenants());
            Long restoreTenantId = restoreAllTenants ? null : createReqVO.getRestoreTenantId();
            if (!restoreAllTenants && restoreTenantId == null) {
                throw new IllegalStateException("Shop restore tenant or all tenant selection is required for full system restore");
            }
            return new RestoreSelection(ShopBackupServiceImpl.BACKUP_SCOPE_FULL_SYSTEM,
                    List.of(ShopBackupServiceImpl.MODULE_FULL_SYSTEM), true, restoreTenantId);
        }
        List<String> moduleKeys = createReqVO.getModuleKeys() == null || createReqVO.getModuleKeys().isEmpty()
                ? DEFAULT_SHOP_RESTORE_MODULE_KEYS
                : sanitizeRestoreModuleKeys(createReqVO.getModuleKeys());
        if (!systemRestoreAllowed) {
            moduleKeys = moduleKeys.stream()
                    .filter(moduleKey -> ShopBackupServiceImpl.MODULE_SHOP_BUSINESS.equals(moduleKey)
                            || ShopBackupServiceImpl.MODULE_SHOP_SECURITY.equals(moduleKey))
                    .toList();
            if (moduleKeys.isEmpty()) {
                moduleKeys = DEFAULT_SHOP_RESTORE_MODULE_KEYS;
            }
        }
        String backupScope = ShopBackupServiceImpl.BACKUP_SCOPE_CUSTOM.equals(restoreMode)
                ? ShopBackupServiceImpl.BACKUP_SCOPE_CUSTOM
                : ShopBackupServiceImpl.BACKUP_SCOPE_SHOP_SYSTEM;
        Long restoreTenantId = TenantContextHolder.getTenantId();
        if (systemRestoreAllowed && ShopBackupServiceImpl.BACKUP_SCOPE_CUSTOM.equals(backupScope)) {
            if (Boolean.TRUE.equals(createReqVO.getRestoreAllTenants())) {
                restoreTenantId = null;
            } else if (createReqVO.getRestoreTenantId() != null) {
                restoreTenantId = createReqVO.getRestoreTenantId();
            }
        }
        return new RestoreSelection(backupScope, moduleKeys, false, restoreTenantId);
    }

    private boolean hasSystemRestorePermission() {
        return securityFrameworkService != null
                && securityFrameworkService.hasPermission(PERMISSION_RESTORE_CREATE_SYSTEM);
    }

    private List<String> sanitizeRestoreModuleKeys(List<String> moduleKeys) {
        List<String> sanitized = moduleKeys.stream()
                .filter(StringUtils::hasText)
                .filter(SUPPORTED_RESTORE_MODULE_KEYS::contains)
                .distinct()
                .toList();
        return sanitized.isEmpty() ? DEFAULT_SHOP_RESTORE_MODULE_KEYS : sanitized;
    }

    private ShopBackupService.BeforeRestoreBackupResult createBeforeRestoreBackup(ShopRestoreCreateReqVO createReqVO,
                                                                                  String remark,
                                                                                  RestoreSelection selection) {
        return backupService.createBeforeRestoreBackupWithResult(remark, selection.backupScope(), selection.moduleKeys());
    }

    private boolean shouldRestoreProductPictures(RestoreSelection selection) {
        return selection.fullSystem() || selection.moduleKeys().contains(ShopBackupServiceImpl.MODULE_SHOP_BUSINESS);
    }

    private RestoreBackupSource resolveRestoreBackupSource(ShopRestoreCreateReqVO createReqVO) {
        if (StringUtils.hasText(createReqVO.getFilePath())) {
            Path backupPath = backupService.resolveExistingBackupFile(createReqVO.getFilePath());
            ShopBackupRecordDO backup = backupService.getBackupByFilePath(backupPath.toString());
            if (backup == null) {
                throw exception(SHOP_BACKUP_NOT_EXISTS);
            }
            validateBackupRecordIfPresent(backup);
            return new RestoreBackupSource(backup, backupPath);
        }
        if (createReqVO.getBackupRecordId() == null) {
            throw exception(SHOP_BACKUP_NOT_EXISTS);
        }
        ShopBackupRecordDO backup = backupService.getBackup(createReqVO.getBackupRecordId());
        if (backup == null) {
            throw exception(SHOP_BACKUP_NOT_EXISTS);
        }
        validateBackupRecordIfPresent(backup);
        Path backupPath = Path.of(backup.getFilePath());
        if (!Files.exists(backupPath)) {
            throw exception(SHOP_BACKUP_FILE_NOT_EXISTS);
        }
        return new RestoreBackupSource(backup, backupPath);
    }

    private String initialRestoreFilePath(ShopRestoreCreateReqVO createReqVO) {
        if (StringUtils.hasText(createReqVO.getFilePath())) {
            return limit(createReqVO.getFilePath(), 512);
        }
        if (createReqVO.getBackupRecordId() != null) {
            return "backup-record:" + createReqVO.getBackupRecordId();
        }
        return "unknown-backup-file";
    }

    private void validateBackupRecordIfPresent(ShopBackupRecordDO backup) {
        if (backup != null && !ShopSecurityTaskStatusEnum.SUCCESS.getStatus().equals(backup.getStatus())) {
            throw exception(SHOP_RESTORE_BACKUP_NOT_SUCCESS);
        }
    }

    private ShopBackupServiceImpl.BackupSnapshot readBackupSnapshot(ShopBackupRecordDO backup, Path backupPath,
                                                                    String databasePassword) {
        try {
            boolean encrypted = backup != null ? Boolean.TRUE.equals(backup.getEncrypted())
                    : ShopBackupCrypto.isEncryptedBackup(backupPath);
            return encrypted
                    ? ShopBackupCrypto.decryptFromFile(objectMapper, backupPath, ShopBackupServiceImpl.BackupSnapshot.class, databasePassword)
                    : objectMapper.readValue(backupPath.toFile(), ShopBackupServiceImpl.BackupSnapshot.class);
        } catch (Exception ex) {
            throw new IllegalStateException(toChineseFailureReason(ex), ex);
        }
    }

    private void validateBackupFormatVersion(ShopBackupServiceImpl.BackupSnapshot snapshot) {
        Integer formatVersion = snapshot.getBackupFormatVersion();
        if (formatVersion == null) {
            return;
        }
        if (formatVersion > ShopBackupServiceImpl.CURRENT_BACKUP_FORMAT_VERSION) {
            throw new IllegalStateException("备份文件格式版本不支持：" + formatVersion);
        }
    }

    private void validateBackupSchemaVersion(String backupSchemaVersion) {
        String currentSchemaVersion = backupService.getCurrentSchemaVersion();
        if (!StringUtils.hasText(currentSchemaVersion) || !StringUtils.hasText(backupSchemaVersion)) {
            return;
        }
        if (!currentSchemaVersion.equals(backupSchemaVersion)) {
            throw new IllegalStateException("备份版本与当前 Shop 版本不一致：备份版本 "
                    + backupSchemaVersion + "，当前版本 " + currentSchemaVersion);
        }
    }

    private RestoreResult executeRestoreData(ShopBackupServiceImpl.BackupSnapshot snapshot, RestoreSelection selection) {
        if (transactionManager == null) {
            return restoreBackupFile(snapshot, selection);
        }
        RestoreResult result = new TransactionTemplate(transactionManager).execute(status -> restoreBackupFile(snapshot, selection));
        if (result == null) {
            throw new IllegalStateException("数据恢复事务未返回结果");
        }
        return result;
    }

    private void validateSnapshotTextReadable(List<ShopBackupServiceImpl.TableSnapshot> tables) {
        if (tables == null) {
            return;
        }
        for (ShopBackupServiceImpl.TableSnapshot table : tables) {
            if (table.getRows() == null) {
                continue;
            }
            for (Map<String, Object> row : table.getRows()) {
                for (Map.Entry<String, Object> entry : row.entrySet()) {
                    if (entry.getValue() instanceof String text && containsUnreadableReplacementText(text)) {
                        throw new IllegalStateException("备份文件疑似字符集损坏，字段 "
                                + table.getName() + "." + entry.getKey() + " 含乱码：" + abbreviate(text));
                    }
                }
            }
        }
    }

    private boolean containsUnreadableReplacementText(String text) {
        return text != null && text.indexOf('\uFFFD') >= 0;
    }

    private String abbreviate(String text) {
        if (text == null) {
            return "";
        }
        return text.length() <= 40 ? text : text.substring(0, 40) + "...";
    }

    private RestoreResult restoreBackupFile(ShopBackupServiceImpl.BackupSnapshot snapshot, RestoreSelection selection) {
        List<ShopBackupServiceImpl.TableSnapshot> restoreTables = selectRestoreTables(snapshot, selection);
        List<ShopBackupServiceImpl.TableSnapshot> wholeTables = restoreTables.stream()
                .filter(table -> shouldRestoreWholeTable(table, selection))
                .toList();
        List<ShopBackupServiceImpl.TableSnapshot> scopedTables = restoreTables.stream()
                .filter(table -> !shouldRestoreWholeTable(table, selection))
                .toList();
        int restoredCount = restoreWholeTables(wholeTables);
        restoredCount += restoreScopedTables(scopedTables, selection);
        return new RestoreResult(restoreTables.size(), restoredCount);
    }

    private int restoreWholeTables(List<ShopBackupServiceImpl.TableSnapshot> restoreTables) {
        String restoreToken = UUID.randomUUID().toString().replace("-", "").substring(0, 8);
        Map<String, String> tempTableNames = restoreTables.stream()
                .collect(Collectors.toMap(ShopBackupServiceImpl.TableSnapshot::getName,
                        table -> "shop_restore_tmp_" + restoreToken + "_" + table.getName()));
        Map<String, String> oldTableNames = restoreTables.stream()
                .collect(Collectors.toMap(ShopBackupServiceImpl.TableSnapshot::getName,
                        table -> "shop_restore_old_" + restoreToken + "_" + table.getName()));
        int restoredCount = 0;
        boolean swapped = false;
        try {
            for (ShopBackupServiceImpl.TableSnapshot table : restoreTables) {
                String tempTableName = tempTableNames.get(table.getName());
                createStagingTable(table, tempTableName);
                for (Map<String, Object> row : safeRows(table)) {
                    insertRow(tempTableName, row);
                    restoredCount++;
                }
            }
            dropTablesQuietly(new ArrayList<>(oldTableNames.values()));
            swapStagingTables(restoreTables, tempTableNames, oldTableNames);
            swapped = true;
            dropTablesQuietly(new ArrayList<>(oldTableNames.values()));
            return restoredCount;
        } finally {
            if (!swapped) {
                dropTablesQuietly(new ArrayList<>(tempTableNames.values()));
            }
        }
    }

    private int restoreScopedTables(List<ShopBackupServiceImpl.TableSnapshot> restoreTables, RestoreSelection selection) {
        if (restoreTables.isEmpty()) {
            return 0;
        }
        restoreTables.stream()
                .sorted(Comparator.comparingInt(table -> scopedDeletePriority(table.getName())))
                .forEach(table -> jdbcTemplate.update(scopedDeleteSql(table.getName(), selection)));
        int restoredCount = 0;
        Set<String> shopMenuIds = resolveShopMenuIds(restoreTables);
        for (ShopBackupServiceImpl.TableSnapshot table : restoreTables.stream()
                .sorted(Comparator.comparingInt(table -> scopedInsertPriority(table.getName())))
                .toList()) {
            for (Map<String, Object> row : scopedRows(table, shopMenuIds, selection)) {
                insertRow(table.getName(), row);
                restoredCount++;
            }
        }
        return restoredCount;
    }

    private List<ShopBackupServiceImpl.TableSnapshot> selectRestoreTables(ShopBackupServiceImpl.BackupSnapshot snapshot,
                                                                          RestoreSelection selection) {
        if (snapshot == null || snapshot.getTables() == null) {
            return List.of();
        }
        return snapshot.getTables().stream()
                .filter(table -> shouldRestoreTable(table, selection))
                .peek(table -> validateSqlIdentifier(table.getName()))
                .toList();
    }

    private boolean shouldRestoreTable(ShopBackupServiceImpl.TableSnapshot table, RestoreSelection selection) {
        if (table == null || !StringUtils.hasText(table.getName())) {
            return false;
        }
        if (selection.fullSystem()) {
            return true;
        }
        if (StringUtils.hasText(table.getModuleKey())) {
            return selection.moduleKeys().contains(table.getModuleKey());
        }
        return RESTORE_TABLES.contains(table.getName());
    }

    private boolean shouldRestoreWholeTable(ShopBackupServiceImpl.TableSnapshot table, RestoreSelection selection) {
        if (isTenantScopedShopTable(table.getName()) && selection.restoreTenantId() != null) {
            return false;
        }
        return selection.fullSystem() || isTenantScopedShopTable(table.getName());
    }

    private String scopedDeleteSql(String tableName, RestoreSelection selection) {
        validateSqlIdentifier(tableName);
        if (isTenantScopedShopTable(tableName) && selection.restoreTenantId() != null) {
            return "DELETE FROM `" + tableName + "` WHERE `tenant_id` = " + selection.restoreTenantId();
        }
        return switch (tableName) {
            case "system_role_menu" -> "DELETE FROM `system_role_menu` WHERE `menu_id` IN (SELECT `id` FROM `system_menu` WHERE "
                    + shopMenuWhereSql() + ")";
            case "system_menu" -> "DELETE FROM `system_menu` WHERE " + shopMenuWhereSql();
            case "infra_job" -> "DELETE FROM `infra_job` WHERE `handler_name` LIKE 'shop%'";
            case "system_dict_data" -> "DELETE FROM `system_dict_data` WHERE `dict_type` LIKE 'shop_%'";
            case "system_dict_type" -> "DELETE FROM `system_dict_type` WHERE `type` LIKE 'shop_%'";
            default -> throw new IllegalArgumentException("不支持按范围恢复表：" + tableName);
        };
    }

    private String shopMenuWhereSql() {
        return "`id` BETWEEN 800000 AND 800999"
                + " OR `permission` LIKE 'shop:%'"
                + " OR `component` LIKE 'shop/%'"
                + " OR `path` = 'shop'"
                + " OR `path` LIKE 'shop/%'";
    }

    private boolean isTenantScopedShopTable(String tableName) {
        return tableName != null
                && tableName.startsWith("shop_")
                && !"shop_schema_version".equals(tableName);
    }

    private int scopedDeletePriority(String tableName) {
        return switch (tableName) {
            case "system_role_menu", "system_dict_data" -> 0;
            case "shop_sale_order_item", "shop_purchase_order_item", "shop_purchase_payment_record",
                    "shop_member_point_record", "shop_stock_record" -> 0;
            case "shop_sale_order", "shop_purchase_order" -> 1;
            default -> 10;
        };
    }

    private int scopedInsertPriority(String tableName) {
        return switch (tableName) {
            case "system_menu", "system_dict_type" -> 0;
            case "shop_category", "shop_member", "shop_point_rule", "shop_setting", "shop_supplier" -> 0;
            case "shop_product", "shop_sale_order", "shop_purchase_order" -> 1;
            case "shop_sale_order_item", "shop_purchase_order_item", "shop_purchase_payment_record",
                    "shop_member_point_record", "shop_stock_record" -> 2;
            default -> 10;
        };
    }

    private List<Map<String, Object>> safeRows(ShopBackupServiceImpl.TableSnapshot table) {
        return table.getRows() == null ? List.of() : table.getRows();
    }

    private List<Map<String, Object>> scopedRows(ShopBackupServiceImpl.TableSnapshot table, Set<String> shopMenuIds,
                                                 RestoreSelection selection) {
        return safeRows(table).stream()
                .filter(row -> matchesScopedRow(table.getName(), row, shopMenuIds, selection))
                .toList();
    }

    private boolean matchesScopedRow(String tableName, Map<String, Object> row, Set<String> shopMenuIds,
                                     RestoreSelection selection) {
        if (isTenantScopedShopTable(tableName) && selection.restoreTenantId() != null) {
            return sameLong(row.get("tenant_id"), selection.restoreTenantId());
        }
        return switch (tableName) {
            case "system_menu" -> isShopMenuRow(row);
            case "system_role_menu" -> shopMenuIds.contains(String.valueOf(row.get("menu_id")));
            case "infra_job" -> startsWith(row.get("handler_name"), "shop");
            case "system_dict_type" -> startsWith(row.get("type"), "shop_");
            case "system_dict_data" -> startsWith(row.get("dict_type"), "shop_");
            default -> true;
        };
    }

    private boolean sameLong(Object value, Long expected) {
        if (value == null || expected == null) {
            return false;
        }
        if (value instanceof Number number) {
            return number.longValue() == expected;
        }
        try {
            return Long.parseLong(String.valueOf(value)) == expected;
        } catch (NumberFormatException ex) {
            return false;
        }
    }

    private Set<String> resolveShopMenuIds(List<ShopBackupServiceImpl.TableSnapshot> restoreTables) {
        return restoreTables.stream()
                .filter(table -> "system_menu".equals(table.getName()))
                .flatMap(table -> safeRows(table).stream())
                .filter(this::isShopMenuRow)
                .map(row -> row.get("id"))
                .filter(value -> value != null)
                .map(String::valueOf)
                .collect(Collectors.toCollection(LinkedHashSet::new));
    }

    private boolean isShopMenuRow(Map<String, Object> row) {
        Object id = row.get("id");
        return (id != null && isShopMenuId(id))
                || startsWith(row.get("permission"), "shop:")
                || startsWith(row.get("component"), "shop/")
                || "shop".equals(String.valueOf(row.get("path")))
                || startsWith(row.get("path"), "shop/");
    }

    private boolean isShopMenuId(Object value) {
        if (value instanceof Number number) {
            long id = number.longValue();
            return id >= 800000 && id <= 800999;
        }
        try {
            long id = Long.parseLong(String.valueOf(value));
            return id >= 800000 && id <= 800999;
        } catch (NumberFormatException ex) {
            return false;
        }
    }

    private boolean startsWith(Object value, String prefix) {
        return value != null && String.valueOf(value).startsWith(prefix);
    }

    private void validateSqlIdentifier(String name) {
        if (!SQL_IDENTIFIER.matcher(name).matches()) {
            throw new IllegalArgumentException("非法数据库标识：" + name);
        }
    }

    private void dropTableIfExists(String tableName) {
        validateSqlIdentifier(tableName);
        jdbcTemplate.execute("DROP TABLE IF EXISTS `" + tableName + "`");
    }

    private void createStagingTable(ShopBackupServiceImpl.TableSnapshot table, String tempTableName) {
        validateSqlIdentifier(tempTableName);
        dropTableIfExists(tempTableName);
        if (hasCreateSql(table)) {
            jdbcTemplate.execute(rewriteCreateTableSql(table, tempTableName));
            return;
        }
        jdbcTemplate.execute("CREATE TABLE `" + tempTableName + "` LIKE `" + table.getName() + "`");
    }

    private boolean hasCreateSql(ShopBackupServiceImpl.TableSnapshot table) {
        return table != null && table.getCreateSql() != null && !table.getCreateSql().isBlank();
    }

    private void validateCreateSql(String tableName, String createSql) {
        String normalized = createSql.trim().replaceAll("\\s+", " ").toLowerCase();
        String plainPrefix = "create table `" + tableName.toLowerCase() + "`";
        String ifNotExistsPrefix = "create table if not exists `" + tableName.toLowerCase() + "`";
        if (!normalized.startsWith(plainPrefix) && !normalized.startsWith(ifNotExistsPrefix)) {
            throw new IllegalArgumentException("备份文件中的建表语句与表名不匹配：" + tableName);
        }
        if (normalized.contains(";")) {
            throw new IllegalArgumentException("备份文件中的建表语句包含非法分号：" + tableName);
        }
    }

    private String rewriteCreateTableSql(ShopBackupServiceImpl.TableSnapshot table, String tempTableName) {
        validateCreateSql(table.getName(), table.getCreateSql());
        String pattern = "(?i)^CREATE\\s+TABLE\\s+(IF\\s+NOT\\s+EXISTS\\s+)?`"
                + Pattern.quote(table.getName()) + "`";
        return table.getCreateSql().trim().replaceFirst(pattern, "CREATE TABLE `" + tempTableName + "`");
    }

    private void swapStagingTables(List<ShopBackupServiceImpl.TableSnapshot> restoreTables,
                                   Map<String, String> tempTableNames,
                                   Map<String, String> oldTableNames) {
        if (restoreTables.isEmpty()) {
            return;
        }
        String renameSql = restoreTables.stream()
                .flatMap(table -> List.of(
                        "`" + table.getName() + "` TO `" + oldTableNames.get(table.getName()) + "`",
                        "`" + tempTableNames.get(table.getName()) + "` TO `" + table.getName() + "`"
                ).stream())
                .collect(Collectors.joining(", ", "RENAME TABLE ", ""));
        jdbcTemplate.execute(renameSql);
    }

    private void dropTablesQuietly(List<String> tableNames) {
        Collections.reverse(tableNames);
        for (String tableName : tableNames) {
            try {
                dropTableIfExists(tableName);
            } catch (Exception ignored) {
                // 清理临时表失败不允许遮蔽原始恢复结果；正式表在切换前不会被删除。
            }
        }
    }

    private void insertRow(String tableName, Map<String, Object> row) {
        validateSqlIdentifier(tableName);
        List<String> columns = new ArrayList<>(row.keySet());
        columns.forEach(this::validateColumn);
        String columnSql = columns.stream().map(this::quoteColumn).collect(Collectors.joining(", "));
        String valueSql = columns.stream().map(column -> "?").collect(Collectors.joining(", "));
        Object[] values = columns.stream()
                .map(column -> normalizeRestoreValue(column, row.get(column)))
                .toArray();
        jdbcTemplate.update("INSERT INTO `" + tableName + "` (" + columnSql + ") VALUES (" + valueSql + ")", values);
    }

    private void validateColumn(String column) {
        if (!SQL_IDENTIFIER.matcher(column).matches()) {
            throw new IllegalArgumentException("非法字段名：" + column);
        }
    }

    private String quoteColumn(String column) {
        return "`" + column + "`";
    }

    private Object normalizeRestoreValue(String column, Object value) {
        if (value == null || !isTemporalColumn(column)) {
            return value;
        }
        if (value instanceof Number number) {
            return formatEpochMillis(number.longValue());
        }
        if (value instanceof String text) {
            String trimmed = text.trim();
            if (trimmed.matches("^\\d{12,}$")) {
                return formatEpochMillis(Long.parseLong(trimmed));
            }
        }
        return value;
    }

    private boolean isTemporalColumn(String column) {
        String lowerColumn = column.toLowerCase();
        return lowerColumn.endsWith("_time") || lowerColumn.endsWith("_date");
    }

    private String formatEpochMillis(long epochMillis) {
        return LocalDateTime.ofInstant(Instant.ofEpochMilli(epochMillis), ZoneId.systemDefault()).format(SQL_TIME_FORMATTER);
    }

    private RestoreAssetResult restoreImageAssets(ShopBackupServiceImpl.BackupSnapshot snapshot, Long restoreId) {
        if (productPictureStorage == null || snapshot.getImageAssets() == null || snapshot.getImageAssets().isEmpty()) {
            return new RestoreAssetResult(0, 0, 0);
        }
        int restored = 0;
        int skipped = 0;
        int missing = 0;
        for (ShopBackupServiceImpl.ImageAssetSnapshot asset : snapshot.getImageAssets()) {
            if (Boolean.TRUE.equals(asset.getMissing()) || !StringUtils.hasText(asset.getContentBase64())) {
                missing++;
                continue;
            }
            Path targetPath = productPictureStorage.resolveLocalFile(asset.getImageUrl());
            if (targetPath == null) {
                missing++;
                continue;
            }
            try {
                byte[] bytes = Base64.getDecoder().decode(asset.getContentBase64());
                Files.createDirectories(targetPath.getParent());
                if (Files.exists(targetPath) && asset.getSha256() != null
                        && asset.getSha256().equals(sha256Hex(Files.readAllBytes(targetPath)))) {
                    skipped++;
                    continue;
                }
                if (Files.exists(targetPath)) {
                    moveToQuarantine(targetPath, "overwritten", restoreId);
                }
                Files.write(targetPath, bytes);
                restored++;
            } catch (Exception ex) {
                throw new IllegalStateException("恢复商品图片失败：" + asset.getFileName(), ex);
            }
        }
        return new RestoreAssetResult(restored, skipped, missing);
    }

    private int quarantineUnusedProductPictures(ShopBackupServiceImpl.BackupSnapshot snapshot, Long restoreId) {
        if (productPictureStorage == null || productPictureStorage.getBaseDir() == null
                || !Files.exists(productPictureStorage.getBaseDir())) {
            return 0;
        }
        Set<String> referencedImageUrls = collectReferencedImageUrls(snapshot);
        int quarantinedCount = 0;
        try (var stream = Files.list(productPictureStorage.getBaseDir())) {
            List<Path> unusedFiles = stream
                    .filter(Files::isRegularFile)
                    .filter(path -> {
                        String imageUrl = productPictureStorage.toImageUrl(path);
                        return imageUrl != null && !referencedImageUrls.contains(imageUrl);
                    })
                    .toList();
            for (Path unusedFile : unusedFiles) {
                moveToQuarantine(unusedFile, "product-picture", restoreId);
                quarantinedCount++;
            }
        } catch (IOException ex) {
            throw new IllegalStateException("隔离未引用商品图片失败", ex);
        }
        return quarantinedCount;
    }

    private Set<String> collectReferencedImageUrls(ShopBackupServiceImpl.BackupSnapshot snapshot) {
        Set<String> imageUrls = new HashSet<>();
        if (snapshot == null || snapshot.getTables() == null) {
            return imageUrls;
        }
        for (ShopBackupServiceImpl.TableSnapshot table : snapshot.getTables()) {
            if (table.getRows() == null) {
                continue;
            }
            for (Map<String, Object> row : table.getRows()) {
                row.values().stream()
                        .filter(String.class::isInstance)
                        .map(String.class::cast)
                        .filter(value -> value.startsWith("/product-picture/"))
                        .forEach(imageUrls::add);
            }
        }
        return imageUrls;
    }

    private void moveToQuarantine(Path sourcePath, String group, Long restoreId) throws IOException {
        Path quarantineDir = backupService.getBackupRootDir()
                .resolve("quarantine")
                .resolve(group)
                .resolve(YearMonth.now().format(DateTimeFormatter.ofPattern("yyyy-MM")))
                .resolve("restore-" + restoreId);
        Files.createDirectories(quarantineDir);
        Files.move(sourcePath, quarantineDir.resolve(sourcePath.getFileName()), StandardCopyOption.REPLACE_EXISTING);
    }

    private String sha256Hex(byte[] bytes) {
        try {
            return HexFormat.of().formatHex(MessageDigest.getInstance("SHA-256").digest(bytes));
        } catch (Exception ex) {
            throw new IllegalStateException("计算 SHA-256 失败", ex);
        }
    }

    private String buildSuccessRemark(String rawRemark, RestoreResult result,
                                      RestoreAssetResult assetResult, int quarantinedCount,
                                      ShopBackupService.BeforeRestoreBackupResult beforeBackupResult) {
        String summary = "已按备份快照替换 " + result.tableCount()
                + " 张表，写入 " + result.restoredCount() + " 行，补齐图片 " + assetResult.restoredCount()
                + " 个，隔离旧图片 " + quarantinedCount + " 个";
        if (beforeBackupResult != null && Boolean.TRUE.equals(beforeBackupResult.reused())) {
            summary = "已复用恢复前备份文件：" + beforeBackupResult.fileName() + "，无需再次备份；" + summary;
        }
        if (rawRemark == null || rawRemark.isBlank()) {
            return limit(summary, 500);
        }
        return limit(rawRemark + "；" + summary, 500);
    }

    private void updateRestoreSourceInfo(Long restoreId, ShopBackupRecordDO backup, Path backupPath) {
        ShopRestoreRecordDO updateObj = new ShopRestoreRecordDO();
        updateObj.setId(restoreId);
        updateObj.setBackupRecordId(backup != null ? backup.getId() : null);
        updateObj.setFilePath(backupPath.toString());
        updateObj.setSchemaVersion(backup != null ? backup.getSchemaVersion() : null);
        restoreRecordMapper.updateById(updateObj);
    }

    private void updateRestoreProcessingInfo(Long restoreId, Long beforeBackupId, String schemaVersion) {
        ShopRestoreRecordDO updateObj = new ShopRestoreRecordDO();
        updateObj.setId(restoreId);
        updateObj.setBeforeBackupRecordId(beforeBackupId);
        updateObj.setSchemaVersion(schemaVersion);
        restoreRecordMapper.updateById(updateObj);
    }

    private void deleteBeforeRestoreBackupQuietly(ShopBackupService.BeforeRestoreBackupResult beforeBackupResult) {
        if (beforeBackupResult == null || beforeBackupResult.id() == null || Boolean.TRUE.equals(beforeBackupResult.reused())) {
            return;
        }
        try {
            backupService.deleteBeforeRestoreBackup(beforeBackupResult.id());
        } catch (Exception ignored) {
            // 恢复失败原因必须保留原始错误；恢复前备份删除失败可后续人工处理。
        }
    }

    private ShopRestoreCreateRespVO buildCreateResp(Long restoreId,
                                                    ShopBackupService.BeforeRestoreBackupResult beforeBackupResult) {
        ShopRestoreCreateRespVO respVO = new ShopRestoreCreateRespVO();
        respVO.setId(restoreId);
        if (beforeBackupResult != null) {
            respVO.setBeforeBackupRecordId(beforeBackupResult.id());
            respVO.setBeforeBackupReused(beforeBackupResult.reused());
            respVO.setBeforeBackupFileName(beforeBackupResult.fileName());
        } else {
            respVO.setBeforeBackupReused(false);
        }
        return respVO;
    }

    private String snapshotSchemaVersion(ShopBackupServiceImpl.BackupSnapshot snapshot, ShopBackupRecordDO backup) {
        if (snapshot != null && snapshot.getSchemaVersion() != null && !snapshot.getSchemaVersion().isBlank()) {
            return snapshot.getSchemaVersion();
        }
        if (snapshot != null && snapshot.getVersion() != null && !snapshot.getVersion().isBlank()) {
            return snapshot.getVersion();
        }
        return backup != null ? backup.getSchemaVersion() : null;
    }

    private String backupFileName(ShopBackupRecordDO backup, Path backupPath) {
        if (backup != null && backup.getFileName() != null) {
            return backup.getFileName();
        }
        return backupPath.getFileName().toString();
    }

    private String toChineseFailureReason(Throwable ex) {
        String message = ex.getMessage();
        String className = ex.getClass().getSimpleName();
        String text = (className + " " + (message == null ? "" : message)).toLowerCase();
        if (text.contains("aeadbadtag")
                || text.contains("badpadding")
                || text.contains("illegalblock")
                || text.contains("tag mismatch")
                || text.contains("decrypt")) {
            return "数据库密码错误或备份文件已损坏";
        }
        if (message == null || message.isBlank()) {
            return "数据恢复失败，请检查备份文件和数据库状态";
        }
        return message;
    }

    private String limit(String text, int maxLength) {
        if (text == null || text.length() <= maxLength) {
            return text;
        }
        return text.substring(0, maxLength);
    }

    private Long getOperatorId() {
        Long loginUserId = SecurityFrameworkUtils.getLoginUserId();
        return loginUserId != null ? loginUserId : 0L;
    }

    private record RestoreResult(int tableCount, int restoredCount) {
    }

    private record RestoreAssetResult(int restoredCount, int skippedCount, int missingCount) {
    }

    private record RestoreBackupSource(ShopBackupRecordDO backup, Path path) {
    }

    private record RestoreSelection(String backupScope, List<String> moduleKeys, boolean fullSystem, Long restoreTenantId) {
    }

}
