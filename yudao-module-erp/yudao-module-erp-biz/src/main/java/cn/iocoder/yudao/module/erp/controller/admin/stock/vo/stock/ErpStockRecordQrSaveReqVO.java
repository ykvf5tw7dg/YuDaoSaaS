package cn.iocoder.yudao.module.erp.controller.admin.stock.vo.stock;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;
import java.util.*;
import jakarta.validation.constraints.*;

@Schema(description = "管理后台 - ERP 产品库存明细二维码新增/修改 Request VO")
@Data
public class ErpStockRecordQrSaveReqVO {

    @Schema(description = "编号", requiredMode = Schema.RequiredMode.REQUIRED, example = "12511")
    private Long id;
    @Schema(description = "二维码", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotNull(message = "二维码不能为空")
    private String qr;

    @Schema(description = "明细编号", requiredMode = Schema.RequiredMode.REQUIRED, example = "8363")
    @NotNull(message = "明细编号不能为空")
    private Long recordId;

    @Schema(description = "产品编号", requiredMode = Schema.RequiredMode.REQUIRED, example = "10184")
    @NotNull(message = "产品编号不能为空")
    private Long productId;

    @Schema(description = "仓库编号", requiredMode = Schema.RequiredMode.REQUIRED, example = "8630")
    @NotNull(message = "仓库编号不能为空")
    private Long warehouseId;

    @Schema(description = "货位编号", requiredMode = Schema.RequiredMode.REQUIRED, example = "16044")
    @NotNull(message = "货位编号不能为空")
    private Long warehouseLocationId;

    @Schema(description = "业务类型", requiredMode = Schema.RequiredMode.REQUIRED, example = "1")
    @NotNull(message = "业务类型不能为空")
    private Integer bizType;

    @Schema(description = "业务编号", requiredMode = Schema.RequiredMode.REQUIRED, example = "3516")
    @NotNull(message = "业务编号不能为空")
    private Long bizId;

    @Schema(description = "业务项编号", requiredMode = Schema.RequiredMode.REQUIRED, example = "12945")
    @NotNull(message = "业务项编号不能为空")
    private Long bizItemId;

    @Schema(description = "业务单号", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotEmpty(message = "业务单号不能为空")
    private String bizNo;

}