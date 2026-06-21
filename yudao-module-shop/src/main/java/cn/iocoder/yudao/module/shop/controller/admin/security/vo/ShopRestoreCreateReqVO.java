package cn.iocoder.yudao.module.shop.controller.admin.security.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.Size;
import lombok.Data;

import java.util.List;

@Schema(description = "管理后台 - Shop 创建恢复 Request VO")
@Data
public class ShopRestoreCreateReqVO {

    @Schema(description = "备份记录编号", requiredMode = Schema.RequiredMode.REQUIRED, example = "1")
    private Long backupRecordId;

    @Schema(description = "备份文件路径；从备份文件列表发起恢复时传入", example = "E:/shop-backups/manual/2026-06/shop-backup.shopbak")
    @Size(max = 512, message = "备份文件路径不能超过 512 个字符")
    private String filePath;

    @Schema(description = "数据库密码，用于解密备份文件", requiredMode = Schema.RequiredMode.REQUIRED, example = "LP-2025322301")
    private String databasePassword;

    @Schema(description = "备注", example = "恢复商品数据")
    @Size(max = 500, message = "备注不能超过 500 个字符")
    private String remark;

    @Schema(description = "恢复模式：shop_system、full_system、custom", example = "shop_system")
    private String restoreMode;

    @Schema(description = "自定义恢复模块标识列表")
    private List<String> moduleKeys;

    @Schema(description = "Shop 鏁版嵁鎭㈠绉熸埛缂栧彿锛岃秴绾х鐞嗗憳鎭㈠瀹屾暣绯荤粺鏃朵娇鐢?", example = "1")
    private Long restoreTenantId;

    @Schema(description = "完整系统恢复时是否恢复全部 Shop 租户数据", example = "false")
    private Boolean restoreAllTenants;

}
