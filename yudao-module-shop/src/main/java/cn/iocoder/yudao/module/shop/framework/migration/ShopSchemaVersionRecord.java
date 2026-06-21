package cn.iocoder.yudao.module.shop.framework.migration;

import lombok.AllArgsConstructor;
import lombok.Data;

/**
 * Shop 数据库版本记录。
 */
@Data
@AllArgsConstructor
public class ShopSchemaVersionRecord {

    /**
     * 数据库版本号。
     */
    private String version;
    /**
     * SQL 脚本名称。
     */
    private String scriptName;
    /**
     * SQL 脚本校验和。
     */
    private String checksum;
    /**
     * 执行状态。
     */
    private Integer status;
    /**
     * 失败原因。
     */
    private String errorMessage;

    public static ShopSchemaVersionRecord success(ShopMigrationScript script) {
        return new ShopSchemaVersionRecord(script.getVersion(), script.getScriptName(), script.getChecksum(),
                ShopSchemaMigrationStatus.SUCCESS.getStatus(), null);
    }

}
