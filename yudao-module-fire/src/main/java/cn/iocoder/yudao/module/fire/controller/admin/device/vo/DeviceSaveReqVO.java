package cn.iocoder.yudao.module.fire.controller.admin.device.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;
import java.util.*;
import jakarta.validation.constraints.*;

@Schema(description = "管理后台 - 消防设备新增/修改 Request VO")
@Data
public class DeviceSaveReqVO {

    @Schema(description = "编号", requiredMode = Schema.RequiredMode.REQUIRED, example = "14921")
    private Long id;

    @Schema(description = "企业名称", requiredMode = Schema.RequiredMode.REQUIRED, example = "张三")
    @NotEmpty(message = "企业名称不能为空")
    private String enterpriseName;

    @Schema(description = "场所", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotEmpty(message = "场所不能为空")
    private String place;

    @Schema(description = "类型编号", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotEmpty(message = "类型编号不能为空")
    private String typeNo;

    @Schema(description = "设备类型", requiredMode = Schema.RequiredMode.REQUIRED, example = "2")
    @NotEmpty(message = "设备类型不能为空")
    private String deviceType;

    @Schema(description = "设备名称", requiredMode = Schema.RequiredMode.REQUIRED, example = "李四")
    @NotEmpty(message = "设备名称不能为空")
    private String deviceName;

    @Schema(description = "设备SN", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotEmpty(message = "设备SN不能为空")
    private String deviceSn;

    @Schema(description = "设备编码", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotEmpty(message = "设备编码不能为空")
    private String deviceCode;

    @Schema(description = "网络接入方式", requiredMode = Schema.RequiredMode.REQUIRED, example = "1")
    @NotEmpty(message = "网络接入方式不能为空")
    private String networkAccessType;

    @Schema(description = "设备状态", requiredMode = Schema.RequiredMode.REQUIRED, example = "2")
    @NotEmpty(message = "设备状态不能为空")
    private String deviceStatus;

    @Schema(description = "在线状态", requiredMode = Schema.RequiredMode.REQUIRED, example = "1")
    @NotEmpty(message = "在线状态不能为空")
    private String onlineStatus;

    @Schema(description = "离线短信推送", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotNull(message = "离线短信推送不能为空")
    private Boolean offlineSmsPush;

    @Schema(description = "是否检测", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotNull(message = "是否检测不能为空")
    private Boolean isDetect;

    @Schema(description = "备注", example = "随便")
    private String remark;

}