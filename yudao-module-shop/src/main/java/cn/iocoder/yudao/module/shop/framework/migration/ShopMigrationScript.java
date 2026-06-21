package cn.iocoder.yudao.module.shop.framework.migration;

import lombok.AllArgsConstructor;
import lombok.Data;

/**
 * Shop 数据库迁移脚本。
 */
@Data
@AllArgsConstructor
public class ShopMigrationScript {

    /**
     * 版本号，例如 1.0.0。
     */
    private String version;
    /**
     * SQL 脚本名称。
     */
    private String scriptName;
    /**
     * SQL 脚本完整内容。
     */
    private String content;
    /**
     * SQL 脚本 SHA-256 校验和。
     */
    private String checksum;

}
