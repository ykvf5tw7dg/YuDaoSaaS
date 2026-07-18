package cn.iocoder.yudao.module.report.controller.admin.goview.vo.deploy;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Schema(description = "管理后台 - GoView 部署包打包 Request VO")
@Data
public class GoViewDeployPackageReqVO {

    @Schema(description = "项目编号", requiredMode = Schema.RequiredMode.REQUIRED, example = "1")
    @NotNull
    private Long id;

    @Schema(description = "部署模式", requiredMode = Schema.RequiredMode.REQUIRED, example = "nginx")
    @NotEmpty
    private String mode;

    @Schema(description = "版本模式", requiredMode = Schema.RequiredMode.REQUIRED, example = "hash")
    @NotEmpty
    private String versionMode;
}
