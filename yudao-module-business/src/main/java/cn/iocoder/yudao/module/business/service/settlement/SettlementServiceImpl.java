package cn.iocoder.yudao.module.business.service.settlement;

import cn.hutool.core.collection.CollUtil;
import org.springframework.stereotype.Service;
import jakarta.annotation.Resource;
import org.springframework.validation.annotation.Validated;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;

import java.math.BigDecimal;
import java.util.*;
import java.util.stream.Collectors;

import cn.iocoder.yudao.module.business.controller.admin.order.vo.OrderPageReqVO;
import cn.iocoder.yudao.module.business.controller.admin.settlement.vo.*;
import cn.iocoder.yudao.module.business.dal.dataobject.order.OrderDO;
import cn.iocoder.yudao.module.business.dal.dataobject.orderitem.OrderItemDO;
import cn.iocoder.yudao.module.business.dal.dataobject.settlement.SettlementDO;
import cn.iocoder.yudao.module.business.dal.dataobject.settlement.SettlementOrderDO;
import cn.iocoder.yudao.module.business.dal.mysql.shop.ShopMapper;
import cn.iocoder.yudao.module.business.dal.dataobject.shop.ShopDO;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.common.util.object.BeanUtils;
import cn.iocoder.yudao.module.business.dal.mysql.orderitem.OrderItemMapper;
import cn.iocoder.yudao.module.business.dal.mysql.settlement.SettlementMapper;
import cn.iocoder.yudao.module.business.enums.OrderRefundStatusEnum;
import cn.iocoder.yudao.module.business.enums.OrderSysStatusEnum;
import cn.iocoder.yudao.module.business.dal.mysql.order.OrderMapper;

import static cn.iocoder.yudao.framework.common.exception.util.ServiceExceptionUtil.exception;
import static cn.iocoder.yudao.module.business.enums.ErrorCodeConstants.*;

/**
 * 结算 Service 实现类
 *
 * @author 德鲁艾萌
 */
@Service
@Validated
public class SettlementServiceImpl implements SettlementService {

    @Resource
    private SettlementMapper settlementMapper;
    @Resource
    private OrderMapper orderMapper;
    @Resource
    private OrderItemMapper orderItemMapper;
    @Resource
    private ShopMapper shopMapper;

    @Override
    public Long createSettlement(OrderPageReqVO createReqVO) {
        // 创建结算信息
        // 校验参数，必须传递店铺id， 发货时间
        if (createReqVO.getPlatformId() == null || createReqVO.getShipTime() == null) {
            throw exception(SETTLEMENT_CREATE_PARAM_ERROR);
        }
        // 查询订单, 指定为未结算的订单
        createReqVO.setSysStatus(OrderSysStatusEnum.UNSETTLED.getCode());
        List<OrderDO> orderList = orderMapper.selectList(createReqVO);
        if (CollUtil.isEmpty(orderList)) {
            throw exception(ORDER_NOT_EXISTS);
        }
        // 查询订单条目
        List<OrderItemDO> orderItemList = orderItemMapper.selectList(new LambdaQueryWrapper<OrderItemDO>()
                .in(OrderItemDO::getOrderId, orderList.stream().map(OrderDO::getId).collect(Collectors.toList())));
        if (CollUtil.isEmpty(orderItemList)) {
            throw exception(ORDER_ITEM_NOT_EXISTS);
        }

        Map<Long, List<OrderItemDO>> orderItemMap = orderItemList.stream().collect(Collectors.groupingBy(OrderItemDO::getOrderId));

        // 查询店铺
        ShopDO shop = shopMapper.selectOne(new LambdaQueryWrapper<ShopDO>().eq(ShopDO::getShopId, createReqVO.getPlatformId()));
        if (shop == null) {
            throw exception(SHOP_NOT_EXISTS);
        }

        // 创建结算关联
        List<SettlementOrderDO> settlementOrderList = new ArrayList<>();
        // 计算订单总金额
        BigDecimal totalAmount = BigDecimal.ZERO;
        BigDecimal totalRefundAmount = BigDecimal.ZERO;
        BigDecimal totalSettlementAmount = BigDecimal.ZERO;

        for (OrderDO order : orderList) {
            List<OrderItemDO> orderItems = orderItemMap.get(order.getId());
            if (CollUtil.isEmpty(orderItems)) {
                continue;
            }
            SettlementOrderDO settlementOrder = new SettlementOrderDO()
                .setOrderId(order.getId())
                .setPayPrice(BigDecimal.ZERO)
                .setSettlementPrice(BigDecimal.ZERO)
                .setRefundPrice(BigDecimal.ZERO);

            for (OrderItemDO orderItem : orderItemList) {
                if (OrderRefundStatusEnum.REFUND_SUCCESS.getCode().equals(orderItem.getRefundStatus())) {
                    settlementOrder.setRefundPrice(settlementOrder.getRefundPrice().add(orderItem.getPayment()));
                }
                settlementOrder.setPayPrice(settlementOrder.getPayPrice().add(orderItem.getPayment()));
                settlementOrder.setSettlementPrice(settlementOrder.getSettlementPrice().add(orderItem.getSettlementPrice()));

               
            }

            totalAmount = totalAmount.add(settlementOrder.getPayPrice());
            totalRefundAmount = totalRefundAmount.add(settlementOrder.getRefundPrice());
            totalSettlementAmount = totalSettlementAmount.add(settlementOrder.getSettlementPrice());

            settlementOrderList.add(settlementOrder);
        }


        // 创建结算
        // 结算的为指定发货时间
        SettlementDO settlement = new SettlementDO()
            .setShopId(shop.getId())
            .setShopOnlineId(shop.getShopId())
            // .setSettlementTime(createReqVO.getShipTime())
            .setPayTime(null)
            .setTotalSettlementPrice(totalSettlementAmount)
            .setTotalPayPrice(totalAmount)
            .setStatus(OrderSysStatusEnum.UNSETTLED.getCode());
        // settlement.setOrderId(orderList.get(0).getId());

        return null;
    }

    @Override
    public void updateSettlement(SettlementSaveReqVO updateReqVO) {
        // 校验存在
        validateSettlementExists(updateReqVO.getId());
        // 更新
        SettlementDO updateObj = BeanUtils.toBean(updateReqVO, SettlementDO.class);
        settlementMapper.updateById(updateObj);
    }

    @Override
    public void deleteSettlement(Long id) {
        // 校验存在
        validateSettlementExists(id);
        // 删除
        settlementMapper.deleteById(id);
    }

    @Override
        public void deleteSettlementListByIds(List<Long> ids) {
        // 校验存在
        validateSettlementExists(ids);
        // 删除
        settlementMapper.deleteByIds(ids);
        }

    private void validateSettlementExists(List<Long> ids) {
        List<SettlementDO> list = settlementMapper.selectByIds(ids);
        if (CollUtil.isEmpty(list) || list.size() != ids.size()) {
            throw exception(SETTLEMENT_NOT_EXISTS);
        }
    }

    private void validateSettlementExists(Long id) {
        if (settlementMapper.selectById(id) == null) {
            throw exception(SETTLEMENT_NOT_EXISTS);
        }
    }

    @Override
    public SettlementDO getSettlement(Long id) {
        return settlementMapper.selectById(id);
    }

    @Override
    public PageResult<SettlementDO> getSettlementPage(SettlementPageReqVO pageReqVO) {
        return settlementMapper.selectPage(pageReqVO);
    }

}