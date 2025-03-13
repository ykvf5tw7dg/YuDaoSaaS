package cn.iocoder.yudao.module.haoka.controller.admin.smstask.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;
import java.util.*;
import jakarta.validation.constraints.*;

@Schema(description = "管理后台 - 短信任务新增/修改 Request VO")
@Data
public class SmsTaskSaveReqVO {

    @Schema(description = "ID", requiredMode = Schema.RequiredMode.REQUIRED, example = "11858")
    private Long id;

    @Schema(description = "任务名称", requiredMode = Schema.RequiredMode.REQUIRED, example = "张三")
    @NotEmpty(message = "任务名称不能为空")
    private String name;

    @Schema(description = "订单状态", example = "1")
    private Long orderStatus;

    @Schema(description = "订单来源")
    private String orderSourceList;

    @Schema(description = "商品名称")
    private String orderOnSaleProductList;

    @Schema(description = "是否外呼", example = "1")
    private Integer callStatus;

    @Schema(description = "发送时间段", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotNull(message = "发送时间段不能为空")
    private Integer sendTime;

    @Schema(description = "短信渠道", requiredMode = Schema.RequiredMode.REQUIRED, example = "6730")
    @NotNull(message = "短信渠道不能为空")
    private Long smsChannelId;

    @Schema(description = "短信类型", requiredMode = Schema.RequiredMode.REQUIRED, example = "2")
    @NotNull(message = "短信类型不能为空")
    private Integer smsType;

    @Schema(description = "短信内容", requiredMode = Schema.RequiredMode.REQUIRED, example = "4943")
    @NotNull(message = "短信内容不能为空")
    private String smsTemplateCode;

    @Schema(description = "测试手机")
    private String testPhone;

    @Schema(description = "是否启用", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotNull(message = "是否启用不能为空")
    private Boolean active;

    @Schema(description = "退款状态", example = "1")
    private String refundStatus;

}
