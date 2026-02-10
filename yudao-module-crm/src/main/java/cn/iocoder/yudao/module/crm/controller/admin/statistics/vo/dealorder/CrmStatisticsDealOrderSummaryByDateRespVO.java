package cn.iocoder.yudao.module.crm.controller.admin.statistics.vo.dealorder;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.experimental.Accessors;

import java.math.BigDecimal;
@Schema(description = "管理后台 - 成交订单按时间统计 Response VO")
@Data
@Accessors(chain = true)
public class CrmStatisticsDealOrderSummaryByDateRespVO {

    @Schema(description = "时间")
    private String time;

    @Schema(description = "成交订单数")
    private Integer orderCount;

    @Schema(description = "成交金额")
    private BigDecimal orderPrice;

    @Schema(description = "客单价")
    private BigDecimal avgOrderPrice;

}
