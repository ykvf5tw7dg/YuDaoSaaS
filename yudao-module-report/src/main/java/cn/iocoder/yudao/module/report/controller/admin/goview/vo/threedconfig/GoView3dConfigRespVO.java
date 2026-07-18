package cn.iocoder.yudao.module.report.controller.admin.goview.vo.threedconfig;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.time.LocalDateTime;

@Schema(description = "管理后台 - GoView 3D配置 Response VO")
@Data
public class GoView3dConfigRespVO {

    @Schema(description = "编号", requiredMode = Schema.RequiredMode.REQUIRED, example = "1")
    private Long id;

    @Schema(description = "3D大屏编号", requiredMode = Schema.RequiredMode.REQUIRED, example = "1")
    private Long visual3dId;

    @Schema(description = "配置选项（JSON 格式）", example = "{\"scene\":\"factory\"}")
    private String options;

    @Schema(description = "备注", example = "工厂场景默认配置")
    private String remark;

    @Schema(description = "创建时间", requiredMode = Schema.RequiredMode.REQUIRED)
    private LocalDateTime createTime;
}
