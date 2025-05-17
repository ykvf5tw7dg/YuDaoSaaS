package com.jyc.module.pelegant.controller.app.auth.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;

import javax.validation.constraints.NotEmpty;

@Schema(description = "用户 APP - 注册 Request VO")
@Data
@EqualsAndHashCode
@ToString
public class AppAuthRegisterReqVO {

    @Schema(description = "邮箱", required = true, example = "jyc@example.com")
    @NotEmpty(message = "邮箱不能为空")
    private String email;

    @Schema(description = "姓名", required = true, example = "张三")
    @NotEmpty(message = "姓名不能为空")
    private String name;

    @Schema(description = "手机号", required = true, example = "13800138000")
    @NotEmpty(message = "手机号不能为空")
    private String mobile;

}
