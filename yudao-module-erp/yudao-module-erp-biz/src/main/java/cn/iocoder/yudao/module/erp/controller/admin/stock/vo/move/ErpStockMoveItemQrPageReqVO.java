package cn.iocoder.yudao.module.erp.controller.admin.stock.vo.move;

import lombok.*;
import io.swagger.v3.oas.annotations.media.Schema;
import cn.iocoder.yudao.framework.common.pojo.PageParam;
import java.math.BigDecimal;
import org.springframework.format.annotation.DateTimeFormat;
import java.time.LocalDateTime;

import static cn.iocoder.yudao.framework.common.util.date.DateUtils.FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND;

@Schema(description = "管理后台 - ERP 库存调拨项二维码分页 Request VO")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
public class ErpStockMoveItemQrPageReqVO extends PageParam {

    @Schema(description = "调拨二维码")
    private String qr;

    @Schema(description = "调拨编号", example = "24893")
    private Long moveId;

    @Schema(description = "调出仓库编号", example = "26281")
    private Long fromWarehouseId;

    @Schema(description = "调出货位编号", example = "6348")
    private Long fromWarehouseLocationId;

    @Schema(description = "调入仓库编号", example = "14550")
    private Long toWarehouseId;

    @Schema(description = "调入货位编号", example = "27797")
    private Long toWarehouseLocationId;

    @Schema(description = "产品编号", example = "30771")
    private Long productId;

    @Schema(description = "产品单位编号", example = "659")
    private Long productUnitId;

    @Schema(description = "产品单价", example = "12001")
    private BigDecimal productPrice;

    @Schema(description = "产品数量", example = "12365")
    private BigDecimal count;

    @Schema(description = "合计金额，单位：元", example = "11548")
    private BigDecimal totalPrice;

    @Schema(description = "备注", example = "你猜")
    private String remark;

    @Schema(description = "创建时间")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private LocalDateTime[] createTime;

}