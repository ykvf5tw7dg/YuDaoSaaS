package cn.iocoder.yudao.module.shop.controller.admin.purchase.vo;

import cn.iocoder.yudao.framework.common.pojo.PageParam;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;
import org.springframework.format.annotation.DateTimeFormat;

import java.time.LocalDateTime;

import static cn.iocoder.yudao.framework.common.util.date.DateUtils.FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND;

@Schema(description = "管理后台 - 进货单分页 Request VO")
@Data
@EqualsAndHashCode(callSuper = true)
public class ShopPurchaseOrderPageReqVO extends PageParam {

    @Schema(description = "进货单号，模糊匹配", example = "JH20260608")
    private String no;

    @Schema(description = "供应商关键字，按供应商名称模糊匹配", example = "张三")
    private String supplierKeyword;

    @Schema(description = "供应商编号，精确匹配", example = "1")
    private Long supplierId;

    @Schema(description = "进货单状态：10 未结清，20 已结清，30 已取消", example = "10")
    private Integer status;

    @Schema(description = "进货时间范围")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private LocalDateTime[] purchaseTime;

}
