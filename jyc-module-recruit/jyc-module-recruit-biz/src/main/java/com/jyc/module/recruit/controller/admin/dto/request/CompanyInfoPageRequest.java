package com.jyc.module.recruit.controller.admin.dto.request;

import cn.iocoder.yudao.framework.common.pojo.PageParam;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * 公司信息分页查询请求 DTO
 */
@Data
@EqualsAndHashCode(callSuper = true)
@Schema(description = "公司信息分页查询请求")
public class CompanyInfoPageRequest extends PageParam {

    @Schema(description = "公司名称", example = "腾讯")
    private String companyName;

    @Schema(description = "所在行业", example = "互联网")
    private String industry;

    @Schema(description = "租户ID", example = "1")
    private Integer tenantId;
}
