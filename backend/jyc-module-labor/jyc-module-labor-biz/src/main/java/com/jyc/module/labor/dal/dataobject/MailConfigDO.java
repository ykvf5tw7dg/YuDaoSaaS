package com.jyc.module.labor.dal.dataobject;

import cn.iocoder.yudao.framework.mybatis.core.dataobject.BaseDO;
import com.baomidou.mybatisplus.annotation.KeySequence;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;

/**
 * 邮件配置 DO
 */
@TableName("labor_mail_config")
@KeySequence("labor_mail_config_seq")
@Data
@EqualsAndHashCode(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class MailConfigDO extends BaseDO {

    /**
     * 主键ID
     */
    @TableId
    private Integer id;

    /**
     * SMTP服务器地址
     */
    private String server;

    /**
     * SMTP端口
     */
    private Integer port;

    /**
     * 用户名
     */
    private String username;

    /**
     * 密码
     */
    private String password;

    /**
     * 发件人地址
     */
    private String fromAddress;

    /**
     * 是否启用SSL
     */
    private Boolean sslEnabled;

    /**
     * 是否默认配置
     */
    private Boolean isDefault;

    /**
     * 租户ID
     */
    private Integer tenantId;
}