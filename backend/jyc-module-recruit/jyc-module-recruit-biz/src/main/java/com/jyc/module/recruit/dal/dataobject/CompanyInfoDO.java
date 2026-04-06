package com.jyc.module.recruit.dal.dataobject;

import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.time.LocalDateTime;

/**
 * 公司信息 DO
 * 对应数据库表 recruit_company_info
 */
@Data
@EqualsAndHashCode(callSuper = false)
@TableName("recruit_company_info")
public class CompanyInfoDO {

    /**
     * 公司ID
     */
    @TableId(type = IdType.AUTO)
    private Integer id;

    /**
     * 公司名称
     */
    private String companyName;

    /**
     * 成立日期
     */
    private String establishedDate;

    /**
     * 公司介绍
     */
    private String companyIntro;

    /**
     * 核心优势
     */
    private String coreAdvantages;

    /**
     * 详细地址
     */
    private String detailAddress;

    /**
     * 地区ID
     * 关联 {@link cn.iocoder.yudao.framework.ip.core.Area#getId()}
     */
    private Integer areaId;

    /**
     * 简历接收邮箱
     */
    private String resumeEmail;

    /**
     * 联系方式
     */
    private String contactInfo;

    /**
     * 所在行业
     */
    private String industry;

    /**
     * 所在行业ID（字典值）
     */
    private Integer industryId;

    /**
     * 公司规模
     */
    private String companySize;

    /**
     * 公司规模ID（字典值）
     */
    private Integer companySizeId;

    /**
     * 公司产品
     */
    private String companyProducts;

    /**
     * 创始团队背景
     */
    private String foundingTeamBackground;

    /**
     * 工作氛围/团队价值观
     */
    private String workAtmosphere;

    /**
     * 其他说明
     */
    private String otherNotes;

    /**
     * 创建人
     */
    @TableField(fill = FieldFill.INSERT)
    private String creator;

    /**
     * 创建时间
     */
    @TableField(fill = FieldFill.INSERT)
    private LocalDateTime createTime;

    /**
     * 更新人
     */
    @TableField(fill = FieldFill.UPDATE)
    private String updater;

    /**
     * 更新时间
     */
    @TableField(fill = FieldFill.UPDATE)
    private LocalDateTime updateTime;

    /**
     * 删除标记：0-未删除，1-已删除
     */
    @TableLogic
    private Integer deleted;

    /**
     * 租户ID
     */
    private Integer tenantId;
}
