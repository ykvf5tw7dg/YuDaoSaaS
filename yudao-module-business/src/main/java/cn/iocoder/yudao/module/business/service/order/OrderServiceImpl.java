package cn.iocoder.yudao.module.business.service.order;

import cn.hutool.core.collection.CollUtil;
import org.springframework.stereotype.Service;
import jakarta.annotation.Resource;
import org.springframework.validation.annotation.Validated;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;

import org.springframework.transaction.annotation.Transactional;

import java.util.*;
import java.util.stream.Collectors;

import cn.iocoder.yudao.module.business.controller.admin.order.vo.*;
import cn.iocoder.yudao.module.business.dal.dataobject.order.OrderDO;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.common.pojo.PageParam;
import cn.iocoder.yudao.framework.common.util.object.BeanUtils;

import cn.iocoder.yudao.module.business.dal.mysql.order.OrderMapper;

import static cn.iocoder.yudao.framework.common.exception.util.ServiceExceptionUtil.exception;
import static cn.iocoder.yudao.framework.common.util.collection.CollectionUtils.convertList;
import static cn.iocoder.yudao.framework.common.util.collection.CollectionUtils.diffList;
import static cn.iocoder.yudao.module.business.enums.ErrorCodeConstants.*;

/**
 * 订单 Service 实现类
 *
 * @author Larry
 */
@Service
@Validated
public class OrderServiceImpl implements OrderService {

    @Resource
    private OrderMapper orderMapper;

    @Override
    public Long createOrder(OrderSaveReqVO createReqVO) {
        // 插入
        OrderDO order = BeanUtils.toBean(createReqVO, OrderDO.class);
        orderMapper.insert(order);

        // 返回
        return order.getId();
    }

    @Override
    public void updateOrder(OrderSaveReqVO updateReqVO) {
        // 校验存在
        validateOrderExists(updateReqVO.getId());
        // 更新
        OrderDO updateObj = BeanUtils.toBean(updateReqVO, OrderDO.class);
        orderMapper.updateById(updateObj);
    }

    @Override
    public void deleteOrder(Long id) {
        // 校验存在
        validateOrderExists(id);
        // 删除
        orderMapper.deleteById(id);
    }

    @Override
        public void deleteOrderListByIds(List<Long> ids) {
        // 校验存在
        validateOrderExists(ids);
        // 删除
        orderMapper.deleteByIds(ids);
        }

    private void validateOrderExists(List<Long> ids) {
        List<OrderDO> list = orderMapper.selectByIds(ids);
        if (CollUtil.isEmpty(list) || list.size() != ids.size()) {
            throw exception(ORDER_NOT_EXISTS);
        }
    }

    private void validateOrderExists(Long id) {
        if (orderMapper.selectById(id) == null) {
            throw exception(ORDER_NOT_EXISTS);
        }
    }

    @Override
    public OrderDO getOrder(Long id) {
        return orderMapper.selectById(id);
    }

    @Override
    public PageResult<OrderDO> getOrderPage(OrderPageReqVO pageReqVO) {
        return orderMapper.selectPage(pageReqVO);
    }

    @Override
    public void syncOrderList(List<OrderSyncReqVO> syncReqVOList) {
        // 查询订单是否已经存在
        List<String> tidList = syncReqVOList.stream().map(OrderSyncReqVO::getTid).collect(Collectors.toList());
        List<OrderDO> orderList = orderMapper.selectList(new LambdaQueryWrapper<OrderDO>().in(OrderDO::getTid, tidList));
        
        // 更新/新增
        List<OrderDO> updateList = new ArrayList<>();
        List<OrderDO> insertList = new ArrayList<>();
        for (OrderSyncReqVO syncReqVO : syncReqVOList) {
            OrderDO order = orderList.stream().filter(o -> o.getTid().equals(syncReqVO.getTid())).findFirst().orElse(null);
            if (order == null) {
                insertList.add(syncReqVO);
            } else {
                updateList.add(syncReqVO);
            }
        }
        // 插入
        if (CollUtil.isNotEmpty(insertList)) {
            orderMapper.insertBatch(insertList);
        }


    }

}