package com.jyc.module.pelegant.controller.app.auth.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;

import javax.validation.constraints.NotEmpty;

@Schema(description = "用户 APP - 重置密码 Request VO")
@Data
@EqualsAndHashCode
@ToString
public class AppAuthResetPasswordReqVO {

    @Schema(description = "邮箱", required = true, example = "jyc@example.com")
    @NotEmpty(message = "邮箱不能为空")
    private String email;

    @Schema(description = "验证码", required = true, example = "123456")
    @NotEmpty(message = "验证码不能为空")
    private String code;

    @Schema(description = "新密码", required = true, example = "654321")
    @NotEmpty(message = "新密码不能为空")
    private String password;

}
