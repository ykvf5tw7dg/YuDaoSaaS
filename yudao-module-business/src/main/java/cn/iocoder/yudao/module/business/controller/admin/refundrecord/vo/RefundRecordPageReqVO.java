package cn.iocoder.yudao.module.business.controller.admin.refundrecord.vo;

import cn.iocoder.yudao.framework.common.pojo.PageParam;

import java.time.LocalDateTime;
import java.util.List;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;

@Schema(description = "管理后台 - 退款记录分页 Request VO")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
public class RefundRecordPageReqVO extends PageParam {
    
    @Schema(description = "订单子项id", example = "1")
    private List<Long> orderItems;

    @Schema(description = "退款时间", example = "2021-01-01 00:00:00")
    private LocalDateTime refundTime;
}
