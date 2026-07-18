package cn.iocoder.yudao.module.report.controller.admin.goview.vo.scada;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

@Schema(description = "管理后台 - GoView 组态设备 Request VO")
@Data
public class GoViewScadaSaveReqVO {

    @Schema(description = "编号（更新时必填）", example = "1")
    private Long id;

    @Schema(description = "设备名称", requiredMode = Schema.RequiredMode.REQUIRED, example = "温湿度传感器01")
    @jakarta.validation.constraints.NotEmpty(message = "设备名称不能为空")
    private String name;

    @Schema(description = "产品 Key", example = "a1b2c3d4e5")
    private String productKey;

    @Schema(description = "设备名称（IoT 平台注册名称）", example = "sensor_temp_01")
    private String deviceName;

    @Schema(description = "设备密钥", example = "secret123456")
    private String deviceSecret;

    @Schema(description = "认证类型", example = "1")
    private Integer authType;

    @Schema(description = "用户名", example = "admin")
    private String username;

    @Schema(description = "密码", example = "password123")
    private String password;

    @Schema(description = "数据采集间隔（秒）", example = "60")
    private Integer pollInterval;

    @Schema(description = "扩展参数（JSON 格式）", example = "{\"key\":\"value\"}")
    private String params;

    @Schema(description = "设备状态（0-离线 1-在线）", example = "1")
    private Integer deviceStatus;

    @Schema(description = "备注", example = "车间温湿度采集设备")
    private String remark;
}
