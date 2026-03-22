package com.jyc.module.labor.dto;

import lombok.Data;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;

/**
 * 邮件配置DTO
 */
@Data
public class MailConfigDTO {

    /**
     * 主键ID
     */
    private Integer id;

    /**
     * SMTP服务器地址
     */
    @NotBlank(message = "SMTP服务器地址不能为空")
    private String server;

    /**
     * SMTP端口
     */
    @NotNull(message = "SMTP端口不能为空")
    private Integer port;

    /**
     * 用户名
     */
    @NotBlank(message = "用户名不能为空")
    private String username;

    /**
     * 密码
     */
    @NotBlank(message = "密码不能为空")
    private String password;

    /**
     * 发件人地址
     */
    @NotBlank(message = "发件人地址不能为空")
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