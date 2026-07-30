package cn.iocoder.yudao.module.fire.controller.admin.firelog.vo;

import cn.idev.excel.annotation.ExcelIgnoreUnannotated;
import cn.idev.excel.annotation.ExcelProperty;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

/**
 * 消防反馈日志 Response VO
 *
 * 数据存储在 TDengine，ts 为毫秒时间戳。反馈日志无推导字段，直接输出原始数据。
 *
 * @author eli
 */
@Schema(description = "管理后台 - 反馈日志 Response VO")
@Data
@ExcelIgnoreUnannotated
public class FireFeedbackLogRespVO {

    @Schema(description = "时间戳")
    @ExcelProperty("时间")
    private Long ts;

    @Schema(description = "事件ID")
    private String eventId;

    @Schema(description = "事件类型")
    @ExcelProperty("事件类型")
    private String eventType;

    @Schema(description = "事件名称")
    @ExcelProperty("事件名称")
    private String eventLabel;

    @Schema(description = "事件来源：device / platform")
    @ExcelProperty("事件来源")
    private String eventSource;

    @Schema(description = "操作人：主机 / 登录账号")
    @ExcelProperty("操作人")
    private String operator;

    @Schema(description = "处理结果：真实 / 误报 / 测试")
    @ExcelProperty("处理结果")
    private String handleResult;

    @Schema(description = "设备地址")
    private String deviceAddress;

    @Schema(description = "控制器号")
    @ExcelProperty("控制器号")
    private Integer deviceAddr;

    @Schema(description = "回路号")
    @ExcelProperty("回路号")
    private Integer loopAddr;

    @Schema(description = "点位号")
    @ExcelProperty("点位号")
    private Integer pointAddr;

    @Schema(description = "反馈内容")
    @ExcelProperty("反馈内容")
    private String feedbackContent;

    @Schema(description = "设备名称")
    @ExcelProperty("设备名称")
    private String deviceName;

    @Schema(description = "设备SN")
    private String deviceSn;

    @Schema(description = "设备型号")
    private String deviceTypeName;

    @Schema(description = "企业名称")
    @ExcelProperty("企业名称")
    private String companyName;

    @Schema(description = "场所名称")
    private String placeName;

}
