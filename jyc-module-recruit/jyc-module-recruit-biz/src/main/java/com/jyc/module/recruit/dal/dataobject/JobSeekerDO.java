package com.jyc.module.recruit.dal.dataobject;

import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.time.LocalDateTime;

/**
 * 求职者 DO
 * 对应数据库表 recruit_user
 */
@Data
@EqualsAndHashCode(callSuper = false)
@TableName("recruit_user")
public class JobSeekerDO {

    @TableId(type = IdType.AUTO)
    private Integer id;
    
    /**
     * 用户名
     */
    private String username;
    
    /**
     * 手机号
     */
    private String phone;
    
    /**
     * 邮箱
     */
    private String email;
    
    /**
     * 头像
     */
    private String avatar;
    
    /**
     * 状态：1正常，0禁用
     */
    private Integer status;
    
    /**
     * 创建人
     */
    private String creator;
    
    /**
     * 创建时间
     */
    @TableField(fill = FieldFill.INSERT)
    private LocalDateTime createTime;
    
    /**
     * 更新人
     */
    private String updater;
    
    /**
     * 更新时间
     */
    @TableField(fill = FieldFill.UPDATE)
    private LocalDateTime updateTime;
    
    /**
     * 删除标记：0未删除，1已删除
     */
    @TableLogic
    private Integer deleted;
    
    /**
     * 租户ID
     */
    private Integer tenantId;
    
    /**
     * 获取显示名称（优先使用用户名，没有则使用手机号）
     */
    public String getDisplayName() {
        if (username != null && !username.trim().isEmpty()) {
            return username;
        }
        if (phone != null && !phone.trim().isEmpty()) {
            return phone;
        }
        return "用户" + id;
    }
}
