package cn.iocoder.yudao.module.sale.controller.admin.customer.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;
import jakarta.validation.constraints.*;

@Schema(description = "管理后台 - 集团客户新增/修改 Request VO")
@Data
public class CxyCustomerReqVO {

    @Schema(description = "集团编号", requiredMode = Schema.RequiredMode.REQUIRED, example = "4064")
    private Long id;

    @Schema(description = "集团名称", requiredMode = Schema.RequiredMode.REQUIRED, example = "赵六")
    @NotEmpty(message = "集团名称不能为空")
    private String name;

}
