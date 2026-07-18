package cn.iocoder.yudao.module.report.controller.admin.goview.nav.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

@Schema(description = "管理后台 - GoView 导航 Request VO")
@Data
public class GoViewNavSaveReqVO {

    @Schema(description = "编号（更新时必填）", example = "1")
    private Long id;

    @Schema(description = "父级导航 ID（0 表示顶级）", example = "0")
    private Long parentId;

    @Schema(description = "导航名称", requiredMode = Schema.RequiredMode.REQUIRED, example = "数据看板")
    @jakarta.validation.constraints.NotEmpty(message = "导航名称不能为空")
    private String name;

    private String src;

    @Schema(description = "跳转地址", example = "https://example.com/dashboard")
    private String url;

    @Schema(description = "图标", example = "el-icon-data-board")
    private String icon;

    private Integer hidden;
    private String component;
    private String options;
    private String defaults;

    @Schema(description = "菜单类型", example = "link")
    private String menuType;

    @Schema(description = "排序", example = "1")
    private Integer sort;

    @Schema(description = "备注", example = "数据看板分类")
    private String remark;
}
