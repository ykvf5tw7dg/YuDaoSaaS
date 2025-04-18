package cn.iocoder.yudao.module.map.controller.admin.keywordsearch.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;
import jakarta.validation.constraints.*;

@Schema(description = "管理后台 - 搜索记录新增/修改 Request VO")
@Data
public class KeywordSearchSaveReqVO {

    @Schema(description = "编号", requiredMode = Schema.RequiredMode.REQUIRED, example = "4769")
    private Long id;

    @Schema(description = "描述", example = "描述")
    private String description;

    @Schema(description = "状态（1成功，0失败）", requiredMode = Schema.RequiredMode.REQUIRED, example = "1")
    @NotEmpty(message = "状态（1成功，0失败）不能为空")
    private String status;

    @Schema(description = "状态描述", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotEmpty(message = "状态描述不能为空")
    private String info;

    @Schema(description = "错误码", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotEmpty(message = "错误码不能为空")
    private String infocode;

    @Schema(description = "返回POI数量", requiredMode = Schema.RequiredMode.REQUIRED, example = "9210")
    @NotNull(message = "返回POI数量不能为空")
    private Integer count;

    @Schema(description = "搜索关键字", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotEmpty(message = "搜索关键字不能为空")
    private String keywords;

    @Schema(description = "地点类型（key二选一，对应分类表,|分隔）", requiredMode = Schema.RequiredMode.REQUIRED, example = "120000")
    @NotEmpty(message = "地点类型（key二选一，对应分类表,|分隔）不能为空")
    private String types;

    @Schema(description = "搜索区域", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotEmpty(message = "搜索区域不能为空")
    private String region;

    @Schema(description = "城市限制（0否，1是）", example = "0")
    private Boolean cityLimit;

    @Schema(description = "每页大小（25）", example = "25")
    private Integer pageSize;

    @Schema(description = "页码（1-100）", example = "1")
    private Integer pageNum;

}