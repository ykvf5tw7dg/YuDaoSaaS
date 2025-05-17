package com.jyc.module.pelegant.controller.admin.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.time.LocalDateTime;

@Schema(description = "管理后台 - 求职者 Response VO")
@Data
public class JobSeekerRespVO {

    @Schema(description = "编号", required = true, example = "1")
    private Long id;

    @Schema(description = "昵称", example = "张三")
    private String nickname;

    @Schema(description = "邮箱", example = "test@example.com")
    private String email;

    @Schema(description = "姓名", example = "张三")
    private String name;

    @Schema(description = "性别", example = "1")
    private Integer sex;

    @Schema(description = "手机号", example = "13800138000")
    private String mobile;

    @Schema(description = "状态", example = "1")
    private Integer status;

    @Schema(description = "密码更新时间")
    private LocalDateTime passwordUpdateTime;
}
