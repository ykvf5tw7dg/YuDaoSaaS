package cn.iocoder.yudao.module.crm.controller.admin.visitor.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;
import jakarta.validation.constraints.*;

import java.time.LocalDateTime;
import java.util.List;

@Schema(description = "管理后台 - CRM 访客码授权新增/修改 Request VO")
@Data
public class CrmVisitorQrDeviceMapSaveReqVO {

    @Schema(description = "编号", requiredMode = Schema.RequiredMode.REQUIRED, example = "13089")
    private Long id;

    @Schema(description = "访客码", requiredMode = Schema.RequiredMode.REQUIRED, example = "20284")
    @NotNull(message = "访客码不能为空")
    private Long qrId;

    @Schema(description = "设备", requiredMode = Schema.RequiredMode.REQUIRED, example = "1337")
    @NotNull(message = "设备不能为空")
    private Long deviceId;

    @Schema(description = "过期时间", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotNull(message = "过期时间不能为空")
    private LocalDateTime expiredTime;

    @Schema(description = "状态", requiredMode = Schema.RequiredMode.REQUIRED, example = "1")
    @NotNull(message = "状态不能为空")
    private Integer status;

    @Schema(description = "设备", requiredMode = Schema.RequiredMode.REQUIRED, example = "1337")
    @NotNull(message = "设备列表不能为空")
    private List<Long> deviceIds;

}