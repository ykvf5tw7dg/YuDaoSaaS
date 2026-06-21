package cn.iocoder.yudao.module.shop.dal.dataobject.security;

import cn.iocoder.yudao.framework.tenant.core.db.TenantBaseDO;
import com.baomidou.mybatisplus.annotation.KeySequence;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.time.LocalDateTime;

/**
 * Shop 备份删除记录 DO。
 */
@TableName("shop_backup_delete_record")
@KeySequence("shop_backup_delete_record_seq")
@Data
@EqualsAndHashCode(callSuper = true)
public class ShopBackupDeleteRecordDO extends TenantBaseDO {

    /**
     * 删除记录编号。
     */
    private Long id;
    /**
     * 删除来源：10 用户主动删除，20 系统自动清理。
     */
    private Integer source;
    /**
     * 删除时间。
     */
    private LocalDateTime deleteTime;
    /**
     * 删除文件数量。
     */
    private Integer fileCount;
    /**
     * 删除文件清单 JSON。
     */
    private String fileList;
    /**
     * 操作人编号。
     */
    private Long operatorId;
    /**
     * 备注。
     */
    private String remark;

}
