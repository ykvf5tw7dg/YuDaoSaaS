package cn.iocoder.yudao.module.haoka.service.ordersynclog;

import java.util.*;
import jakarta.validation.*;
import cn.iocoder.yudao.module.haoka.controller.admin.ordersynclog.vo.*;
import cn.iocoder.yudao.module.haoka.dal.dataobject.ordersynclog.OrderSyncLogDO;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.common.pojo.PageParam;

/**
 * 抓单记录 Service 接口
 *
 * @author 超级管理员
 */
public interface OrderSyncLogService {

    /**
     * 创建抓单记录
     *
     * @param createReqVO 创建信息
     * @return 编号
     */
    Long createOrderSyncLog(@Valid OrderSyncLogSaveReqVO createReqVO);

    /**
     * 更新抓单记录
     *
     * @param updateReqVO 更新信息
     */
    void updateOrderSyncLog(@Valid OrderSyncLogSaveReqVO updateReqVO);

    /**
     * 删除抓单记录
     *
     * @param id 编号
     */
    void deleteOrderSyncLog(Long id);

    /**
     * 获得抓单记录
     *
     * @param id 编号
     * @return 抓单记录
     */
    OrderSyncLogDO getOrderSyncLog(Long id);

    /**
     * 获得抓单记录分页
     *
     * @param pageReqVO 分页查询
     * @return 抓单记录分页
     */
    PageResult<OrderSyncLogDO> getOrderSyncLogPage(OrderSyncLogPageReqVO pageReqVO);

}