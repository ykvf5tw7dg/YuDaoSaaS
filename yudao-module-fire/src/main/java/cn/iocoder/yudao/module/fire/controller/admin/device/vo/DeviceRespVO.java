package cn.iocoder.yudao.module.fire.controller.admin.device.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;
import java.util.*;
import org.springframework.format.annotation.DateTimeFormat;
import java.time.LocalDateTime;
import cn.idev.excel.annotation.*;

@Schema(description = "管理后台 - 消防设备 Response VO")
@Data
@ExcelIgnoreUnannotated
public class DeviceRespVO {

    @Schema(description = "编号", requiredMode = Schema.RequiredMode.REQUIRED, example = "14921")
    @ExcelProperty("编号")
    private Long id;

    @Schema(description = "企业名称", requiredMode = Schema.RequiredMode.REQUIRED, example = "张三")
    @ExcelProperty("企业名称")
    private String enterpriseName;

    @Schema(description = "场所", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("场所")
    private String place;

    @Schema(description = "类型编号", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("类型编号")
    private String typeNo;

    @Schema(description = "设备类型", requiredMode = Schema.RequiredMode.REQUIRED, example = "2")
    @ExcelProperty("设备类型")
    private String deviceType;

    @Schema(description = "设备名称", requiredMode = Schema.RequiredMode.REQUIRED, example = "李四")
    @ExcelProperty("设备名称")
    private String deviceName;

    @Schema(description = "设备SN", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("设备SN")
    private String deviceSn;

    @Schema(description = "设备编码", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("设备编码")
    private String deviceCode;

    @Schema(description = "网络接入方式", requiredMode = Schema.RequiredMode.REQUIRED, example = "1")
    @ExcelProperty("网络接入方式")
    private String networkAccessType;

    @Schema(description = "设备状态", requiredMode = Schema.RequiredMode.REQUIRED, example = "2")
    @ExcelProperty("设备状态")
    private String deviceStatus;

    @Schema(description = "在线状态", requiredMode = Schema.RequiredMode.REQUIRED, example = "1")
    @ExcelProperty("在线状态")
    private String onlineStatus;

    @Schema(description = "离线短信推送", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("离线短信推送")
    private Boolean offlineSmsPush;

    @Schema(description = "是否检测", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("是否检测")
    private Boolean isDetect;

    @Schema(description = "备注", example = "随便")
    @ExcelProperty("备注")
    private String remark;

    @Schema(description = "创建时间", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("创建时间")
    private LocalDateTime createTime;

}