package cn.iocoder.yudao.module.fire.controller.admin.device.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;
import java.util.*;
import java.time.LocalDateTime;
import com.fasterxml.jackson.annotation.JsonFormat;
import cn.idev.excel.annotation.*;
import cn.iocoder.yudao.framework.excel.core.annotations.DictFormat;
import cn.iocoder.yudao.framework.excel.core.convert.DictConvert;
import cn.iocoder.yudao.module.fire.enums.DictTypeConstants;

import static cn.iocoder.yudao.framework.common.util.date.DateUtils.FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND;

@Schema(description = "管理后台 - 消防设备 Response VO")
@Data
@ExcelIgnoreUnannotated
public class DeviceRespVO {

    @Schema(description = "编号", requiredMode = Schema.RequiredMode.REQUIRED, example = "14921")
    @ExcelProperty("编号")
    private Long id;

    @Schema(description = "企业ID", example = "1")
    @ExcelProperty("企业ID")
    private Long enterpriseId;

    @Schema(description = "企业名称", requiredMode = Schema.RequiredMode.REQUIRED, example = "张三")
    @ExcelProperty("企业名称")
    private String enterpriseName;

    @Schema(description = "场所", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("场所")
    private String place;

    @Schema(description = "类型编号")
    @ExcelProperty("类型编号")
    private String typeNo;

    @Schema(description = "设备类型", example = "2")
    @ExcelProperty(value = "设备类型", converter = DictConvert.class)
    @DictFormat(DictTypeConstants.FIRE_DEVICE_TYPE)
    private String deviceType;

    @Schema(description = "设备型号", example = "05006")
    @ExcelProperty("设备型号")
    private String deviceModel;

    @Schema(description = "设备名称", requiredMode = Schema.RequiredMode.REQUIRED, example = "李四")
    @ExcelProperty("设备名称")
    private String deviceName;

    @Schema(description = "设备SN", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("设备SN")
    private String deviceSn;

    @Schema(description = "设备编码", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("设备编码")
    private String deviceCode;

    @Schema(description = "接入协议", example = "MQTT")
    @ExcelProperty("接入协议")
    private String accessProtocol;

    @Schema(description = "网络接入方式", example = "1")
    @ExcelProperty(value = "网络接入方式", converter = DictConvert.class)
    @DictFormat(DictTypeConstants.FIRE_NETWORK_ACCESS_TYPE)
    private String networkAccessType;

    @Schema(description = "设备状态", example = "1")
    @ExcelProperty(value = "设备状态", converter = DictConvert.class)
    @DictFormat(DictTypeConstants.FIRE_DEVICE_STATUS)
    private String deviceStatus;

    @Schema(description = "在线状态", example = "1")
    @ExcelProperty(value = "在线状态", converter = DictConvert.class)
    @DictFormat(DictTypeConstants.FIRE_ONLINE_STATUS)
    private String onlineStatus;

    @Schema(description = "离线短信推送")
    @ExcelProperty("离线短信推送")
    private Boolean offlineSmsPush;

    @Schema(description = "是否检测")
    @ExcelProperty("是否检测")
    private Boolean isDetect;

    @Schema(description = "位置信息", example = "广东省东莞市")
    @ExcelProperty("位置信息")
    private String locationInfo;

    @Schema(description = "经度", example = "113.75")
    @ExcelProperty("经度")
    private String longitude;

    @Schema(description = "纬度", example = "23.02")
    @ExcelProperty("纬度")
    private String latitude;

    @Schema(description = "安装时间")
    @ExcelProperty("安装时间")
    @JsonFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND, timezone = "GMT+8")
    private LocalDateTime installTime;

    @Schema(description = "自定义参数", example = "{}")
    @ExcelProperty("自定义参数")
    private String customParams;

    @Schema(description = "安装人员", example = "王五")
    @ExcelProperty("安装人员")
    private String installer;

    @Schema(description = "设备安装地址", example = "广东省东莞市某街道")
    @ExcelProperty("设备安装地址")
    private String installAddress;

    @Schema(description = "设备安装图片", example = "https://xxx.com/img.png")
    @ExcelProperty("设备安装图片")
    private String installImage;

    @Schema(description = "备注", example = "随便")
    @ExcelProperty("备注")
    private String remark;

    @Schema(description = "设备型号名称", example = "RT-S17-C")
    @ExcelProperty("设备型号名称")
    private String deviceTypeName;

    @Schema(description = "设备型号编码", example = "01003001")
    @ExcelProperty("设备型号编码")
    private String deviceTypeCode;

    @Schema(description = "设备大类名称", example = "智能预警")
    @ExcelProperty("设备大类名称")
    private String devicePTypeName;

    @Schema(description = "创建时间", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("创建时间")
    private LocalDateTime createTime;

}
