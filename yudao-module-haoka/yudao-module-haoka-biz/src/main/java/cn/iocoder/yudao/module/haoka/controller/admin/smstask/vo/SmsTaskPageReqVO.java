package cn.iocoder.yudao.module.haoka.controller.admin.smstask.vo;

import lombok.*;
import java.util.*;
import io.swagger.v3.oas.annotations.media.Schema;
import cn.iocoder.yudao.framework.common.pojo.PageParam;
import org.springframework.format.annotation.DateTimeFormat;
import java.time.LocalDateTime;

import static cn.iocoder.yudao.framework.common.util.date.DateUtils.FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND;

@Schema(description = "管理后台 - 短信任务分页 Request VO")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
public class SmsTaskPageReqVO extends PageParam {

    @Schema(description = "任务名称", example = "张三")
    private String name;

    @Schema(description = "订单状态", example = "1")
    private Long orderStatus;

    @Schema(description = "订单来源")
    private String orderSourceList;

    @Schema(description = "商品名称")
    private String orderOnSaleProductList;

    @Schema(description = "是否外呼", example = "1")
    private Integer callStatus;

    @Schema(description = "发送时间段")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private Integer[] sendTime;

    @Schema(description = "短信渠道", example = "6730")
    private Long smsChannelId;

    @Schema(description = "短信类型", example = "2")
    private Integer smsType;

    @Schema(description = "短信内容", example = "4943")
    private String smsTemplateCode;

    @Schema(description = "测试手机")
    private String testPhone;

}
