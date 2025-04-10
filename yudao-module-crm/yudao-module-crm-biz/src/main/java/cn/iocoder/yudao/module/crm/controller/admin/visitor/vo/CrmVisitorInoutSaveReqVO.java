package cn.iocoder.yudao.module.crm.controller.admin.visitor.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;
import java.util.*;
import jakarta.validation.constraints.*;

@Schema(description = "管理后台 - CRM 访客出入记录新增/修改 Request VO")
@Data
public class CrmVisitorInoutSaveReqVO {

    @Schema(description = "编号", requiredMode = Schema.RequiredMode.REQUIRED, example = "24896")
    private Long id;

    @Schema(description = "访客码", requiredMode = Schema.RequiredMode.REQUIRED, example = "4272")
    @NotNull(message = "访客码不能为空")
    private Long qrId;

    @Schema(description = "访客", requiredMode = Schema.RequiredMode.REQUIRED, example = "28009")
    @NotNull(message = "访客不能为空")
    private Long visitorId;

    @Schema(description = "门禁", requiredMode = Schema.RequiredMode.REQUIRED, example = "5655")
    @NotNull(message = "门禁不能为空")
    private Long deviceId;

    @Schema(description = "状态", requiredMode = Schema.RequiredMode.REQUIRED, example = "2")
    @NotEmpty(message = "状态不能为空")
    private String status;

}