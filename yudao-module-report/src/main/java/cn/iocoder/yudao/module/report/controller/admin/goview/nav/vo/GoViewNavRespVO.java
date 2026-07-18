package cn.iocoder.yudao.module.report.controller.admin.goview.nav.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.time.LocalDateTime;

@Schema(description = "管理后台 - GoView 导航 Response VO")
@Data
public class GoViewNavRespVO {

    @Schema(description = "编号", requiredMode = Schema.RequiredMode.REQUIRED, example = "1")
    private Long id;

    @Schema(description = "父级导航 ID（0 表示顶级）", example = "0")
    private Long parentId;

    @Schema(description = "导航名称", requiredMode = Schema.RequiredMode.REQUIRED, example = "数据看板")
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

    @Schema(description = "创建时间", requiredMode = Schema.RequiredMode.REQUIRED)
    private LocalDateTime createTime;
}
