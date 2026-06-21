package cn.iocoder.yudao.module.shop.controller.admin.dashboard.vo;

import cn.iocoder.yudao.framework.common.pojo.PageParam;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;

@Schema(description = "管理后台 - Shop 仪表盘近一月出售记录分页 Request VO")
@Data
@EqualsAndHashCode(callSuper = true)
public class ShopDashboardActiveSaleOrderPageReqVO extends PageParam {

    @Schema(description = "订单号，模糊匹配", example = "20260608")
    private String no;

    @Schema(description = "会员关键字，按姓名或手机号模糊匹配", example = "张三")
    private String memberKeyword;

    @Schema(description = "统计范围：month 月视图，year 年视图", example = "month")
    private String scope;

    @Schema(description = "年份", example = "2026")
    private Integer year;

    @Schema(description = "月份，scope=month 时有效", example = "6")
    private Integer month;

}
