package com.jyc.module.recruit.controller.admin.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

/**
 * 职位要求分页查询请求 VO
 */
@Data
@Schema(description = "职位要求分页查询请求")
public class JobRequirementPageReqVO {

    @Schema(description = "页码，从1开始", example = "1")
    private Integer pageNo = 1;

    @Schema(description = "每页条数", example = "20")
    private Integer pageSize = 20;

    @Schema(description = "职位名称（模糊匹配）", example = "Java工程师")
    private String positionName;

    @Schema(description = "职位类型（精确匹配）", example = "技术")
    private String positionType;

    @Schema(description = "优先级（精确匹配）", example = "高")
    private String priority;

    @Schema(description = "公司名称（模糊匹配）", example = "某科技公司")
    private String companyName;
}
