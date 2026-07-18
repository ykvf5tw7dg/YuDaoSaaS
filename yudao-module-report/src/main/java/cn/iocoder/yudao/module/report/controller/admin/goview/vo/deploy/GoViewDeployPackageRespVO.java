package cn.iocoder.yudao.module.report.controller.admin.goview.vo.deploy;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.time.LocalDateTime;

@Schema(description = "管理后台 - GoView 部署包 Response VO")
@Data
public class GoViewDeployPackageRespVO {

    @Schema(description = "编号", requiredMode = Schema.RequiredMode.REQUIRED, example = "1")
    private Long id;

    @Schema(description = "项目编号", requiredMode = Schema.RequiredMode.REQUIRED, example = "1")
    private Long projectId;

    @Schema(description = "部署模式", requiredMode = Schema.RequiredMode.REQUIRED, example = "nginx")
    private String mode;

    @Schema(description = "版本模式", requiredMode = Schema.RequiredMode.REQUIRED, example = "hash")
    private String versionMode;

    @Schema(description = "文件地址", example = "https://cdn.example.com/packages/abc123.zip")
    private String fileUrl;

    @Schema(description = "状态", requiredMode = Schema.RequiredMode.REQUIRED, example = "1")
    private Integer status;

    @Schema(description = "错误信息")
    private String errorMsg;

    @Schema(description = "创建时间", requiredMode = Schema.RequiredMode.REQUIRED)
    private LocalDateTime createTime;
}
