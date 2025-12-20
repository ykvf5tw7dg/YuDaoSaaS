package com.jyc.module.recruit.controller.admin.dto.request;

import cn.iocoder.yudao.framework.common.pojo.PageParam;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;

@Data
@EqualsAndHashCode(callSuper = true)
@Schema(description = "管理后台 - 简历分页 Request VO")
public class ResumePageRequest extends PageParam {

    @Schema(description = "姓名", example = "张三")
    private String name;

    @Schema(description = "性别", example = "男")
    private String gender;

    @Schema(description = "申请职位", example = "Java开发工程师")
    private String appliedPosition;

    @Schema(description = "毕业院校", example = "清华大学")
    private String graduateSchool;

    @Schema(description = "学历", example = "本科")
    private String educationLevel;

    @Schema(description = "专业", example = "计算机科学与技术")
    private String major;
}
