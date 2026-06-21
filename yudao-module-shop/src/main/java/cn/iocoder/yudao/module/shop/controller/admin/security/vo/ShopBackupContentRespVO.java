package cn.iocoder.yudao.module.shop.controller.admin.security.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.util.List;

@Schema(description = "Admin - Shop backup content response VO")
@Data
public class ShopBackupContentRespVO {

    @Schema(description = "Module key")
    private String moduleKey;

    @Schema(description = "Module name")
    private String moduleName;

    @Schema(description = "Module description")
    private String description;

    @Schema(description = "Related database tables")
    private List<String> tables;

    @Schema(description = "Table count")
    private Integer tableCount;

    @Schema(description = "Row count")
    private Long rowCount;

    @Schema(description = "Whether any table uses scoped export")
    private Boolean scoped;

}
