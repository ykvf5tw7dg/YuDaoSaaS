package cn.iocoder.yudao.module.iot.service.rule.data;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.BooleanUtil;
import cn.hutool.core.util.StrUtil;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.common.util.json.JsonUtils;
import cn.iocoder.yudao.framework.common.util.object.BeanUtils;
import cn.iocoder.yudao.module.iot.util.IotSqlIdentifierValidator;
import cn.iocoder.yudao.module.iot.controller.admin.rule.vo.data.sink.IotDataSinkPageReqVO;
import cn.iocoder.yudao.module.iot.controller.admin.rule.vo.data.sink.IotDataSinkSaveReqVO;
import cn.iocoder.yudao.module.iot.controller.admin.rule.vo.data.sink.IotDatabaseAutoCreateTableReqVO;
import cn.iocoder.yudao.module.iot.dal.dataobject.rule.IotDataSinkDO;
import cn.iocoder.yudao.module.iot.dal.dataobject.rule.config.IotDataSinkDatabaseConfig;
import cn.iocoder.yudao.module.iot.dal.mysql.rule.IotDataSinkMapper;
import cn.iocoder.yudao.module.iot.dal.redis.RedisKeyConstants;
import cn.iocoder.yudao.module.iot.enums.rule.IotDataSinkTypeEnum;
import com.zaxxer.hikari.HikariConfig;
import com.zaxxer.hikari.HikariDataSource;
import jakarta.annotation.Resource;
import lombok.extern.slf4j.Slf4j;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.context.annotation.Lazy;
import org.springframework.stereotype.Service;
import org.springframework.validation.annotation.Validated;

import java.sql.Connection;
import java.sql.Statement;
import java.util.*;
import java.util.stream.Collectors;

import static cn.iocoder.yudao.framework.common.exception.util.ServiceExceptionUtil.exception;
import static cn.iocoder.yudao.module.iot.enums.ErrorCodeConstants.DATA_SINK_DELETE_FAIL_USED_BY_RULE;
import static cn.iocoder.yudao.module.iot.enums.ErrorCodeConstants.DATA_SINK_NOT_EXISTS;

/**
 * IoT 数据流转目的 Service 实现类
 *
 * @author HUIHUI
 */
@Service
@Validated
@Slf4j
public class IotDataSinkServiceImpl implements IotDataSinkService {

    @Resource
    private IotDataSinkMapper dataSinkMapper;

    @Resource
    @Lazy // 延迟，避免循环依赖报错
    private IotDataRuleService dataRuleService;

    @Override
    public Long createDataSink(IotDataSinkSaveReqVO createReqVO) {
        // 验证数据库配置的标识符安全性
        validateDatabaseConfig(createReqVO);

        IotDataSinkDO dataBridge = BeanUtils.toBean(createReqVO, IotDataSinkDO.class);
        dataSinkMapper.insert(dataBridge);
        return dataBridge.getId();
    }

    @Override
    public void updateDataSink(IotDataSinkSaveReqVO updateReqVO) {
        // 校验存在
        validateDataBridgeExists(updateReqVO.getId());

        // 验证数据库配置的标识符安全性
        validateDatabaseConfig(updateReqVO);

        // 更新
        IotDataSinkDO updateObj = BeanUtils.toBean(updateReqVO, IotDataSinkDO.class);
        dataSinkMapper.updateById(updateObj);
    }

    @Override
    public void deleteDataSink(Long id) {
        // 校验存在
        IotDataSinkDO dataSink = validateDataBridgeExists(id);
        // 校验是否被数据流转规则使用
        if (CollUtil.isNotEmpty(dataRuleService.getDataRuleListBySinkId(id))) {
            throw exception(DATA_SINK_DELETE_FAIL_USED_BY_RULE);
        }

        // 如果是 Database 类型，删除对应的数据库表
        if (IotDataSinkTypeEnum.DATABASE.getType().equals(dataSink.getType())) {
            tryDropDatabaseTable(dataSink);
        }

        // 删除数据目的
        dataSinkMapper.deleteById(id);
    }

    private IotDataSinkDO validateDataBridgeExists(Long id) {
        IotDataSinkDO dataSink = dataSinkMapper.selectById(id);
        if (dataSink == null) {
            throw exception(DATA_SINK_NOT_EXISTS);
        }
        return dataSink;
    }

    @Override
    public IotDataSinkDO getDataSink(Long id) {
        return dataSinkMapper.selectById(id);
    }

    @Override
    @Cacheable(value = RedisKeyConstants.DATA_SINK, key = "#id")
    public IotDataSinkDO getDataSinkFromCache(Long id) {
        return dataSinkMapper.selectById(id);
    }

    @Override
    public PageResult<IotDataSinkDO> getDataSinkPage(IotDataSinkPageReqVO pageReqVO) {
        return dataSinkMapper.selectPage(pageReqVO);
    }

    @Override
    public List<IotDataSinkDO> getDataSinkListByStatus(Integer status) {
        return dataSinkMapper.selectListByStatus(status);
    }

    @Override
    public void validateDataSinksExist(Collection<Long> ids) {
        if (CollUtil.isEmpty(ids)) {
            return;
        }
        List<IotDataSinkDO> sinks = dataSinkMapper.selectByIds(ids);
        if (sinks.size() != ids.size()) {
            throw exception(DATA_SINK_NOT_EXISTS);
        }
    }

    @Override
    public void autoCreateDatabaseTable(IotDatabaseAutoCreateTableReqVO reqVO) {
        HikariDataSource dataSource = null;
        try {
            // 1. 创建数据库连接
            dataSource = createDataSource(reqVO);

            // 2. 生成建表 SQL
            String createTableSql = generateCreateTableSql(
                    reqVO.getTableName(),
                    reqVO.getFieldMapping(),
                    reqVO.getSaveMetadata()
            );

            log.info("[自动建表][生成 SQL] {}", createTableSql);

            // 3. 执行建表 SQL
            try (Connection connection = dataSource.getConnection();
                 Statement statement = connection.createStatement()) {
                statement.execute(createTableSql);
                log.info("[自动建表][创建成功] 表名: {}", reqVO.getTableName());
            }

        } catch (Exception e) {
            log.error("[自动建表][创建失败] 表名: {}", reqVO.getTableName(), e);
            throw new RuntimeException("自动创建数据库表失败: " + e.getMessage(), e);
        } finally {
            if (dataSource != null) {
                dataSource.close();
            }
        }
    }

    /**
     * 验证数据库配置的标识符安全性
     * <p>
     * 对 Database 类型的数据目的，验证表名和列名的合法性
     */
    private void validateDatabaseConfig(IotDataSinkSaveReqVO reqVO) {
        // 只对 Database 类型进行验证
        if (!IotDataSinkTypeEnum.DATABASE.getType().equals(reqVO.getType())) {
            return;
        }

        // 解析配置
        IotDataSinkDatabaseConfig config = JsonUtils.parseObject(
                JsonUtils.toJsonString(reqVO.getConfig()), IotDataSinkDatabaseConfig.class);
        if (config == null) {
            return;
        }

        // 验证表名
        if (StrUtil.isNotBlank(config.getTableName())) {
            IotSqlIdentifierValidator.validateTableName(config.getTableName());
            // 验证表名白名单
            IotSqlIdentifierValidator.validateWhitelist(config.getTableName(),
                    config.getAllowedTables(), "表名");
        }

        // 验证字段映射中的列名
        if (CollUtil.isNotEmpty(config.getFieldMapping())) {
            for (String columnName : config.getFieldMapping().values()) {
                IotSqlIdentifierValidator.validateColumnName(columnName);
                // 验证列名白名单
                IotSqlIdentifierValidator.validateWhitelist(columnName,
                        config.getAllowedColumns(), "列名");
            }
        }
    }

    /**
     * 转义字符串中的单引号，防止 SQL 注入
     */
    private String escapeSqlString(String str) {
        if (str == null) {
            return "";
        }
        // 单引号转义为两个单引号
        return str.replace("'", "''");
    }

    /**
     * 创建数据源
     */
    private HikariDataSource createDataSource(IotDatabaseAutoCreateTableReqVO reqVO) {
        HikariConfig config = new HikariConfig();
        config.setJdbcUrl(reqVO.getUrl());
        config.setUsername(reqVO.getUsername());
        config.setPassword(reqVO.getPassword());
        config.setDriverClassName(reqVO.getDriverClassName());
        config.setMaximumPoolSize(1);
        config.setMinimumIdle(1);
        config.setConnectionTimeout(10000);
        return new HikariDataSource(config);
    }

    /**
     * 生成建表 SQL
     */
    private String generateCreateTableSql(String tableName,
                                           Map<String, String> fieldMapping,
                                           Boolean saveMetadata) {
        // 验证表名（使用统一的验证工具）
        IotSqlIdentifierValidator.validateTableName(tableName);

        List<String> columns = new ArrayList<>();

        // 1. 添加主键 ID
        columns.add("`id` BIGINT NOT NULL AUTO_INCREMENT PRIMARY KEY COMMENT '主键'");

        // 2. 添加元数据字段
        if (BooleanUtil.isTrue(saveMetadata)) {
            columns.add("`device_id` BIGINT NULL COMMENT '设备 ID'");
            columns.add("`tenant_id` BIGINT NULL COMMENT '租户 ID'");
            columns.add("`report_time` DATETIME NULL COMMENT '上报时间'");
        }

        // 3. 添加字段映射的字段
        if (CollUtil.isNotEmpty(fieldMapping)) {
            for (Map.Entry<String, String> entry : fieldMapping.entrySet()) {
                String columnName = entry.getValue();
                String comment = entry.getKey();

                // 验证列名（使用统一的验证工具）
                IotSqlIdentifierValidator.validateColumnName(columnName);

                // 转义 comment 中的单引号
                String escapedComment = escapeSqlString(comment);

                // 默认使用 VARCHAR(255) 类型，用户可以后续修改
                columns.add(String.format("`%s` VARCHAR(255) NULL COMMENT '%s'",
                        columnName, escapedComment));
            }
        }

        // 4. 添加创建时间
        columns.add("`create_time` DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间'");

        // 5. 生成完整的 CREATE TABLE SQL
        return String.format("CREATE TABLE IF NOT EXISTS `%s` (\n  %s\n) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='IoT 设备数据表';",
                tableName,
                String.join(",\n  ", columns));
    }

    @Override
    public void syncDatabaseTableStructure(IotDatabaseAutoCreateTableReqVO reqVO) {
        // 验证表名（使用统一的验证工具）
        IotSqlIdentifierValidator.validateTableName(reqVO.getTableName());

        // 验证所有列名（使用统一的验证工具）
        if (CollUtil.isNotEmpty(reqVO.getFieldMapping())) {
            for (String columnName : reqVO.getFieldMapping().values()) {
                IotSqlIdentifierValidator.validateColumnName(columnName);
            }
        }

        HikariDataSource dataSource = null;
        try {
            // 1. 创建数据库连接
            dataSource = createDataSource(reqVO);

            // 2. 获取现有表结构
            Set<String> existingColumns = getExistingColumns(dataSource, reqVO.getTableName());

            if (existingColumns.isEmpty()) {
                // 如果表不存在，直接创建
                log.info("[同步表结构][表不存在，将创建新表] 表名: {}", reqVO.getTableName());
                autoCreateDatabaseTable(reqVO);
                return;
            }

            // 3. 准备目标列集合（字段映射中的列 + 系统列）
            Set<String> targetColumns = new HashSet<>();
            // 系统列（不能删除）
            Set<String> systemColumns = new HashSet<>(Arrays.asList(
                    "id", "create_time", "device_id", "tenant_id", "report_time"
            ));
            targetColumns.addAll(systemColumns);

            // 字段映射中的列
            if (CollUtil.isNotEmpty(reqVO.getFieldMapping())) {
                reqVO.getFieldMapping().values().forEach(col -> targetColumns.add(col.toLowerCase()));
            }

            // 4. 计算需要添加的列
            List<String> columnsToAdd = new ArrayList<>();
            if (CollUtil.isNotEmpty(reqVO.getFieldMapping())) {
                for (Map.Entry<String, String> entry : reqVO.getFieldMapping().entrySet()) {
                    String columnName = entry.getValue();
                    if (!existingColumns.contains(columnName.toLowerCase())) {
                        columnsToAdd.add(columnName);
                    }
                }
            }

            // 5. 计算需要删除的列（存在于表中，但不在目标列集合中）
            List<String> columnsToDrop = new ArrayList<>();
            for (String existingCol : existingColumns) {
                if (!targetColumns.contains(existingCol.toLowerCase())) {
                    columnsToDrop.add(existingCol);
                }
            }

            // 6. 执行表结构变更
            try (Connection connection = dataSource.getConnection();
                 Statement statement = connection.createStatement()) {

                // 添加新列
                for (String columnName : columnsToAdd) {
                    String comment = reqVO.getFieldMapping().entrySet().stream()
                            .filter(e -> e.getValue().equals(columnName))
                            .map(Map.Entry::getKey)
                            .findFirst()
                            .orElse("");

                    // 转义 comment
                    String escapedComment = escapeSqlString(comment);

                    String alterSql = String.format(
                            "ALTER TABLE `%s` ADD COLUMN `%s` VARCHAR(255) NULL COMMENT '%s'",
                            reqVO.getTableName(), columnName, escapedComment);

                    log.info("[同步表结构][添加列] {}", alterSql);
                    statement.execute(alterSql);
                }

                // 删除多余的列
                for (String columnName : columnsToDrop) {
                    String dropSql = String.format(
                            "ALTER TABLE `%s` DROP COLUMN `%s`",
                            reqVO.getTableName(), columnName);

                    log.info("[同步表结构][删除列] {}", dropSql);
                    statement.execute(dropSql);
                }

                log.info("[同步表结构][同步成功] 表名: {}, 添加列数: {}, 删除列数: {}",
                        reqVO.getTableName(), columnsToAdd.size(), columnsToDrop.size());
            }

        } catch (Exception e) {
            log.error("[同步表结构][同步失败] 表名: {}", reqVO.getTableName(), e);
            throw new RuntimeException("同步数据库表结构失败: " + e.getMessage(), e);
        } finally {
            if (dataSource != null) {
                dataSource.close();
            }
        }
    }

    /**
     * 获取现有表的列名
     */
    private Set<String> getExistingColumns(HikariDataSource dataSource, String tableName) {
        // 验证表名（防止 SQL 注入，使用统一的验证工具）
        IotSqlIdentifierValidator.validateTableName(tableName);

        Set<String> columns = new HashSet<>();
        try (Connection connection = dataSource.getConnection();
             Statement statement = connection.createStatement()) {

            String sql = String.format("SHOW COLUMNS FROM `%s`", tableName);
            try (var resultSet = statement.executeQuery(sql)) {
                while (resultSet.next()) {
                    columns.add(resultSet.getString("Field").toLowerCase());
                }
            }
        } catch (Exception e) {
            // 表不存在时会报错，返回空集合
            log.debug("[获取表结构][表可能不存在] 表名: {}", tableName);
        }
        return columns;
    }

    /**
     * 尝试删除数据库表
     * <p>
     * 删除 Database 数据目的时，同时删除对应的数据库表
     */
    private void tryDropDatabaseTable(IotDataSinkDO dataSink) {
        HikariDataSource dataSource = null;
        try {
            // 直接转换为 IotDataSinkDatabaseConfig 类型
            if (!(dataSink.getConfig() instanceof IotDataSinkDatabaseConfig)) {
                return;
            }
            IotDataSinkDatabaseConfig config = (IotDataSinkDatabaseConfig) dataSink.getConfig();
            if (config == null || StrUtil.isBlank(config.getTableName())) {
                return;
            }

            // 验证表名（使用统一的验证工具）
            IotSqlIdentifierValidator.validateTableName(config.getTableName());

            // 创建数据库连接
            IotDatabaseAutoCreateTableReqVO reqVO = new IotDatabaseAutoCreateTableReqVO();
            reqVO.setUrl(config.getUrl());
            reqVO.setUsername(config.getUsername());
            reqVO.setPassword(config.getPassword());
            reqVO.setDriverClassName(config.getDriverClassName());
            reqVO.setTableName(config.getTableName());

            dataSource = createDataSource(reqVO);

            // 执行 DROP TABLE
            String dropSql = String.format("DROP TABLE IF EXISTS `%s`", config.getTableName());
            try (Connection connection = dataSource.getConnection();
                 Statement statement = connection.createStatement()) {
                statement.execute(dropSql);
                log.info("[删除数据目的][同步删除数据库表成功] 表名: {}", config.getTableName());
            }
        } catch (Exception e) {
            // 删除表失败不影响数据目的的删除，只记录警告日志
            log.warn("[删除数据目的][删除数据库表失败] 数据目的 ID: {}", dataSink.getId(), e);
        } finally {
            if (dataSource != null) {
                dataSource.close();
            }
        }
    }

}
