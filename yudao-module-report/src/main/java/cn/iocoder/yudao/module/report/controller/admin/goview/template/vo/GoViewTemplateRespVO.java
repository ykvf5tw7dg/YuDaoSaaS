package cn.iocoder.yudao.module.report.controller.admin.goview.template.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.time.LocalDateTime;

@Schema(description = "管理后台 - GoView 模板 Response VO")
@Data
public class GoViewTemplateRespVO {

    @Schema(description = "编号", requiredMode = Schema.RequiredMode.REQUIRED, example = "1")
    private Long id;

    @Schema(description = "模板名称", requiredMode = Schema.RequiredMode.REQUIRED, example = "管理后台模板")
    private String name;

    @Schema(description = "缩略图 URL", example = "https://www.iocoder.cn/template.png")
    private String picUrl;

    @Schema(description = "模板类型", example = "管理后台")
    private String type;

    @Schema(description = "模板描述")
    private String description;

    @Schema(description = "标签，逗号分隔")
    private String tags;

    @Schema(description = "跳转 URL")
    private String linkUrl;

    @Schema(description = "使用次数", example = "128")
    private Integer useCount;

    @Schema(description = "是否公开到模板市场", example = "true")
    private Boolean isPublic;

    @Schema(description = "是否精选", example = "true")
    private Boolean isFeatured;

    @Schema(description = "是否热门", example = "true")
    private Boolean isHot;

    @Schema(description = "排序", example = "0")
    private Integer sort;

    @Schema(description = "备注", example = "适用于管理后台场景")
    private String remark;

    @Schema(description = "创建者", requiredMode = Schema.RequiredMode.REQUIRED, example = "admin")
    private String creator;

    @Schema(description = "创建时间", requiredMode = Schema.RequiredMode.REQUIRED)
    private LocalDateTime createTime;
}
