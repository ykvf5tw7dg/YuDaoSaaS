package cn.iocoder.yudao.module.haoka.service.orderoperatelog;

import java.util.*;
import jakarta.validation.*;
import cn.iocoder.yudao.module.haoka.controller.admin.orderoperatelog.vo.*;
import cn.iocoder.yudao.module.haoka.dal.dataobject.orderoperatelog.OrderOperateLogDO;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.common.pojo.PageParam;
import org.springframework.scheduling.annotation.Async;

/**
 * 订单操作日志 Service 接口
 *
 * @author 超级管理员
 */
public interface OrderOperateLogService {

    /**
     * 创建订单操作日志
     *
     * @param createReqVO 创建信息
     * @return 编号
     */
    @Async
    Long createOrderOperateLog(@Valid OrderOperateLogSaveReqVO createReqVO);

    /**
     * 更新订单操作日志
     *
     * @param updateReqVO 更新信息
     */
    void updateOrderOperateLog(@Valid OrderOperateLogSaveReqVO updateReqVO);

    /**
     * 删除订单操作日志
     *
     * @param id 编号
     */
    void deleteOrderOperateLog(Long id);

    /**
     * 获得订单操作日志
     *
     * @param id 编号
     * @return 订单操作日志
     */
    OrderOperateLogDO getOrderOperateLog(Long id);

    /**
     * 获得订单操作日志分页
     *
     * @param pageReqVO 分页查询
     * @return 订单操作日志分页
     */
    PageResult<OrderOperateLogDO> getOrderOperateLogPage(OrderOperateLogPageReqVO pageReqVO);

}
