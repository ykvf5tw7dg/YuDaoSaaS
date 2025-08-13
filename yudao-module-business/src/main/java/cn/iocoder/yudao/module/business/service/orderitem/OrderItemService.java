package cn.iocoder.yudao.module.business.service.orderitem;

import java.util.*;
import jakarta.validation.*;
import cn.iocoder.yudao.module.business.controller.admin.orderitem.vo.*;
import cn.iocoder.yudao.module.business.dal.dataobject.orderitem.OrderItemDO;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.common.pojo.PageParam;

/**
 * 订单条目 Service 接口
 *
 * @author Larry
 */
public interface OrderItemService {

    /**
     * 创建订单条目
     *
     * @param createReqVO 创建信息
     * @return 编号
     */
    Long createOrderItem(@Valid OrderItemSaveReqVO createReqVO);

    /**
     * 更新订单条目
     *
     * @param updateReqVO 更新信息
     */
    void updateOrderItem(@Valid OrderItemSaveReqVO updateReqVO);

    /**
     * 删除订单条目
     *
     * @param id 编号
     */
    void deleteOrderItem(Long id);

    /**
    * 批量删除订单条目
    *
    * @param ids 编号
    */
    void deleteOrderItemListByIds(List<Long> ids);

    /**
     * 获得订单条目
     *
     * @param id 编号
     * @return 订单条目
     */
    OrderItemDO getOrderItem(Long id);

    /**
     * 获得订单条目分页
     *
     * @param pageReqVO 分页查询
     * @return 订单条目分页
     */
    PageResult<OrderItemDO> getOrderItemPage(OrderItemPageReqVO pageReqVO);

    /**
     * 获得订单条目列表
     *
     * @param pageReqVO 分页查询
     * @return 订单条目列表
     */
    List<OrderItemDO> getOrderItemList(OrderItemPageReqVO pageReqVO);

    /**
     * 根据订单ID列表获得订单条目列表
     *
     * @param orderIds 订单ID列表
     * @return 订单条目列表
     */
    List<OrderItemDO> getOrderItemListByOrderIds(List<Long> orderIds);

}