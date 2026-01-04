package cn.iocoder.yudao.module.iot.controller.admin.config.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Schema(description = "管理后台 - IoT OTA 配置更新 Request VO")
@Data
public class IotOtaConfigSaveReqVO {

    @Schema(description = "是否允许离线推送", requiredMode = Schema.RequiredMode.REQUIRED, example = "true")
    @NotNull(message = "是否允许离线推送不能为空")
    private Boolean allowOfflinePush;

}
