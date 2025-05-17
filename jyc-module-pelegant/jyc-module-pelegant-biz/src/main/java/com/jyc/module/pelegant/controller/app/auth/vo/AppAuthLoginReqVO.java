package com.jyc.module.pelegant.controller.app.auth.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;

import javax.validation.constraints.NotEmpty;

@Schema(description = "用户 APP - 邮箱+密码登录 Request VO")
@Data
@EqualsAndHashCode
@ToString
public class AppAuthLoginReqVO {

    @Schema(description = "邮箱", required = true, example = "jyc@example.com")
    @NotEmpty(message = "邮箱不能为空")
    private String email;

    @Schema(description = "密码", required = true, example = "123456")
    @NotEmpty(message = "密码不能为空")
    private String password;

}
