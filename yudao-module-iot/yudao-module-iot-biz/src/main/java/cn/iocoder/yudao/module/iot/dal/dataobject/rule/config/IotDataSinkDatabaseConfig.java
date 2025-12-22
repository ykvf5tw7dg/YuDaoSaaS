package cn.iocoder.yudao.module.iot.dal.dataobject.rule.config;

import lombok.Data;

import java.util.Map;
import java.util.Set;

/**
 * IoT Database 配置 {@link IotAbstractDataSinkConfig} 实现类
 * <p>
 * 用于将 IoT 设备数据保存到数据库（MySQL、PostgreSQL 等）
 *
 * @author 芋道源码
 */
@Data
public class IotDataSinkDatabaseConfig extends IotAbstractDataSinkConfig {

    /**
     * 数据库连接 URL
     * <p>
     * 示例：jdbc:mysql://localhost:3306/ruoyi-vue-pro?useSSL=false&serverTimezone=Asia/Shanghai
     */
    private String url;

    /**
     * 数据库用户名
     */
    private String username;

    /**
     * 数据库密码
     */
    private String password;

    /**
     * 数据库驱动类名
     * <p>
     * 示例：com.mysql.cj.jdbc.Driver（MySQL 8.x）
     * 示例：org.postgresql.Driver（PostgreSQL）
     */
    private String driverClassName;

    /**
     * 目标表名
     * <p>
     * 设备数据将保存到此表中
     */
    private String tableName;

    /**
     * 字段映射配置
     * <p>
     * key: 设备消息中的字段名（如：temperature、humidity）
     * value: 数据库表中的列名（如：temp_value、humi_value）
     * <p>
     * 如果不配置，默认使用设备消息中的字段名作为列名
     */
    private Map<String, String> fieldMapping;

    /**
     * 是否保存设备元数据
     * <p>
     * 如果为 true，会自动添加以下字段：
     * - device_id: 设备 ID
     * - product_key: 产品 Key
     * - device_name: 设备名称
     * - tenant_id: 租户 ID
     * - report_time: 上报时间
     */
    private Boolean saveMetadata;

    /**
     * 允许的表名白名单（可选）
     * <p>
     * 如果配置了白名单，只允许使用白名单中的表名，提供额外的安全保护
     * <p>
     * 示例：["device_data", "sensor_readings", "iot_events"]
     */
    private Set<String> allowedTables;

    /**
     * 允许的列名白名单（可选）
     * <p>
     * 如果配置了白名单，只允许使用白名单中的列名，提供额外的安全保护
     * <p>
     * 示例：["device_id", "temperature", "humidity", "timestamp"]
     */
    private Set<String> allowedColumns;

}
