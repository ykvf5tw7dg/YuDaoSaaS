package cn.iocoder.yudao.module.report.controller.admin.goview.category.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.time.LocalDateTime;

@Schema(description = "管理后台 - GoView 分类 Response VO")
@Data
public class GoViewCategoryRespVO {

    @Schema(description = "编号", requiredMode = Schema.RequiredMode.REQUIRED, example = "1")
    private Long id;

    @Schema(description = "分类模块", requiredMode = Schema.RequiredMode.REQUIRED, example = "menu")
    private String module;

    @Schema(description = "分类键值", requiredMode = Schema.RequiredMode.REQUIRED, example = "chart_type")
    private String categoryKey;

    @Schema(description = "分类名称", requiredMode = Schema.RequiredMode.REQUIRED, example = "图表类型")
    private String categoryValue;

    @Schema(description = "排序", example = "1")
    private Integer sort;

    @Schema(description = "创建时间", requiredMode = Schema.RequiredMode.REQUIRED)
    private LocalDateTime createTime;
}
