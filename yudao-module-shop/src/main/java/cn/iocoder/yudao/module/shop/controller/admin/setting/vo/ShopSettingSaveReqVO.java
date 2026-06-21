package cn.iocoder.yudao.module.shop.controller.admin.setting.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Data;

import java.math.BigDecimal;

@Schema(description = "管理后台 - Shop 业务设置保存 Request VO")
@Data
public class ShopSettingSaveReqVO {

    @Schema(description = "默认库存预警数量", requiredMode = Schema.RequiredMode.REQUIRED, example = "10")
    @NotNull(message = "默认库存预警数量不能为空")
    @Min(value = 0, message = "默认库存预警数量不能小于 0")
    private Integer warningStockCount;

    @Schema(description = "积分规则名称", example = "全局积分规则")
    @Size(max = 100, message = "积分规则名称不能超过 100 个字符")
    private String pointRuleName;

    @Schema(description = "积分比例", example = "1.0000")
    private BigDecimal rate;

    @Schema(description = "舍入方式：10 向下取整，20 四舍五入，30 向上取整", example = "10")
    private Integer roundingMode;

    @Schema(description = "积分规则备注")
    @Size(max = 500, message = "积分规则备注不能超过 500 个字符")
    private String remark;

}
