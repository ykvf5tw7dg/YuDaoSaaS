package com.jyc.module.recruit.dto;

import lombok.Data;

/**
 * 简历分页查询请求 DTO
 */
@Data
public class ResumePageRequestDTO {
    
    private Integer page = 1;
    
    private Integer limit = 20;
    
    private String name;
    
    private String appliedPosition;
    
    private String graduateSchool;
    
    private String educationLevel;
    
    private String major;
}
