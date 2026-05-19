package com.jyc.module.recruit.controller.admin.vo.matchtemplate;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.time.LocalDateTime;

/**
 * 匹配策略模板 Response VO
 */
@Schema(description = "管理后台 - 匹配策略模板 Response VO")
@Data
public class MatchTemplateRespVO {

    @Schema(description = "模板ID", required = true, example = "1")
    private Long id;

    @Schema(description = "模板名称", required = true, example = "技术岗位匹配模板")
    private String templateName;

    @Schema(description = "分类标签", example = "技术")
    private String categoryTag;

    @Schema(description = "模板描述", example = "适用于技术岗位的简历匹配策略")
    private String description;

    @Schema(description = "是否为默认模板", example = "false")
    private Boolean isDefault;

    @Schema(description = "创建时间")
    private LocalDateTime createTime;

    @Schema(description = "更新时间")
    private LocalDateTime updateTime;
}