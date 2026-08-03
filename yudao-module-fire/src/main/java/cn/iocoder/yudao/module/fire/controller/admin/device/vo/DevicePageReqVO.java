package cn.iocoder.yudao.module.fire.controller.admin.device.vo;

import lombok.*;
import java.util.*;
import io.swagger.v3.oas.annotations.media.Schema;
import cn.iocoder.yudao.framework.common.pojo.PageParam;
import org.springframework.format.annotation.DateTimeFormat;
import java.time.LocalDateTime;

import static cn.iocoder.yudao.framework.common.util.date.DateUtils.FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND;

@Schema(description = "管理后台 - 消防设备分页 Request VO")
@Data
public class DevicePageReqVO extends PageParam {

    @Schema(description = "企业ID", example = "1")
    private Long enterpriseId;

    @Schema(description = "企业名称", example = "张三")
    private String enterpriseName;

    @Schema(description = "场所")
    private String place;

    @Schema(description = "类型编号")
    private String typeNo;

    @Schema(description = "设备类型编码（二级分类码）")
    private String deviceTypeCode;

    @Schema(description = "设备类型")
    private String deviceType;

    @Schema(description = "设备型号", example = "05006")
    private String deviceModel;

    @Schema(description = "设备名称", example = "李四")
    private String deviceName;

    @Schema(description = "设备SN")
    private String deviceSn;

    @Schema(description = "设备编码")
    private String deviceCode;

    @Schema(description = "接入协议", example = "MQTT")
    private String accessProtocol;

    @Schema(description = "网络接入方式")
    private String networkAccessType;

    @Schema(description = "设备状态")
    private String deviceStatus;

    @Schema(description = "在线状态")
    private String onlineStatus;

    @Schema(description = "离线短信推送")
    private Boolean offlineSmsPush;

    @Schema(description = "是否检测")
    private Boolean isDetect;

    @Schema(description = "备注")
    private String remark;

    @Schema(description = "创建时间")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private LocalDateTime[] createTime;

}
