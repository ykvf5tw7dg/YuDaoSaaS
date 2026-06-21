package cn.iocoder.yudao.module.shop.controller.admin.security.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.time.LocalDateTime;
import java.util.List;

@Schema(description = "管理后台 - Shop 备份文件 Response VO")
@Data
public class ShopBackupFileRespVO {

    @Schema(description = "匹配到的备份记录编号；手动放入目录的孤立文件可能为空")
    private Long recordId;

    @Schema(description = "文件名称")
    private String fileName;

    @Schema(description = "文件路径")
    private String filePath;

    @Schema(description = "备份来源：10 系统自动备份，20 用户手动备份，30 恢复前自动备份")
    private Integer source;

    @Schema(description = "备份月份，格式 yyyy-MM")
    private String month;

    @Schema(description = "备份时的 Shop 数据库版本")
    private String schemaVersion;

    @Schema(description = "备份文件格式版本")
    private Integer backupFormatVersion;

    @Schema(description = "Backup scope: full_system, shop_system, custom")
    private String backupScope;

    @Schema(description = "Backup module keys")
    private List<String> moduleKeys;

    @Schema(description = "Backup content summary")
    private List<ShopBackupContentRespVO> backupContents;

    @Schema(description = "Backup table count")
    private Integer tableCount;

    @Schema(description = "Backup row count")
    private Long rowCount;

    @Schema(description = "备份内容指纹 SHA-256")
    private String contentHash;

    @Schema(description = "文件大小，单位字节")
    private Long fileSize;

    @Schema(description = "是否为加密备份文件")
    private Boolean encrypted;

    @Schema(description = "图片资产数量")
    private Integer assetCount;

    @Schema(description = "备份时缺失的图片资产数量")
    private Integer assetMissingCount;

    @Schema(description = "文件是否存在")
    private Boolean fileExists;

    @Schema(description = "最后修改时间")
    private LocalDateTime lastModifiedTime;

}
