package com.jyc.module.recruit.dal.dataobject;

import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.time.LocalDateTime;

/**
 * 匹配策略模板 DO
 * 对应数据库表 recruit_match_template
 */
@Data
@EqualsAndHashCode(callSuper = false)
@TableName("recruit_match_template")
public class RecruitMatchTemplateDO {

    /**
     * 模板ID
     */
    @TableId(type = IdType.AUTO)
    private Long id;

    /**
     * 模板名称
     */
    private String templateName;

    /**
     * 分类标签（如：技术、销售、管理等）
     */
    private String categoryTag;

    /**
     * 模板描述
     */
    private String description;

    /**
     * 是否为默认模板
     */
    private Boolean isDefault;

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
    private Boolean deleted;

    /**
     * 租户ID
     */
    private Long tenantId;
}