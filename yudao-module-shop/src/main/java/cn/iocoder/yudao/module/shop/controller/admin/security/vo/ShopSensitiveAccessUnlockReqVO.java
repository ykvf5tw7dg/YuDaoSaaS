package cn.iocoder.yudao.module.shop.controller.admin.security.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Schema(description = "管理后台 - Shop 敏感访问解锁 Request VO")
@Data
public class ShopSensitiveAccessUnlockReqVO {

    @Schema(description = "敏感访问密码", requiredMode = Schema.RequiredMode.REQUIRED, example = "2026")
    @NotBlank(message = "敏感访问密码不能为空")
    private String password;

}
