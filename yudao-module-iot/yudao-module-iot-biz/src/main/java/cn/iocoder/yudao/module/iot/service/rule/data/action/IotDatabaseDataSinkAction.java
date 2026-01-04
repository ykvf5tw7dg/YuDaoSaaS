package cn.iocoder.yudao.module.iot.service.rule.data.action;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.lang.Assert;
import cn.hutool.core.util.BooleanUtil;
import cn.hutool.core.util.StrUtil;
import cn.iocoder.yudao.framework.common.util.json.JsonUtils;
import cn.iocoder.yudao.module.iot.util.IotSqlIdentifierValidator;
import cn.iocoder.yudao.module.iot.core.mq.message.IotDeviceMessage;
import cn.iocoder.yudao.module.iot.dal.dataobject.rule.IotDataSinkDO;
import cn.iocoder.yudao.module.iot.dal.dataobject.rule.config.IotDataSinkDatabaseConfig;
import cn.iocoder.yudao.module.iot.enums.rule.IotDataSinkTypeEnum;
import com.zaxxer.hikari.HikariConfig;
import com.zaxxer.hikari.HikariDataSource;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

import javax.sql.DataSource;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.Timestamp;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Database 的 {@link IotDataRuleAction} 实现类
 * <p>
 * 将 IoT 设备数据保存到数据库（MySQL、PostgreSQL 等）
 *
 * @author 芋道源码
 */
@Component
@Slf4j
public class IotDatabaseDataSinkAction extends IotDataRuleCacheableAction<IotDataSinkDatabaseConfig, DataSource> {

    @Override
    public Integer getType() {
        return IotDataSinkTypeEnum.DATABASE.getType();
    }

    @Override
    protected DataSource initProducer(IotDataSinkDatabaseConfig config) throws Exception {
        // 创建 HikariCP 数据源
        HikariConfig hikariConfig = new HikariConfig();
        hikariConfig.setJdbcUrl(config.getUrl());
        hikariConfig.setUsername(config.getUsername());
        hikariConfig.setPassword(config.getPassword());
        hikariConfig.setDriverClassName(config.getDriverClassName());
        
        // 连接池配置
        hikariConfig.setMaximumPoolSize(10); // 最大连接数
        hikariConfig.setMinimumIdle(2);      // 最小空闲连接数
        hikariConfig.setConnectionTimeout(30000); // 连接超时时间（30秒）
        hikariConfig.setIdleTimeout(600000);      // 空闲超时时间（10分钟）
        hikariConfig.setMaxLifetime(1800000);     // 最大生命周期（30分钟）
        
        log.info("[initProducer][创建数据库连接池] url: {}, username: {}", config.getUrl(), config.getUsername());
        return new HikariDataSource(hikariConfig);
    }

    @Override
    protected void closeProducer(DataSource dataSource) throws Exception {
        if (dataSource instanceof HikariDataSource) {
            ((HikariDataSource) dataSource).close();
            log.info("[closeProducer][关闭数据库连接池]");
        }
    }

    @Override
    protected void execute(IotDeviceMessage message, IotDataSinkDatabaseConfig config) throws Exception {
        Assert.notNull(config, "配置不能为空");
        Assert.notBlank(config.getTableName(), "表名不能为空");

        // 1. 验证表名安全性
        IotSqlIdentifierValidator.validateTableName(config.getTableName());
        IotSqlIdentifierValidator.validateWhitelist(config.getTableName(), 
                config.getAllowedTables(), "表名");

        // 2. 获取数据源
        DataSource dataSource = getProducer(config);

        // 3. 构建要保存的数据
        Map<String, Object> dataToSave = buildDataToSave(message, config);
        if (CollUtil.isEmpty(dataToSave)) {
            log.warn("[execute][消息 {} 没有可保存的数据]", message.getId());
            return;
        }

        // 4. 生成安全的 SQL 语句
        String sql = generateInsertSql(config.getTableName(), dataToSave);
        
        // 5. 执行插入
        try (Connection connection = dataSource.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {
            
            // 设置参数（使用 PreparedStatement 防止 SQL 注入）
            int paramIndex = 1;
            for (Map.Entry<String, Object> entry : dataToSave.entrySet()) {
                Object value = entry.getValue();
                if (value instanceof LocalDateTime) {
                    statement.setTimestamp(paramIndex++, Timestamp.valueOf((LocalDateTime) value));
                } else {
                    statement.setObject(paramIndex++, value);
                }
            }
            
            // 执行插入
            int rows = statement.executeUpdate();
            log.info("[execute][保存数据成功] 表: {}, 影响行数: {}, 消息ID: {}", 
                    config.getTableName(), rows, message.getId());
            
        } catch (Exception e) {
            log.error("[execute][保存数据失败] 表: {}, 消息: {}", config.getTableName(), message, e);
            throw e;
        }
    }

    /**
     * 构建要保存的数据
     *
     * @param message 设备消息
     * @param config  配置
     * @return 要保存的数据
     */
    private Map<String, Object> buildDataToSave(IotDeviceMessage message, IotDataSinkDatabaseConfig config) {
        Map<String, Object> data = new HashMap<>();

        // 1. 处理设备元数据（如果配置了保存元数据）
        if (BooleanUtil.isTrue(config.getSaveMetadata())) {
            data.put("device_id", message.getDeviceId());
            data.put("tenant_id", message.getTenantId());
            if (message.getReportTime() != null) {
                data.put("report_time", message.getReportTime());
            }
            // TODO: 如果需要 product_key 和 device_name，需要从设备服务查询
        }

        // 2. 处理设备消息中的属性数据
        if (message.getParams() instanceof Map) {
            Map<?, ?> params = (Map<?, ?>) message.getParams();
            params.forEach((key, value) -> {
                String fieldName = key.toString();
                
                // 2.1 如果配置了字段映射，使用映射后的列名
                if (CollUtil.isNotEmpty(config.getFieldMapping()) 
                        && config.getFieldMapping().containsKey(fieldName)) {
                    fieldName = config.getFieldMapping().get(fieldName);
                }
                
                // 2.2 验证列名安全性
                try {
                    IotSqlIdentifierValidator.validateColumnName(fieldName);
                    IotSqlIdentifierValidator.validateWhitelist(fieldName, 
                            config.getAllowedColumns(), "列名");
                } catch (IllegalArgumentException e) {
                    log.warn("[buildDataToSave][跳过非法列名] 列名: {}, 原因: {}", fieldName, e.getMessage());
                    return; // 跳过非法列名
                }
                
                // 2.3 处理值的类型
                Object processedValue = processValue(value);
                data.put(fieldName, processedValue);
            });
        }

        return data;
    }

    /**
     * 处理值的类型
     * <p>
     * 将复杂对象转换为 JSON 字符串
     *
     * @param value 原始值
     * @return 处理后的值
     */
    private Object processValue(Object value) {
        if (value == null) {
            return null;
        }
        
        // 基本类型直接返回
        if (value instanceof String || value instanceof Number || value instanceof Boolean) {
            return value;
        }
        
        // 时间类型直接返回
        if (value instanceof LocalDateTime || value instanceof java.util.Date) {
            return value;
        }
        
        // 复杂对象转换为 JSON 字符串
        return JsonUtils.toJsonString(value);
    }

    /**
     * 生成安全的 INSERT SQL 语句
     * <p>
     * 使用反引号转义表名和列名，防止 SQL 注入
     *
     * @param tableName 表名（已验证）
     * @param data      数据（列名已验证）
     * @return 安全的 SQL 语句
     */
    private String generateInsertSql(String tableName, Map<String, Object> data) {
        // 1. 转义表名
        String escapedTableName = IotSqlIdentifierValidator.escapeIdentifier(tableName);
        
        // 2. 转义列名并生成占位符
        List<String> escapedColumns = new ArrayList<>();
        List<String> placeholders = new ArrayList<>();
        
        for (String column : data.keySet()) {
            escapedColumns.add(IotSqlIdentifierValidator.escapeIdentifier(column));
            placeholders.add("?");
        }
        
        // 3. 生成 SQL 语句
        String sql = String.format("INSERT INTO %s (%s) VALUES (%s)",
                escapedTableName,
                String.join(", ", escapedColumns),
                String.join(", ", placeholders));
        
        log.debug("[generateInsertSql][生成安全SQL] {}", sql);
        return sql;
    }

}
