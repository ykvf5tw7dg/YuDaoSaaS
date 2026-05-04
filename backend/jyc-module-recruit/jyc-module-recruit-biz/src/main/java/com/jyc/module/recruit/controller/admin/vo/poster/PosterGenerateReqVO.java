package com.jyc.module.recruit.controller.admin.vo.poster;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import javax.validation.constraints.NotNull;

/**
 * 海报生成请求 VO
 */
@Schema(description = "管理后台 - 海报生成 Request VO")
@Data
public class PosterGenerateReqVO {

    @Schema(description = "职位ID", requiredMode = Schema.RequiredMode.REQUIRED, example = "1")
    @NotNull(message = "职位ID不能为空")
    private Long jobId;

    @Schema(description = "生成方式", example = "template", defaultValue = "template")
    private String generateType = "template";  // template（使用模板）或 ai（AI生成）

    // ========== 模板生成参数 ==========

    @Schema(description = "模板ID（generateType=template时必填）", example = "1")
    private Long templateId;

    // ========== AI生成参数 ==========

    @Schema(description = "AI提供商（generateType=ai时可选，默认使用系统配置）", example = "wan", allowableValues = {"wan", "hunyuan", "openai"})
    private String aiProvider;  // wan（阿里万象） / hunyuan（腾讯混元） / openai（DALL-E）

    @Schema(description = "用户自定义提示词（generateType=ai时可选，用于补充风格描述）", example = "蓝色科技感，简约风格")
    private String userPrompt;

    @Schema(description = "风格预设（generateType=ai时可选）", example = "professional", allowableValues = {"professional", "creative", "minimalist"})
    private String stylePreset;  // professional（专业商务） / creative（创意活泼） / minimalist（简约清新）

    @Schema(description = "图片尺寸（generateType=ai时可选，覆盖默认配置）", example = "1024*1024")
    private String imageSize;
}