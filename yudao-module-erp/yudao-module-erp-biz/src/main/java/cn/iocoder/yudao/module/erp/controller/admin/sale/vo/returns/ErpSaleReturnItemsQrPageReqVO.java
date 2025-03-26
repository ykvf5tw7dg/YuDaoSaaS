package cn.iocoder.yudao.module.erp.controller.admin.sale.vo.returns;

import lombok.*;
import io.swagger.v3.oas.annotations.media.Schema;
import cn.iocoder.yudao.framework.common.pojo.PageParam;
import org.springframework.format.annotation.DateTimeFormat;
import java.time.LocalDateTime;

import static cn.iocoder.yudao.framework.common.util.date.DateUtils.FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND;

@Schema(description = "管理后台 - ERP 销售退货二维码分页 Request VO")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
public class ErpSaleReturnItemsQrPageReqVO extends PageParam {

    @Schema(description = "销售退货二维码")
    private String qr;

    @Schema(description = "销售退货编号", example = "31951")
    private Long outId;

    @Schema(description = "销售订单项编号", example = "20029")
    private Long orderItemId;

    @Schema(description = "销售退货单项编号", example = "28883")
    private Long returnItemId;

    @Schema(description = "仓库编号", example = "22012")
    private Long warehouseId;

    @Schema(description = "货位号", example = "24201")
    private Long warehouseLocationId;

    @Schema(description = "产品编号", example = "26259")
    private Long productId;

    @Schema(description = "备注", example = "你猜")
    private String remark;

    @Schema(description = "创建时间")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private LocalDateTime[] createTime;

}