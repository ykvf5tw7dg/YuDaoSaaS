package cn.iocoder.yudao.module.report.controller.admin.goview.assets.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.time.LocalDateTime;

@Schema(description = "管理后台 - GoView 资源 Request VO")
@Data
public class GoViewAssetsSaveReqVO {

    @Schema(description = "编号（更新时必填）", example = "1")
    private Long id;

    @Schema(description = "工作空间编号", example = "1")
    private Long workspaceId;

    @Schema(description = "文件夹编号", example = "0")
    private Long folderId;

    @Schema(description = "资源名称", requiredMode = Schema.RequiredMode.REQUIRED, example = "背景图片")
    @jakarta.validation.constraints.NotEmpty(message = "资源名称不能为空")
    private String assetsName;

    @Schema(description = "资源 URL", example = "https://example.com/images/bg.png")
    private String assetsUrl;

    @Schema(description = "资源类型", example = "image")
    private String assetsType;

    @Schema(description = "资源模块", example = "background")
    private String assetsModule;

    @Schema(description = "资源二级分类", example = "边框")
    private String assetsCategory;

    @Schema(description = "缩略图 URL")
    private String thumbnailUrl;

    @Schema(description = "原始资源 URL")
    private String sourceUrl;

    @Schema(description = "来源侧稳定标识")
    private String sourceKey;

    @Schema(description = "对象存储键（预留给 S3）")
    private String storageKey;

    @Schema(description = "来源提供方", example = "goviewpro")
    private String sourceProvider;

    @Schema(description = "模块/组合资源组件配置")
    private String componentConfig;

    @Schema(description = "资源时间", example = "2024-01-01 12:00:00")
    private LocalDateTime assetsTime;

    @Schema(description = "资源大小", example = "2.5MB")
    private String assetsSize;

    @Schema(description = "排序", example = "0")
    private Integer sort;

    @Schema(description = "备注", example = "大屏背景资源")
    private String remark;
}
