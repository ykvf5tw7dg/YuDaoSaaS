package cn.iocoder.yudao.module.business.service.order;

import java.util.*;
import jakarta.validation.*;
import cn.iocoder.yudao.module.business.controller.admin.order.vo.*;
import cn.iocoder.yudao.module.business.dal.dataobject.order.OrderDO;
import cn.iocoder.yudao.framework.common.pojo.PageResult;

/**
 * 订单 Service 接口
 *
 * @author Larry
 */
public interface OrderService {

    /**
     * 创建订单
     *
     * @param createReqVO 创建信息
     * @return 编号
     */
    Long createOrder(@Valid OrderSaveReqVO createReqVO);

    /**
     * 更新订单
     *
     * @param updateReqVO 更新信息
     */
    void updateOrder(@Valid OrderSaveReqVO updateReqVO);

    /**
     * 删除订单
     *
     * @param id 编号
     */
    void deleteOrder(Long id);

    /**
    * 批量删除订单
    *
    * @param ids 编号
    */
    void deleteOrderListByIds(List<Long> ids);

    /**
     * 获得订单
     *
     * @param id 编号
     * @return 订单
     */
    OrderDO getOrder(Long id);

    /**
     * 获得订单分页
     *
     * @param pageReqVO 分页查询
     * @return 订单分页
     */
    PageResult<OrderDO> getOrderPage(OrderPageReqVO pageReqVO);


    /**
     * 获得订单统计
     *
     * @param pageReqVO 分页查询
     * @return 订单统计
     */
    OrderSumRespVO getOrderSum(OrderPageReqVO pageReqVO);

    /**
     * 同步订单列表
     *
     * @param syncReqVOList 同步信息
     */
    void syncOrderList(List<OrderSyncReqVO> syncReqVOList);


    /**
     * 根据tid获取发货时间
     *
     * @param tid tid
     * @return 发货时间
     */
    String getShipTimeByTid(String tid);

    /**
     * 获得提货单
     *
     * @param param 参数
     * @return 提货单
     */
    List<OrderBillOfLadingRespVO> getBillOfLading(OrderPageReqVO pageReqVO);

}