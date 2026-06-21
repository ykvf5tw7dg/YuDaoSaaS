package cn.iocoder.yudao.module.shop.controller.admin.point.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Schema(description = "管理后台 - 积分规则 Response VO")
@Data
public class ShopPointRuleRespVO {

    @Schema(description = "规则编号", requiredMode = Schema.RequiredMode.REQUIRED, example = "1024")
    private Long id;

    @Schema(description = "规则名称", requiredMode = Schema.RequiredMode.REQUIRED, example = "默认积分规则")
    private String name;

    @Schema(description = "积分比例，例如每 1 元获得多少积分", requiredMode = Schema.RequiredMode.REQUIRED, example = "1.0000")
    private BigDecimal rate;

    @Schema(description = "舍入方式：10 向下取整，20 四舍五入，30 向上取整", requiredMode = Schema.RequiredMode.REQUIRED, example = "10")
    private Integer roundingMode;

    @Schema(description = "状态，参见 CommonStatusEnum 枚举类", requiredMode = Schema.RequiredMode.REQUIRED, example = "0")
    private Integer status;

    @Schema(description = "生效开始时间，便于后续节日活动自动启停")
    private LocalDateTime effectiveStartTime;

    @Schema(description = "生效结束时间，便于后续节日活动自动启停")
    private LocalDateTime effectiveEndTime;

    @Schema(description = "备注", example = "订单结算时保存快照")
    private String remark;

    @Schema(description = "创建时间", requiredMode = Schema.RequiredMode.REQUIRED)
    private LocalDateTime createTime;

}
