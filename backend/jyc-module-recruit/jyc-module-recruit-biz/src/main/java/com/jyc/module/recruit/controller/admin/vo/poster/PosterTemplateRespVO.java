package com.jyc.module.recruit.controller.admin.vo.poster;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.time.LocalDateTime;

/**
 * 海报模板响应VO
 */
@Schema(description = "管理后台 - 海报模板 Response VO")
@Data
public class PosterTemplateRespVO {

    @Schema(description = "主键ID", requiredMode = Schema.RequiredMode.REQUIRED, example = "1")
    private Long id;

    @Schema(description = "模板唯一标识", requiredMode = Schema.RequiredMode.REQUIRED, example = "job_share_001")
    private String templateId;

    @Schema(description = "模板名称", requiredMode = Schema.RequiredMode.REQUIRED, example = "岗位分享海报")
    private String name;

    @Schema(description = "画布宽度（像素）", requiredMode = Schema.RequiredMode.REQUIRED, example = "750")
    private Integer width;

    @Schema(description = "画布高度（像素）", requiredMode = Schema.RequiredMode.REQUIRED, example = "1000")
    private Integer height;

    @Schema(description = "背景类型", requiredMode = Schema.RequiredMode.REQUIRED, example = "color")
    private String backgroundType;

    @Schema(description = "背景值", example = "#FFFFFF")
    private String backgroundValue;

    @Schema(description = "元素配置JSON", requiredMode = Schema.RequiredMode.REQUIRED)
    private String elementsJson;

    @Schema(description = "状态：1-启用，0-禁用", example = "1")
    private Boolean status;

    @Schema(description = "创建时间")
    private LocalDateTime createTime;

    @Schema(description = "更新时间")
    private LocalDateTime updateTime;
}