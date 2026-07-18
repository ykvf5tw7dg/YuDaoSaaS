package cn.iocoder.yudao.module.report.controller.admin.goview.assets.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Data;

import java.util.List;

@Schema(description = "管理后台 - GoView 资源批量导入 Request VO")
@Data
public class GoViewAssetsImportReqVO {

    @Schema(description = "工作空间编号", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotNull(message = "工作空间编号不能为空")
    private Long workspaceId;

    @Schema(description = "资源列表", requiredMode = Schema.RequiredMode.REQUIRED)
    @Valid
    @NotEmpty(message = "资源列表不能为空")
    @Size(max = 2000, message = "单次最多导入 2000 个资源")
    private List<GoViewAssetsSaveReqVO> items;
}
