package com.jyc.module.recruit.dto;

import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

/**
 * 职位要求与公司信息 DTO
 */
@Data
public class JobRequirementWithCompanyDTO {
    
    private Integer id;
    
    private String positionName;
    
    private String headcount;
    
    private String salaryRange;

    private Integer salaryMin;

    private Integer salaryMax;

    private Integer salaryMonths;

    private String priority;
    
    private String jobDescription;
    
    private String positionType;
    
    private Integer companyInfoId;

    private Boolean hideCompanyName;

    private String workExperience;
    
    private String educationRequirement;
    
    private String majorRequirement;
    
    private String jobRequirements;
    
    private String jobResponsibilities;
    
    private String otherRequirements;
    
    private String jobHighlights;
    
    private String workTime;
    
    private String workLocation;
    
    private BigDecimal latitude;
    
    private BigDecimal longitude;
    
    private Integer publishStatus;
    
    private LocalDateTime publishDate;
    
    private Integer wordpressPostId;
    
    private String wordpressPostUrl;
    
    private String creator;
    
    private LocalDateTime createTime;
    
    private String updater;
    
    private LocalDateTime updateTime;
    
    private Integer deleted;
    
    private Integer tenantId;
    
    // 公司信息字段
    private String companyName;

    private String address;

    private String industry;

    // 标签ID列表
    private List<Long> tagIds;
}
