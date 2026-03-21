package com.jyc.module.recruit.dal.dataobject;

import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.time.LocalDateTime;

/**
 * 用户-公司关联 DO
 * 对应数据库表 recruit_user_company
 */
@Data
@EqualsAndHashCode(callSuper = false)
@TableName("recruit_user_company")
public class UserCompanyDO {

    /**
     * 主键ID
     */
    @TableId(type = IdType.AUTO)
    private Integer id;

    /**
     * 用户ID，关联recruit_user.id
     */
    private Integer userId;

    /**
     * 公司ID，关联recruit_company_info.id
     */
    private Integer companyId;

    /**
     * 角色：owner-企业所有者, hr-HR, employee-普通员工
     */
    private String role;

    /**
     * 是否为默认公司，一个用户只能有一个默认公司
     */
    private Boolean isDefault;

    /**
     * 状态：1-有效，0-无效
     */
    private Integer status;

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
     * 软删除标记：0-未删除，1-已删除
     */
    @TableLogic
    private Integer deleted;

    /**
     * 租户ID
     */
    private Integer tenantId;
}