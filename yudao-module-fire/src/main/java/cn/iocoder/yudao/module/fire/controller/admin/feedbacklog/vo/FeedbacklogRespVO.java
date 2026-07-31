package cn.iocoder.yudao.module.fire.controller.admin.feedbacklog.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;
import java.time.LocalDateTime;
import cn.idev.excel.annotation.*;
import cn.iocoder.yudao.framework.excel.core.annotations.DictFormat;
import cn.iocoder.yudao.framework.excel.core.convert.DictConvert;

@Schema(description = "管理后台 - 反馈日志 Response VO")
@Data
@ExcelIgnoreUnannotated
public class FeedbacklogRespVO {

    @Schema(description = "编号", requiredMode = Schema.RequiredMode.REQUIRED, example = "1024")
    @ExcelProperty("编号")
    private Long id;

    @Schema(description = "设备ID", example = "2047220892460367873")
    @ExcelProperty("设备ID")
    private Long deviceId;

    @Schema(description = "设备名称", example = "农民公寓青鸟")
    @ExcelProperty("设备名称")
    private String deviceName;

    @Schema(description = "设备SN", example = "888C5F194CA7")
    @ExcelProperty("设备SN")
    private String deviceSn;

    @Schema(description = "设备型号名称", example = "北大青鸟")
    @ExcelProperty("设备型号")
    private String deviceTypeName;

    @Schema(description = "企业名称", example = "东莞泰恒-中堂槎窖农民公寓")
    @ExcelProperty("企业名称")
    private String companyName;

    @Schema(description = "场所ID", example = "2026859613132959745")
    @ExcelProperty("场所ID")
    private Long placeId;

    @Schema(description = "场所名称", example = "默认场所")
    @ExcelProperty("场所名称")
    private String placeName;

    @Schema(description = "主机编号", example = "1")
    @ExcelProperty("主机编号")
    private Integer deviceAddr;

    @Schema(description = "回路编号", example = "1")
    @ExcelProperty("回路编号")
    private Integer loopAddr;

    @Schema(description = "探点地址", example = "146")
    @ExcelProperty("探点地址")
    private Integer pointAddr;

    @Schema(description = "控制编号", example = "1")
    @ExcelProperty("控制编号")
    private Integer ctrlNo;

    @Schema(description = "二次码", example = "")
    @ExcelProperty("二次码")
    private String deviceCode;

    @Schema(description = "反馈类型（事件 eventType hex，如 0001/0009/000a 等）", example = "0001")
    @ExcelProperty("反馈类型")
    private String feedbackType;

    @Schema(description = "反馈内容", example = "故障恢复")
    @ExcelProperty("反馈内容")
    private String feedbackContent;

    @Schema(description = "反馈发生时间")
    @ExcelProperty("反馈发生时间")
    private LocalDateTime feedbackTime;

    @Schema(description = "来源 0设备上报 1平台手动", example = "0")
    @ExcelProperty(value = "来源", converter = DictConvert.class)
    @DictFormat("fire_feedback_source") // TODO 代码优化：建议设置到对应的 DictTypeConstants 枚举类中
    private Integer source;

    @Schema(description = "备注")
    @ExcelProperty("备注")
    private String remark;

    @Schema(description = "创建时间", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("创建时间")
    private LocalDateTime createTime;

}
