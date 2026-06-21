package cn.iocoder.yudao.module.shop.service.dashboard;

import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.module.shop.controller.admin.dashboard.vo.ShopDashboardActiveSaleOrderPageReqVO;
import cn.iocoder.yudao.module.shop.controller.admin.dashboard.vo.ShopDashboardSaleTrendReqVO;
import cn.iocoder.yudao.module.shop.controller.admin.dashboard.vo.ShopDashboardSaleTrendRespVO;
import cn.iocoder.yudao.module.shop.controller.admin.dashboard.vo.ShopDashboardSummaryRespVO;
import cn.iocoder.yudao.module.shop.controller.admin.dashboard.vo.ShopDashboardWarningProductPageReqVO;
import cn.iocoder.yudao.module.shop.controller.admin.dashboard.vo.ShopDashboardWarningProductRespVO;
import cn.iocoder.yudao.module.shop.controller.admin.sale.vo.ShopSaleOrderRespVO;

import java.util.List;

/**
 * Shop 仪表盘 Service 接口。
 */
public interface ShopDashboardService {

    /**
     * 获取仪表盘汇总数据。
     *
     * @return 汇总数据
     */
    ShopDashboardSummaryRespVO getSummary();

    /**
     * 获取销售趋势。
     *
     * @return 销售趋势
     */
    List<ShopDashboardSaleTrendRespVO> getSaleTrend(ShopDashboardSaleTrendReqVO reqVO);

    /**
     * 分页获取库存预警商品。
     *
     * @param reqVO 分页查询条件
     * @return 库存预警商品分页
     */
    PageResult<ShopDashboardWarningProductRespVO> getWarningProductPage(ShopDashboardWarningProductPageReqVO reqVO);

    /**
     * 分页获取最近一个月出售记录。
     *
     * @param reqVO 分页查询条件
     * @return 出售记录分页
     */
    PageResult<ShopSaleOrderRespVO> getActiveSaleOrderPage(ShopDashboardActiveSaleOrderPageReqVO reqVO);

}
