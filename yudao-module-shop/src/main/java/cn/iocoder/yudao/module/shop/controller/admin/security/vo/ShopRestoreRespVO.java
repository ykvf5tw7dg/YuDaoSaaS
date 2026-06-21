package cn.iocoder.yudao.module.shop.controller.admin.security.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.time.LocalDateTime;

@Schema(description = "管理后台 - Shop 数据恢复 Response VO")
@Data
public class ShopRestoreRespVO {

    @Schema(description = "恢复记录编号", requiredMode = Schema.RequiredMode.REQUIRED, example = "1024")
    private Long id;

    @Schema(description = "被恢复的备份记录编号")
    private Long backupRecordId;

    @Schema(description = "恢复前自动备份记录编号")
    private Long beforeBackupRecordId;

    @Schema(description = "恢复文件路径")
    private String filePath;

    @Schema(description = "恢复文件对应的 Shop 数据库版本")
    private String schemaVersion;

    @Schema(description = "恢复时间")
    private LocalDateTime restoreTime;

    @Schema(description = "恢复状态：10 处理中，20 成功，30 失败")
    private Integer status;

    @Schema(description = "操作人编号")
    private Long operatorId;

    @Schema(description = "失败原因")
    private String failReason;

    @Schema(description = "备注")
    private String remark;

    @Schema(description = "创建时间")
    private LocalDateTime createTime;

}
