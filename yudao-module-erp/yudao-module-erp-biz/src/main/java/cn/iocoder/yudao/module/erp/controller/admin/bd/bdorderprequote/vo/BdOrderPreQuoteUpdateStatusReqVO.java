package cn.iocoder.yudao.module.erp.controller.admin.bd.bdorderprequote.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Schema(description = "管理后台 - erp商务预报价加急中标 Request VO")
@Data
public class BdOrderPreQuoteUpdateStatusReqVO {

    @Schema(description = "报价单ID", requiredMode = Schema.RequiredMode.REQUIRED, example = "28801")
    @NotBlank(message = "报价单号不能为空")
    private String orderId;

    @Schema(description = "状态", example = "16257")
    @NotNull(message = "状态不能为空")
    private Long orderStatusId;

    @Schema(description = "取消原因", example = "16257")
    private String cancelRemark;
}