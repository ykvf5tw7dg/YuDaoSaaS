package cn.iocoder.yudao.module.report.controller.admin.goview.publish.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotEmpty;
import lombok.Data;

@Schema(description = "GoView 公开预览访问 Request VO")
@Data
public class GoViewPublishAccessReqVO {

    @Schema(description = "预览短码", requiredMode = Schema.RequiredMode.REQUIRED, example = "abc123")
    @NotEmpty(message = "预览短码不能为空")
    private String code;

    @Schema(description = "预览密码")
    private String password;
}
