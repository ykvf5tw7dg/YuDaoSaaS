package cn.iocoder.yudao.module.business.controller.admin.settlement.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;
import jakarta.validation.constraints.*;
import java.math.BigDecimal;
import java.time.LocalDateTime;

@Schema(description = "管理后台 - 结算新增/修改 Request VO")
@Data
public class SettlementSaveReqVO {

    @Schema(description = "结算单id", requiredMode = Schema.RequiredMode.REQUIRED, example = "25224")
    private Long id;

    @Schema(description = "店铺id", requiredMode = Schema.RequiredMode.REQUIRED, example = "21053")
    @NotNull(message = "店铺id不能为空")
    private Long shopId;

    @Schema(description = "店铺在线id", requiredMode = Schema.RequiredMode.REQUIRED, example = "24464")
    @NotEmpty(message = "店铺在线id不能为空")
    private String shopOnlineId;

    @Schema(description = "结算日期(结算哪天的订单)", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotNull(message = "结算日期(结算哪天的订单)不能为空")
    private LocalDateTime settlementTime;

    @Schema(description = "结算支付时间")
    private LocalDateTime payTime;

    @Schema(description = "状态(1.已结算, 2.未结算)", requiredMode = Schema.RequiredMode.REQUIRED, example = "2")
    @NotNull(message = "状态(1.已结算, 2.未结算)不能为空")
    private Integer status;

    @Schema(description = "总支付金额", example = "24044")
    private BigDecimal totalPayPrice;

    @Schema(description = "总结算价格", example = "13900")
    private BigDecimal totalSettlementPrice;

}