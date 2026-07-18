package cn.iocoder.yudao.module.report.controller.admin.goview.project.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;

@Schema(description = "管理后台 - GoView 项目重命名 Request VO")
@Data
public class GoViewProjectRenameReqVO {

    @Schema(description = "项目编号", requiredMode = Schema.RequiredMode.REQUIRED, example = "1")
    @NotNull(message = "项目编号不能为空")
    private Long id;

    @Schema(description = "新名称", requiredMode = Schema.RequiredMode.REQUIRED, example = "新项目名")
    @NotEmpty(message = "项目名称不能为空")
    private String name;
}
