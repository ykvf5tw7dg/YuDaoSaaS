package com.jyc.module.recruit.controller.admin.dto.response;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.time.LocalDateTime;

/**
 * 企业绑定码响应 DTO
 */
@Data
@Schema(description = "管理后台 - 企业绑定码响应")
public class CompanyBindingCodeResponse {

    @Schema(description = "主键ID", requiredMode = Schema.RequiredMode.REQUIRED)
    private Integer id;

    @Schema(description = "企业ID", requiredMode = Schema.RequiredMode.REQUIRED)
    private Integer companyId;

    @Schema(description = "企业名称")
    private String companyName;

    @Schema(description = "6位绑定码", requiredMode = Schema.RequiredMode.REQUIRED)
    private String bindingCode;

    @Schema(description = "状态：1-有效，0-无效")
    private Integer status;

    @Schema(description = "过期时间")
    private LocalDateTime expireTime;

    @Schema(description = "最后一次成功使用时间")
    private LocalDateTime lastUsedTime;

    @Schema(description = "创建时间")
    private LocalDateTime createTime;

    @Schema(description = "更新时间")
    private LocalDateTime updateTime;
}