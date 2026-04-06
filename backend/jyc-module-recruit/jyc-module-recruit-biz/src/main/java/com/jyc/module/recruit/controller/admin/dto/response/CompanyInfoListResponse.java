package com.jyc.module.recruit.controller.admin.dto.response;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.time.LocalDateTime;

/**
 * 公司信息列表响应 DTO（不包含敏感字段）
 */
@Data
@Schema(description = "公司信息列表响应")
public class CompanyInfoListResponse {

    @Schema(description = "公司ID", example = "1")
    private Integer id;

    @Schema(description = "公司名称", example = "腾讯科技")
    private String companyName;

    @Schema(description = "所在行业", example = "互联网")
    private String industry;

    @Schema(description = "所在行业ID（字典值）", example = "1")
    private Integer industryId;

    @Schema(description = "公司规模", example = "10万人以上")
    private String companySize;

    @Schema(description = "公司规模ID（字典值）", example = "1")
    private Integer companySizeId;

    @Schema(description = "地区ID", example = "440300")
    private Integer areaId;

    @Schema(description = "详细地址", example = "南山区科技园")
    private String detailAddress;

    @Schema(description = "完整地址（格式化后）", example = "广东省 深圳市 南山区 科技园")
    private String fullAddress;

    @Schema(description = "联系方式", example = "0755-86013388")
    private String contactInfo;

    @Schema(description = "简历接收邮箱", example = "hr@tencent.com")
    private String resumeEmail;

    @Schema(description = "创建时间", example = "2023-01-01 10:00:00")
    private LocalDateTime createTime;

    @Schema(description = "更新时间", example = "2023-01-01 10:00:00")
    private LocalDateTime updateTime;
}