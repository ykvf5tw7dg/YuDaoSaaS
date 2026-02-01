package com.jyc.module.recruit.dal.dataobject;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableLogic;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.time.LocalDateTime;

/**
 * 公司-简历匹配记录 DO
 * 对应数据库表 recruit_company_resume_matching_log
 */
@Data
@EqualsAndHashCode(callSuper = false)
@TableName("recruit_company_resume_matching_log")
public class CompanyResumeMatchingLogDO {

    /**
     * 主键ID
     */
    @TableId(type = IdType.AUTO)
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
     * 匹配输入参数JSON
     */
    private String matchingInputJson;

    /**
     * 匹配配置信息JSON
     */
    private String matchingConfigJson;

    /**
     * 公司数据摘要JSON
     */
    private String companyDataSummaryJson;

    /**
     * 匹配过程详情JSON
     */
    private String matchingProcessJson;

    /**
     * 匹配结果JSON
     */
    private String matchingResultsJson;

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
     * 更新者
     */
    private String updater;

    /**
     * 更新时间
     */
    private LocalDateTime updateTime;

    /**
     * 删除标记（0-未删除，1-已删除）
     */
    @TableLogic
    private Integer deleted;

    /**
     * 租户ID
     */
    private Integer tenantId;
}
