package com.jyc.module.recruit.controller.admin.vo.jobtag;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;

/**
 * 职位标签更新请求VO
 */
@Schema(description = "管理后台 - 职位标签更新 Request VO")
@Data
public class JobTagUpdateReqVO {

    @Schema(description = "标签ID", requiredMode = Schema.RequiredMode.REQUIRED, example = "1")
    @NotNull(message = "标签ID不能为空")
    private Long id;

    @Schema(description = "标签名称", requiredMode = Schema.RequiredMode.REQUIRED, example = "急招")
    @NotBlank(message = "标签名称不能为空")
    private String name;

    @Schema(description = "标签颜色", example = "#F56C6C")
    private String color;
}