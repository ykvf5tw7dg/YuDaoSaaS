package cn.iocoder.yudao.module.shop.service.purchase;

import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.module.shop.controller.admin.purchase.vo.*;
import cn.iocoder.yudao.module.shop.dal.dataobject.purchase.ShopPurchaseOrderDO;
import cn.iocoder.yudao.module.shop.dal.dataobject.purchase.ShopPurchaseOrderItemDO;
import cn.iocoder.yudao.module.shop.dal.dataobject.purchase.ShopPurchasePaymentRecordDO;

import java.util.List;

/**
 * 进货记录 Service 接口。
 */
public interface ShopPurchaseOrderService {

    /**
     * 创建进货单。
     *
     * @param createReqVO 进货单创建参数
     * @return 进货单编号
     */
    Long createPurchaseOrder(ShopPurchaseOrderCreateReqVO createReqVO);

    /**
     * 取消进货单。
     *
     * @param cancelReqVO 进货单取消参数
     */
    void cancelPurchaseOrder(ShopPurchaseOrderCancelReqVO cancelReqVO);

    /**
     * 创建进货还款记录。
     *
     * @param createReqVO 进货还款创建参数
     * @return 进货还款记录编号
     */
    Long createPurchasePayment(ShopPurchasePaymentCreateReqVO createReqVO);

    /**
     * 修改进货还款记录。
     *
     * @param updateReqVO 进货还款修改参数
     */
    void updatePurchasePayment(ShopPurchasePaymentUpdateReqVO updateReqVO);

    /**
     * 删除进货还款记录。
     *
     * @param id 还款记录编号
     */
    void deletePurchasePayment(Long id);

    /**
     * 获取进货单分页。
     *
     * @param pageReqVO 进货单分页查询参数
     * @return 进货单分页
     */
    PageResult<ShopPurchaseOrderDO> getPurchaseOrderPage(ShopPurchaseOrderPageReqVO pageReqVO);

    /**
     * 获取进货单。
     *
     * @param id 进货单编号
     * @return 进货单
     */
    ShopPurchaseOrderDO getPurchaseOrder(Long id);

    /**
     * 获取进货明细。
     *
     * @param orderId 进货单编号
     * @return 进货明细
     */
    List<ShopPurchaseOrderItemDO> getPurchaseOrderItemList(Long orderId);

    /**
     * 获取进货还款分页。
     *
     * @param pageReqVO 进货还款分页查询参数
     * @return 进货还款分页
     */
    PageResult<ShopPurchasePaymentRecordDO> getPurchasePaymentPage(ShopPurchasePaymentPageReqVO pageReqVO);

}
