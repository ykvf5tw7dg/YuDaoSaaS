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
    @Schema(description = "简历文件内容（Base64编码）", required = true, example = "data:application/pdf;base64,...")
    private String fileContent;
    
    @NotBlank(message = "文件名不能为空")
    @Schema(description = "文件名", required = true, example = "resume.pdf")
    private String filename;
    
    /**
     * 获取文件字节数组（从Base64解码）
     */
    public byte[] getFileBytes() {
        if (fileContent == null || fileContent.isEmpty()) {
            return new byte[0];
        }
        
        // 如果是data URL格式，提取Base64部分
        String base64Data = fileContent;
        if (fileContent.contains("base64,")) {
            base64Data = fileContent.substring(fileContent.indexOf("base64,") + 7);
        }
        
        try {
            return java.util.Base64.getDecoder().decode(base64Data);
        } catch (Exception e) {
            throw new IllegalArgumentException("文件内容Base64解码失败: " + e.getMessage());
        }
    }
}
