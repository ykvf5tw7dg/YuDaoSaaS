package com.jyc.module.recruit.controller.admin.dto.request;

import cn.iocoder.yudao.framework.common.pojo.PageParam;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.time.LocalDate;

/**
 * 简历分页查询请求 DTO
 */
@Data
@EqualsAndHashCode(callSuper = true)
@Schema(description = "简历分页查询请求")
public class ResumePageRequest extends PageParam {

    @Schema(description = "姓名", example = "张三")
    private String name;

    @Schema(description = "应聘职位", example = "Java开发工程师")
    private String appliedPosition;

    @Schema(description = "毕业院校", example = "清华大学")
    private String graduateSchool;

    @Schema(description = "学历", example = "本科")
    private String educationLevel;

    @Schema(description = "专业", example = "计算机科学与技术")
    private String major;

    @Schema(description = "创建日期开始", example = "2024-01-01")
    private LocalDate createTimeStart;

    @Schema(description = "创建日期结束", example = "2024-12-31")
    private LocalDate createTimeEnd;
}
