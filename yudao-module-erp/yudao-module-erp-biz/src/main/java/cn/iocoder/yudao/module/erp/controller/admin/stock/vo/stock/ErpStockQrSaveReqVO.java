package cn.iocoder.yudao.module.erp.controller.admin.stock.vo.stock;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;
import java.util.*;
import jakarta.validation.constraints.*;

@Schema(description = "管理后台 - ERP 产品库存二维码新增/修改 Request VO")
@Data
public class ErpStockQrSaveReqVO {

    @Schema(description = "编号", requiredMode = Schema.RequiredMode.REQUIRED, example = "9204")
    private Long id;

    @Schema(description = "二维码", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotEmpty(message = "二维码不能为空")
    private String qr;

    @Schema(description = "库存编号", requiredMode = Schema.RequiredMode.REQUIRED, example = "1")
    @NotNull(message = "库存编号不能为空")
    private Long stockId;

    @Schema(description = "产品编号", requiredMode = Schema.RequiredMode.REQUIRED, example = "21090")
    @NotNull(message = "产品编号不能为空")
    private Long productId;

    @Schema(description = "仓库编号", requiredMode = Schema.RequiredMode.REQUIRED, example = "2477")
    @NotNull(message = "仓库编号不能为空")
    private Long warehouseId;

    @Schema(description = "货位编号", requiredMode = Schema.RequiredMode.REQUIRED, example = "2477")
    @NotNull(message = "货位编号不能为空")
    private Long warehouseLocationId;

}