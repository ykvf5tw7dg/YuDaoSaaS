package cn.iocoder.yudao.module.shop.controller.admin.security.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Schema(description = "管理后台 - Shop 敏感访问解锁 Response VO")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class ShopSensitiveAccessUnlockRespVO {

    @Schema(description = "短期访问令牌")
    private String token;

}
