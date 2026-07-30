package cn.iocoder.yudao.module.fire.controller.admin.firelog.vo;

import cn.idev.excel.annotation.ExcelIgnoreUnannotated;
import cn.idev.excel.annotation.ExcelProperty;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

/**
 * 消防故障日志 Response VO
 *
 * 数据存储在 TDengine。故障按 device_addr + loop_addr + point_addr + ctrl_no 聚合，
 * 聚合后每行代表一个反复上报的故障点位。处理状态由 feedback_log 推导。
 *
 * @author eli
 */
@Schema(description = "管理后台 - 故障日志 Response VO")
@Data
@ExcelIgnoreUnannotated
public class FireFaultLogRespVO {

    // ---- 聚合字段 ----

    @Schema(description = "首次上报时间")
    @ExcelProperty("首次上报时间")
    private Long firstReportTime;

    @Schema(description = "最后上报时间")
    @ExcelProperty("最后上报时间")
    private Long lastReportTime;

    @Schema(description = "上报次数")
    @ExcelProperty("上报次数")
    private Integer reportCount;

    // ---- 详情字段（取最后一条上报记录）----

    @Schema(description = "时间戳")
    private Long ts;

    @Schema(description = "事件ID")
    private String eventId;

    @Schema(description = "事件类型")
    private String eventType;

    @Schema(description = "事件名称")
    @ExcelProperty("事件名称")
    private String eventLabel;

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

    @Schema(description = "控制编号（多线盘/总线盘专属）")
    @ExcelProperty("控制编号")
    private Integer ctrlNo;

    @Schema(description = "故障内容")
    @ExcelProperty("故障内容")
    private String faultContent;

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

    // ---- 推导字段 ----

    @Schema(description = "处理状态：0未处理 1已处理")
    @ExcelProperty("处理状态")
    private Integer derivedHandleStatus;

    @Schema(description = "处理人")
    @ExcelProperty("处理人")
    private String handleOperator;

}
