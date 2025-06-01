package com.jyc.module.pelegant.controller.admin.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;
import org.hibernate.validator.constraints.Length;

import javax.validation.constraints.Email;
import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;

@Schema(description = "管理后台 - 更新学生 Request VO")
@Data
public class StudentUpdateReqVO {

    @Schema(description = "学生编号", required = true, example = "1")
    @NotNull(message = "学生编号不能为空")
    private Long id;

    @Schema(description = "学号", required = true, example = "2021001001")
    @NotBlank(message = "学号不能为空")
    @Length(max = 50, message = "学号长度不能超过50个字符")
    private String studentId;

    @Schema(description = "姓名", required = true, example = "张三")
    @NotBlank(message = "姓名不能为空")
    @Length(max = 50, message = "姓名长度不能超过50个字符")
    private String name;

    @Schema(description = "邮箱", required = true, example = "zhangsan@example.com")
    @NotBlank(message = "邮箱不能为空")
    @Email(message = "邮箱格式不正确")
    @Length(max = 100, message = "邮箱长度不能超过100个字符")
    private String email;

    @Schema(description = "专业", required = true, example = "计算机科学与技术")
    @NotBlank(message = "专业不能为空")
    @Length(max = 100, message = "专业长度不能超过100个字符")
    private String major;

    @Schema(description = "年级", required = true, example = "2021")
    @NotBlank(message = "年级不能为空")
    @Length(max = 20, message = "年级长度不能超过20个字符")
    private String grade;
}
