package cn.iocoder.yudao.module.haoka.service.ordersynclog;

import org.springframework.stereotype.Service;
import jakarta.annotation.Resource;
import org.springframework.validation.annotation.Validated;
import org.springframework.transaction.annotation.Transactional;

import java.util.*;
import cn.iocoder.yudao.module.haoka.controller.admin.ordersynclog.vo.*;
import cn.iocoder.yudao.module.haoka.dal.dataobject.ordersynclog.OrderSyncLogDO;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.common.pojo.PageParam;
import cn.iocoder.yudao.framework.common.util.object.BeanUtils;

import cn.iocoder.yudao.module.haoka.dal.mysql.ordersynclog.OrderSyncLogMapper;

import static cn.iocoder.yudao.framework.common.exception.util.ServiceExceptionUtil.exception;
import static cn.iocoder.yudao.module.haoka.enums.ErrorCodeConstants.*;

/**
 * 抓单记录 Service 实现类
 *
 * @author 超级管理员
 */
@Service
@Validated
public class OrderSyncLogServiceImpl implements OrderSyncLogService {

    @Resource
    private OrderSyncLogMapper orderSyncLogMapper;

    @Override
    public Long createOrderSyncLog(OrderSyncLogSaveReqVO createReqVO) {
        // 插入
        OrderSyncLogDO orderSyncLog = BeanUtils.toBean(createReqVO, OrderSyncLogDO.class);
        orderSyncLogMapper.insert(orderSyncLog);
        // 返回
        return orderSyncLog.getId();
    }

    @Override
    public void updateOrderSyncLog(OrderSyncLogSaveReqVO updateReqVO) {
        // 校验存在
        validateOrderSyncLogExists(updateReqVO.getId());
        // 更新
        OrderSyncLogDO updateObj = BeanUtils.toBean(updateReqVO, OrderSyncLogDO.class);
        orderSyncLogMapper.updateById(updateObj);
    }

    @Override
    public void deleteOrderSyncLog(Long id) {
        // 校验存在
        validateOrderSyncLogExists(id);
        // 删除
        orderSyncLogMapper.deleteById(id);
    }

    private void validateOrderSyncLogExists(Long id) {
        if (orderSyncLogMapper.selectById(id) == null) {
            throw exception(ORDER_SYNC_LOG_NOT_EXISTS);
        }
    }

    @Override
    public OrderSyncLogDO getOrderSyncLog(Long id) {
        return orderSyncLogMapper.selectById(id);
    }

    @Override
    public PageResult<OrderSyncLogDO> getOrderSyncLogPage(OrderSyncLogPageReqVO pageReqVO) {
        return orderSyncLogMapper.selectPage(pageReqVO);
    }

}