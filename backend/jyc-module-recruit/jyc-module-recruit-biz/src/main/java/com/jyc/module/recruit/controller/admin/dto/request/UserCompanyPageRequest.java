package com.jyc.module.recruit.controller.admin.dto.request;

import cn.iocoder.yudao.framework.common.pojo.PageParam;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * 用户-公司关联分页查询请求
 */
@Data
@EqualsAndHashCode(callSuper = true)
@Schema(description = "管理后台 - 用户-公司关联分页查询请求")
public class UserCompanyPageRequest extends PageParam {

    @Schema(description = "用户ID", example = "1")
    private Integer userId;

    @Schema(description = "公司ID", example = "1")
    private Integer companyId;

    @Schema(description = "角色", example = "employee")
    private String role;

    @Schema(description = "状态：1-有效，0-无效", example = "1")
    private Integer status;
}