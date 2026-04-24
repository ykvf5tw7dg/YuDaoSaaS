package com.jyc.module.recruit.controller.admin.dto.request;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import javax.validation.constraints.NotNull;

@Data
@Schema(description = "创建招聘申请（推荐简历）请求")
public class ApplicationCreateRequest {

    @Schema(description = "简历ID", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotNull(message = "简历ID不能为空")
    private Integer resumeId;

    @Schema(description = "职位ID", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotNull(message = "职位ID不能为空")
    private Integer jobId;
}
