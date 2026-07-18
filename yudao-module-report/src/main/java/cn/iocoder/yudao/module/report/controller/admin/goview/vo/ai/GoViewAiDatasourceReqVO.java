package cn.iocoder.yudao.module.report.controller.admin.goview.vo.ai;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotEmpty;
import lombok.Data;

@Schema(description = "管理后台 - GoView 数据源 AI Request VO")
@Data
public class GoViewAiDatasourceReqVO {

    @NotEmpty(message = "AI 操作类型不能为空")
    @Schema(description = "describe=生成表字段描述，analyze=分析数据库")
    private String mode;

    @NotEmpty(message = "数据库结构不能为空")
    private String schemaJson;

    private String prompt;
}
