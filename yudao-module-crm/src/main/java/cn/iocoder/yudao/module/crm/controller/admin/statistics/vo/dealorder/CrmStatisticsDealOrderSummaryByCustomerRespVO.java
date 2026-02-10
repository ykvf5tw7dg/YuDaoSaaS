package cn.iocoder.yudao.module.crm.controller.admin.statistics.vo.dealorder;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.experimental.Accessors;

import java.math.BigDecimal;

@Schema(description = "管理后台 - 成交订单按客户统计 Response VO")
@Data
@Accessors(chain = true)
public class CrmStatisticsDealOrderSummaryByCustomerRespVO {

    @Schema(description = "客户编号", example = "18336")
    private Long customerId;

    @Schema(description = "客户名称", example = "杭州小米科技")
    private String customerName;

    @Schema(description = "成交订单数")
    private Integer orderCount;

    @Schema(description = "成交金额")
    private BigDecimal orderPrice;

    @Schema(description = "客单价")
    private BigDecimal avgOrderPrice;

}
