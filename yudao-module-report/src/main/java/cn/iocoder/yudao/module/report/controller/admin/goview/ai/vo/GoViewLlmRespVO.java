package cn.iocoder.yudao.module.report.controller.admin.goview.ai.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Schema(description = "管理后台 - GoView 大模型配置 Response VO")
@Data
public class GoViewLlmRespVO {

    @Schema(description = "编号", requiredMode = Schema.RequiredMode.REQUIRED, example = "1")
    private Long id;

    @Schema(description = "模型名称", requiredMode = Schema.RequiredMode.REQUIRED, example = "GPT-4")
    private String modelName;

    @Schema(description = "模型类型", example = "openai")
    private String modelType;

    @Schema(description = "API 密钥", example = "sk-xxx")
    private String apiKey;

    private String secretKey;

    @Schema(description = "基础 URL", example = "https://api.openai.com")
    private String baseUrl;

    @Schema(description = "图标", example = "openai")
    private String icon;

    private BigDecimal amount;

    @Schema(description = "是否默认", example = "true")
    private Boolean isDefault;

    @Schema(description = "最大 Token 数", example = "4096")
    private Integer maxTokens;

    @Schema(description = "温度参数", example = "0.7")
    private BigDecimal temperature;

    @Schema(description = "备注", example = "GPT-4 大模型配置")
    private String remark;

    @Schema(description = "创建时间", requiredMode = Schema.RequiredMode.REQUIRED)
    private LocalDateTime createTime;
}
