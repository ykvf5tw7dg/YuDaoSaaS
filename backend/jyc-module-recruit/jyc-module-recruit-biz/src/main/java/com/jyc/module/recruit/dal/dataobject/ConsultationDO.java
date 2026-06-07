package com.jyc.module.recruit.dal.dataobject;

import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.time.LocalDateTime;

/**
 * 体验官咨询 DO
 * 对应数据库表 experience_consultation
 *
 * 注意：此表列名使用下划线（user_id, created_at 等），
 * 与 Yudao 的 BaseDO 列名（create_time 等）不一致，
 * 因此不继承 BaseDO，自行声明字段并用 @TableField 映射。
 */
@Data
@EqualsAndHashCode(callSuper = false)
@TableName("experience_consultation")
public class ConsultationDO {

    /**
     * 咨询ID
     */
    @TableId(type = IdType.AUTO)
    private Long id;

    /**
     * 用户ID
     */
    @TableField("user_id")
    private Long userId;

    /**
     * 申请ID（关联 experience_application）
     */
    @TableField("application_id")
    private Long applicationId;

    /**
     * 状态：未联系 / 已联系
     */
    private String status;

    /**
     * 联系时间
     */
    @TableField("contact_time")
    private LocalDateTime contactTime;

    /**
     * 联系备注
     */
    @TableField("contact_note")
    private String contactNote;

    /**
     * 创建时间
     */
    @TableField("created_at")
    private LocalDateTime createdAt;

    /**
     * 更新时间
     */
    @TableField("updated_at")
    private LocalDateTime updatedAt;

    /**
     * 租户ID
     */
    @TableField("tenant_id")
    private Long tenantId;

    /**
     * 删除标记：0-未删除，1-已删除
     */
    @TableLogic
    private Integer deleted;
}
