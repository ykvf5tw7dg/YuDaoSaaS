package com.jyc.module.recruit.controller.admin.vo.jobtag;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import javax.validation.constraints.Max;
import javax.validation.constraints.Min;
import javax.validation.constraints.NotBlank;

/**
 * 职位标签创建请求VO
 */
@Schema(description = "管理后台 - 职位标签创建 Request VO")
@Data
public class JobTagCreateReqVO {

    @Schema(description = "标签名称", requiredMode = Schema.RequiredMode.REQUIRED, example = "急招")
    @NotBlank(message = "标签名称不能为空")
    private String name;

    @Schema(description = "标签颜色", example = "#F56C6C")
    private String color;

    @Schema(description = "标签类型（多选，逗号分隔）", example = "filter,display")
    private String tagType;

    @Schema(description = "权重（排序标签使用，范围1-100）", example = "50")
    @Min(value = 1, message = "权重最小值为1")
    @Max(value = 100, message = "权重最大值为100")
    private Integer weight;
}