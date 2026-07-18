package cn.iocoder.yudao.module.report.controller.admin.goview.vo.threedversion;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.time.LocalDateTime;

@Schema(description = "管理后台 - GoView 3D版本 Response VO")
@Data
public class GoView3dVersionRespVO {

    @Schema(description = "编号", requiredMode = Schema.RequiredMode.REQUIRED, example = "1")
    private Long id;

    @Schema(description = "3D大屏编号", requiredMode = Schema.RequiredMode.REQUIRED, example = "1")
    private Long visual3dId;

    @Schema(description = "版本数据（JSON 格式）", example = "{\"elements\":[]}")
    private String data;

    @Schema(description = "版本号", example = "1.0.0")
    private String versionNo;

    @Schema(description = "备注", example = "初始版本")
    private String remark;

    @Schema(description = "创建时间", requiredMode = Schema.RequiredMode.REQUIRED)
    private LocalDateTime createTime;
}
