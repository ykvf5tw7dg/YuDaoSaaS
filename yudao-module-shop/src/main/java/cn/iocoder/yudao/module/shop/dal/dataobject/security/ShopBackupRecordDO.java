package cn.iocoder.yudao.module.shop.dal.dataobject.security;

import cn.iocoder.yudao.framework.tenant.core.db.TenantBaseDO;
import cn.iocoder.yudao.module.shop.enums.security.ShopBackupSourceEnum;
import cn.iocoder.yudao.module.shop.enums.security.ShopSecurityTaskStatusEnum;
import com.baomidou.mybatisplus.annotation.KeySequence;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.time.LocalDateTime;

/**
 * Shop 备份记录 DO。
 */
@TableName("shop_backup_record")
@KeySequence("shop_backup_record_seq")
@Data
@EqualsAndHashCode(callSuper = true)
public class ShopBackupRecordDO extends TenantBaseDO {

    /**
     * 备份记录编号。
     */
    private Long id;
    /**
     * 备份来源。
     *
     * 枚举 {@link ShopBackupSourceEnum}
     */
    private Integer source;
    /**
     * 备份时间。
     */
    private LocalDateTime backupTime;
    /**
     * 备份时的 Shop 数据库版本。
     */
    private String schemaVersion;
    /**
     * 备份文件格式版本。
     */
    private Integer backupFormatVersion;
    /**
     * 备份内容指纹。
     */
    private String contentHash;
    /**
     * 年份。
     */
    private Integer yearValue;
    /**
     * 月份。
     */
    private Integer monthValue;
    /**
     * 文件名称。
     */
    private String fileName;
    /**
     * 文件路径。
     */
    private String filePath;
    /**
     * 文件大小。
     */
    private Long fileSize;
    /**
     * 是否加密。
     */
    private Boolean encrypted;
    /**
     * 图片资产数量。
     */
    private Integer assetCount;
    /**
     * 备份时缺失的图片资产数量。
     */
    private Integer assetMissingCount;
    /**
     * 备份文件是否仍存在。
     */
    @TableField(exist = false)
    private Boolean fileExists;
    /**
     * 备份状态。
     *
     * 枚举 {@link ShopSecurityTaskStatusEnum}
     */
    private Integer status;
    /**
     * 操作人编号。
     */
    private Long operatorId;
    /**
     * 失败原因。
     */
    private String failReason;
    /**
     * 备注。
     */
    private String remark;

}
