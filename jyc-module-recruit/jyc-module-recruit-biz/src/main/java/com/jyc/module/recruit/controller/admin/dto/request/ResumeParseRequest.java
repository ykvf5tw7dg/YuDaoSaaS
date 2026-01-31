package com.jyc.module.recruit.controller.admin.dto.request;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import javax.validation.constraints.NotBlank;

/**
 * 解析简历文件请求 DTO
 */
@Data
@Schema(description = "解析简历文件请求")
public class ResumeParseRequest {

    @NotBlank(message = "文件内容不能为空")
    @Schema(description = "简历文件内容（Base64编码或原始文本）", required = true, example = "简历内容...")
    private String fileContent;
}
