package cn.iocoder.yudao.module.erp.controller.admin.stock.vo.stock;

import lombok.*;
import java.util.*;
import io.swagger.v3.oas.annotations.media.Schema;
import cn.iocoder.yudao.framework.common.pojo.PageParam;
import java.math.BigDecimal;
import org.springframework.format.annotation.DateTimeFormat;
import java.time.LocalDateTime;

import static cn.iocoder.yudao.framework.common.util.date.DateUtils.FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND;

@Schema(description = "管理后台 - ERP 其它入库项二维码分页 Request VO")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
public class ErpStockInItemsQrPageReqVO extends PageParam {

    @Schema(description = "二维码")
    private String qr;

    @Schema(description = "其它入库编号", example = "28505")
    private Long inId;

    @Schema(description = "其它入库编号", example = "14534")
    private Long orderItemId;

    @Schema(description = "其它入库单项编号", example = "18595")
    private Long orderInItemId;

    @Schema(description = "仓库编号", example = "12550")
    private Long warehouseId;

    @Schema(description = "货位编号", example = "23257")
    private Long warehouseLocationId;

    @Schema(description = "产品编号", example = "19146")
    private Long productId;

    @Schema(description = "产品单位id", example = "16131")
    private Long productUnitId;

    @Schema(description = "产品单价", example = "2549")
    private BigDecimal productPrice;

    @Schema(description = "税率，百分比")
    private BigDecimal taxPercent;

    @Schema(description = "税额，单位：元", example = "25332")
    private BigDecimal taxPrice;

    @Schema(description = "备注", example = "你猜")
    private String remark;

    @Schema(description = "创建时间")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private LocalDateTime[] createTime;

}