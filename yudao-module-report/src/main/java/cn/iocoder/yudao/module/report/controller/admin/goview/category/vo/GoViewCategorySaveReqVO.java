package cn.iocoder.yudao.module.report.controller.admin.goview.category.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

@Schema(description = "管理后台 - GoView 分类 Request VO")
@Data
public class GoViewCategorySaveReqVO {

    @Schema(description = "编号（更新时必填）", example = "1")
    private Long id;

    @Schema(description = "分类模块", requiredMode = Schema.RequiredMode.REQUIRED, example = "menu")
    @jakarta.validation.constraints.NotEmpty(message = "分类模块不能为空")
    private String module;

    @Schema(description = "分类键值", requiredMode = Schema.RequiredMode.REQUIRED, example = "chart_type")
    @jakarta.validation.constraints.NotEmpty(message = "分类键值不能为空")
    private String categoryKey;

    @Schema(description = "分类名称", requiredMode = Schema.RequiredMode.REQUIRED, example = "图表类型")
    @jakarta.validation.constraints.NotEmpty(message = "分类名称不能为空")
    private String categoryValue;

    @Schema(description = "排序", example = "1")
    private Integer sort;
}
