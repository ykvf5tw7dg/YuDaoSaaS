package com.jyc.module.recruit.controller.admin.dto.response;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.time.LocalDateTime;

/**
 * 用户-公司关联响应（包含用户详情）
 */
@Data
@Schema(description = "管理后台 - 用户-公司关联响应")
public class UserCompanyResponse {

    @Schema(description = "关联ID", example = "1")
    private Integer id;

    @Schema(description = "用户ID", example = "1")
    private Integer userId;

    @Schema(description = "公司ID", example = "1")
    private Integer companyId;

    @Schema(description = "角色：owner-企业所有者, hr-HR, employee-普通员工", example = "employee")
    private String role;

    @Schema(description = "角色名称", example = "普通员工")
    private String roleName;

    @Schema(description = "是否为默认公司", example = "false")
    private Boolean isDefault;

    @Schema(description = "状态：1-有效，0-无效", example = "1")
    private Integer status;

    @Schema(description = "创建时间")
    private LocalDateTime createTime;

    // ========== 用户信息 ==========

    @Schema(description = "用户名", example = "张三")
    private String username;

    @Schema(description = "手机号", example = "13800138000")
    private String phone;

    @Schema(description = "邮箱", example = "zhangsan@example.com")
    private String email;

    @Schema(description = "头像", example = "https://example.com/avatar.jpg")
    private String avatar;

    @Schema(description = "用户状态：1正常，0禁用", example = "1")
    private Integer userStatus;

    // ========== 公司名称 ==========

    @Schema(description = "公司名称", example = "测试公司")
    private String companyName;
}