package com.jyc.module.recruit.dal.dataobject;

import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;

import java.time.LocalDateTime;

/**
 * 职位标签关联 DO
 * 对应数据库表 recruit_job_tag_relation
 */
@Data
@EqualsAndHashCode(callSuper = false)
@TableName("recruit_job_tag_relation")
@NoArgsConstructor
@AllArgsConstructor
public class JobTagRelationDO {

    /**
     * 主键ID
     */
    @TableId(type = IdType.AUTO)
    private Long id;

    /**
     * 职位ID
     */
    private Integer jobId;

    /**
     * 标签ID
     */
    private Long tagId;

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
     * 删除标记：0-未删除，1-已删除
     */
    @TableLogic
    private Boolean deleted;

    /**
     * 租户ID
     */
    @TableField(fill = FieldFill.INSERT)
    private Long tenantId;

    /**
     * 便捷构造函数
     */
    public JobTagRelationDO(Integer jobId, Long tagId) {
        this.jobId = jobId;
        this.tagId = tagId;
    }
}