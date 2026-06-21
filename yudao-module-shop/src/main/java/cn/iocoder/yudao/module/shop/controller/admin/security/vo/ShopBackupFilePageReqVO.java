package cn.iocoder.yudao.module.shop.controller.admin.security.vo;

import cn.iocoder.yudao.framework.common.pojo.PageParam;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;

@Schema(description = "管理后台 - Shop 备份文件分页 Request VO")
@Data
@EqualsAndHashCode(callSuper = true)
public class ShopBackupFilePageReqVO extends PageParam {

    @Schema(description = "备份文件名称，模糊匹配", example = "shop-backup")
    private String fileName;

    @Schema(description = "文件月份，按修改时间筛选，格式 yyyy-MM", example = "2026-06")
    private String month;

    @Schema(description = "备份来源：10 系统自动备份，20 用户手动备份，30 恢复前自动备份", example = "20")
    private Integer source;

    @Schema(description = "备份时的 Shop 数据库版本", example = "1.0.0")
    private String schemaVersion;

    @Schema(description = "备份文件格式版本", example = "2")
    private Integer backupFormatVersion;

}
