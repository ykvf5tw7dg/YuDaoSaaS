package cn.iocoder.yudao.module.business.service.settlement;

import cn.hutool.core.collection.CollUtil;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.stereotype.Service;
import jakarta.annotation.Resource;
import org.springframework.validation.annotation.Validated;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.LambdaUpdateWrapper;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.*;
import java.util.function.Function;
import java.util.stream.Collectors;

import cn.iocoder.yudao.module.business.controller.admin.order.vo.OrderPageReqVO;
import cn.iocoder.yudao.module.business.controller.admin.order.vo.OrderRespVO;
import cn.iocoder.yudao.module.business.controller.admin.order.vo.OrderSyncReqVO.OrderItem;
import cn.iocoder.yudao.module.business.controller.admin.orderitem.vo.OrderItemRespVO;
import cn.iocoder.yudao.module.business.controller.admin.settlement.vo.*;
import cn.iocoder.yudao.module.business.dal.dataobject.order.OrderDO;
import cn.iocoder.yudao.module.business.dal.dataobject.orderitem.OrderItemDO;
import cn.iocoder.yudao.module.business.dal.dataobject.refundrecord.RefundRecordDO;
import cn.iocoder.yudao.module.business.dal.dataobject.settlement.SettlementDO;
import cn.iocoder.yudao.module.business.dal.dataobject.settlement.SettlementOrderDO;
import cn.iocoder.yudao.module.business.dal.mysql.shop.ShopMapper;
import cn.iocoder.yudao.module.business.dal.dataobject.shop.ShopDO;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.common.util.object.BeanUtils;
import cn.iocoder.yudao.module.business.dal.mysql.orderitem.OrderItemMapper;
import cn.iocoder.yudao.module.business.dal.mysql.refundrecord.RefundRecordMapper;
import cn.iocoder.yudao.module.business.dal.mysql.settlement.SettlementMapper;
import cn.iocoder.yudao.module.business.dal.mysql.settlement.SettlementOrderMapper;
import cn.iocoder.yudao.module.business.enums.OrderRefundStatusEnum;
import cn.iocoder.yudao.module.business.enums.SysRefundStatusEnum;
import cn.iocoder.yudao.module.business.enums.SysSettlementStatusEnum;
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
    @Resource
    private SettlementOrderMapper settlementOrderMapper;
    @Resource
    private RefundRecordMapper refundRecordMapper;
    /**
     * 创建结算
     * @param createReqVO
     * @return
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public Long createSettlement(OrderPageReqVO createReqVO) {
        // 创建结算信息
        // 校验参数，必须传递店铺id， 发货时间
        if (createReqVO.getPlatformId() == null || createReqVO.getShipTime() == null || createReqVO.getShipTime().length == 0) {
            throw exception(SETTLEMENT_CREATE_PARAM_ERROR);
        }
        // 查询订单, 指定为未结算的订单
        List<OrderDO> orderList = orderMapper.selectNotSettledList(createReqVO);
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
        // 记录结算订单子项的状态，分类为正常和退款，结算单将以此为快照，记录创建此时订单的状态
        // 正常订单子项id
        List<Long> normalItems = new ArrayList<>();
        // 退款订单子项id
        List<Long> refundItems = new ArrayList<>();

        // 收集处理的订单条目，用于更新状态
        List<Long> orderIds = new ArrayList<>();

        for (OrderDO order : orderList) {
            orderIds.add(order.getId());

            List<OrderItemDO> orderItems = orderItemMap.get(order.getId());
            if (CollUtil.isEmpty(orderItems)) {
                continue;
            }
            SettlementOrderDO settlementOrder = new SettlementOrderDO()
                .setOrderId(order.getId())
                .setPayPrice(BigDecimal.ZERO)
                .setSettlementPrice(BigDecimal.ZERO)
                .setRefundPrice(BigDecimal.ZERO);

            for (OrderItemDO orderItem : orderItems) {
                if (orderItem.getSysRefundStatus() == SysRefundStatusEnum.WAIT_REFUND.getCode()) {
                    settlementOrder.setRefundPrice(settlementOrder.getRefundPrice().add(orderItem.getPayment()));
                    refundItems.add(orderItem.getId());
                } else {
                    normalItems.add(orderItem.getId());
                }
                if (orderItem.getSettlementPrice() == null) {
                    continue;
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
        LocalDateTime settlementTime = null;
        if (createReqVO.getShipTime() != null && createReqVO.getShipTime().length > 0) {
            settlementTime = createReqVO.getShipTime()[0];
        }
        SettlementDO settlement = new SettlementDO()
            .setShopId(shop.getId())
            .setShopOnlineId(shop.getShopId())
            .setSettlementTime(settlementTime)
            .setPayTime(null)
            .setTotalSettlementPrice(totalSettlementAmount)
            .setTotalPayPrice(totalAmount)
            .setStatus(SysSettlementStatusEnum.SETTLED_IN_PROGRESS.getCode())
            .setNormalItems(normalItems)
            .setRefundItems(refundItems);
        // settlement.setOrderId(orderList.get(0).getId());

        // 保存结算信息
        settlementMapper.insert(settlement);
        // 设置结算单id
        settlementOrderList.forEach(settlementOrder -> settlementOrder.setSettlementId(settlement.getId()));
        // 保存结算订单信息
        settlementOrderMapper.insertBatch(settlementOrderList);
        // 更新订单条目
        orderMapper.update(new LambdaUpdateWrapper<OrderDO>()
            .in(OrderDO::getId, orderIds)
            .set(OrderDO::getSysSettlementStatus, SysSettlementStatusEnum.SETTLED_IN_PROGRESS.getCode()));

        // 更新订单子条目
        orderItemMapper.update(new LambdaUpdateWrapper<OrderItemDO>()
            .in(OrderItemDO::getOrderId, orderIds)
            .set(OrderItemDO::getSysSettlementStatus, SysSettlementStatusEnum.SETTLED_IN_PROGRESS.getCode()));

        return settlement.getId();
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

    @Override
    public SettlementDetailVO getSettlementDetail(Long id) {
        // 查询结算信息
        SettlementDO settlement = settlementMapper.selectById(id);
        if (settlement == null) {
            throw exception(SETTLEMENT_NOT_EXISTS);
        }

        // 退款订单map
        // 以创建退款单时的状态为准，确保结算单的结果总是一致的
        Map<Long, Boolean> refundItemMap = new HashMap<>();
        if (CollUtil.isNotEmpty(settlement.getRefundItems())) {
            settlement.getRefundItems().forEach(item -> refundItemMap.put(item, true));
        }

        // 查询店铺
        ShopDO shop = shopMapper.selectById(settlement.getShopId());
        if (shop == null) {
            throw exception(SHOP_NOT_EXISTS);
        }

        // 查询结算的订单
        List<SettlementOrderDO> settlementOrderList = settlementOrderMapper.selectList(new LambdaQueryWrapper<SettlementOrderDO>()
                .eq(SettlementOrderDO::getSettlementId, id));
        if (CollUtil.isEmpty(settlementOrderList)) {
            throw exception(SETTLEMENT_NOT_EXISTS);
        }

        // 查询订单项
        List<OrderItemDO> orderItemList = orderItemMapper.selectList(new LambdaQueryWrapper<OrderItemDO>()
                .in(OrderItemDO::getOrderId, settlementOrderList.stream().map(SettlementOrderDO::getOrderId).collect(Collectors.toList())));
 
        // 统计，生成结果
        SettlementDetailVO detailVO = new SettlementDetailVO()
            .setId(settlement.getId())
            .setShopName(shop.getName())
            .setSettlementTime(settlement.getSettlementTime())
            .setPayTime(settlement.getPayTime())
            .setTotalPayPrice(settlement.getTotalPayPrice())
            .setTotalSettlementPrice(settlement.getTotalSettlementPrice())
            .setTotalRefundAmount(BigDecimal.ZERO)
            .setSettlementItems(new ArrayList<>());


        // 统计详情
        Map<String, SettlementDetailVO.SettlementItemVO> settlementItemMap = new HashMap<>();
        for (OrderItemDO orderItem : orderItemList) {
            SettlementDetailVO.SettlementItemVO settlementItem = settlementItemMap.get(orderItem.getSkuId());
            if (settlementItem == null) {
                settlementItem = new SettlementDetailVO.SettlementItemVO()
                    .setQuantity(0)
                    .setRefundAmount(BigDecimal.ZERO)
                    .setPrice(orderItem.getSettlementPrice())
                    .setSkuId(orderItem.getOuterSkuId())
                    .setSkuName(orderItem.getSkuShortPropertiesName());
                settlementItemMap.put(orderItem.getSkuId(), settlementItem);
            }

            settlementItem.setQuantity(settlementItem.getQuantity() + orderItem.getNum());
            
            if (refundItemMap.containsKey(orderItem.getId())) {
                BigDecimal refundAmount = orderItem.getCostPrice().multiply(BigDecimal.valueOf(orderItem.getNum()));    
                settlementItem.setRefundAmount(settlementItem.getRefundAmount().add(refundAmount));
                detailVO.setTotalRefundAmount(detailVO.getTotalRefundAmount().add(refundAmount));
            }
        }

        // 计算一次总价
        settlementItemMap.values().forEach(settlementItem -> {
            settlementItem.setTotalPrice(settlementItem.getPrice().multiply(BigDecimal.valueOf(settlementItem.getQuantity())));
        });

        detailVO.setRealSettlementPrice(detailVO.getTotalSettlementPrice().subtract(detailVO.getTotalRefundAmount()));

        // 设置结算订单
        settlementItemMap.values().forEach(settlementItem -> {
            detailVO.getSettlementItems().add(settlementItem);
        }); 

        return detailVO;
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void settlement(Long id) {
        // 校验存在
        SettlementDO settlement = settlementMapper.selectById(id);
        if (settlement == null) {
            throw exception(SETTLEMENT_NOT_EXISTS);
        }
        // 更新状态
        settlementMapper.update(new LambdaUpdateWrapper<SettlementDO>()
            .eq(SettlementDO::getId, id)
            .set(SettlementDO::getStatus, SysSettlementStatusEnum.SETTLED.getCode()));
        // 订单信息
        List<SettlementOrderDO> settlementOrderList = settlementOrderMapper.selectList(new LambdaQueryWrapper<SettlementOrderDO>()
                .eq(SettlementOrderDO::getSettlementId, id));
        // 校验结算订单
        if (CollUtil.isEmpty(settlementOrderList)) {
            throw exception(SETTLEMENT_NOT_EXISTS);
        }

        // 订单id
        List<Long> orderIds = settlementOrderList.stream().map(SettlementOrderDO::getOrderId).collect(Collectors.toList());

        // 更新订单
        orderMapper.update(new LambdaUpdateWrapper<OrderDO>()
            .in(OrderDO::getId, orderIds)
            .set(OrderDO::getSysSettlementStatus, SysSettlementStatusEnum.SETTLED.getCode()));

        // 更新订单条目
        // 如果原来就是已退款的，直接标记为退款成功
        // 只有原来就是待退款的，才同时更新退款状态和结算状态
        if (CollUtil.isNotEmpty(settlement.getRefundItems())) {
            orderItemMapper.update(new LambdaUpdateWrapper<OrderItemDO>()
                .in(OrderItemDO::getId, settlement.getRefundItems())
                .set(OrderItemDO::getSysSettlementStatus, SysSettlementStatusEnum.SETTLED.getCode())
                .set(OrderItemDO::getSysRefundStatus, SysRefundStatusEnum.REFUND_SUCCESS.getCode()));
        } 

        // 正常的条目，全部标记为结算，因为结算单详情这部分就是按照要正常结算显示的，即使部分已经被退款
        // 退款的退款状态会被标记为待退款，等到此处标记为结算后，在退款中就能显示出来，再进行退款
        // 确保结算的价格和展示的价格一致
        if (CollUtil.isNotEmpty(settlement.getNormalItems())) {
            orderItemMapper.update(new LambdaUpdateWrapper<OrderItemDO>()
                .in(OrderItemDO::getId, settlement.getNormalItems())
                .set(OrderItemDO::getSysSettlementStatus, SysSettlementStatusEnum.SETTLED.getCode()));
        }
    }

    @Override
    public void markRefundOrder() {
        // 查询31天前退款成功的订单条目
        List<OrderItemDO> orderItemList = orderItemMapper.select31DaysRefundSuccessOrderItem();
        if (CollUtil.isEmpty(orderItemList)) {
            return;
        }
        
    }

    @Override
    public SettlementRefundStatRespVO getSettlementRefundStat(Long shopId) {
        // 查询店铺
        ShopDO shop = shopMapper.selectById(shopId);
        if (shop == null) {
            throw exception(SHOP_NOT_EXISTS);
        }

        // 查询店铺已结算待退款的订单条目
        List<OrderItemDO> orderItemList = orderItemMapper.selectWaitRefundListByShopId(shop.getShopId());
        if (CollUtil.isEmpty(orderItemList)) {
            return new SettlementRefundStatRespVO();
        }

        SettlementRefundStatRespVO respVO = new SettlementRefundStatRespVO()
            .setShopId(shopId)
            .setShopName(shop.getName())
            .setStatTime(LocalDateTime.now())
            .setTotalRefundPrice(BigDecimal.ZERO)
            .setOrderItems(BeanUtils.toBean(orderItemList, OrderItemRespVO.class));

        for (OrderItemDO orderItem : orderItemList) {
            respVO.setTotalRefundPrice(respVO.getTotalRefundPrice().add(orderItem.getCostPrice().multiply(BigDecimal.valueOf(orderItem.getNum()))));
        }


        return respVO;

    }


    @Override
    @Transactional(rollbackFor = Exception.class)
    public void refundMark(List<Long> orderItemIds) {
        // 更新订单子项
        orderItemMapper.update(new LambdaUpdateWrapper<OrderItemDO>()
            .in(OrderItemDO::getId, orderItemIds)
            .set(OrderItemDO::getSysRefundStatus, SysRefundStatusEnum.REFUND_SUCCESS.getCode()));

        // 记录退款
        RefundRecordDO refundRecord = new RefundRecordDO()
            .setOrderItems(orderItemIds)
            .setRefundTime(LocalDateTime.now());
        refundRecordMapper.insert(refundRecord);
    }


    @Override
    public List<OrderRespVO> getSettlementOrder(Long settlementId) {
        // 查询结算单
        SettlementDO settlement = settlementMapper.selectById(settlementId);
        if (settlement == null) {
            throw exception(SETTLEMENT_NOT_EXISTS);
        }

        // 查询结算单中的订单
        List<SettlementOrderDO> settlementOrderList = settlementOrderMapper.selectList(new LambdaQueryWrapper<SettlementOrderDO>()
                .eq(SettlementOrderDO::getSettlementId, settlementId));
        if (CollUtil.isEmpty(settlementOrderList)) {
            return new ArrayList<>();
        }

        List<Long> orderIds = settlementOrderList.stream().map(SettlementOrderDO::getOrderId).collect(Collectors.toList());
        List<OrderDO> orderList = orderMapper.selectByIds(orderIds);

        // 查询订单子项
        List<OrderItemDO> orderItemList = orderItemMapper.selectList(new LambdaQueryWrapper<OrderItemDO>()
                .in(OrderItemDO::getOrderId, orderIds));
       
        Map<Long, Boolean> normalMap = settlement.getNormalItems().stream().collect(Collectors.toMap(Function.identity(), item -> true));           
        Map<Long, Boolean> refundMap = settlement.getRefundItems().stream().collect(Collectors.toMap(Function.identity(), item -> true));

        Map<Long, Boolean> orderRefundMap = new HashMap<>();

        // 设置订单状态，这里要重置订单加入结算单时候的状态
        for (OrderItemDO orderItem : orderItemList) {
            if (normalMap.containsKey(orderItem.getId())) {
                orderItem.setRefundStatus(null);
            } else if (refundMap.containsKey(orderItem.getId())) {
                orderItem.setRefundStatus(OrderRefundStatusEnum.REFUND_SUCCESS.getCode());
                // 标记该订单有退款
                orderRefundMap.put(orderItem.getOrderId(), true);
            }
        }

        // 组装数据
        Map<Long, List<OrderItemDO>> orderItemMap = orderItemList.stream().collect(Collectors.groupingBy(OrderItemDO::getOrderId));
        List<OrderRespVO> orderRespVOList = BeanUtils.toBean(orderList, OrderRespVO.class);

        for (OrderRespVO order : orderRespVOList) {
            List<OrderItemRespVO> orderItems = BeanUtils.toBean(orderItemMap.get(order.getId()), OrderItemRespVO.class);
            order.setOrderItems(orderItems);
            // 设置订单退款状态
            order.setRefundStatus(orderRefundMap.containsKey(order.getId()) ? OrderRefundStatusEnum.REFUND_SUCCESS.getCode() : null);
         }
        
        

        return orderRespVOList;
    }
}