package cn.iocoder.yudao.module.system.controller.admin.webhook.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;
import java.util.*;
import jakarta.validation.constraints.*;

@Schema(description = "管理后台 - webhook新增/修改 Request VO")
@Data
public class WebhookSaveReqVO {

    @Schema(description = "ID", requiredMode = Schema.RequiredMode.REQUIRED, example = "21600")
    private Long id;

    @Schema(description = "群名称", requiredMode = Schema.RequiredMode.REQUIRED, example = "李四")
    @NotEmpty(message = "群名称不能为空")
    private String bizName;

    @Schema(description = "通证", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotEmpty(message = "通证不能为空")
    private String accessToken;

    @Schema(description = "加签密钥", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotEmpty(message = "加签密钥不能为空")
    private String secret;

    @Schema(description = "类型（0:钉钉,1:企微,2:飞书）", requiredMode = Schema.RequiredMode.REQUIRED, example = "2")
    @NotNull(message = "类型（0:钉钉,1:企微,2:飞书）不能为空")
    private String type;

    @Schema(description = "状态（0正常 1关闭）", requiredMode = Schema.RequiredMode.REQUIRED, example = "1")
    @NotNull(message = "状态（0正常 1关闭）不能为空")
    private String status;

}