package com.jyc.module.recruit.dal.dataobject;

import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.time.LocalDateTime;

/**
 * 绑定尝试记录 DO
 * 对应数据库表 recruit_binding_attempt
 * 用于防暴力破解保护
 */
@Data
@EqualsAndHashCode(callSuper = false)
@TableName("recruit_binding_attempt")
public class BindingAttemptDO {

    /**
     * 主键ID
     */
    @TableId(type = IdType.AUTO)
    private Long id;

    /**
     * 尝试绑定的用户ID
     */
    private Integer userId;

    /**
     * 目标企业ID（如果已知）
     */
    private Integer companyId;

    /**
     * 尝试使用的绑定码
     */
    private String bindingCode;

    /**
     * 尝试结果：1-成功，0-失败
     */
    private Integer attemptResult;

    /**
     * 失败原因代码
     */
    private String failReason;

    /**
     * 客户端IP地址
     */
    private String ipAddress;

    /**
     * 设备标识
     */
    private String deviceId;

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
}