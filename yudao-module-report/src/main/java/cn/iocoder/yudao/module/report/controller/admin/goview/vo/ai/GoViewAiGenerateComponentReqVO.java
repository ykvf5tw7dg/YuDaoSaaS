package cn.iocoder.yudao.module.report.controller.admin.goview.vo.ai;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotEmpty;
import lombok.Data;

@Schema(description = "管理后台 - GoView AI 生成组件配置 Request VO")
@Data
public class GoViewAiGenerateComponentReqVO {

    @Schema(description = "组件定制需求", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotEmpty
    private String prompt;

    @Schema(description = "当前组件配置 JSON", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotEmpty
    private String currentConfig;
}
