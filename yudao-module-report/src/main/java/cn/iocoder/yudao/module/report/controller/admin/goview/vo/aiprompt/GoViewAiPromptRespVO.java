package cn.iocoder.yudao.module.report.controller.admin.goview.vo.aiprompt;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.time.LocalDateTime;

@Schema(description = "管理后台 - GoView AI提示词 Response VO")
@Data
public class GoViewAiPromptRespVO {

    @Schema(description = "编号", requiredMode = Schema.RequiredMode.REQUIRED, example = "1")
    private Long id;

    @Schema(description = "提示词编码", example = "ai_summary")
    private String code;

    @Schema(description = "提示词标识", example = "summary_idx")
    private String idx;

    @Schema(description = "提示词名称", requiredMode = Schema.RequiredMode.REQUIRED, example = "摘要提示词")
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

    @Schema(description = "创建时间", requiredMode = Schema.RequiredMode.REQUIRED)
    private LocalDateTime createTime;
}
