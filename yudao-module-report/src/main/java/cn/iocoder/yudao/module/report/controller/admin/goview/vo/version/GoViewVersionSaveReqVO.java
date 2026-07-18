package cn.iocoder.yudao.module.report.controller.admin.goview.vo.version;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

@Schema(description = "管理后台 - GoView 版本历史 Request VO")
@Data
public class GoViewVersionSaveReqVO {

    @Schema(description = "编号（更新时必填）", example = "1")
    private Long id;

    @Schema(description = "大屏项目 ID", requiredMode = Schema.RequiredMode.REQUIRED, example = "100")
    @jakarta.validation.constraints.NotNull(message = "大屏项目 ID 不能为空")
    private Long projectId;

    @Schema(description = "快照数据（完整的 content JSON）")
    private String data;

    @Schema(description = "版本号", requiredMode = Schema.RequiredMode.REQUIRED, example = "v1.0.0")
    @jakarta.validation.constraints.NotEmpty(message = "版本号不能为空")
    private String versionNo;

    @Schema(description = "版本备注", example = "初始版本")
    private String remark;
}
