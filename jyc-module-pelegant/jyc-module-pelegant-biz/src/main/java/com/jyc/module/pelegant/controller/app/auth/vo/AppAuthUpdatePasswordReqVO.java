package com.jyc.module.pelegant.controller.app.auth.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;

import javax.validation.constraints.NotEmpty;

@Schema(description = "用户 APP - 修改密码 Request VO")
@Data
@EqualsAndHashCode
@ToString
public class AppAuthUpdatePasswordReqVO {

    @Schema(description = "旧密码", required = true, example = "123456")
    @NotEmpty(message = "旧密码不能为空")
    private String oldPassword;

    @Schema(description = "新密码", required = true, example = "654321") 
    @NotEmpty(message = "新密码不能为空")
    private String newPassword;

}
