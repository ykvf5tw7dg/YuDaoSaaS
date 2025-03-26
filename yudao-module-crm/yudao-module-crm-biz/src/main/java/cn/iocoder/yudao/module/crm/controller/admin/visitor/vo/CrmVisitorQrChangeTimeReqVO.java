package cn.iocoder.yudao.module.crm.controller.admin.visitor.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.time.LocalDateTime;

@Schema(description = "管理后台 - CRM 访客码新增/修改 Request VO")
@Data
public class CrmVisitorQrChangeTimeReqVO {

    @Schema(description = "编号", requiredMode = Schema.RequiredMode.REQUIRED, example = "17030")
    @NotNull(message = "编号不能为空")
    private Long id;

    @Schema(description = "过期时间", requiredMode = Schema.RequiredMode.REQUIRED, example = "1")
    @NotNull(message = "过期时间不能为空")
    private LocalDateTime expiredTime;

    @Schema(description = "新过期时间", requiredMode = Schema.RequiredMode.REQUIRED, example = "1")
    @NotNull(message = "新过期时间不能为空")
    private LocalDateTime expiredTimeNew;

}