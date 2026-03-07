package com.jyc.module.recruit.dto;

import lombok.Data;

/**
 * 简历解析结果 DTO
 */
@Data
public class ResumeParseResultDTO {
    
    private String name;
    
    private String gender;
    
    private String appliedPosition;
    
    private String graduateSchool;
    
    private String educationLevel;
    
    private String major;
    
    private String resumeAttachment;
    
    private String phone;
    
    private String email;
    
    private String workExperience;
    
    private String education;
    
    private String projectExperience;
    
    private String researchAchievements;
    
    private String certifications;
    
    private String skills;
    
    private String creator;
    
    private Integer tenantId;
}
