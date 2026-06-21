package cn.iocoder.yudao.module.shop.controller.admin.sale.vo;

import cn.iocoder.yudao.framework.common.pojo.PageParam;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;
import org.springframework.format.annotation.DateTimeFormat;

import java.time.LocalDateTime;

import static cn.iocoder.yudao.framework.common.util.date.DateUtils.FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND;

@Schema(description = "管理后台 - 出售订单分页 Request VO")
@Data
@EqualsAndHashCode(callSuper = true)
public class ShopSaleOrderPageReqVO extends PageParam {

    @Schema(description = "订单号，模糊匹配", example = "XS20260608")
    private String no;

    @Schema(description = "会员关键字，按姓名或手机号模糊匹配", example = "张三")
    private String memberKeyword;

    @Schema(description = "订单状态：10 正常，20 已取消", example = "10")
    private Integer status;

    @Schema(description = "下单时间范围")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private LocalDateTime[] orderTime;

}
