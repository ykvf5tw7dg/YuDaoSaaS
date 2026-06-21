package cn.iocoder.yudao.module.shop.controller.admin.security.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.util.List;

@Schema(description = "管理后台 - Shop 备份恢复模块 Response VO")
@Data
public class ShopBackupModuleRespVO {

    @Schema(description = "模块标识", example = "shop_business")
    private String key;

    @Schema(description = "模块名称", example = "Shop 业务数据")
    private String name;

    @Schema(description = "模块说明", example = "商品、会员、订单、积分等 Shop 业务表")
    private String description;

    @Schema(description = "模块关联数据库表")
    private List<String> tables;

    @Schema(description = "Shop 恢复模式默认选中")
    private Boolean defaultForShop;

    @Schema(description = "完整系统模式默认选中")
    private Boolean defaultForFull;

}
