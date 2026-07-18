package cn.iocoder.yudao.module.report.controller.admin.goview.vo.threedconfig;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

@Schema(description = "管理后台 - GoView 3D配置 Request VO")
@Data
public class GoView3dConfigSaveReqVO {

    @Schema(description = "编号（更新时必填）", example = "1")
    private Long id;

    @Schema(description = "3D大屏编号", requiredMode = Schema.RequiredMode.REQUIRED, example = "1")
    @jakarta.validation.constraints.NotNull(message = "3D大屏编号不能为空")
    private Long visual3dId;

    @Schema(description = "配置选项（JSON 格式）", example = "{\"scene\":\"factory\"}")
    private String options;

    @Schema(description = "备注", example = "工厂场景默认配置")
    private String remark;
}
