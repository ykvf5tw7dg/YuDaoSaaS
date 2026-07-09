package cn.iocoder.yudao.module.fire.controller.admin.iotcard.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;
import java.util.*;
import org.springframework.format.annotation.DateTimeFormat;
import java.time.LocalDateTime;
import cn.idev.excel.annotation.*;
import cn.iocoder.yudao.framework.excel.core.annotations.DictFormat;
import cn.iocoder.yudao.framework.excel.core.convert.DictConvert;

@Schema(description = "管理后台 - 物联网卡 Response VO")
@Data
@ExcelIgnoreUnannotated
public class IotCardRespVO {

    @Schema(description = "编号", requiredMode = Schema.RequiredMode.REQUIRED, example = "21967")
    @ExcelProperty("编号")
    private Long id;

    @Schema(description = "企业名称", example = "赵六")
    @ExcelProperty("企业名称")
    private String enterpriseName;

    @Schema(description = "设备SN")
    @ExcelProperty("设备SN")
    private String deviceSn;

    @Schema(description = "运营商")
    @ExcelProperty(value = "运营商", converter = DictConvert.class)
    @DictFormat("fire_iot_card_operator") // TODO 代码优化：建议设置到对应的 DictTypeConstants 枚举类中
    private String operator;

    @Schema(description = "ICCID", example = "2360")
    @ExcelProperty("ICCID")
    private String iccid;

    @Schema(description = "IMSI")
    @ExcelProperty("IMSI")
    private String imsi;

    @Schema(description = "MSISDN")
    @ExcelProperty("MSISDN")
    private String msisdn;

    @Schema(description = "卡类型", example = "2")
    @ExcelProperty(value = "卡类型", converter = DictConvert.class)
    @DictFormat("fire_iot_card_type") // TODO 代码优化：建议设置到对应的 DictTypeConstants 枚举类中
    private String cardType;

    @Schema(description = "卡状态", example = "2")
    @ExcelProperty(value = "卡状态", converter = DictConvert.class)
    @DictFormat("fire_iot_card_status") // TODO 代码优化：建议设置到对应的 DictTypeConstants 枚举类中
    private String cardStatus;

    @Schema(description = "逾期状态", example = "2")
    @ExcelProperty(value = "逾期状态", converter = DictConvert.class)
    @DictFormat("fire_iot_card_overdue_status") // TODO 代码优化：建议设置到对应的 DictTypeConstants 枚举类中
    private String overdueStatus;

    @Schema(description = "逾期时间")
    @ExcelProperty("逾期时间")
    private LocalDateTime overdueTime;

    @Schema(description = "备注", example = "你说的对")
    @ExcelProperty("备注")
    private String remark;

    @Schema(description = "创建时间", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("创建时间")
    private LocalDateTime createTime;

}