package cn.iocoder.yudao.module.erp.controller.admin.sale.vo.out;

import cn.iocoder.yudao.module.erp.controller.admin.classannotation.DictdateEnum;
import cn.iocoder.yudao.module.erp.controller.admin.classannotation.QrInEnum;
import lombok.*;
import java.util.*;
import io.swagger.v3.oas.annotations.media.Schema;
import cn.iocoder.yudao.framework.common.pojo.PageParam;
import java.math.BigDecimal;
import org.springframework.format.annotation.DateTimeFormat;
import java.time.LocalDateTime;

import static cn.iocoder.yudao.framework.common.util.date.DateUtils.FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND;

@Schema(description = "管理后台 - ERP 销售出库项二维码分页 Request VO")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
public class ErpSaleOutItemsQrPageReqVO extends PageParam {

    @Schema(description = "销售出库编号", example = "15519")
    private Long outId;
    @Schema(description = "产品二维码", requiredMode = Schema.RequiredMode.REQUIRED, example = "CINO-R-1111")
    @QrInEnum(DictdateEnum.class)
    private String qr;

    @Schema(description = "销售订单项编号", example = "24261")
    private Long orderItemId;

    @Schema(description = "销售出库单项编号", example = "18696")
    private Long outItemId;

    @Schema(description = "仓库编号", example = "17664")
    private Long warehouseId;

    @Schema(description = "产品编号", example = "17332")
    private Long productId;

    @Schema(description = "产品单位单位", example = "18660")
    private Long productUnitId;

    @Schema(description = "产品单价", example = "8433")
    private BigDecimal productPrice;

    @Schema(description = "数量", example = "31242")
    private BigDecimal count;

    @Schema(description = "总价", example = "15515")
    private BigDecimal totalPrice;

    @Schema(description = "税率，百分比")
    private BigDecimal taxPercent;

    @Schema(description = "税额，单位：元", example = "3614")
    private BigDecimal taxPrice;

    @Schema(description = "备注", example = "你说的对")
    private String remark;

    @Schema(description = "创建时间")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private LocalDateTime[] createTime;

}