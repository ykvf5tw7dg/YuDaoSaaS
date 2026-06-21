package cn.iocoder.yudao.module.shop.controller.admin.security.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

@Schema(description = "管理后台 - Shop 创建恢复 Response VO")
@Data
public class ShopRestoreCreateRespVO {

    @Schema(description = "恢复记录编号", requiredMode = Schema.RequiredMode.REQUIRED, example = "1024")
    private Long id;

    @Schema(description = "恢复前自动备份记录编号", example = "2048")
    private Long beforeBackupRecordId;

    @Schema(description = "是否复用了已有同内容备份文件")
    private Boolean beforeBackupReused;

    @Schema(description = "恢复前备份文件名称")
    private String beforeBackupFileName;

}
