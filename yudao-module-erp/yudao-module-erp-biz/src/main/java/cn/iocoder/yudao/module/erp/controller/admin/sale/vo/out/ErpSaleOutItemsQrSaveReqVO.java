package cn.iocoder.yudao.module.erp.controller.admin.sale.vo.out;

import cn.iocoder.yudao.framework.common.validation.InEnum;
import cn.iocoder.yudao.module.erp.controller.admin.classannotation.DictdateEnum;
import cn.iocoder.yudao.module.erp.controller.admin.classannotation.QrInEnum;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;
import java.util.*;
import jakarta.validation.constraints.*;
import java.math.BigDecimal;

@Schema(description = "管理后台 - ERP 销售出库项二维码新增/修改 Request VO")
@Data
public class ErpSaleOutItemsQrSaveReqVO {

    @Schema(description = "编号", requiredMode = Schema.RequiredMode.REQUIRED, example = "3552")
    private Long id;
    @Schema(description = "产品二维码", requiredMode = Schema.RequiredMode.REQUIRED, example = "CINO-R-1111")
    @NotNull(message = "销售二维码不能为空")
    @QrInEnum(DictdateEnum.class)
    private String qr;

    @Schema(description = "销售出库编号", requiredMode = Schema.RequiredMode.REQUIRED, example = "15519")
    @NotNull(message = "销售出库编号不能为空")
    private Long outId;

    @Schema(description = "销售订单项编号", requiredMode = Schema.RequiredMode.REQUIRED, example = "24261")
    @NotNull(message = "销售订单项编号不能为空")
    private Long orderItemId;

    @Schema(description = "销售出库单项编号", requiredMode = Schema.RequiredMode.REQUIRED, example = "18696")
    @NotNull(message = "销售出库单项编号不能为空")
    private Long outItemId;

    @Schema(description = "仓库编号", requiredMode = Schema.RequiredMode.REQUIRED, example = "17664")
    @NotNull(message = "仓库编号不能为空")
    private Long warehouseId;

    @Schema(description = "产品编号", requiredMode = Schema.RequiredMode.REQUIRED, example = "17332")
    @NotNull(message = "产品编号不能为空")
    private Long productId;

    @Schema(description = "产品单位单位", requiredMode = Schema.RequiredMode.REQUIRED, example = "18660")
    @NotNull(message = "产品单位单位不能为空")
    private Long productUnitId;

    @Schema(description = "产品单价", requiredMode = Schema.RequiredMode.REQUIRED, example = "8433")
    @NotNull(message = "产品单价不能为空")
    private BigDecimal productPrice;

    @Schema(description = "数量", requiredMode = Schema.RequiredMode.REQUIRED, example = "31242")
    @NotNull(message = "数量不能为空")
    private BigDecimal count;

    @Schema(description = "总价", requiredMode = Schema.RequiredMode.REQUIRED, example = "15515")
    @NotNull(message = "总价不能为空")
    private BigDecimal totalPrice;

    @Schema(description = "税率，百分比")
    private BigDecimal taxPercent;

    @Schema(description = "税额，单位：元", example = "3614")
    private BigDecimal taxPrice;

    @Schema(description = "备注", example = "你说的对")
    private String remark;

}