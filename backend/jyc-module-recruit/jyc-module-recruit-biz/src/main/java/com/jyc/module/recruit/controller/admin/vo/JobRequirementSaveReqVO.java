package com.jyc.module.recruit.controller.admin.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import javax.validation.constraints.NotBlank;

/**
 * 职位要求创建/更新请求 VO
 */
@Data
@Schema(description = "职位要求创建/更新请求")
public class JobRequirementSaveReqVO {

    @Schema(description = "职位名称", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotBlank(message = "职位名称不能为空")
    private String positionName;

    @Schema(description = "招聘人数")
    private String headcount;

    @Schema(description = "薪资范围")
    private String salaryRange;

    @Schema(description = "最低薪资（单位：K/月）")
    private Integer salaryMin;

    @Schema(description = "最高薪资（单位：K/月）")
    private Integer salaryMax;

    @Schema(description = "年薪月数（默认12）")
    private Integer salaryMonths;

    @Schema(description = "优先级")
    private String priority;

    @Schema(description = "职位描述")
    private String jobDescription;

    @Schema(description = "职位类型")
    private String positionType;

    @Schema(description = "公司信息ID")
    private Integer companyInfoId;

    @Schema(description = "隐藏公司名称：true-隐藏，false-显示")
    private Boolean hideCompanyName;

    @Schema(description = "工作年限要求")
    private String workExperience;

    @Schema(description = "学历要求")
    private String educationRequirement;

    @Schema(description = "专业要求")
    private String majorRequirement;

    @Schema(description = "任职要求")
    private String jobRequirements;

    @Schema(description = "岗位职责")
    private String jobResponsibilities;

    @Schema(description = "其他要求")
    private String otherRequirements;

    @Schema(description = "职位亮点")
    private String jobHighlights;

    @Schema(description = "上班时间")
    private String workTime;

    @Schema(description = "工作地点")
    private String workLocation;
}
