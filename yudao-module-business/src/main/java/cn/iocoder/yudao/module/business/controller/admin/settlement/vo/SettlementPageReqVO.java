package cn.iocoder.yudao.module.business.controller.admin.settlement.vo;

import lombok.*;
import io.swagger.v3.oas.annotations.media.Schema;
import cn.iocoder.yudao.framework.common.pojo.PageParam;
import java.math.BigDecimal;
import org.springframework.format.annotation.DateTimeFormat;
import java.time.LocalDateTime;

import static cn.iocoder.yudao.framework.common.util.date.DateUtils.FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND;

@Schema(description = "管理后台 - 结算分页 Request VO")
@Data
public class SettlementPageReqVO extends PageParam {

    @Schema(description = "结算单号")
    private String id;

    @Schema(description = "店铺id", example = "21053")
    private Long shopId;

    @Schema(description = "店铺在线id", example = "24464")
    private String shopOnlineId;

    @Schema(description = "结算日期(结算哪天的订单)")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private LocalDateTime[] settlementTime;

    @Schema(description = "结算支付时间")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private LocalDateTime[] payTime;

    @Schema(description = "状态(1.已结算, 2.未结算)", example = "2")
    private Integer status;

    @Schema(description = "总支付金额", example = "24044")
    private BigDecimal totalPayPrice;

    @Schema(description = "总结算价格", example = "13900")
    private BigDecimal totalSettlementPrice;

    @Schema(description = "创建时间")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private LocalDateTime[] createTime;

}