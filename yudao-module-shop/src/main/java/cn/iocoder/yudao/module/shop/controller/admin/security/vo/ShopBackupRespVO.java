package cn.iocoder.yudao.module.shop.controller.admin.security.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.time.LocalDateTime;

@Schema(description = "管理后台 - Shop 备份 Response VO")
@Data
public class ShopBackupRespVO {

    @Schema(description = "备份记录编号", requiredMode = Schema.RequiredMode.REQUIRED, example = "1024")
    private Long id;

    @Schema(description = "备份来源：10 系统自动备份，20 用户手动备份，30 恢复前自动备份")
    private Integer source;

    @Schema(description = "备份时间")
    private LocalDateTime backupTime;

    @Schema(description = "备份时的 Shop 数据库版本")
    private String schemaVersion;

    @Schema(description = "备份文件格式版本")
    private Integer backupFormatVersion;

    @Schema(description = "备份内容指纹 SHA-256")
    private String contentHash;

    @Schema(description = "年份")
    private Integer yearValue;

    @Schema(description = "月份")
    private Integer monthValue;

    @Schema(description = "文件名称")
    private String fileName;

    @Schema(description = "文件路径")
    private String filePath;

    @Schema(description = "文件大小，单位字节")
    private Long fileSize;

    @Schema(description = "是否加密")
    private Boolean encrypted;

    @Schema(description = "图片资产数量")
    private Integer assetCount;

    @Schema(description = "备份时缺失的图片资产数量")
    private Integer assetMissingCount;

    @Schema(description = "备份文件是否仍存在")
    private Boolean fileExists;

    @Schema(description = "备份状态：10 处理中，20 成功，30 失败")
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
