package cn.iocoder.yudao.module.iot.controller.admin.device.vo.message;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Schema(description = "管理后台 - IoT 设备消息确认 Request VO")
@Data
public class IotDeviceMessageAckReqVO {

    @Schema(description = "消息 ID（离线消息表的主键 ID）", requiredMode = Schema.RequiredMode.REQUIRED, example = "1024")
    @NotNull(message = "消息 ID 不能为空")
    private Long messageId;

    @Schema(description = "设备 ID", requiredMode = Schema.RequiredMode.REQUIRED, example = "1024")
    @NotNull(message = "设备 ID 不能为空")
    private Long deviceId;

}
