package com.jyc.module.recruit.controller.admin.vo.matchtemplate;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;

/**
 * 匹配策略模板更新 Request VO
 */
@Schema(description = "管理后台 - 匹配策略模板更新 Request VO")
@Data
public class MatchTemplateUpdateReqVO {

    @Schema(description = "模板ID", required = true, example = "1")
    @NotNull(message = "模板ID不能为空")
    private Long id;

    @Schema(description = "模板名称", required = true, example = "技术岗位匹配模板")
    @NotBlank(message = "模板名称不能为空")
    private String templateName;

    @Schema(description = "分类标签", example = "技术")
    private String categoryTag;

    @Schema(description = "模板描述", example = "适用于技术岗位的简历匹配策略")
    private String description;

    @Schema(description = "是否为默认模板", example = "false")
    private Boolean isDefault;
}