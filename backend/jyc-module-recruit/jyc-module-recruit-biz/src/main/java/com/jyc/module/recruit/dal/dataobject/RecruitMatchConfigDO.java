package com.jyc.module.recruit.dal.dataobject;

import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.time.LocalDateTime;

/**
 * 匹配维度配置 DO
 * 对应数据库表 recruit_matching_config
 */
@Data
@EqualsAndHashCode(callSuper = false)
@TableName("recruit_matching_config")
public class RecruitMatchConfigDO {

    @TableId(type = IdType.AUTO)
    private Long id;

    /**
     * 配置名称
     */
    private String configName;

    /**
     * 实体类型：resume / position
     */
    private String entityType;

    /**
     * 所属区块
     */
    private String section;

    /**
     * 字段标识
     */
    private String fieldKey;

    /**
     * 字段显示标签
     */
    private String fieldLabel;

    /**
     * 匹配权重
     */
    private Double weight;

    /**
     * 是否启用匹配
     */
    private Boolean enabledMatch;

    /**
     * 是否启用标准化
     */
    private Boolean enabledStandardize;

    /**
     * 匹配映射 JSON（字段在 analysis_data 中的路径映射）
     */
    private String matchMappingJson;

    /**
     * 排序序号
     */
    private Integer sortOrder;

    /**
     * 是否默认配置
     */
    private Boolean isDefault;

    /**
     * 所属模板ID（null 表示全局默认配置）
     */
    private Long templateId;

    @TableField(fill = FieldFill.INSERT)
    private String creator;

    @TableField(fill = FieldFill.INSERT)
    private LocalDateTime createTime;

    @TableField(fill = FieldFill.UPDATE)
    private String updater;

    @TableField(fill = FieldFill.UPDATE)
    private LocalDateTime updateTime;

    @TableLogic
    private Boolean deleted;

    private Long tenantId;
}
