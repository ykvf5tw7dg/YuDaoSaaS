package cn.iocoder.yudao.module.report.controller.admin.goview.vo.project;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;

@Schema(description = "管理后台 - GoView 项目转模板 Request VO")
@Data
public class GoViewProjectConvertTemplateReqVO {

    @Schema(description = "项目编号", requiredMode = Schema.RequiredMode.REQUIRED, example = "1")
    @NotNull(message = "项目编号不能为空")
    private Long id;

    @Schema(description = "模板名称", requiredMode = Schema.RequiredMode.REQUIRED, example = "科技蓝色大屏")
    @NotEmpty(message = "模板名称不能为空")
    private String templateName;

    @Schema(description = "分类 ID", example = "1")
    private Long categoryId;

    @Schema(description = "描述", example = "适用于科技展厅")
    private String description;
}
