package cn.iocoder.yudao.module.fire.controller.admin.alarmlog.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;
import java.util.*;
import jakarta.validation.constraints.*;
import org.springframework.format.annotation.DateTimeFormat;
import java.time.LocalDateTime;

@Schema(description = "管理后台 - 报警日志新增/修改 Request VO")
@Data
public class AlarmlogSaveReqVO {

    @Schema(description = "报警日志主键", requiredMode = Schema.RequiredMode.REQUIRED)
    private Long id;

    @Schema(description = "关联设备ID", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotNull(message = "关联设备ID不能为空")
    private Long deviceId;

    @Schema(description = "设备名称冗余")
    private String deviceName;

    @Schema(description = "设备SN冗余")
    private String deviceSn;

    @Schema(description = "设备型号")
    private String deviceTypeName;

    @Schema(description = "场所编码")
    private String tenantCode;

    @Schema(description = "所属企业ID")
    private Long companyId;

    @Schema(description = "企业名称冗余")
    private String companyName;

    @Schema(description = "场所ID")
    private Long placeId;

    @Schema(description = "场所名称冗余")
    private String placeName;

    @Schema(description = "报警类型编码（关联字典fire_alarm_type）")
    private String alarmTypeCode;

    @Schema(description = "报警类型名称冗余")
    private String alarmTypeName;

    @Schema(description = "1火警 2故障报警 3预警", example = "1")
    private Integer alarmBigType;

    @Schema(description = "控制器号")
    private Integer deviceAddr;

    @Schema(description = "回路号")
    private Integer loopAddr;

    @Schema(description = "点位号")
    private Integer pointAddr;

    @Schema(description = "点位二次码")
    private String deviceCode;

    @Schema(description = "报警详细内容")
    private String alarmContent;

    @Schema(description = "报警发生时间", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotNull(message = "报警发生时间不能为空")
    private LocalDateTime alarmTime;

    @Schema(description = "消警状态 0未消警 1已消警，关联字典fire_alarm_status")
    private Integer alarmStatus;

    @Schema(description = "处置确认状态 0未确认 1已确认 2核实中 9主机复位，关联fire_alarm_confirm_status")
    private Integer confirmStatus;

    @Schema(description = "处置结果 2误报 4测试等")
    private Integer confirmResult;

    @Schema(description = "消警/处理完成时间")
    private LocalDateTime handTime;

    @Schema(description = "确认人账号/手机号")
    private String confirmPerson;

    @Schema(description = "报警位置纬度")
    private String latitude;

    @Schema(description = "报警位置经度")
    private String longitude;

    @Schema(description = "报警详细地址")
    private String address;

    @Schema(description = "处理备注")
    private String remark;

}