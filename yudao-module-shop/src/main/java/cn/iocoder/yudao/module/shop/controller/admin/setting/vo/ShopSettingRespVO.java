package cn.iocoder.yudao.module.shop.controller.admin.setting.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.math.BigDecimal;

@Schema(description = "管理后台 - Shop 业务设置 Response VO")
@Data
public class ShopSettingRespVO {

    @Schema(description = "默认库存预警数量", requiredMode = Schema.RequiredMode.REQUIRED, example = "10")
    private Integer warningStockCount;

    @Schema(description = "积分规则编号", example = "1024")
    private Long pointRuleId;

    @Schema(description = "积分规则名称", requiredMode = Schema.RequiredMode.REQUIRED, example = "全局积分规则")
    private String pointRuleName;

    @Schema(description = "积分比例", requiredMode = Schema.RequiredMode.REQUIRED, example = "1.0000")
    private BigDecimal rate;

    @Schema(description = "舍入方式：10 向下取整，20 四舍五入，30 向上取整", requiredMode = Schema.RequiredMode.REQUIRED, example = "10")
    private Integer roundingMode;

    @Schema(description = "积分规则备注")
    private String remark;

}
