package cn.iocoder.yudao.module.shop.controller.admin.dashboard;

import cn.iocoder.yudao.framework.common.pojo.CommonResult;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.module.shop.controller.admin.dashboard.vo.ShopDashboardActiveSaleOrderPageReqVO;
import cn.iocoder.yudao.module.shop.controller.admin.dashboard.vo.ShopDashboardSaleTrendReqVO;
import cn.iocoder.yudao.module.shop.controller.admin.dashboard.vo.ShopDashboardSaleTrendRespVO;
import cn.iocoder.yudao.module.shop.controller.admin.dashboard.vo.ShopDashboardSummaryRespVO;
import cn.iocoder.yudao.module.shop.controller.admin.dashboard.vo.ShopDashboardWarningProductPageReqVO;
import cn.iocoder.yudao.module.shop.controller.admin.dashboard.vo.ShopDashboardWarningProductRespVO;
import cn.iocoder.yudao.module.shop.controller.admin.sale.vo.ShopSaleOrderRespVO;
import cn.iocoder.yudao.module.shop.service.dashboard.ShopDashboardService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.annotation.Resource;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

import static cn.iocoder.yudao.framework.common.pojo.CommonResult.success;

@Tag(name = "管理后台 - Shop 仪表盘")
@RestController
@RequestMapping("/shop/dashboard")
@Validated
public class ShopDashboardController {

    @Resource
    private ShopDashboardService dashboardService;

    @GetMapping("/summary")
    @Operation(summary = "获取仪表盘汇总")
    @PreAuthorize("@ss.hasPermission('shop:dashboard:query')")
    public CommonResult<ShopDashboardSummaryRespVO> getSummary() {
        return success(dashboardService.getSummary());
    }

    @GetMapping("/sale-trend")
    @Operation(summary = "获取销售趋势")
    @PreAuthorize("@ss.hasPermission('shop:dashboard:query')")
    public CommonResult<List<ShopDashboardSaleTrendRespVO>> getSaleTrend(
            @Validated ShopDashboardSaleTrendReqVO reqVO) {
        return success(dashboardService.getSaleTrend(reqVO));
    }

    @GetMapping("/warning-product-page")
    @Operation(summary = "获取库存预警商品分页")
    @PreAuthorize("@ss.hasPermission('shop:dashboard:query')")
    public CommonResult<PageResult<ShopDashboardWarningProductRespVO>> getWarningProductPage(
            @Validated ShopDashboardWarningProductPageReqVO reqVO) {
        return success(dashboardService.getWarningProductPage(reqVO));
    }

    @GetMapping("/active-sale-order-page")
    @Operation(summary = "获取最近一个月出售记录分页")
    @PreAuthorize("@ss.hasPermission('shop:dashboard:query')")
    public CommonResult<PageResult<ShopSaleOrderRespVO>> getActiveSaleOrderPage(
            @Validated ShopDashboardActiveSaleOrderPageReqVO reqVO) {
        return success(dashboardService.getActiveSaleOrderPage(reqVO));
    }

}
