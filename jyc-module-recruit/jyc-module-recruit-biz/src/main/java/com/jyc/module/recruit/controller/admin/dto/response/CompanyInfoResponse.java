package com.jyc.module.recruit.controller.admin.dto.response;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.time.LocalDateTime;

/**
 * 公司信息响应 DTO
 */
@Data
@Schema(description = "公司信息响应")
public class CompanyInfoResponse {

    @Schema(description = "公司ID", example = "1")
    private Integer id;

    @Schema(description = "公司名称", example = "腾讯科技")
    private String companyName;

    @Schema(description = "成立日期", example = "1998-11-11")
    private String establishedDate;

    @Schema(description = "公司介绍", example = "腾讯是一家世界领先的互联网科技公司")
    private String companyIntro;

    @Schema(description = "核心优势", example = "技术领先，企业文化优秀")
    private String coreAdvantages;

    @Schema(description = "工作地点/公司地址", example = "深圳市南山区")
    private String address;

    @Schema(description = "简历接收邮箱", example = "hr@tencent.com")
    private String resumeEmail;

    @Schema(description = "联系方式", example = "0755-86013388")
    private String contactInfo;

    @Schema(description = "所在行业", example = "互联网")
    private String industry;

    @Schema(description = "公司规模", example = "10万人以上")
    private String companySize;

    @Schema(description = "公司产品", example = "微信、QQ、腾讯云")
    private String companyProducts;

    @Schema(description = "创始团队背景", example = "马化腾等五位创始人")
    private String foundingTeamBackground;

    @Schema(description = "工作氛围/团队价值观", example = "开放、协作、创新")
    private String workAtmosphere;

    @Schema(description = "其他说明", example = "提供完善的福利待遇")
    private String otherNotes;

    @Schema(description = "创建人", example = "admin")
    private String creator;

    @Schema(description = "创建时间", example = "2023-01-01 10:00:00")
    private LocalDateTime createTime;

    @Schema(description = "更新人", example = "admin")
    private String updater;

    @Schema(description = "更新时间", example = "2023-01-01 10:00:00")
    private LocalDateTime updateTime;

    @Schema(description = "租户ID", example = "1")
    private Integer tenantId;
}
