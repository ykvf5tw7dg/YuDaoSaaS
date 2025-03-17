package cn.iocoder.yudao.module.erp.controller.admin.purchase.vo.returns;

import lombok.*;
import java.util.*;
import io.swagger.v3.oas.annotations.media.Schema;
import cn.iocoder.yudao.framework.common.pojo.PageParam;
import java.math.BigDecimal;
import org.springframework.format.annotation.DateTimeFormat;
import java.time.LocalDateTime;

import static cn.iocoder.yudao.framework.common.util.date.DateUtils.FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND;

@Schema(description = "管理后台 - ERP 销售退货项二维码分页 Request VO")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
public class ErpPurchaseReturnItemsQrPageReqVO extends PageParam {

    @Schema(description = "二维码")
    private String qr;

    @Schema(description = "采购退货编号", example = "5765")
    private Long returnId;

    @Schema(description = "采购订单项编号", example = "26928")
    private Long orderItemId;

    @Schema(description = "采购退货单项编号", example = "5977")
    private Long orderReturnItemId;

    @Schema(description = "仓库编号", example = "7684")
    private Long warehouseId;
    @Schema(description = "货位编号", example = "12792")
    private Long warehouseLocationId;

    @Schema(description = "产品编号", example = "24422")
    private Long productId;

    @Schema(description = "产品单位id", example = "20229")
    private Long productUnitId;

    @Schema(description = "产品单价", example = "20023")
    private BigDecimal productPrice;

    @Schema(description = "税率，百分比")
    private BigDecimal taxPercent;

    @Schema(description = "税额，单位：元", example = "27065")
    private BigDecimal taxPrice;

    @Schema(description = "备注", example = "你说的对")
    private String remark;

    @Schema(description = "创建时间")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private LocalDateTime[] createTime;

}