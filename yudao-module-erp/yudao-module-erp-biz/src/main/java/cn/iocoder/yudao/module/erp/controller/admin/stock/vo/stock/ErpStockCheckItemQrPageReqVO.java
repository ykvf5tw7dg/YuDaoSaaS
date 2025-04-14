package cn.iocoder.yudao.module.erp.controller.admin.stock.vo.stock;

import lombok.*;
import java.util.*;
import io.swagger.v3.oas.annotations.media.Schema;
import cn.iocoder.yudao.framework.common.pojo.PageParam;
import java.math.BigDecimal;
import org.springframework.format.annotation.DateTimeFormat;
import java.time.LocalDateTime;

import static cn.iocoder.yudao.framework.common.util.date.DateUtils.FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND;

@Schema(description = "管理后台 - ERP 库存盘点项二维码分页 Request VO")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
public class ErpStockCheckItemQrPageReqVO extends PageParam {

    @Schema(description = "盘点编号", example = "1093")
    private Long checkId;

    @Schema(description = "盘点项编号", example = "23263")
    private Long checkItemId;

    @Schema(description = "仓库编号", example = "26501")
    private Long warehouseId;

    @Schema(description = "货位编号", example = "8601")
    private Long warehouseLocationId;

    @Schema(description = "产品编号", example = "1569")
    private Long productId;

    @Schema(description = "产品单位编号", example = "17808")
    private Long productUnitId;

    @Schema(description = "产品单价", example = "16522")
    private BigDecimal productPrice;

    @Schema(description = "账面数量（当前库存）", example = "12846")
    private BigDecimal stockCount;

    @Schema(description = "实际数量（实际库存）", example = "20458")
    private BigDecimal actualCount;

    @Schema(description = "盈亏数量", example = "11387")
    private BigDecimal count;

    @Schema(description = "合计金额，单位：元", example = "1120")
    private BigDecimal totalPrice;

    @Schema(description = "备注", example = "随便")
    private String remark;

    @Schema(description = "创建时间")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private LocalDateTime[] createTime;

}