package cn.iocoder.yudao.module.crm.controller.admin.dealorder.vo.dealorder;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Schema(description = "管理后台 - CRM 成交订单归档 Request VO")
@Data
public class CrmDealOrderArchiveReqVO {

    @Schema(description = "订单编号", requiredMode = Schema.RequiredMode.REQUIRED, example = "1024")
    @NotNull(message = "订单编号不能为空")
    private Long id;

    @Schema(description = "是否归档", requiredMode = Schema.RequiredMode.REQUIRED, example = "true")
    @NotNull(message = "归档状态不能为空")
    private Boolean archived;

    @Schema(description = "归档原因", example = "已完成收款，归档")
    private String archiveReason;

}
