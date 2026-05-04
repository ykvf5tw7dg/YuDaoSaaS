package com.jyc.module.recruit.dal.dataobject;

import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.time.LocalDateTime;

/**
 * 职位标签 DO
 * 对应数据库表 recruit_job_tag
 */
@Data
@EqualsAndHashCode(callSuper = false)
@TableName("recruit_job_tag")
public class JobTagDO {

    /**
     * 标签ID
     */
    @TableId(type = IdType.AUTO)
    private Long id;

    /**
     * 标签名称
     */
    private String name;

    /**
     * 标签颜色（十六进制格式，如：#F56C6C）
     */
    private String color;

    /**
     * 标签类型：filter-筛选，display-展示，sort-排序（可多选，逗号分隔）
     */
    private String tagType;

    /**
     * 权重（排序标签使用，范围 1-100）
     */
    private Integer weight;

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

    /**
     * 判断标签是否包含某种类型
     * @param type 类型值：filter / display / sort
     * @return 是否包含该类型
     */
    public boolean hasType(String type) {
        return tagType != null && tagType.contains(type);
    }
}