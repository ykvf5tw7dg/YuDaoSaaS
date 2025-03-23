package cn.iocoder.yudao.module.system.controller.admin.device.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Schema(description = "管理后台 - 系统设备新增/修改 Request VO")
@Data
public class SystemDeviceRegReqVO {

    @Schema(description = "序列号", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotEmpty(message = "序列号不能为空")
    private String sn;

    @Schema(description = "品牌", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotEmpty(message = "品牌不能为空")
    private String brand;

    @Schema(description = "型号", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotEmpty(message = "型号不能为空")
    private String model;


}