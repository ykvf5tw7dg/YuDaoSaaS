package cn.iocoder.yudao.module.erp.controller.admin.purchase.vo.returns;

import cn.iocoder.yudao.module.erp.controller.admin.classannotation.BarCodeCheck;
import cn.iocoder.yudao.module.erp.controller.admin.classannotation.DictdateEnum;
import cn.iocoder.yudao.module.erp.controller.admin.classannotation.QrInEnum;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.math.BigDecimal;

@Data
public class ErpPurchaseReturnItemsScanCodeVO {

    @Schema(description = "入库项编号", example = "11756")
    private Long id;


    @Schema(description = "产品编号", requiredMode = Schema.RequiredMode.REQUIRED, example = "17168")
    @NotNull(message = "产品编号不能为空")
    private Long productId;

    @Schema(description = "一物一码", example = "0")
    private Integer ifQr;

    @Schema(description = "产品名称", requiredMode = Schema.RequiredMode.REQUIRED, example = "巧克力")
    private String productName;
    @Schema(description = "产品条码", requiredMode = Schema.RequiredMode.REQUIRED, example = "A9985")
    private String productBarCode;
    @Schema(description = "产品单位名称", requiredMode = Schema.RequiredMode.REQUIRED, example = "盒")
    private String productUnitName;

    @Schema(description = "库存数量", requiredMode = Schema.RequiredMode.REQUIRED, example = "100.00")
    private BigDecimal stockCount; // 该字段仅仅在“详情”和“编辑”时使用

    @Schema(description = "扫描码", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotEmpty(message = "扫描码不能为空")
    private String scanCode;

    @Schema(description = "二维码", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotEmpty(message = "二维码不能为空")
    @QrInEnum(DictdateEnum.class)//二维码校验规则
    private String qr;

    @Schema(description = "产品条码", requiredMode = Schema.RequiredMode.REQUIRED, example = "X110")
    @NotEmpty(message = "产品条码不能为空")
    @BarCodeCheck(DictdateEnum.class)//条形码校验规则
    private String barCode;


    private Long orderItemId;

    @Schema(description = "采购入库编号", requiredMode = Schema.RequiredMode.REQUIRED, example = "12662")
    @NotNull(message = "采购入库编号不能为空")
    private Long inId;
    /**
     * 数量
     */
    private BigDecimal count;


    @Schema(description = "采购入库单项编号", requiredMode = Schema.RequiredMode.REQUIRED, example = "22104")
    @NotNull(message = "采购入库单项编号不能为空")
    private Long orderInItemId;

    @Schema(description = "仓库编号", requiredMode = Schema.RequiredMode.REQUIRED, example = "7960")
    @NotNull(message = "仓库编号不能为空")
    private Long warehouseId;

    @Schema(description = "货位编号", requiredMode = Schema.RequiredMode.REQUIRED, example = "7960")
    @NotNull(message = "货位编号不能为空")
    private Long warehouseLocationId;


    @Schema(description = "产品单位id", requiredMode = Schema.RequiredMode.REQUIRED, example = "20201")
    @NotNull(message = "产品单位id不能为空")
    private Long productUnitId;

    @Schema(description = "产品单价", requiredMode = Schema.RequiredMode.REQUIRED, example = "11220")
    @NotNull(message = "产品单价不能为空")
    private BigDecimal productPrice;

    @Schema(description = "税率，百分比")
    private BigDecimal taxPercent;

    @Schema(description = "税额，单位：元", example = "4697")
    private BigDecimal taxPrice;

    @Schema(description = "备注", example = "你说的对")
    private String remark;









}
