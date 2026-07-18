package cn.iocoder.yudao.module.report.controller.admin.goview.component.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

@Schema(description = "管理后台 - GoView 自定义组件 Request VO")
@Data
public class GoViewComponentSaveReqVO {

    @Schema(description = "编号（更新时必填）", example = "1")
    private Long id;

    @Schema(description = "工作空间编号", example = "1")
    private Long workspaceId;

    @Schema(description = "文件夹编号", example = "0")
    private Long folderId;

    @Schema(description = "组件名称", requiredMode = Schema.RequiredMode.REQUIRED, example = "柱状图")
    @jakarta.validation.constraints.NotEmpty(message = "组件名称不能为空")
    private String name;

    @Schema(description = "Avue 组件分类值", example = "common")
    private String module;

    @Schema(description = "组件内容", example = "{\"type\":\"bar\"}")
    private String content;

    @Schema(description = "组件图片", example = "https://example.com/img.png")
    private String img;

    @Schema(description = "组件类型", example = "1")
    private Integer type;

    @Schema(description = "发布状态（0-未发布 1-已发布）", example = "0")
    private Integer status;

    @Schema(description = "来源类型", example = "created")
    private String sourceType;

    @Schema(description = "排序", example = "0")
    private Integer sort;

    @Schema(description = "是否公开", example = "true")
    private Boolean isPublic;

    @Schema(description = "备注", example = "自定义柱状图组件")
    private String remark;
}
