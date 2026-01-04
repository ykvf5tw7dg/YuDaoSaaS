package cn.iocoder.yudao.module.iot.controller.admin.device.vo.message;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Schema(description = "管理后台 - IoT 设备消息拉取 Request VO")
@Data
public class IotDeviceMessagePullReqVO {

    @Schema(description = "设备 ID", requiredMode = Schema.RequiredMode.REQUIRED, example = "1024")
    @NotNull(message = "设备 ID 不能为空")
    private Long deviceId;

    @Schema(description = "拉取数量限制", example = "10")
    @Min(value = 1, message = "拉取数量最小为 1")
    @Max(value = 100, message = "拉取数量最大为 100")
    private Integer limit = 10; // 默认拉取 10 条

}
