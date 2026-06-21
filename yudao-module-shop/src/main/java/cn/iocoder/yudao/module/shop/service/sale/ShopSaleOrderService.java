package cn.iocoder.yudao.module.shop.service.sale;

import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.module.shop.controller.admin.sale.vo.ShopSaleOrderCancelReqVO;
import cn.iocoder.yudao.module.shop.controller.admin.sale.vo.ShopSaleOrderCreateReqVO;
import cn.iocoder.yudao.module.shop.controller.admin.sale.vo.ShopSaleOrderPageReqVO;
import cn.iocoder.yudao.module.shop.dal.dataobject.sale.ShopSaleOrderDO;
import cn.iocoder.yudao.module.shop.dal.dataobject.sale.ShopSaleOrderItemDO;

import java.util.List;

/**
 * 出售订单 Service 接口。
 */
public interface ShopSaleOrderService {

    /**
     * 创建出售订单。
     *
     * @param createReqVO 出售订单创建参数
     * @return 出售订单编号
     */
    Long createSaleOrder(ShopSaleOrderCreateReqVO createReqVO);

    /**
     * 取消出售订单。
     *
     * @param cancelReqVO 出售订单取消参数
     */
    void cancelSaleOrder(ShopSaleOrderCancelReqVO cancelReqVO);

    /**
     * 获取出售订单分页。
     *
     * @param pageReqVO 出售订单分页查询参数
     * @return 出售订单分页
     */
    PageResult<ShopSaleOrderDO> getSaleOrderPage(ShopSaleOrderPageReqVO pageReqVO);

    /**
     * 获取出售订单。
     *
     * @param id 出售订单编号
     * @return 出售订单
     */
    ShopSaleOrderDO getSaleOrder(Long id);

    /**
     * 获取出售订单明细。
     *
     * @param orderId 出售订单编号
     * @return 出售订单明细列表
     */
    List<ShopSaleOrderItemDO> getSaleOrderItemList(Long orderId);

}
