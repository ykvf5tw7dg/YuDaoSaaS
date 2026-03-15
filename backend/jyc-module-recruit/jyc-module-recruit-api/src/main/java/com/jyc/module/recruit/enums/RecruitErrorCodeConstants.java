package com.jyc.module.recruit.enums;

/**
 * Recruit 模块错误码常量
 * 错误码范围：1-001-000 ~ 1-002-000
 */
public interface RecruitErrorCodeConstants {
    // ========== 公司信息相关 1-001-000 ~ 1-001-100 ==========
    /**
     * 公司信息不存在
     */
    int COMPANY_NOT_FOUND = 1_001_001;
    /**
     * 公司存在关联职位
     */
    int COMPANY_HAS_JOBS = 1_001_002;
    
    // ========== 职位相关 1-001-100 ~ 1-001-200 ==========
    /**
     * 职位信息不存在
     */
    int JOB_REQUIREMENT_NOT_FOUND = 1_001_101;
    
    // ========== 简历相关 1-001-200 ~ 1-001-300 ==========
    /**
     * 简历不存在
     */
    int RESUME_NOT_FOUND = 1_001_201;
}