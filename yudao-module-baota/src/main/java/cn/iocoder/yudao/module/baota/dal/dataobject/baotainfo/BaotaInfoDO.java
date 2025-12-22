package cn.iocoder.yudao.module.baota.dal.dataobject.baotainfo;

import lombok.*;
import java.util.*;
import java.time.LocalDateTime;
import java.time.LocalDateTime;
import com.baomidou.mybatisplus.annotation.*;
import cn.iocoder.yudao.framework.mybatis.core.dataobject.BaseDO;
import cn.iocoder.yudao.framework.mybatis.core.type.EncryptTypeHandler;
import org.apache.ibatis.type.JdbcType;

/**
 * 客户宝塔信息 DO
 *
 * @author 芋道源码
 */
@TableName(value = "customer_baota_info", autoResultMap = true)
@KeySequence("customer_baota_info_seq") // 用于 Oracle、PostgreSQL、Kingbase、DB2、H2 数据库的主键自增。如果是 MySQL 等数据库，可不写。
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class BaotaInfoDO extends BaseDO {

    /**
     * 主键ID
     */
    @TableId
    private Long id;
    /**
     * 客户名称
     */
    private String customerName;
    /**
     * 宝塔面板URL
     */
    private String baotaUrl;
    /**
     * 宝塔面板账号
     */
    private String username;
    /**
     * 宝塔面板密码（AES加密存储）
     */
    @TableField(typeHandler = EncryptTypeHandler.class, jdbcType = JdbcType.VARCHAR)
    private String password;
    /**
     * 服务器root账号
     */
    private String rootUsername;
    /**
     * 服务器root密码（AES加密存储）
     */
    @TableField(typeHandler = EncryptTypeHandler.class, jdbcType = JdbcType.VARCHAR)
    private String rootPassword;
    /**
     * MySQL账号
     */
    private String mysqlUsername;
    /**
     * MySQL密码（AES加密存储）
     */
    @TableField(typeHandler = EncryptTypeHandler.class, jdbcType = JdbcType.VARCHAR)
    private String mysqlPassword;
    /**
     * Redis密码（AES加密存储）
     */
    @TableField(typeHandler = EncryptTypeHandler.class, jdbcType = JdbcType.VARCHAR)
    private String redisPassword;
    /**
     * 公网IP（支持IPv4/IPv6）
     */
    private String publicIp;
    /**
     * 备注
     */
    private String remark;
    /**
     * 状态（0正常 1停用）
     *
     * 枚举 {@link TODO common_status 对应的类}
     */
    private Integer status;


}
