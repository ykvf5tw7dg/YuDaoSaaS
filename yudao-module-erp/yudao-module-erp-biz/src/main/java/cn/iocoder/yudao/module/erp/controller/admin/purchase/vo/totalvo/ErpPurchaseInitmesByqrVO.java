package cn.iocoder.yudao.module.erp.controller.admin.purchase.vo.totalvo;

import cn.iocoder.yudao.module.erp.controller.admin.classannotation.DictdateEnum;
import cn.iocoder.yudao.module.erp.controller.admin.classannotation.QrInEnum;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class ErpPurchaseInitmesByqrVO {
    @Schema(description = "扫描码", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotEmpty(message = "扫描码不能为空")
    @QrInEnum(DictdateEnum.class)//二维码校验规则
    private String qr;

    @Schema(description = "采购单号", requiredMode = Schema.RequiredMode.REQUIRED, example = "12662")
    @NotNull(message = "采购单号不能为空")
    private Long id;
}