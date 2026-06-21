package cn.iocoder.yudao.module.shop.controller.admin.purchase.vo;

import cn.iocoder.yudao.framework.common.pojo.PageParam;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;
import org.springframework.format.annotation.DateTimeFormat;

import java.time.LocalDateTime;

import static cn.iocoder.yudao.framework.common.util.date.DateUtils.FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND;

@Schema(description = "管理后台 - 进货还款分页 Request VO")
@Data
@EqualsAndHashCode(callSuper = true)
public class ShopPurchasePaymentPageReqVO extends PageParam {

    @Schema(description = "进货单编号", example = "1")
    private Long purchaseOrderId;

    @Schema(description = "供应商编号", example = "1")
    private Long supplierId;

    @Schema(description = "还款时间范围")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private LocalDateTime[] paymentTime;

}
