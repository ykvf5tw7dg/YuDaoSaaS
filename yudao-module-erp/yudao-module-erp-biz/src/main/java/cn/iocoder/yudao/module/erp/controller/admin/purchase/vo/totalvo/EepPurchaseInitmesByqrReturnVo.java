package cn.iocoder.yudao.module.erp.controller.admin.purchase.vo.totalvo;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class EepPurchaseInitmesByqrReturnVo {
    private String qr;
    @Schema(description = "仓库编号", requiredMode = Schema.RequiredMode.REQUIRED, example = "7960")

    private Long warehouseId;


    private Long warehouseLocationId;

    @Schema(description = "产品名称", requiredMode = Schema.RequiredMode.REQUIRED, example = "巧克力")
    private String productName;
    @Schema(description = "产品条码", requiredMode = Schema.RequiredMode.REQUIRED, example = "A9985")
    private String productBarCode;
    @Schema(description = "产品单位名称", requiredMode = Schema.RequiredMode.REQUIRED, example = "盒")
    private String productUnitName;



}
