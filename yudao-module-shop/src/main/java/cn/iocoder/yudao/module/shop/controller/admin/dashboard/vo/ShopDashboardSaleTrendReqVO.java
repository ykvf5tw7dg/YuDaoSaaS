package cn.iocoder.yudao.module.shop.controller.admin.dashboard.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

@Schema(description = "管理后台 - Shop 仪表盘销售趋势 Request VO")
@Data
public class ShopDashboardSaleTrendReqVO {

    @Schema(description = "统计范围：month 月视图，year 年视图", example = "month")
    private String scope;

    @Schema(description = "年份", example = "2026")
    private Integer year;

    @Schema(description = "月份，scope=month 时有效", example = "6")
    private Integer month;

}
