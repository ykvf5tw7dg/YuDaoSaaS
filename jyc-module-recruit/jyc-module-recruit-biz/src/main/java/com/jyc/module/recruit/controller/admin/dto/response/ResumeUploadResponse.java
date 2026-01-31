package com.jyc.module.recruit.controller.admin.dto.response;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

/**
 * 简历上传响应 DTO
 */
@Data
@Schema(description = "简历上传响应")
public class ResumeUploadResponse {

    @Schema(description = "是否成功", example = "true")
    private Boolean success;

    @Schema(description = "简历数据")
    private ResumeResponse data;

    @Schema(description = "消息", example = "简历上传、识别并存储成功")
    private String message;
}
