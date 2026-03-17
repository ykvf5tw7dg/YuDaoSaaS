package com.jyc.module.recruit.dal.dataobject;

import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.time.LocalDateTime;

/**
 * 企业绑定码 DO
 * 对应数据库表 recruit_company_binding_code
 */
@Data
@EqualsAndHashCode(callSuper = false)
@TableName("recruit_company_binding_code")
public class CompanyBindingCodeDO {

    /**
     * 主键ID
     */
    @TableId(type = IdType.AUTO)
    private Integer id;

    /**
     * 企业ID，外键关联 recruit_company_info.id
     */
    private Integer companyId;

    /**
     * 当前有效的6位绑定码
     */
    private String bindingCode;

    /**
     * 乐观锁版本号，用于并发更新控制
     */
    @Version
    private Integer codeVersion;

    /**
     * 状态：1-有效，0-无效
     */
    private Integer status;

    /**
     * 可选的过期时间
     */
    private LocalDateTime expireTime;

    /**
     * 最后一次成功使用时间
     */
    private LocalDateTime lastUsedTime;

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
     * 软删除：0-未删除，1-已删除
     */
    @TableLogic
    private Integer deleted;

    /**
     * 租户ID
     */
    private Integer tenantId;
}