package cn.iocoder.yudao.module.map.controller.admin.poitypes.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;
import java.util.*;
import jakarta.validation.constraints.*;

@Schema(description = "管理后台 - POI类型新增/修改 Request VO")
@Data
public class PoiTypesSaveReqVO {

    @Schema(description = "编号", requiredMode = Schema.RequiredMode.REQUIRED, example = "18981")
    private Long id;

    @Schema(description = "描述", example = "随便")
    private String description;

    @Schema(description = "类别编号", example = "2")
    private String newType;

    @Schema(description = "大类_中文")
    private String bigCategoryCn;

    @Schema(description = "中类_中文")
    private String midCategoryCn;

    @Schema(description = "小类_中文")
    private String subCategoryCn;

    @Schema(description = "大类_英文")
    private String bigCategoryEn;

    @Schema(description = "中类_英文")
    private String midCategoryEn;

    @Schema(description = "小类_英文")
    private String subCategoryEn;

}