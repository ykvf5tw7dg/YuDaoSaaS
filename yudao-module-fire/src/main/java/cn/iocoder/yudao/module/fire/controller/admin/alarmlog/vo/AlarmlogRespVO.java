package cn.iocoder.yudao.module.fire.controller.admin.alarmlog.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;
import java.util.*;
import org.springframework.format.annotation.DateTimeFormat;
import java.time.LocalDateTime;
import cn.idev.excel.annotation.*;
import cn.iocoder.yudao.framework.excel.core.annotations.DictFormat;
import cn.iocoder.yudao.framework.excel.core.convert.DictConvert;

@Schema(description = "管理后台 - 报警日志 Response VO")
@Data
@ExcelIgnoreUnannotated
public class AlarmlogRespVO {

    @Schema(description = "设备名称冗余")
    @ExcelProperty("设备名称冗余")
    private String deviceName;

    @Schema(description = "场所编码")
    @ExcelProperty("场所编码")
    private String tenantCode;

    @Schema(description = "所属企业ID")
    @ExcelProperty("所属企业ID")
    private Long companyId;

    @Schema(description = "企业名称冗余")
    @ExcelProperty("企业名称冗余")
    private String companyName;

    @Schema(description = "场所名称冗余")
    @ExcelProperty("场所名称冗余")
    private String placeName;

    @Schema(description = "报警类型编码（关联字典fire_alarm_type）")
    @ExcelProperty("报警类型编码（关联字典fire_alarm_type）")
    private String alarmTypeCode;

    @Schema(description = "报警类型名称冗余")
    @ExcelProperty(value = "报警类型名称冗余", converter = DictConvert.class)
    @DictFormat("fire_alarm_type") // TODO 代码优化：建议设置到对应的 DictTypeConstants 枚举类中
    private String alarmTypeName;

    @Schema(description = "1火警 2故障报警 3预警", example = "1")
    @ExcelProperty("1火警 2故障报警 3预警")
    private Integer alarmBigType;

    @Schema(description = "报警详细内容")
    @ExcelProperty("报警详细内容")
    private String alarmContent;

    @Schema(description = "报警发生时间", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("报警发生时间")
    private LocalDateTime alarmTime;

    @Schema(description = "消警状态 0未消警 1已消警，关联字典fire_alarm_status")
    @ExcelProperty(value = "消警状态 0未消警 1已消警，关联字典fire_alarm_status", converter = DictConvert.class)
    @DictFormat("fire_alarm_status") // TODO 代码优化：建议设置到对应的 DictTypeConstants 枚举类中
    private Integer alarmStatus;

    @Schema(description = "处置确认状态 0未确认 1已确认 2核实中 9主机复位，关联fire_alarm_confirm_status")
    @ExcelProperty(value = "处置确认状态 0未确认 1已确认 2核实中 9主机复位，关联fire_alarm_confirm_status", converter = DictConvert.class)
    @DictFormat("fire_alarm_confirm_status") // TODO 代码优化：建议设置到对应的 DictTypeConstants 枚举类中
    private Integer confirmStatus;

    @Schema(description = "处置结果 2误报 4测试等")
    @ExcelProperty("处置结果 2误报 4测试等")
    private Integer confirmResult;

    @Schema(description = "消警/处理完成时间")
    @ExcelProperty("消警/处理完成时间")
    private LocalDateTime handTime;

    @Schema(description = "确认人账号/手机号")
    @ExcelProperty("确认人账号/手机号")
    private String confirmPerson;

    @Schema(description = "报警详细地址")
    @ExcelProperty("报警详细地址")
    private String address;

    @Schema(description = "处理备注")
    @ExcelProperty("处理备注")
    private String remark;

    @Schema(description = "记录生成时间")
    @ExcelProperty("记录生成时间")
    private LocalDateTime createTime;

}