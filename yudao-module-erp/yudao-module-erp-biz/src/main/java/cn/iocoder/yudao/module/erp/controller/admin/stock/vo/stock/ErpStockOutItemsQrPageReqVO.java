package cn.iocoder.yudao.module.erp.controller.admin.stock.vo.stock;

import lombok.*;
import java.util.*;
import io.swagger.v3.oas.annotations.media.Schema;
import cn.iocoder.yudao.framework.common.pojo.PageParam;
import java.math.BigDecimal;
import org.springframework.format.annotation.DateTimeFormat;
import java.time.LocalDateTime;

import static cn.iocoder.yudao.framework.common.util.date.DateUtils.FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND;

@Schema(description = "管理后台 - ERP 其它出库项二维码分页 Request VO")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
public class ErpStockOutItemsQrPageReqVO extends PageParam {

    @Schema(description = "其它出库二维码")
    private String qr;

    @Schema(description = "其它出库编号", example = "15087")
    private Long outId;

    @Schema(description = "其它出库订单项编号", example = "17822")
    private Long orderItemId;

    @Schema(description = "其它出库单项编号", example = "5112")
    private Long outItemId;

    @Schema(description = "仓库编号", example = "25565")
    private Long warehouseId;

    @Schema(description = "货位号", example = "1748")
    private Long warehouseLocationId;

    @Schema(description = "产品编号", example = "11487")
    private Long productId;

    @Schema(description = "产品单位单位", example = "27256")
    private Long productUnitId;

    @Schema(description = "产品单价", example = "21849")
    private BigDecimal productPrice;

    @Schema(description = "数量", example = "28014")
    private BigDecimal count;

    @Schema(description = "总价", example = "31399")
    private BigDecimal totalPrice;

    @Schema(description = "税率，百分比")
    private BigDecimal taxPercent;

    @Schema(description = "税额，单位：元", example = "8727")
    private BigDecimal taxPrice;

    @Schema(description = "备注", example = "你猜")
    private String remark;

    @Schema(description = "创建时间")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private LocalDateTime[] createTime;

}