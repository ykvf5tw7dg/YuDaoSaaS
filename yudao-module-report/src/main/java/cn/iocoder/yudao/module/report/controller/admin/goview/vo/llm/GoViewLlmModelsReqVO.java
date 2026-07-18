package cn.iocoder.yudao.module.report.controller.admin.goview.vo.llm;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotEmpty;
import lombok.Data;

@Schema(description = "管理后台 - GoView 拉取大模型列表 Request VO")
@Data
public class GoViewLlmModelsReqVO {

    @Schema(description = "已有配置编号；API Key 留空时使用该配置的密钥")
    private Long id;

    @NotEmpty(message = "模型厂家不能为空")
    private String modelType;

    @NotEmpty(message = "Base URL 不能为空")
    private String baseUrl;

    private String apiKey;

    private String secretKey;
}
