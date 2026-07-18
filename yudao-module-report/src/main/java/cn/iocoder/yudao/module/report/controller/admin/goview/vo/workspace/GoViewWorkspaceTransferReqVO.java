package cn.iocoder.yudao.module.report.controller.admin.goview.vo.workspace;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Schema(description = "管理后台 - GoView 工作空间转让 Request VO")
@Data
public class GoViewWorkspaceTransferReqVO {

    @Schema(description = "空间编号", requiredMode = Schema.RequiredMode.REQUIRED, example = "1")
    @NotNull(message = "空间编号不能为空")
    private Long id;

    @Schema(description = "新拥有者用户编号", requiredMode = Schema.RequiredMode.REQUIRED, example = "1024")
    @NotNull(message = "新拥有者用户编号不能为空")
    private Long targetUserId;
}
