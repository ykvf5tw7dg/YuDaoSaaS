package cn.iocoder.yudao.module.haoka.service.orderoperatelog;

import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;
import jakarta.annotation.Resource;
import org.springframework.validation.annotation.Validated;
import org.springframework.transaction.annotation.Transactional;

import java.util.*;
import cn.iocoder.yudao.module.haoka.controller.admin.orderoperatelog.vo.*;
import cn.iocoder.yudao.module.haoka.dal.dataobject.orderoperatelog.OrderOperateLogDO;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.common.pojo.PageParam;
import cn.iocoder.yudao.framework.common.util.object.BeanUtils;

import cn.iocoder.yudao.module.haoka.dal.mysql.orderoperatelog.OrderOperateLogMapper;

import static cn.iocoder.yudao.framework.common.exception.util.ServiceExceptionUtil.exception;
import static cn.iocoder.yudao.module.haoka.enums.ErrorCodeConstants.*;

/**
 * 订单操作日志 Service 实现类
 *
 * @author 超级管理员
 */
@Service
@Validated
public class OrderOperateLogServiceImpl implements OrderOperateLogService {

    @Resource
    private OrderOperateLogMapper orderOperateLogMapper;

    @Async
    @Override
    public Long createOrderOperateLog(OrderOperateLogSaveReqVO createReqVO) {
        // 插入
        OrderOperateLogDO orderOperateLog = BeanUtils.toBean(createReqVO, OrderOperateLogDO.class);
        orderOperateLog.setCreator("1");
        orderOperateLog.setUpdater("1");
        orderOperateLogMapper.insert(orderOperateLog);
        // 返回
        return orderOperateLog.getId();
    }

    @Override
    public void updateOrderOperateLog(OrderOperateLogSaveReqVO updateReqVO) {
        // 校验存在
        validateOrderOperateLogExists(updateReqVO.getId());
        // 更新
        OrderOperateLogDO updateObj = BeanUtils.toBean(updateReqVO, OrderOperateLogDO.class);
        orderOperateLogMapper.updateById(updateObj);
    }

    @Override
    public void deleteOrderOperateLog(Long id) {
        // 校验存在
        validateOrderOperateLogExists(id);
        // 删除
        orderOperateLogMapper.deleteById(id);
    }

    private void validateOrderOperateLogExists(Long id) {
        if (orderOperateLogMapper.selectById(id) == null) {
            throw exception(ORDER_OPERATE_LOG_NOT_EXISTS);
        }
    }

    @Override
    public OrderOperateLogDO getOrderOperateLog(Long id) {
        return orderOperateLogMapper.selectById(id);
    }

    @Override
    public PageResult<OrderOperateLogDO> getOrderOperateLogPage(OrderOperateLogPageReqVO pageReqVO) {
        return orderOperateLogMapper.selectPage(pageReqVO);
    }

}
