package cn.iocoder.yudao.module.crm.controller.admin.statistics.vo.dealorder;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.experimental.Accessors;

import java.math.BigDecimal;

@Schema(description = "管理后台 - 成交订单按销售人员统计 Response VO")
@Data
@Accessors(chain = true)
public class CrmStatisticsDealOrderSummaryByUserRespVO {

    @Schema(description = "负责人编号", example = "25682")
    private Long ownerUserId;

    @Schema(description = "负责人名称", example = "张三")
    private String ownerUserName;

    @Schema(description = "负责人部门", example = "销售一部")
    private String ownerUserDeptName;

    @Schema(description = "成交订单数")
    private Integer orderCount;

    @Schema(description = "成交金额")
    private BigDecimal orderPrice;

    @Schema(description = "客单价")
    private BigDecimal avgOrderPrice;

}
