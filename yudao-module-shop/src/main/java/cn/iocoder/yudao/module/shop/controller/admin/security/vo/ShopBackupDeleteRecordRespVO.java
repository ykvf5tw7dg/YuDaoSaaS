package cn.iocoder.yudao.module.shop.controller.admin.security.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.time.LocalDateTime;

@Schema(description = "管理后台 - Shop 备份清理记录 Response VO")
@Data
public class ShopBackupDeleteRecordRespVO {

    @Schema(description = "清理记录编号", requiredMode = Schema.RequiredMode.REQUIRED, example = "1024")
    private Long id;

    @Schema(description = "清理来源：10 用户主动删除，20 系统自动清理")
    private Integer source;

    @Schema(description = "清理时间")
    private LocalDateTime deleteTime;

    @Schema(description = "清理文件数量")
    private Integer fileCount;

    @Schema(description = "清理文件名称清单 JSON")
    private String fileList;

    @Schema(description = "操作人编号")
    private Long operatorId;

    @Schema(description = "备注")
    private String remark;

    @Schema(description = "创建时间")
    private LocalDateTime createTime;

}
