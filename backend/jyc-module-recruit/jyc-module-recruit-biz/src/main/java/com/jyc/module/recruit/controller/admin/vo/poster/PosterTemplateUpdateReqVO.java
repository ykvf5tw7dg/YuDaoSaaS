package com.jyc.module.recruit.controller.admin.vo.poster;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;

/**
 * 海报模板更新请求VO
 */
@Schema(description = "管理后台 - 海报模板更新 Request VO")
@Data
public class PosterTemplateUpdateReqVO {

    @Schema(description = "主键ID", requiredMode = Schema.RequiredMode.REQUIRED, example = "1")
    @NotNull(message = "主键ID不能为空")
    private Long id;

    @Schema(description = "模板唯一标识", requiredMode = Schema.RequiredMode.REQUIRED, example = "job_share_001")
    @NotBlank(message = "模板唯一标识不能为空")
    private String templateId;

    @Schema(description = "模板名称", requiredMode = Schema.RequiredMode.REQUIRED, example = "岗位分享海报")
    @NotBlank(message = "模板名称不能为空")
    private String name;

    @Schema(description = "画布宽度（像素）", requiredMode = Schema.RequiredMode.REQUIRED, example = "750")
    @NotNull(message = "画布宽度不能为空")
    private Integer width;

    @Schema(description = "画布高度（像素）", requiredMode = Schema.RequiredMode.REQUIRED, example = "1000")
    @NotNull(message = "画布高度不能为空")
    private Integer height;

    @Schema(description = "背景类型", requiredMode = Schema.RequiredMode.REQUIRED, example = "color")
    @NotBlank(message = "背景类型不能为空")
    private String backgroundType;

    @Schema(description = "背景值", example = "#FFFFFF")
    private String backgroundValue;

    @Schema(description = "元素配置JSON", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotBlank(message = "元素配置不能为空")
    private String elementsJson;

    @Schema(description = "状态：1-启用，0-禁用", example = "1")
    private Boolean status;
}