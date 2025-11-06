package cn.iocoder.yudao.module.business.service.orderitem;

import cn.hutool.core.collection.CollUtil;
import org.springframework.stereotype.Service;
import jakarta.annotation.Resource;
import org.springframework.validation.annotation.Validated;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;


import java.util.*;
import cn.iocoder.yudao.module.business.controller.admin.orderitem.vo.*;
import cn.iocoder.yudao.module.business.dal.dataobject.orderitem.OrderItemDO;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.common.util.object.BeanUtils;

import cn.iocoder.yudao.module.business.dal.mysql.orderitem.OrderItemMapper;

import static cn.iocoder.yudao.framework.common.exception.util.ServiceExceptionUtil.exception;
import static cn.iocoder.yudao.module.business.enums.ErrorCodeConstants.*;

/**
 * 订单条目 Service 实现类
 *
 * @author Larry
 */
@Service
@Validated
public class OrderItemServiceImpl implements OrderItemService {

    @Resource
    private OrderItemMapper orderItemMapper;

    @Override
    public Long createOrderItem(OrderItemSaveReqVO createReqVO) {
        // 插入
        OrderItemDO orderItem = BeanUtils.toBean(createReqVO, OrderItemDO.class);
        orderItemMapper.insert(orderItem);

        // 返回
        return orderItem.getId();
    }

    @Override
    public void updateOrderItem(OrderItemSaveReqVO updateReqVO) {
        // 校验存在
        validateOrderItemExists(updateReqVO.getId());
        // 更新
        OrderItemDO updateObj = BeanUtils.toBean(updateReqVO, OrderItemDO.class);
        orderItemMapper.updateById(updateObj);
    }

    @Override
    public void deleteOrderItem(Long id) {
        // 校验存在
        validateOrderItemExists(id);
        // 删除
        orderItemMapper.deleteById(id);
    }

    @Override
        public void deleteOrderItemListByIds(List<Long> ids) {
        // 校验存在
        validateOrderItemExists(ids);
        // 删除
        orderItemMapper.deleteByIds(ids);
        }

    private void validateOrderItemExists(List<Long> ids) {
        List<OrderItemDO> list = orderItemMapper.selectByIds(ids);
        if (CollUtil.isEmpty(list) || list.size() != ids.size()) {
            throw exception(ORDER_ITEM_NOT_EXISTS);
        }
    }

    private void validateOrderItemExists(Long id) {
        if (orderItemMapper.selectById(id) == null) {
            throw exception(ORDER_ITEM_NOT_EXISTS);
        }
    }

    @Override
    public OrderItemDO getOrderItem(Long id) {
        return orderItemMapper.selectById(id);
    }

    @Override
    public PageResult<OrderItemDO> getOrderItemPage(OrderItemPageReqVO pageReqVO) {
        return orderItemMapper.selectPage(pageReqVO);
    }

    @Override
    public List<OrderItemDO> getOrderItemList(OrderItemPageReqVO pageReqVO) {
        return orderItemMapper.selectList(pageReqVO);
    }

    @Override
    public List<OrderItemDO> getOrderItemListByOrderIds(List<Long> orderIds) {
        return orderItemMapper.selectList(new LambdaQueryWrapper<OrderItemDO>()
            .in(OrderItemDO::getOrderId, orderIds));
    }

}