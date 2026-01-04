package cn.iocoder.yudao.module.iot.controller.admin.config.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

@Schema(description = "管理后台 - IoT OTA 配置 Response VO")
@Data
public class IotOtaConfigRespVO {

    @Schema(description = "是否允许离线推送", requiredMode = Schema.RequiredMode.REQUIRED, example = "true")
    private Boolean allowOfflinePush;

}
