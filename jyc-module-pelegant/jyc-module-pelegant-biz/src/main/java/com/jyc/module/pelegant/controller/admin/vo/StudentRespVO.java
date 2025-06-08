package com.jyc.module.pelegant.controller.admin.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.time.LocalDateTime;

@Schema(description = "管理后台 - 学生 Response VO")
@Data
public class StudentRespVO {

    @Schema(description = "学生编号", required = true, example = "1")
    private Long id;

    @Schema(description = "学号", required = true, example = "2021001001")
    private String studentId;

    @Schema(description = "姓名", required = true, example = "张三")
    private String name;

    @Schema(description = "邮箱", required = true, example = "zhangsan@example.com")
    private String email;

    @Schema(description = "专业", required = true, example = "计算机科学与技术")
    private String major;

    @Schema(description = "年级", required = true, example = "2021")
    private String grade;

    @Schema(description = "性别", example = "男")
    private String gender;

    @Schema(description = "状态: 1-active, 2-inactive, 3-graduated", example = "1")
    private Integer status;

    @Schema(description = "就业状态", example = "已就业")
    private String employmentStatus;

    @Schema(description = "创建时间", required = true)
    private LocalDateTime createTime;
}
