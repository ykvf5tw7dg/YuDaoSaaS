package cn.iocoder.yudao.module.report.controller.admin.goview.vo.aiprompt;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

@Schema(description = "管理后台 - GoView AI提示词 Request VO")
@Data
public class GoViewAiPromptSaveReqVO {

    @Schema(description = "编号（更新时必填）", example = "1")
    private Long id;

    @Schema(description = "提示词编码", example = "ai_summary")
    private String code;

    @Schema(description = "提示词标识", example = "summary_idx")
    private String idx;

    @Schema(description = "提示词名称", requiredMode = Schema.RequiredMode.REQUIRED, example = "摘要提示词")
    @jakarta.validation.constraints.NotEmpty(message = "提示词名称不能为空")
    private String name;

    @Schema(description = "提示词模板", example = "请根据以下内容生成摘要：{content}")
    private String temp;

    @Schema(description = "示例", example = "输入：xxx\n输出：xxx")
    private String exam;

    @Schema(description = "规则", example = "1. 简洁明了\n2. 突出重点")
    private String rules;

    @Schema(description = "占位符", example = "{content}")
    private String placeholder;

    @Schema(description = "备注", example = "用于生成数据摘要")
    private String remark;
}
