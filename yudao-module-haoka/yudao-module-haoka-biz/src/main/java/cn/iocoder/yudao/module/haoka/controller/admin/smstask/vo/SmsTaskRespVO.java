package cn.iocoder.yudao.module.haoka.controller.admin.smstask.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;
import java.util.*;
import org.springframework.format.annotation.DateTimeFormat;
import java.time.LocalDateTime;
import com.alibaba.excel.annotation.*;
import cn.iocoder.yudao.framework.excel.core.annotations.DictFormat;
import cn.iocoder.yudao.framework.excel.core.convert.DictConvert;

@Schema(description = "管理后台 - 短信任务 Response VO")
@Data
@ExcelIgnoreUnannotated
public class SmsTaskRespVO {

    @Schema(description = "ID", requiredMode = Schema.RequiredMode.REQUIRED, example = "11858")
    @ExcelProperty("ID")
    private Long id;

    @Schema(description = "任务名称", requiredMode = Schema.RequiredMode.REQUIRED, example = "张三")
    @ExcelProperty("任务名称")
    private String name;

    @Schema(description = "订单状态", example = "1")
    @ExcelProperty(value = "订单状态", converter = DictConvert.class)
    @DictFormat("haoka_order_status") // TODO 代码优化：建议设置到对应的 DictTypeConstants 枚举类中
    private Long orderStatus;

    @Schema(description = "订单来源")
    @ExcelProperty("订单来源")
    private String orderSourceList;

    @Schema(description = "商品名称")
    @ExcelProperty("商品名称")
    private String orderOnSaleProductList;

    @Schema(description = "是否外呼", example = "1")
    @ExcelProperty("是否外呼")
    private Integer callStatus;

    @Schema(description = "发送时间段", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("发送时间段")
    private Integer sendTime;

    @Schema(description = "短信渠道", requiredMode = Schema.RequiredMode.REQUIRED, example = "6730")
    @ExcelProperty("短信渠道")
    private Long smsChannelId;

    @Schema(description = "短信类型", requiredMode = Schema.RequiredMode.REQUIRED, example = "2")
    @ExcelProperty("短信类型")
    private Integer smsType;

    @Schema(description = "短信内容", requiredMode = Schema.RequiredMode.REQUIRED, example = "4943")
    @ExcelProperty("短信内容")
    private String smsTemplateCode;

    @Schema(description = "测试手机")
    @ExcelProperty("测试手机")
    private String testPhone;

    @Schema(description = "创建时间", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("创建时间")
    private LocalDateTime createTime;

    @Schema(description = "是否启用", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty(value = "是否启用", converter = DictConvert.class)
    @DictFormat("infra_boolean_string") // TODO 代码优化：建议设置到对应的 DictTypeConstants 枚举类中
    private Boolean active;

    @Schema(description = "退款状态", example = "1")
    @ExcelProperty(value = "退款状态", converter = DictConvert.class)
    @DictFormat("haoka_order_refund_status") // TODO 代码优化：建议设置到对应的 DictTypeConstants 枚举类中
    private String refundStatus;

}
