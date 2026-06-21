package cn.iocoder.yudao.module.shop.dal.dataobject.security;

import cn.iocoder.yudao.framework.tenant.core.db.TenantBaseDO;
import cn.iocoder.yudao.module.shop.enums.security.ShopSecurityTaskStatusEnum;
import com.baomidou.mybatisplus.annotation.KeySequence;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.time.LocalDateTime;

/**
 * Shop 数据恢复记录 DO。
 */
@TableName("shop_restore_record")
@KeySequence("shop_restore_record_seq")
@Data
@EqualsAndHashCode(callSuper = true)
public class ShopRestoreRecordDO extends TenantBaseDO {

    /**
     * 恢复记录编号。
     */
    private Long id;
    /**
     * 被恢复的备份记录编号。
     */
    private Long backupRecordId;
    /**
     * 恢复前自动备份记录编号。
     */
    private Long beforeBackupRecordId;
    /**
     * 恢复文件路径。
     */
    private String filePath;
    /**
     * 恢复文件对应的 Shop 数据库版本。
     */
    private String schemaVersion;
    /**
     * 恢复时间。
     */
    private LocalDateTime restoreTime;
    /**
     * 恢复状态。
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
