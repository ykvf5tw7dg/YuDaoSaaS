package com.jyc.module.recruit.controller.admin.vo.jobtag;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.time.LocalDateTime;

/**
 * 职位标签响应VO
 */
@Schema(description = "管理后台 - 职位标签 Response VO")
@Data
public class JobTagRespVO {

    @Schema(description = "标签ID", requiredMode = Schema.RequiredMode.REQUIRED, example = "1")
    private Long id;

    @Schema(description = "标签名称", requiredMode = Schema.RequiredMode.REQUIRED, example = "急招")
    private String name;

    @Schema(description = "标签颜色", example = "#F56C6C")
    private String color;

    @Schema(description = "标签类型")
    private String tagType;

    @Schema(description = "权重")
    private Integer weight;

    @Schema(description = "创建时间")
    private LocalDateTime createTime;
}