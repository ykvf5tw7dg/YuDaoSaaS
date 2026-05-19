package com.jyc.module.recruit.enums;

import cn.iocoder.yudao.framework.common.exception.ErrorCode;

/**
 * Recruit 模块错误码常量
 * 错误码范围：1-001-000 ~ 1-002-000
 */
public interface RecruitErrorCodeConstants {
    // ========== 公司信息相关 1-001-000 ~ 1-001-100 ==========
    ErrorCode COMPANY_NOT_FOUND = new ErrorCode(1_001_001, "公司信息不存在");
    ErrorCode COMPANY_HAS_JOBS = new ErrorCode(1_001_002, "公司存在关联职位");

    // ========== 职位相关 1-001-100 ~ 1-001-200 ==========
    ErrorCode JOB_REQUIREMENT_NOT_FOUND = new ErrorCode(1_001_101, "职位信息不存在");

    // ========== 简历相关 1-001-200 ~ 1-001-300 ==========
    ErrorCode RESUME_NOT_FOUND = new ErrorCode(1_001_201, "简历不存在");

    // ========== 用户相关 1-001-300 ~ 1-001-400 ==========
    ErrorCode USER_NOT_FOUND = new ErrorCode(1_001_301, "用户不存在");
    ErrorCode USER_COMPANY_EXISTS = new ErrorCode(1_001_302, "用户已关联此公司");
    ErrorCode RELATION_NOT_FOUND = new ErrorCode(1_001_303, "关联记录不存在");

    // ========== 职位标签相关 1-001-400 ~ 1-001-500 ==========
    ErrorCode JOB_TAG_NOT_EXISTS = new ErrorCode(1_001_401, "职位标签不存在");
    ErrorCode JOB_TAG_NAME_EXISTS = new ErrorCode(1_001_402, "职位标签名称已存在");
    ErrorCode JOB_TAG_HAS_JOB = new ErrorCode(1_001_403, "职位标签下存在关联职位，无法删除");
    ErrorCode JOB_TAG_LIMIT_EXCEEDED = new ErrorCode(1_001_404, "每个职位最多关联5个标签");

    // ========== 招聘申请相关 1-001-500 ~ 1-001-600 ==========
    ErrorCode APPLICATION_DUPLICATE = new ErrorCode(1_001_501, "该简历已推荐到此职位，请勿重复推荐");

    // ========== 海报模板相关 1-001-610 ~ 1-001-700 ==========
    ErrorCode POSTER_TEMPLATE_NOT_EXISTS = new ErrorCode(1_001_611, "海报模板不存在");
    ErrorCode POSTER_TEMPLATE_ID_EXISTS = new ErrorCode(1_001_612, "模板唯一标识已存在");

    // ========== 匹配策略模板相关 1-001-710 ~ 1-001-800 ==========
    ErrorCode MATCH_TEMPLATE_NOT_EXISTS = new ErrorCode(1_001_711, "匹配策略模板不存在");
    ErrorCode MATCH_TEMPLATE_NAME_EXISTS = new ErrorCode(1_001_712, "匹配策略模板名称已存在");
}