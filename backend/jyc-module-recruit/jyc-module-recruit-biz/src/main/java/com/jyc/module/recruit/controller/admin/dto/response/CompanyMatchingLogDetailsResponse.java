package com.jyc.module.recruit.controller.admin.dto.response;

import lombok.Data;

import java.time.LocalDateTime;
import java.util.Map;

/**
 * 公司匹配记录详情响应 DTO
 */
@Data
public class CompanyMatchingLogDetailsResponse {

    /**
     * 主键ID
     */
    private Integer id;

    /**
     * 公司ID
     */
    private Integer companyId;

    /**
     * 返回结果数量
     */
    private Integer topK;

    /**
     * 匹配到的简历总数
     */
    private Integer totalMatched;

    /**
     * 创建者
     */
    private String creator;

    /**
     * 创建时间
     */
    private LocalDateTime createTime;

    /**
     * 更新时间
     */
    private LocalDateTime updateTime;

    /**
     * 匹配输入参数
     */
    private Map<String, Object> matchingInput;

    /**
     * 匹配配置信息
     */
    private Map<String, Object> matchingConfig;

    /**
     * 公司数据摘要
     */
    private Map<String, Object> companyDataSummary;

    /**
     * 匹配过程详情
     */
    private Map<String, Object> matchingProcess;

    /**
     * 匹配结果
     */
    private Map<String, Object> matchingResults;
}
