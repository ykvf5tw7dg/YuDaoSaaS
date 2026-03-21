package com.jyc.module.recruit.controller.admin.dto.request;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import javax.validation.constraints.NotNull;

/**
 * 用户-公司关联创建请求
 */
@Data
@Schema(description = "管理后台 - 用户-公司关联创建请求")
public class UserCompanyCreateRequest {

    @Schema(description = "用户ID", requiredMode = Schema.RequiredMode.REQUIRED, example = "1")
    @NotNull(message = "用户ID不能为空")
    private Integer userId;

    @Schema(description = "公司ID", requiredMode = Schema.RequiredMode.REQUIRED, example = "1")
    @NotNull(message = "公司ID不能为空")
    private Integer companyId;

    @Schema(description = "角色：owner-企业所有者, hr-HR, employee-普通员工", example = "employee")
    private String role;

    @Schema(description = "是否为默认公司", example = "false")
    private Boolean isDefault;
}