package com.jyc.module.pelegant.controller.admin.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import org.hibernate.validator.constraints.Length;

import javax.validation.constraints.Email;
import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;
import java.util.Date;

@Data
@Schema(description = "管理后台 - 创建求职者 Request VO")
public class JobSeekerCreateReqVO {

    @Schema(description = "昵称", required = true, example = "张三")
    @NotBlank(message = "昵称不能为空")
    private String nickname;

    @Schema(description = "邮箱", required = true, example = "test@example.com")
    @Email(message = "邮箱格式不正确")
    @NotBlank(message = "邮箱不能为空")
    private String email;

    @Schema(description = "真实姓名", example = "张三")
    private String name;

    @Schema(description = "性别(0未知 1男 2女)", example = "1")
    private Integer sex;

    @Schema(description = "出生日期", example = "1990-01-01")
    private Date birthday;

    @Schema(description = "手机号", required = true, example = "13800138000")
    @NotBlank(message = "手机号不能为空")
    @Length(min = 11, max = 11, message = "手机号长度必须为11位")
    private String mobile;

    @Schema(description = "密码", required = true, example = "123456")
    @NotBlank(message = "密码不能为空")
    @Length(min = 6, max = 20, message = "密码长度为6-20位")
    private String password;
}
