package cn.iocoder.yudao.module.fire.controller.admin.device.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;
import java.util.*;
import java.time.LocalDateTime;
import jakarta.validation.constraints.*;
import org.springframework.format.annotation.DateTimeFormat;
import static cn.iocoder.yudao.framework.common.util.date.DateUtils.FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND;

@Schema(description = "管理后台 - 消防设备新增/修改 Request VO")
@Data
public class DeviceSaveReqVO {

    @Schema(description = "编号", example = "14921")
    private Long id;

    @Schema(description = "企业ID", requiredMode = Schema.RequiredMode.REQUIRED, example = "1")
    @NotNull(message = "企业ID不能为空")
    private Long enterpriseId;

    @Schema(description = "企业名称", example = "张三")
    private String enterpriseName;

    @Schema(description = "场所", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotEmpty(message = "场所不能为空")
    private String place;

    @Schema(description = "类型编号", example = "05006")
    private String typeNo;

    @Schema(description = "设备类型", example = "2")
    private String deviceType;

    @Schema(description = "设备型号", requiredMode = Schema.RequiredMode.REQUIRED, example = "05006")
    @NotEmpty(message = "设备型号不能为空")
    private String deviceModel;

    @Schema(description = "设备名称", requiredMode = Schema.RequiredMode.REQUIRED, example = "李四")
    @NotEmpty(message = "设备名称不能为空")
    private String deviceName;

    @Schema(description = "设备SN", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotEmpty(message = "设备SN不能为空")
    private String deviceSn;

    @Schema(description = "设备编码", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotEmpty(message = "设备编码不能为空")
    private String deviceCode;

    @Schema(description = "接入协议", requiredMode = Schema.RequiredMode.REQUIRED, example = "MQTT")
    @NotEmpty(message = "接入协议不能为空")
    private String accessProtocol;

    @Schema(description = "网络接入方式", example = "1")
    private String networkAccessType;

    @Schema(description = "设备状态", example = "1")
    private String deviceStatus;

    @Schema(description = "在线状态", example = "1")
    private String onlineStatus;

    @Schema(description = "离线短信推送")
    private Boolean offlineSmsPush;

    @Schema(description = "是否检测")
    private Boolean isDetect;

    @Schema(description = "位置信息", example = "广东省东莞市")
    private String locationInfo;

    @Schema(description = "经度", example = "113.75")
    private String longitude;

    @Schema(description = "纬度", example = "23.02")
    private String latitude;

    @Schema(description = "安装时间", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotNull(message = "安装时间不能为空")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private LocalDateTime installTime;

    @Schema(description = "自定义参数", example = "{}")
    private String customParams;

    @Schema(description = "安装人员", example = "王五")
    private String installer;

    @Schema(description = "设备安装地址", example = "广东省东莞市某街道")
    private String installAddress;

    @Schema(description = "设备安装图片", example = "https://xxx.com/img.png")
    private String installImage;

    @Schema(description = "备注", example = "随便")
    private String remark;

    @Schema(description = "设备型号名称", example = "RT-S17-C")
    private String deviceTypeName;

    @Schema(description = "设备型号编码", example = "01003001")
    private String deviceTypeCode;

    @Schema(description = "设备大类名称", example = "智能预警")
    private String devicePTypeName;

}
