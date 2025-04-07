package cn.iocoder.yudao.module.erp.controller.admin.bd.bdorderprequote.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;
import java.util.*;
import org.springframework.format.annotation.DateTimeFormat;
import java.time.LocalDateTime;
import com.alibaba.excel.annotation.*;
import cn.iocoder.yudao.framework.excel.core.annotations.DictFormat;
import cn.iocoder.yudao.framework.excel.core.convert.DictConvert;

@Schema(description = "管理后台 - erp商务预报价 Response VO")
@Data
@ExcelIgnoreUnannotated
public class BdOrderPreQuoteRespVO {

    @Schema(description = "报价单ID", requiredMode = Schema.RequiredMode.REQUIRED, example = "28801")
    @ExcelProperty("报价单ID")
    private String orderId;

    @Schema(description = "供应商id", example = "5584")
    @ExcelProperty("供应商id")
    private Long supplierId;

    @Schema(description = "工单状态", example = "16257")
    @ExcelProperty(value = "工单状态", converter = DictConvert.class)
    @DictFormat("erp_order_pre_status") // TODO 代码优化：建议设置到对应的 DictTypeConstants 枚举类中
    private Long orderStatusId;

    @Schema(description = "分配时间")
    @ExcelProperty("分配时间")
    private LocalDateTime fpTime;

    @Schema(description = "接单时间")
    @ExcelProperty("接单时间")
    private LocalDateTime pickOrderTime;

    @Schema(description = "开始报价时间")
    @ExcelProperty("开始报价时间")
    private LocalDateTime startPriceTime;

    @Schema(description = "最晚报价时间")
    @ExcelProperty("最晚报价时间")
    private LocalDateTime needEndTime;

    @Schema(description = "结束报价时间")
    @ExcelProperty("结束报价时间")
    private LocalDateTime endPriceTime;

    @Schema(description = "关单时间")
    @ExcelProperty("关单时间")
    private LocalDateTime closeOrderTime;

    @Schema(description = "取消工单原因", example = "你猜")
    @ExcelProperty("取消工单原因")
    private String cancelRemark;

    @Schema(description = "报价者备注", example = "你猜")
    @ExcelProperty("报价者备注")
    private String priceUserRemark;

    @Schema(description = "派单者id", example = "13052")
    @ExcelProperty("派单者id")
    private Long dispUserId;

    @Schema(description = "接单者id", example = "19929")
    @ExcelProperty("接单者id")
    private Long pickUserId;

    @Schema(description = "报价者id", example = "15098")
    @ExcelProperty("报价者id")
    private Long priceUserId;

    @Schema(description = "地址")
    @ExcelProperty("地址")
    private String address;

    @Schema(description = "加急")
    @ExcelProperty("加急")
    private Boolean expedited;

    @Schema(description = "中标状态", example = "true")
    @ExcelProperty("中标状态")
    private Boolean ifWin;

    @Schema(description = "创建时间", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("创建时间")
    private LocalDateTime createTime;

    @Schema(description = "流程实例id")
    @ExcelProperty("流程实例id")
    private String processInstanceId;

    //补充字段
    @Schema(description = "供应商名称", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("供应商名称")
    private String supplierName;

}