package cn.iocoder.yudao.module.shop.service.security;

import cn.hutool.core.util.RandomUtil;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.security.core.service.SecurityFrameworkService;
import cn.iocoder.yudao.framework.security.core.util.SecurityFrameworkUtils;
import cn.iocoder.yudao.framework.tenant.core.context.TenantContextHolder;
import cn.iocoder.yudao.framework.tenant.core.util.TenantUtils;
import cn.iocoder.yudao.module.shop.controller.admin.security.vo.ShopBackupCreateReqVO;
import cn.iocoder.yudao.module.shop.controller.admin.security.vo.ShopBackupContentRespVO;
import cn.iocoder.yudao.module.shop.controller.admin.security.vo.ShopBackupDeleteRecordPageReqVO;
import cn.iocoder.yudao.module.shop.controller.admin.security.vo.ShopBackupFilePageReqVO;
import cn.iocoder.yudao.module.shop.controller.admin.security.vo.ShopBackupFileRespVO;
import cn.iocoder.yudao.module.shop.controller.admin.security.vo.ShopBackupModuleRespVO;
import cn.iocoder.yudao.module.shop.controller.admin.security.vo.ShopBackupPageReqVO;
import cn.iocoder.yudao.module.shop.dal.dataobject.security.ShopBackupDeleteRecordDO;
import cn.iocoder.yudao.module.shop.dal.dataobject.security.ShopBackupRecordDO;
import cn.iocoder.yudao.module.shop.dal.dataobject.setting.ShopSettingDO;
import cn.iocoder.yudao.module.shop.dal.mysql.security.ShopBackupDeleteRecordMapper;
import cn.iocoder.yudao.module.shop.dal.mysql.security.ShopBackupRecordMapper;
import cn.iocoder.yudao.module.shop.dal.mysql.setting.ShopSettingMapper;
import cn.iocoder.yudao.module.shop.enums.security.ShopBackupSourceEnum;
import cn.iocoder.yudao.module.shop.enums.security.ShopSecurityTaskStatusEnum;
import cn.iocoder.yudao.module.shop.service.product.ShopProductPictureStorage;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.mzt.logapi.context.LogRecordContext;
import com.mzt.logapi.starter.annotation.LogRecord;
import jakarta.annotation.Resource;
import lombok.Data;
import org.springframework.core.env.Environment;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.StringUtils;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.security.MessageDigest;
import java.sql.Time;
import java.sql.Timestamp;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.YearMonth;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Date;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.Base64;
import java.util.HexFormat;
import java.util.stream.Stream;

import static cn.iocoder.yudao.framework.common.exception.util.ServiceExceptionUtil.exception;
import static cn.iocoder.yudao.module.shop.enums.ErrorCodeConstants.SHOP_BACKUP_CREATE_FAILED;
import static cn.iocoder.yudao.module.shop.enums.ErrorCodeConstants.SHOP_BACKUP_DELETE_ONLY_MANUAL;
import static cn.iocoder.yudao.module.shop.enums.ErrorCodeConstants.SHOP_BACKUP_FILE_LIST_FAILED;
import static cn.iocoder.yudao.module.shop.enums.ErrorCodeConstants.SHOP_BACKUP_FILE_NOT_EXISTS;
import static cn.iocoder.yudao.module.shop.enums.ErrorCodeConstants.SHOP_BACKUP_FILE_PATH_INVALID;
import static cn.iocoder.yudao.module.shop.enums.ErrorCodeConstants.SHOP_BACKUP_NOT_EXISTS;
import static cn.iocoder.yudao.module.shop.enums.ErrorCodeConstants.SHOP_BACKUP_RECENT_MANUAL_NEEDS_PASSWORD;
import static cn.iocoder.yudao.module.shop.enums.ErrorCodeConstants.SHOP_BACKUP_SYSTEM_PERMISSION_DENIED;
import static cn.iocoder.yudao.module.shop.enums.ShopLogRecordConstants.*;

/**
 * Shop 数据备份 Service 实现类。
 */
@Service
public class ShopBackupServiceImpl implements ShopBackupService {

    public static final int CURRENT_BACKUP_FORMAT_VERSION = 2;

    private static final int DEFAULT_BACKUP_RETENTION_MONTHS = 2;
    private static final int MANUAL_BACKUP_REPEAT_LIMIT_HOURS = 6;
    private static final String BACKUP_RETENTION_MONTHS_KEY = "shop.backup.retention-months";
    private static final DateTimeFormatter NO_TIME_FORMATTER = DateTimeFormatter.ofPattern("yyyyMMddHHmmssSSS");
    private static final DateTimeFormatter SQL_TIME_FORMATTER = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
    private static final DateTimeFormatter MONTH_FORMATTER = DateTimeFormatter.ofPattern("yyyy-MM");
    private static final Map<Integer, String> SOURCE_DIRS = Map.of(
            ShopBackupSourceEnum.AUTO.getSource(), "auto",
            ShopBackupSourceEnum.MANUAL.getSource(), "manual",
            ShopBackupSourceEnum.BEFORE_RESTORE.getSource(), "before-restore"
    );
    public static final String BACKUP_SCOPE_FULL_SYSTEM = "full_system";
    public static final String BACKUP_SCOPE_SHOP_SYSTEM = "shop_system";
    public static final String BACKUP_SCOPE_CUSTOM = "custom";
    public static final String MODULE_FULL_SYSTEM = "full_system";
    public static final String MODULE_SHOP_BUSINESS = "shop_business";
    public static final String MODULE_SHOP_SECURITY = "shop_security";
    public static final String MODULE_SHOP_SYSTEM = "shop_system";
    public static final String MODULE_SYSTEM_IDENTITY = "system_identity";
    public static final String MODULE_SYSTEM_DICT = "system_dict";
    public static final String MODULE_INFRA_BASE = "infra_base";
    public static final String MODULE_SYSTEM_AUDIT = "system_audit";
    public static final String MODULE_OTHER_TABLES = "other_tables";
    public static final String PERMISSION_BACKUP_CREATE_SYSTEM = "shop:backup:create-system";
    public static final String PERMISSION_RESTORE_CREATE_SYSTEM = "shop:restore:create-system";
    private static final List<String> BACKUP_TABLES = ShopBackupModuleRegistry.SHOP_BUSINESS_TABLES;
    private static final List<String> SHOP_SECURITY_TABLES = ShopBackupModuleRegistry.SHOP_SECURITY_TABLES;
    private static final List<String> SHOP_SYSTEM_TABLES = ShopBackupModuleRegistry.SHOP_SYSTEM_TABLES;
    private static final List<String> SYSTEM_IDENTITY_TABLES = ShopBackupModuleRegistry.SYSTEM_IDENTITY_TABLES;
    private static final List<String> SYSTEM_DICT_TABLES = ShopBackupModuleRegistry.SYSTEM_DICT_TABLES;
    private static final List<String> INFRA_BASE_TABLES = ShopBackupModuleRegistry.INFRA_BASE_TABLES;
    private static final List<String> SYSTEM_AUDIT_TABLES = ShopBackupModuleRegistry.SYSTEM_AUDIT_TABLES;
    private static final List<String> DEFAULT_SHOP_MODULE_KEYS = List.of(
            MODULE_SHOP_BUSINESS,
            MODULE_SHOP_SECURITY
    );
    private static final List<BackupModuleDefinition> BACKUP_MODULES = List.of(
            new BackupModuleDefinition(MODULE_FULL_SYSTEM, "完整系统数据", "当前数据库中可识别的全部表", List.of(), false, true),
            new BackupModuleDefinition(MODULE_SHOP_BUSINESS, "Shop 业务数据", "商品、会员、订单、进货、供应商和积分等业务表", BACKUP_TABLES, true, true),
            new BackupModuleDefinition(MODULE_SHOP_SECURITY, "Shop 安全审计数据", "Shop 备份、恢复、清理记录和 Shop 数据库版本表", SHOP_SECURITY_TABLES, true, true),
            new BackupModuleDefinition(MODULE_SHOP_SYSTEM, "Shop 底座配置", "Shop 菜单、权限关联和 Shop 定时任务", SHOP_SYSTEM_TABLES, true, true),
            new BackupModuleDefinition(MODULE_SYSTEM_IDENTITY, "系统组织与权限", "租户、用户、角色、部门、岗位和用户角色关系", SYSTEM_IDENTITY_TABLES, false, true),
            new BackupModuleDefinition(MODULE_SYSTEM_DICT, "系统字典数据", "系统字典类型和字典项", SYSTEM_DICT_TABLES, true, true),
            new BackupModuleDefinition(MODULE_INFRA_BASE, "基础设施配置", "系统配置、文件配置和文件索引", INFRA_BASE_TABLES, false, true),
            new BackupModuleDefinition(MODULE_SYSTEM_AUDIT, "系统日志数据", "登录日志、操作日志、接口日志、错误日志和定时任务日志", SYSTEM_AUDIT_TABLES, false, true)
    );

    @Resource
    private ShopBackupRecordMapper backupRecordMapper;
    @Resource
    private ShopBackupDeleteRecordMapper backupDeleteRecordMapper;
    @Resource
    private ShopSettingMapper settingMapper;
    @Resource
    private JdbcTemplate jdbcTemplate;
    @Resource
    private ObjectMapper objectMapper;
    @Resource
    private Environment environment;
    @Resource
    private ShopProductPictureStorage productPictureStorage;
    @Resource
    private SecurityFrameworkService securityFrameworkService;

    @Override
    @LogRecord(type = SHOP_BACKUP_TYPE, subType = SHOP_BACKUP_CREATE_SUB_TYPE, bizNo = "{{#backupId}}",
            success = "创建数据备份 {{#backupId}}")
    public Long createBackup(ShopBackupCreateReqVO createReqVO) {
        BackupSelection selection = resolveBackupSelection(createReqVO.getBackupScope(), createReqVO.getModuleKeys());
        validateManualBackupPermission(selection);
        validateRecentManualBackupPassword(createReqVO);
        Long backupId = createBackup(ShopBackupSourceEnum.MANUAL.getSource(), createReqVO.getRemark(),
                resolveBackupPassword(), false, selection.backupScope(), selection.moduleKeys()).id();
        LogRecordContext.putVariable("backupId", backupId);
        return backupId;
    }

    @Override
    public Long createAutoBackup(String remark) {
        return createBackup(ShopBackupSourceEnum.AUTO.getSource(), remark, resolveBackupPassword(), false,
                BACKUP_SCOPE_FULL_SYSTEM, List.of(MODULE_FULL_SYSTEM)).id();
    }

    @Override
    public Long createBeforeRestoreBackup(String remark) {
        return createBeforeRestoreBackupWithResult(remark).id();
    }

    @Override
    public BeforeRestoreBackupResult createBeforeRestoreBackupWithResult(String remark) {
        return createBeforeRestoreBackupWithResult(remark, BACKUP_SCOPE_FULL_SYSTEM, List.of(MODULE_FULL_SYSTEM));
    }

    @Override
    public BeforeRestoreBackupResult createBeforeRestoreBackupWithResult(String remark, String backupScope,
                                                                         List<String> moduleKeys) {
        BackupCreateResult result = createBackup(ShopBackupSourceEnum.BEFORE_RESTORE.getSource(),
                remark, resolveBackupPassword(), true, backupScope, moduleKeys);
        return new BeforeRestoreBackupResult(result.id(), result.reused(), result.fileName());
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void deleteBeforeRestoreBackup(Long id) {
        if (id == null) {
            return;
        }
        ShopBackupRecordDO backup = validateBackupExists(id);
        if (!ShopBackupSourceEnum.BEFORE_RESTORE.getSource().equals(backup.getSource())) {
            throw exception(SHOP_BACKUP_DELETE_ONLY_MANUAL);
        }
        deleteBackupFiles(List.of(backup), 20, "恢复失败自动删除恢复前备份：" + backup.getFileName());
    }

    @Override
    @LogRecord(type = SHOP_BACKUP_TYPE, subType = SHOP_BACKUP_DELETE_SUB_TYPE, bizNo = "{{#id}}",
            success = "删除备份记录 {{#id}}")
    public void deleteBackup(Long id) {
        deleteBackupList(List.of(id));
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    @LogRecord(type = SHOP_BACKUP_TYPE, subType = SHOP_BACKUP_DELETE_LIST_SUB_TYPE, bizNo = "0",
            success = "批量删除备份记录 {{#ids}}")
    public void deleteBackupList(List<Long> ids) {
        if (ids == null || ids.isEmpty()) {
            return;
        }
        List<ShopBackupRecordDO> backups = ids.stream()
                .map(this::validateBackupExists)
                .toList();
        backups.forEach(backup -> {
            if (!ShopBackupSourceEnum.MANUAL.getSource().equals(backup.getSource())) {
                throw exception(SHOP_BACKUP_DELETE_ONLY_MANUAL);
            }
        });

        deleteBackupFiles(backups, 10, backups.size() == 1
                ? "删除备份文件：" + backups.get(0).getFileName()
                : "批量删除备份文件：" + backups.size() + " 个");
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    @LogRecord(type = SHOP_BACKUP_TYPE, subType = SHOP_BACKUP_DELETE_FILE_SUB_TYPE, bizNo = "0",
            success = "删除备份文件 {{#filePath}}")
    public void deleteBackupFile(String filePath) {
        Path backupFile = resolveExistingBackupFile(filePath);
        validateUserDeleteBackupFile(backupFile);
        List<String> deletedFiles = deletePaths(List.of(backupFile));
        insertDeleteRecord(10, deletedFiles, "删除备份文件：" + backupFile.getFileName());
    }

    @Override
    public PageResult<ShopBackupRecordDO> getBackupPage(ShopBackupPageReqVO pageReqVO) {
        Long tenantId = TenantContextHolder.getTenantId();
        PageResult<ShopBackupRecordDO> pageResult = TenantUtils.executeIgnore(
                () -> backupRecordMapper.selectVisiblePage(pageReqVO, tenantId));
        pageResult.getList().forEach(this::enrichFileExists);
        return pageResult;
    }

    @Override
    public PageResult<ShopBackupDeleteRecordDO> getBackupDeleteRecordPage(ShopBackupDeleteRecordPageReqVO pageReqVO) {
        Long tenantId = TenantContextHolder.getTenantId();
        return TenantUtils.executeIgnore(() -> backupDeleteRecordMapper.selectVisiblePage(pageReqVO, tenantId));
    }

    @Override
    public PageResult<ShopBackupFileRespVO> getBackupFilePage(ShopBackupFilePageReqVO pageReqVO) {
        try {
            boolean currentTenantOnly = TenantContextHolder.getTenantId() != null && backupRecordMapper != null;
            List<ShopBackupFileRespVO> files = scanBackupFiles().stream()
                    .map(this::toBackupFileResp)
                    .filter(file -> !currentTenantOnly || file.getRecordId() != null)
                    .filter(file -> !StringUtils.hasText(pageReqVO.getFileName())
                            || file.getFileName().contains(pageReqVO.getFileName()))
                    .filter(file -> pageReqVO.getSource() == null || pageReqVO.getSource().equals(file.getSource()))
                    .filter(file -> !StringUtils.hasText(pageReqVO.getMonth())
                            || pageReqVO.getMonth().equals(file.getMonth())
                            || (file.getMonth() == null && file.getLastModifiedTime() != null
                            && file.getLastModifiedTime().toLocalDate().toString().startsWith(pageReqVO.getMonth())))
                    .filter(file -> !StringUtils.hasText(pageReqVO.getSchemaVersion())
                            || pageReqVO.getSchemaVersion().equals(file.getSchemaVersion()))
                    .filter(file -> pageReqVO.getBackupFormatVersion() == null
                            || pageReqVO.getBackupFormatVersion().equals(file.getBackupFormatVersion()))
                    .sorted(Comparator.comparing(ShopBackupFileRespVO::getLastModifiedTime,
                                    Comparator.nullsLast(Comparator.naturalOrder()))
                            .reversed())
                    .toList();
            int fromIndex = Math.min((pageReqVO.getPageNo() - 1) * pageReqVO.getPageSize(), files.size());
            int toIndex = Math.min(fromIndex + pageReqVO.getPageSize(), files.size());
            return new PageResult<>(files.subList(fromIndex, toIndex), (long) files.size());
        } catch (IOException ex) {
            throw exception(SHOP_BACKUP_FILE_LIST_FAILED, ex.getMessage());
        }
    }

    @Override
    public List<ShopBackupModuleRespVO> getBackupModules() {
        return BACKUP_MODULES.stream()
                .filter(module -> canReadSystemBackupModules() || DEFAULT_SHOP_MODULE_KEYS.contains(module.key()))
                .map(module -> {
                    ShopBackupModuleRespVO respVO = new ShopBackupModuleRespVO();
                    respVO.setKey(module.key());
                    respVO.setName(module.name());
                    respVO.setDescription(module.description());
                    respVO.setTables(module.tables());
                    respVO.setDefaultForShop(module.defaultForShop());
                    respVO.setDefaultForFull(module.defaultForFull());
                    return respVO;
                })
                .toList();
    }

    private boolean canReadSystemBackupModules() {
        return securityFrameworkService == null
                || securityFrameworkService.hasPermission(PERMISSION_BACKUP_CREATE_SYSTEM)
                || securityFrameworkService.hasPermission(PERMISSION_RESTORE_CREATE_SYSTEM);
    }

    @Override
    public Path resolveExistingBackupFile(String filePath) {
        if (!StringUtils.hasText(filePath)) {
            throw exception(SHOP_BACKUP_FILE_PATH_INVALID);
        }
        Path backupDir = resolveBackupDir();
        Path path = Path.of(filePath);
        Path resolved = path.isAbsolute() ? path.toAbsolutePath().normalize() : backupDir.resolve(path).normalize();
        if (!resolved.startsWith(backupDir) || !resolved.getFileName().toString().endsWith(".shopbak")) {
            throw exception(SHOP_BACKUP_FILE_PATH_INVALID);
        }
        if (!Files.isRegularFile(resolved)) {
            throw exception(SHOP_BACKUP_FILE_NOT_EXISTS);
        }
        return resolved;
    }

    @Override
    public ShopBackupRecordDO getBackupByFilePath(String filePath) {
        if (backupRecordMapper == null || !StringUtils.hasText(filePath)) {
            return null;
        }
        Path path = Path.of(filePath).toAbsolutePath().normalize();
        Long tenantId = TenantContextHolder.getTenantId();
        ShopBackupRecordDO backup = TenantUtils.executeIgnore(
                () -> backupRecordMapper.selectByFilePathVisible(path.toString(), tenantId));
        if (backup != null) {
            enrichFileExists(backup);
        }
        return backup;
    }

    private ShopBackupRecordDO getBackupRecordByFile(Path path) {
        ShopBackupRecordDO backup = getBackupByFilePath(path.toAbsolutePath().normalize().toString());
        if (backup != null || backupRecordMapper == null) {
            return backup;
        }
        BackupPathInfo pathInfo = parseBackupPath(path);
        if (pathInfo.source() == null || pathInfo.month() == null) {
            return null;
        }
        YearMonth month = YearMonth.parse(pathInfo.month(), MONTH_FORMATTER);
        Long tenantId = TenantContextHolder.getTenantId();
        backup = TenantUtils.executeIgnore(() -> backupRecordMapper.selectByFileIdentityVisible(
                path.getFileName().toString(), pathInfo.source(), month.getYear(), month.getMonthValue(), tenantId));
        if (backup != null) {
            enrichFileExists(backup);
        }
        return backup;
    }

    @Override
    public String getCurrentSchemaVersion() {
        return resolveSchemaVersion();
    }

    @Override
    public Path getBackupRootDir() {
        return resolveBackupDir();
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    @LogRecord(type = SHOP_BACKUP_TYPE, subType = SHOP_BACKUP_CLEANUP_EXPIRED_SUB_TYPE, bizNo = "0",
            success = "清理过期备份文件")
    public int cleanupExpiredBackupFiles(Integer retentionMonths) {
        retentionMonths = getBackupRetentionMonths(retentionMonths);
        YearMonth oldestKeptMonth = YearMonth.now().minusMonths(retentionMonths - 1L);
        List<Path> expiredFiles;
        try {
            expiredFiles = scanBackupFiles().stream()
                    .filter(path -> {
                        BackupPathInfo info = parseBackupPath(path);
                        return info.source() != null && info.month() != null
                                && YearMonth.parse(info.month(), MONTH_FORMATTER).isBefore(oldestKeptMonth);
                    })
                    .toList();
        } catch (IOException ex) {
            throw exception(SHOP_BACKUP_FILE_LIST_FAILED, ex.getMessage());
        }
        if (expiredFiles.isEmpty()) {
            insertDeleteRecord(20, List.of(), "系统自动清理超过 " + retentionMonths + " 个月的备份文件，未发现过期备份文件");
            return 0;
        }
        List<String> deletedFiles = deletePaths(expiredFiles);
        insertDeleteRecord(20, deletedFiles, deletedFiles.isEmpty()
                ? "系统自动清理超过 " + retentionMonths + " 个月的备份文件，未删除任何文件"
                : "系统自动清理超过 " + retentionMonths + " 个月的备份文件");
        return deletedFiles.size();
    }

    @Override
    public ShopBackupRecordDO getBackup(Long id) {
        if (id == null) {
            return null;
        }
        Long tenantId = TenantContextHolder.getTenantId();
        ShopBackupRecordDO backup = tenantId == null
                ? backupRecordMapper.selectById(id)
                : TenantUtils.executeIgnore(() -> backupRecordMapper.selectById(id));
        if (backup == null || (tenantId != null && !tenantId.equals(backup.getTenantId()))) {
            return null;
        }
        enrichFileExists(backup);
        return backup;
    }

    private void deleteBackupFiles(List<ShopBackupRecordDO> backups, Integer source, String remark) {
        List<Path> paths = backups.stream()
                .map(ShopBackupRecordDO::getFilePath)
                .filter(StringUtils::hasText)
                .map(Path::of)
                .toList();
        List<String> deletedFiles = deletePaths(paths);
        insertDeleteRecord(source, deletedFiles, remark);
    }

    private void validateUserDeleteBackupFile(Path backupFile) {
        ShopBackupRecordDO backup = getBackupRecordByFile(backupFile);
        if (backup != null) {
            if (!ShopBackupSourceEnum.MANUAL.getSource().equals(backup.getSource())) {
                throw exception(SHOP_BACKUP_DELETE_ONLY_MANUAL);
            }
            return;
        }

        BackupPathInfo pathInfo = parseBackupPath(backupFile);
        if (pathInfo.source() != null) {
            throw exception(SHOP_BACKUP_DELETE_ONLY_MANUAL);
        }
    }

    private int getBackupRetentionMonths(Integer retentionMonths) {
        if (retentionMonths != null && retentionMonths > 0) {
            return retentionMonths;
        }
        if (settingMapper == null) {
            return DEFAULT_BACKUP_RETENTION_MONTHS;
        }
        ShopSettingDO setting = settingMapper.selectByKeyName(BACKUP_RETENTION_MONTHS_KEY);
        if (setting == null || !StringUtils.hasText(setting.getSettingValue())) {
            return DEFAULT_BACKUP_RETENTION_MONTHS;
        }
        try {
            return Math.max(1, Integer.parseInt(setting.getSettingValue()));
        } catch (NumberFormatException ex) {
            return DEFAULT_BACKUP_RETENTION_MONTHS;
        }
    }

    private List<String> deletePaths(List<Path> paths) {
        List<String> deletedFiles = new ArrayList<>();
        for (Path rawPath : paths) {
            try {
                Path path = rawPath.toAbsolutePath().normalize();
                if (path.startsWith(resolveBackupDir()) && Files.deleteIfExists(path)) {
                    deletedFiles.add(path.getFileName().toString());
                }
            } catch (IOException ignored) {
                // 删除文件失败时保留删除记录；业务记录仍可审计，后续可人工清理文件。
            }
        }
        return deletedFiles;
    }

    private void insertDeleteRecord(Integer source, List<String> deletedFiles, String remark) {
        ShopBackupDeleteRecordDO deleteRecord = new ShopBackupDeleteRecordDO();
        deleteRecord.setSource(source);
        deleteRecord.setDeleteTime(LocalDateTime.now());
        deleteRecord.setFileCount(deletedFiles.size());
        deleteRecord.setFileList(toJson(deletedFiles));
        deleteRecord.setOperatorId(getOperatorId());
        deleteRecord.setRemark(remark);
        backupDeleteRecordMapper.insert(deleteRecord);
    }

    private BackupCreateResult createBackup(Integer source, String remark, String password, boolean reuseSameContent,
                                            String backupScope, List<String> moduleKeys) {
        LocalDateTime now = LocalDateTime.now();
        BackupSelection selection = resolveBackupSelection(backupScope, moduleKeys);
        BackupSnapshot preparedSnapshot = reuseSameContent ? prepareSnapshot(now, source, selection) : null;
        if (reuseSameContent) {
            ShopBackupRecordDO reusableBackup = findReusableBackup(preparedSnapshot);
            if (reusableBackup != null) {
                return new BackupCreateResult(reusableBackup.getId(), true, reusableBackup.getFileName());
            }
        }

        String month = now.format(MONTH_FORMATTER);
        String fileName = "shop-backup-" + now.format(NO_TIME_FORMATTER) + "-" + RandomUtil.randomNumbers(3) + ".shopbak";
        Path backupDir = resolveBackupDir().resolve(sourceDirName(source)).resolve(month);
        Path backupPath = backupDir.resolve(fileName);

        ShopBackupRecordDO backup = new ShopBackupRecordDO();
        backup.setSource(source);
        backup.setBackupTime(now);
        backup.setSchemaVersion(preparedSnapshot != null ? preparedSnapshot.getSchemaVersion() : resolveSchemaVersion());
        backup.setBackupFormatVersion(CURRENT_BACKUP_FORMAT_VERSION);
        backup.setContentHash(preparedSnapshot != null ? preparedSnapshot.getContentHash() : null);
        backup.setYearValue(now.getYear());
        backup.setMonthValue(now.getMonthValue());
        backup.setFileName(fileName);
        backup.setFilePath(backupPath.toString());
        backup.setFileSize(0L);
        backup.setEncrypted(true);
        backup.setAssetCount(preparedSnapshot != null ? preparedSnapshot.getAssetCount() : 0);
        backup.setAssetMissingCount(preparedSnapshot != null ? preparedSnapshot.getAssetMissingCount() : 0);
        backup.setStatus(ShopSecurityTaskStatusEnum.PROCESSING.getStatus());
        backup.setOperatorId(getOperatorId());
        backup.setRemark(remark);
        backupRecordMapper.insert(backup);

        try {
            Files.createDirectories(backupDir);
            BackupSnapshot snapshot = preparedSnapshot != null ? preparedSnapshot : prepareSnapshot(now, source, selection);
            ShopBackupCrypto.encryptToFile(objectMapper, backupPath, snapshot, password);

            ShopBackupRecordDO updateObj = new ShopBackupRecordDO();
            updateObj.setId(backup.getId());
            updateObj.setFileName(fileName);
            updateObj.setFilePath(backupPath.toString());
            updateObj.setSchemaVersion(snapshot.getSchemaVersion());
            updateObj.setBackupFormatVersion(snapshot.getBackupFormatVersion());
            updateObj.setContentHash(snapshot.getContentHash());
            updateObj.setFileSize(Files.size(backupPath));
            updateObj.setAssetCount(snapshot.getAssetCount());
            updateObj.setAssetMissingCount(snapshot.getAssetMissingCount());
            updateObj.setStatus(ShopSecurityTaskStatusEnum.SUCCESS.getStatus());
            backupRecordMapper.updateById(updateObj);
            return new BackupCreateResult(backup.getId(), false, fileName);
        } catch (Exception ex) {
            ShopBackupRecordDO updateObj = new ShopBackupRecordDO();
            updateObj.setId(backup.getId());
            updateObj.setStatus(ShopSecurityTaskStatusEnum.FAILED.getStatus());
            updateObj.setFailReason(ex.getMessage());
            backupRecordMapper.updateById(updateObj);
            throw exception(SHOP_BACKUP_CREATE_FAILED, ex.getMessage());
        }
    }

    private BackupSnapshot prepareSnapshot(LocalDateTime backupTime, Integer source, BackupSelection selection) {
        BackupSnapshot snapshot = buildSnapshot(backupTime, selection);
        snapshot.setBackupFormatVersion(CURRENT_BACKUP_FORMAT_VERSION);
        snapshot.setSource(source);
        snapshot.setMonth(backupTime.format(MONTH_FORMATTER));
        snapshot.setContentHash(computeContentHash(snapshot));
        return snapshot;
    }

    private ShopBackupRecordDO findReusableBackup(BackupSnapshot snapshot) {
        if (backupRecordMapper == null || !StringUtils.hasText(snapshot.getContentHash())) {
            return null;
        }
        return backupRecordMapper.selectReusableByContentHash(snapshot.getContentHash(), snapshot.getSchemaVersion())
                .stream()
                .filter(backup -> StringUtils.hasText(backup.getFilePath()))
                .filter(backup -> Files.exists(Path.of(backup.getFilePath())))
                .findFirst()
                .orElse(null);
    }

    private BackupSnapshot buildSnapshot(LocalDateTime backupTime, BackupSelection selection) {
        BackupSnapshot snapshot = new BackupSnapshot();
        snapshot.setVersion("1.0.0");
        snapshot.setSchemaVersion(resolveSchemaVersion());
        snapshot.setBackupScope(selection.backupScope());
        snapshot.setModuleKeys(selection.moduleKeys());
        snapshot.setBackupTime(backupTime.format(SQL_TIME_FORMATTER));
        List<BackupTableDefinition> tableDefinitions = resolveBackupTables(selection);
        List<TableSnapshot> tables = new ArrayList<>(tableDefinitions.size());
        for (BackupTableDefinition tableDefinition : tableDefinitions) {
            String tableName = tableDefinition.name();
            TableSnapshot table = new TableSnapshot();
            table.setName(tableName);
            table.setModuleKey(tableDefinition.moduleKey());
            table.setScoped(tableDefinition.scoped());
            table.setCreateSql(resolveCreateTableSql(tableName));
            table.setRows(jdbcTemplate.queryForList(tableDefinition.selectSql())
                    .stream()
                    .map(this::normalizeRow)
                    .toList());
            tables.add(table);
        }
        snapshot.setTables(tables);
        List<ImageAssetSnapshot> assets = collectImageAssets(tables);
        snapshot.setImageAssets(assets);
        snapshot.setAssetCount((int) assets.stream().filter(asset -> !Boolean.TRUE.equals(asset.getMissing())).count());
        snapshot.setAssetMissingCount((int) assets.stream().filter(asset -> Boolean.TRUE.equals(asset.getMissing())).count());
        return snapshot;
    }

    private void validateManualBackupPermission(BackupSelection selection) {
        if (!requiresSystemBackupPermission(selection)) {
            return;
        }
        if (securityFrameworkService != null
                && securityFrameworkService.hasPermission(PERMISSION_BACKUP_CREATE_SYSTEM)) {
            return;
        }
        throw exception(SHOP_BACKUP_SYSTEM_PERMISSION_DENIED);
    }

    private boolean requiresSystemBackupPermission(BackupSelection selection) {
        if (BACKUP_SCOPE_FULL_SYSTEM.equals(selection.backupScope())) {
            return true;
        }
        return selection.moduleKeys().stream()
                .anyMatch(moduleKey -> !MODULE_SHOP_BUSINESS.equals(moduleKey)
                        && !MODULE_SHOP_SECURITY.equals(moduleKey));
    }

    private BackupSelection resolveBackupSelection(String backupScope, List<String> moduleKeys) {
        String normalizedScope = StringUtils.hasText(backupScope) ? backupScope : BACKUP_SCOPE_SHOP_SYSTEM;
        List<String> normalizedModuleKeys;
        if (BACKUP_SCOPE_FULL_SYSTEM.equals(normalizedScope)
                || (moduleKeys != null && moduleKeys.contains(MODULE_FULL_SYSTEM))) {
            normalizedScope = BACKUP_SCOPE_FULL_SYSTEM;
            normalizedModuleKeys = List.of(MODULE_FULL_SYSTEM);
        } else if (BACKUP_SCOPE_SHOP_SYSTEM.equals(normalizedScope)) {
            normalizedModuleKeys = moduleKeys == null || moduleKeys.isEmpty()
                    ? DEFAULT_SHOP_MODULE_KEYS
                    : sanitizeModuleKeys(moduleKeys);
        } else {
            normalizedScope = BACKUP_SCOPE_CUSTOM;
            normalizedModuleKeys = moduleKeys == null || moduleKeys.isEmpty()
                    ? DEFAULT_SHOP_MODULE_KEYS
                    : sanitizeModuleKeys(moduleKeys);
        }
        return new BackupSelection(normalizedScope, normalizedModuleKeys);
    }

    private List<String> sanitizeModuleKeys(List<String> moduleKeys) {
        Set<String> supportedKeys = BACKUP_MODULES.stream()
                .map(BackupModuleDefinition::key)
                .collect(java.util.stream.Collectors.toSet());
        List<String> sanitized = moduleKeys.stream()
                .filter(StringUtils::hasText)
                .filter(supportedKeys::contains)
                .filter(key -> !MODULE_FULL_SYSTEM.equals(key))
                .distinct()
                .toList();
        return sanitized.isEmpty() ? DEFAULT_SHOP_MODULE_KEYS : sanitized;
    }

    private List<BackupTableDefinition> resolveBackupTables(BackupSelection selection) {
        if (BACKUP_SCOPE_FULL_SYSTEM.equals(selection.backupScope())) {
            return selectDatabaseTableNames().stream()
                    .map(tableName -> new BackupTableDefinition(tableName, moduleKeyForTable(tableName),
                            selectAllSql(tableName), false))
                    .toList();
        }
        Set<String> existingTables = new LinkedHashSet<>(selectDatabaseTableNames());
        Map<String, BackupTableDefinition> tables = new LinkedHashMap<>();
        for (String moduleKey : selection.moduleKeys()) {
            moduleTables(moduleKey).stream()
                    .filter(existingTables::contains)
                    .forEach(tableName -> tables.putIfAbsent(tableName,
                            new BackupTableDefinition(tableName, moduleKey, selectSqlForModule(tableName, moduleKey),
                                    isScopedTable(tableName, moduleKey))));
        }
        return new ArrayList<>(tables.values());
    }

    private List<String> selectDatabaseTableNames() {
        return jdbcTemplate.queryForList("SHOW TABLES").stream()
                .map(row -> row.values().stream().findFirst().orElse(null))
                .filter(Objects::nonNull)
                .map(String::valueOf)
                .filter(this::isSqlIdentifier)
                .distinct()
                .sorted()
                .toList();
    }

    private String moduleKeyForTable(String tableName) {
        for (BackupModuleDefinition module : BACKUP_MODULES) {
            if (!MODULE_FULL_SYSTEM.equals(module.key()) && module.tables().contains(tableName)) {
                return module.key();
            }
        }
        if (tableName.startsWith("shop_")) {
            return MODULE_SHOP_BUSINESS;
        }
        return MODULE_OTHER_TABLES;
    }

    private List<String> moduleTables(String moduleKey) {
        return BACKUP_MODULES.stream()
                .filter(module -> module.key().equals(moduleKey))
                .findFirst()
                .map(BackupModuleDefinition::tables)
                .orElse(List.of());
    }

    private boolean isScopedTable(String tableName, String moduleKey) {
        return isTenantScopedShopTable(tableName, moduleKey)
                || MODULE_SHOP_SYSTEM.equals(moduleKey) || MODULE_SYSTEM_DICT.equals(moduleKey)
                || ("system_role_menu".equals(tableName) && MODULE_SYSTEM_IDENTITY.equals(moduleKey));
    }

    private String selectSqlForModule(String tableName, String moduleKey) {
        if (isTenantScopedShopTable(tableName, moduleKey) && TenantContextHolder.getTenantId() != null) {
            return selectAllSql(tableName) + " WHERE `tenant_id` = " + TenantContextHolder.getTenantId();
        }
        if (MODULE_SHOP_SYSTEM.equals(moduleKey)) {
            if ("system_menu".equals(tableName)) {
                return selectAllSql(tableName) + " WHERE " + shopMenuWhereSql();
            }
            if ("system_role_menu".equals(tableName)) {
                return selectAllSql(tableName) + " WHERE `menu_id` IN (SELECT `id` FROM `system_menu` WHERE "
                        + shopMenuWhereSql() + ")";
            }
            if ("infra_job".equals(tableName)) {
                return selectAllSql(tableName) + " WHERE `handler_name` LIKE 'shop%'";
            }
        }
        if (MODULE_SYSTEM_DICT.equals(moduleKey)) {
            if ("system_dict_type".equals(tableName)) {
                return selectAllSql(tableName) + " WHERE `type` LIKE 'shop_%'";
            }
            if ("system_dict_data".equals(tableName)) {
                return selectAllSql(tableName) + " WHERE `dict_type` LIKE 'shop_%'";
            }
        }
        return selectAllSql(tableName);
    }

    private boolean isTenantScopedShopTable(String tableName, String moduleKey) {
        return (MODULE_SHOP_BUSINESS.equals(moduleKey) || MODULE_SHOP_SECURITY.equals(moduleKey))
                && tableName.startsWith("shop_")
                && !"shop_schema_version".equals(tableName);
    }

    private String shopMenuWhereSql() {
        return "`id` BETWEEN 800000 AND 800999"
                + " OR `permission` LIKE 'shop:%'"
                + " OR `component` LIKE 'shop/%'"
                + " OR `path` = 'shop'"
                + " OR `path` LIKE 'shop/%'";
    }

    private String selectAllSql(String tableName) {
        return "SELECT * FROM `" + tableName + "`";
    }

    private boolean isSqlIdentifier(String name) {
        return name != null && name.matches("^[a-zA-Z0-9_]+$");
    }

    private String resolveCreateTableSql(String tableName) {
        Map<String, Object> row = jdbcTemplate.queryForMap("SHOW CREATE TABLE `" + tableName + "`");
        Object createSql = row.get("Create Table");
        if (createSql != null) {
            return String.valueOf(createSql);
        }
        return row.values().stream()
                .skip(1)
                .findFirst()
                .map(String::valueOf)
                .orElseThrow(() -> new IllegalStateException("读取表结构失败：" + tableName));
    }

    String resolveBackupPassword() {
        String password = firstText(
                environment.getProperty("spring.datasource.dynamic.datasource.master.password"),
                environment.getProperty("spring.datasource.password"),
                environment.getProperty("shop.security.backup-password")
        );
        if (!StringUtils.hasText(password)) {
            throw new IllegalStateException("数据库密码不能为空，请配置 shop.security.backup-password 或 spring.datasource.dynamic.datasource.master.password");
        }
        return password;
    }

    Path resolveBackupDir() {
        String configuredBackupDir = environment != null ? environment.getProperty("shop.security.backup-dir") : null;
        return (StringUtils.hasText(configuredBackupDir)
                ? Path.of(configuredBackupDir)
                : Path.of(System.getProperty("user.dir"), "shop-backups")).toAbsolutePath().normalize();
    }

    private String resolveSchemaVersion() {
        try {
            String version = jdbcTemplate.queryForObject(
                    "SELECT version FROM shop_schema_version WHERE status = 20 ORDER BY id DESC LIMIT 1",
                    String.class);
            return StringUtils.hasText(version) ? version : "1.0.0";
        } catch (Exception ignored) {
            return "1.0.0";
        }
    }

    private void validateRecentManualBackupPassword(ShopBackupCreateReqVO createReqVO) {
        LocalDateTime beginTime = LocalDateTime.now().minusHours(MANUAL_BACKUP_REPEAT_LIMIT_HOURS);
        ShopBackupRecordDO recentBackup = backupRecordMapper.selectRecentManualList(beginTime).stream()
                .filter(backup -> StringUtils.hasText(backup.getFilePath()))
                .filter(backup -> Files.exists(Path.of(backup.getFilePath())))
                .findFirst()
                .orElse(null);
        if (recentBackup == null) {
            return;
        }
        String recentFileName = fileNameOf(recentBackup);
        if (!StringUtils.hasText(createReqVO.getDatabasePassword())) {
            throw exception(SHOP_BACKUP_RECENT_MANUAL_NEEDS_PASSWORD, recentFileName);
        }
        if (!createReqVO.getDatabasePassword().equals(resolveBackupPassword())) {
            String failureReason = "数据库密码错误，" + MANUAL_BACKUP_REPEAT_LIMIT_HOURS
                    + " 小时内已存在未删除的手动备份，备份文件是：" + recentFileName;
            insertFailedManualBackupRecord(createReqVO.getRemark(), failureReason);
            throw exception(SHOP_BACKUP_CREATE_FAILED, failureReason);
        }
    }

    private void insertFailedManualBackupRecord(String remark, String failureReason) {
        LocalDateTime now = LocalDateTime.now();
        String month = now.format(MONTH_FORMATTER);
        String fileName = "shop-backup-failed-" + now.format(NO_TIME_FORMATTER) + ".shopbak";
        Path backupPath = resolveBackupDir().resolve(sourceDirName(ShopBackupSourceEnum.MANUAL.getSource()))
                .resolve(month)
                .resolve(fileName);

        ShopBackupRecordDO backup = new ShopBackupRecordDO();
        backup.setSource(ShopBackupSourceEnum.MANUAL.getSource());
        backup.setBackupTime(now);
        backup.setSchemaVersion(resolveSchemaVersion());
        backup.setBackupFormatVersion(CURRENT_BACKUP_FORMAT_VERSION);
        backup.setYearValue(now.getYear());
        backup.setMonthValue(now.getMonthValue());
        backup.setFileName(fileName);
        backup.setFilePath(backupPath.toString());
        backup.setFileSize(0L);
        backup.setEncrypted(true);
        backup.setAssetCount(0);
        backup.setAssetMissingCount(0);
        backup.setStatus(ShopSecurityTaskStatusEnum.FAILED.getStatus());
        backup.setOperatorId(getOperatorId());
        backup.setFailReason(limit(failureReason, 1000));
        backup.setRemark(remark);
        backupRecordMapper.insert(backup);
    }

    private String fileNameOf(ShopBackupRecordDO backup) {
        if (StringUtils.hasText(backup.getFileName())) {
            return backup.getFileName();
        }
        if (StringUtils.hasText(backup.getFilePath())) {
            return Path.of(backup.getFilePath()).getFileName().toString();
        }
        return "未知备份文件";
    }

    private List<Path> scanBackupFiles() throws IOException {
        Path backupDir = resolveBackupDir();
        if (!Files.exists(backupDir)) {
            return List.of();
        }
        Set<Path> paths = new LinkedHashSet<>();
        try (Stream<Path> stream = Files.list(backupDir)) {
            stream.filter(Files::isRegularFile)
                    .filter(this::isShopBackupFile)
                    .forEach(path -> paths.add(path.toAbsolutePath().normalize()));
        }
        for (String sourceDirName : SOURCE_DIRS.values()) {
            Path sourceDir = backupDir.resolve(sourceDirName);
            if (!Files.exists(sourceDir)) {
                continue;
            }
            try (Stream<Path> stream = Files.walk(sourceDir, 2)) {
                stream.filter(Files::isRegularFile)
                        .filter(this::isShopBackupFile)
                        .forEach(path -> paths.add(path.toAbsolutePath().normalize()));
            }
        }
        return new ArrayList<>(paths);
    }

    private boolean isShopBackupFile(Path path) {
        return path.getFileName().toString().endsWith(".shopbak");
    }

    private ShopBackupFileRespVO toBackupFileResp(Path path) {
        ShopBackupFileRespVO respVO = new ShopBackupFileRespVO();
        respVO.setFileName(path.getFileName().toString());
        respVO.setFilePath(path.toString());
        respVO.setFileExists(Files.exists(path));
        BackupPathInfo pathInfo = parseBackupPath(path);
        respVO.setSource(pathInfo.source());
        respVO.setMonth(pathInfo.month());
        try {
            respVO.setFileSize(Files.size(path));
            respVO.setLastModifiedTime(LocalDateTime.ofInstant(Files.getLastModifiedTime(path).toInstant(), ZoneId.systemDefault()));
            respVO.setEncrypted(ShopBackupCrypto.isEncryptedBackup(path));
        } catch (Exception ignored) {
            respVO.setEncrypted(false);
        }

        ShopBackupRecordDO record = getBackupRecordByFile(path);
        if (record != null) {
            respVO.setRecordId(record.getId());
            respVO.setSource(record.getSource());
            respVO.setSchemaVersion(record.getSchemaVersion());
            respVO.setBackupFormatVersion(record.getBackupFormatVersion());
            respVO.setContentHash(record.getContentHash());
            respVO.setAssetCount(record.getAssetCount());
            respVO.setAssetMissingCount(record.getAssetMissingCount());
            if (record.getBackupTime() != null) {
                respVO.setMonth(record.getBackupTime().format(MONTH_FORMATTER));
            }
        }
        enrichBackupFileMetadata(respVO, path);
        return respVO;
    }

    private void enrichBackupFileMetadata(ShopBackupFileRespVO respVO, Path path) {
        if (!Boolean.TRUE.equals(respVO.getEncrypted())) {
            return;
        }
        try {
            BackupSnapshot snapshot = ShopBackupCrypto.decryptFromFile(objectMapper, path,
                    BackupSnapshot.class, resolveBackupPassword());
            respVO.setBackupScope(snapshot.getBackupScope());
            respVO.setModuleKeys(snapshot.getModuleKeys());
            if (!StringUtils.hasText(respVO.getSchemaVersion())) {
                respVO.setSchemaVersion(snapshot.getSchemaVersion());
            }
            if (respVO.getBackupFormatVersion() == null) {
                respVO.setBackupFormatVersion(snapshot.getBackupFormatVersion());
            }
            if (!StringUtils.hasText(respVO.getContentHash())) {
                respVO.setContentHash(snapshot.getContentHash());
            }
            if (respVO.getAssetCount() == null) {
                respVO.setAssetCount(snapshot.getAssetCount());
            }
            if (respVO.getAssetMissingCount() == null) {
                respVO.setAssetMissingCount(snapshot.getAssetMissingCount());
            }
            List<ShopBackupContentRespVO> contents = buildBackupContents(snapshot);
            respVO.setBackupContents(contents);
            respVO.setTableCount(contents.stream()
                    .map(ShopBackupContentRespVO::getTableCount)
                    .filter(Objects::nonNull)
                    .reduce(0, Integer::sum));
            respVO.setRowCount(contents.stream()
                    .map(ShopBackupContentRespVO::getRowCount)
                    .filter(Objects::nonNull)
                    .reduce(0L, Long::sum));
        } catch (Exception ignored) {
            respVO.setBackupContents(List.of());
            respVO.setTableCount(0);
            respVO.setRowCount(0L);
        }
    }

    private List<ShopBackupContentRespVO> buildBackupContents(BackupSnapshot snapshot) {
        Map<String, ShopBackupContentRespVO> contents = new LinkedHashMap<>();
        List<TableSnapshot> tables = snapshot.getTables() == null ? List.of() : snapshot.getTables();
        for (TableSnapshot table : tables) {
            String moduleKey = StringUtils.hasText(table.getModuleKey())
                    ? table.getModuleKey() : moduleKeyForTable(table.getName());
            ShopBackupContentRespVO content = contents.computeIfAbsent(moduleKey, this::createBackupContent);
            content.getTables().add(table.getName());
            content.setTableCount(content.getTables().size());
            long rowCount = table.getRows() == null ? 0L : table.getRows().size();
            content.setRowCount((content.getRowCount() == null ? 0L : content.getRowCount()) + rowCount);
            content.setScoped(Boolean.TRUE.equals(content.getScoped()) || Boolean.TRUE.equals(table.getScoped()));
        }
        return new ArrayList<>(contents.values());
    }

    private ShopBackupContentRespVO createBackupContent(String moduleKey) {
        BackupModuleDefinition module = findBackupModule(moduleKey);
        ShopBackupContentRespVO content = new ShopBackupContentRespVO();
        content.setModuleKey(moduleKey);
        content.setModuleName(module == null ? fallbackModuleName(moduleKey) : module.name());
        content.setDescription(module == null ? "Uncategorized database tables" : module.description());
        content.setTables(new ArrayList<>());
        content.setTableCount(0);
        content.setRowCount(0L);
        content.setScoped(false);
        return content;
    }

    private BackupModuleDefinition findBackupModule(String moduleKey) {
        return BACKUP_MODULES.stream()
                .filter(module -> Objects.equals(module.key(), moduleKey))
                .findFirst()
                .orElse(null);
    }

    private String fallbackModuleName(String moduleKey) {
        if (MODULE_OTHER_TABLES.equals(moduleKey)) {
            return "Other system tables";
        }
        return moduleKey;
    }

    private BackupPathInfo parseBackupPath(Path path) {
        Path backupDir = resolveBackupDir();
        Path normalized = path.toAbsolutePath().normalize();
        if (!normalized.startsWith(backupDir)) {
            return new BackupPathInfo(null, null);
        }
        Path relative = backupDir.relativize(normalized);
        if (relative.getNameCount() < 3) {
            return new BackupPathInfo(null, null);
        }
        Integer source = sourceForDir(relative.getName(0).toString());
        String month = relative.getName(1).toString();
        if (source == null || !month.matches("\\d{4}-\\d{2}")) {
            return new BackupPathInfo(source, null);
        }
        return new BackupPathInfo(source, month);
    }

    private String sourceDirName(Integer source) {
        return SOURCE_DIRS.getOrDefault(source, "manual");
    }

    private Integer sourceForDir(String dirName) {
        return SOURCE_DIRS.entrySet().stream()
                .filter(entry -> entry.getValue().equals(dirName))
                .map(Map.Entry::getKey)
                .findFirst()
                .orElse(null);
    }

    private List<ImageAssetSnapshot> collectImageAssets(List<TableSnapshot> tables) {
        Set<String> imageUrls = new LinkedHashSet<>();
        for (TableSnapshot table : tables) {
            for (Map<String, Object> row : table.getRows()) {
                row.values().stream()
                        .filter(String.class::isInstance)
                        .map(String.class::cast)
                        .filter(value -> value.startsWith("/product-picture/"))
                        .forEach(imageUrls::add);
            }
        }
        List<ImageAssetSnapshot> assets = new ArrayList<>();
        for (String imageUrl : imageUrls) {
            assets.add(toImageAssetSnapshot(imageUrl));
        }
        return assets;
    }

    private ImageAssetSnapshot toImageAssetSnapshot(String imageUrl) {
        ImageAssetSnapshot asset = new ImageAssetSnapshot();
        asset.setImageUrl(imageUrl);
        asset.setFileName(imageUrl.substring("/product-picture/".length()));
        Path path = productPictureStorage != null ? productPictureStorage.resolveLocalFile(imageUrl) : null;
        if (path == null || !Files.exists(path)) {
            asset.setMissing(true);
            return asset;
        }
        try {
            byte[] bytes = Files.readAllBytes(path);
            asset.setFileSize((long) bytes.length);
            asset.setSha256(sha256Hex(bytes));
            asset.setContentBase64(Base64.getEncoder().encodeToString(bytes));
            asset.setMissing(false);
        } catch (IOException ex) {
            asset.setMissing(true);
        }
        return asset;
    }

    private String computeContentHash(BackupSnapshot snapshot) {
        try {
            return sha256Hex(objectMapper.writeValueAsBytes(List.of(
                    snapshot.getSchemaVersion(),
                    snapshot.getBackupScope(),
                    snapshot.getModuleKeys(),
                    snapshot.getTables(),
                    snapshot.getImageAssets()
            )));
        } catch (Exception ex) {
            throw new IllegalStateException("计算备份内容指纹失败", ex);
        }
    }

    private String sha256Hex(byte[] bytes) {
        try {
            return HexFormat.of().formatHex(MessageDigest.getInstance("SHA-256").digest(bytes));
        } catch (Exception ex) {
            throw new IllegalStateException("计算 SHA-256 失败", ex);
        }
    }

    private void enrichFileExists(ShopBackupRecordDO backup) {
        backup.setFileExists(StringUtils.hasText(backup.getFilePath()) && Files.exists(Path.of(backup.getFilePath())));
    }

    private Map<String, Object> normalizeRow(Map<String, Object> row) {
        row.replaceAll((key, value) -> normalizeValue(value));
        return row;
    }

    private Object normalizeValue(Object value) {
        if (value instanceof Timestamp timestamp) {
            return timestamp.toLocalDateTime().format(SQL_TIME_FORMATTER);
        }
        if (value instanceof LocalDateTime localDateTime) {
            return localDateTime.format(SQL_TIME_FORMATTER);
        }
        if (value instanceof java.sql.Date date) {
            return date.toLocalDate().toString();
        }
        if (value instanceof LocalDate localDate) {
            return localDate.toString();
        }
        if (value instanceof Time time) {
            return time.toLocalTime().toString();
        }
        if (value instanceof Date date) {
            return LocalDateTime.ofInstant(date.toInstant(), ZoneId.systemDefault()).format(SQL_TIME_FORMATTER);
        }
        if (value instanceof byte[] bytes && bytes.length == 1) {
            return bytes[0] != 0;
        }
        return value;
    }

    private ShopBackupRecordDO validateBackupExists(Long id) {
        ShopBackupRecordDO backup = getBackup(id);
        if (backup == null) {
            throw exception(SHOP_BACKUP_NOT_EXISTS);
        }
        return backup;
    }

    private String firstText(String... values) {
        for (String value : values) {
            if (StringUtils.hasText(value)) {
                return value;
            }
        }
        return null;
    }

    private String toJson(Object data) {
        try {
            return objectMapper.writeValueAsString(data);
        } catch (Exception ex) {
            return "[]";
        }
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

    private record BackupPathInfo(Integer source, String month) {
    }

    private record BackupCreateResult(Long id, Boolean reused, String fileName) {
    }

    private record BackupSelection(String backupScope, List<String> moduleKeys) {
    }

    private record BackupModuleDefinition(String key, String name, String description, List<String> tables,
                                          Boolean defaultForShop, Boolean defaultForFull) {
    }

    private record BackupTableDefinition(String name, String moduleKey, String selectSql, Boolean scoped) {
    }

    @Data
    public static class BackupSnapshot {
        private String version;
        private Integer backupFormatVersion;
        private String schemaVersion;
        private Integer source;
        private String month;
        private String backupScope;
        private List<String> moduleKeys;
        private String backupTime;
        private String contentHash;
        private Integer assetCount;
        private Integer assetMissingCount;
        private List<TableSnapshot> tables;
        private List<ImageAssetSnapshot> imageAssets;
    }

    @Data
    public static class TableSnapshot {
        private String name;
        private String moduleKey;
        private Boolean scoped;
        private String createSql;
        private List<Map<String, Object>> rows;
    }

    @Data
    public static class ImageAssetSnapshot {
        private String imageUrl;
        private String fileName;
        private Long fileSize;
        private String sha256;
        private String contentBase64;
        private Boolean missing;
    }

}
