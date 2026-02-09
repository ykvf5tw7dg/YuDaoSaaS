package com.jyc.module.recruit.dal.dataobject;

import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.time.LocalDateTime;

/**
 * 系统消息 DO
 * 对应数据库表 recruit_message
 */
@Data
@EqualsAndHashCode(callSuper = false)
@TableName("recruit_message")
public class MessageDO {

    @TableId(type = IdType.AUTO)
    private Integer id;
    
    /**
     * 用户ID
     */
    private Integer userId;
    
    /**
     * 消息标题
     */
    private String title;
    
    /**
     * 消息内容
     */
    private String content;
    
    /**
     * 消息类型：SYSTEM, APPLICATION, INTERVIEW, REMINDER, ADMIN
     */
    private String messageType;
    
    /**
     * 状态：0未读，1已读
     */
    private Integer status;
    
    /**
     * 关联的业务ID（如投递ID）
     */
    private Integer relatedId;
    
    /**
     * 阅读时间
     */
    private LocalDateTime readTime;
    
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
     * 获取消息类型描述
     */
    public String getMessageTypeDesc() {
        if (messageType == null) return "系统消息";
        switch (messageType.toUpperCase()) {
            case "SYSTEM": return "系统通知";
            case "APPLICATION": return "投递反馈";
            case "INTERVIEW": return "面试通知";
            case "REMINDER": return "提醒消息";
            case "ADMIN": return "管理员消息";
            default: return "系统消息";
        }
    }
    
    /**
     * 判断是否已读
     */
    public boolean isRead() {
        return status != null && status == 1;
    }
    
    /**
     * 标记为已读
     */
    public void markAsRead() {
        this.status = 1;
        this.readTime = LocalDateTime.now();
    }
}
