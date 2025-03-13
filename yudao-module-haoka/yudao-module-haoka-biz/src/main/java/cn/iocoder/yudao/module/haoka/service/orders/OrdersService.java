package cn.iocoder.yudao.module.haoka.service.orders;

import java.util.*;

import com.baomidou.mybatisplus.extension.service.IService;
import jakarta.validation.*;
import cn.iocoder.yudao.module.haoka.controller.admin.orders.vo.*;
import cn.iocoder.yudao.module.haoka.dal.dataobject.orders.OrdersDO;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.common.pojo.PageParam;

/**
 * 订单 Service 接口
 *
 * @author xiongxiong
 */
public interface OrdersService extends IService<OrdersDO> {

    /**
     * 创建订单
     *
     * @param createReqVO 创建信息
     * @return 编号
     */
    Long createOrders(@Valid OrdersSaveReqVO createReqVO);

    /**
     * 更新订单
     *
     * @param updateReqVO 更新信息
     */
    void updateOrders(@Valid OrdersSaveReqVO updateReqVO);

    /**
     * 删除订单
     *
     * @param id 编号
     */
    void deleteOrders(Long id);

    /**
     * 获得订单
     *
     * @param id 编号
     * @return 订单
     */
    OrdersDO getOrders(Long id);

    /**
     * 获得订单分页
     *
     * @param pageReqVO 分页查询
     * @return 订单分页
     */
    PageResult<OrdersDO> getOrdersPage(OrdersPageReqVO pageReqVO);

    /**
     * @param orderId                         订单ID
     * @param upstreamOrderStatus             上游订单状态（-430 生产异常 -460 提交异常 0 开卡中470  待发货500 已发货550 已激活700）
     * @param upstreamOrderStatusDescOrReason 状态描述或者原因
     */
    void changeUpstreamOrderStatus(Long orderId, Integer upstreamOrderStatus,
                                   String upstreamOrderStatusDescOrReason, UpstreamOrderStatusInfo upstreamOrderStatusInfo);

    void auditOrdersAsync(OrdersSaveReqVO updateReqVO);

    void auditOrders(OrdersSaveReqVO updateReqVO);

    /**
     * 重新提交订单
     *
     * @param orderId orderId
     * @return orderId
     */
    Long reCreateOrder(Long orderId);

    /**
     * 提交订单
     *
     * @param updateReqVO
     */
    void submitOrders(OrdersSaveReqVO updateReqVO);

    /**
     * 强制修改订单提交状态
     *
     * @param updateReqVO
     */
    void submitUpStreamStatus(OrdersSaveReqVO updateReqVO);

    void changeStatus(OrdersSaveReqVO updateReqVO);

    /**
     * 异步执行
     *
     * @param ordersDO
     */
    void asyncSubmitAuditOrders(OrdersDO ordersDO);

    /**
     * 异步执行
     *
     * @param ordersDO
     */
    void asyncAuditOrders(OrdersDO ordersDO);

    /**
     * 异步执行
     *
     * @param oldOrderDo
     * @param updateObj
     */
    void syncDouDian(OrdersDO oldOrderDo, OrdersDO updateObj);
}
