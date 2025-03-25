package cn.iocoder.yudao.module.erp.controller.admin.sale.vo.out;

import cn.iocoder.yudao.module.erp.controller.admin.classannotation.DictdateEnum;
import cn.iocoder.yudao.module.erp.controller.admin.classannotation.QrInEnum;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotNull;
import lombok.Data;
@Schema(description = "管理后台 - ERP 销售出库项二维码根据销售出库单进行新增/修改 Request VO")
@Data
public class ErpSaleOutItemsQrCheckQrReqVo {
    @Schema(description = "产品二维码", requiredMode = Schema.RequiredMode.REQUIRED, example = "CINO-R-1111")
    @NotNull
    @QrInEnum(DictdateEnum.class)
    private String qr;

    @Schema(description = "销售出库单项编号", example = "18696")
    @NotNull
    private Long outItemId;
}
