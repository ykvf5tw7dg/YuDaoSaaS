package cn.iocoder.yudao.module.business.service.order;

import cn.hutool.core.collection.CollUtil;
import org.springframework.stereotype.Service;
import jakarta.annotation.Resource;
import org.springframework.validation.annotation.Validated;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;

import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.text.Collator;
import java.time.format.DateTimeFormatter;
import java.util.*;
import java.util.function.Function;
import java.util.stream.Collectors;

import cn.iocoder.yudao.module.business.controller.admin.order.vo.*;
import cn.iocoder.yudao.module.business.dal.dataobject.order.OrderDO;
import cn.iocoder.yudao.module.business.dal.dataobject.orderitem.OrderItemDO;
import cn.iocoder.yudao.module.business.dal.dataobject.product.ProductDO;
import cn.iocoder.yudao.module.business.dal.dataobject.shopproduct.ShopProductSkuDO;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.common.util.object.BeanUtils;
import cn.iocoder.yudao.framework.common.pojo.PageParam;

import cn.iocoder.yudao.module.business.dal.mysql.order.OrderMapper;
import cn.iocoder.yudao.module.business.dal.mysql.orderitem.OrderItemMapper;
import cn.iocoder.yudao.module.business.dal.mysql.product.ProductMapper;
import cn.iocoder.yudao.module.business.dal.mysql.shop.ShopMapper;
import cn.iocoder.yudao.module.business.dal.mysql.shopproduct.ShopProductMapper;
import cn.iocoder.yudao.module.business.dal.mysql.shopproduct.ShopProductSkuMapper;
import cn.iocoder.yudao.module.business.enums.OrderRefundStatusEnum;
import cn.iocoder.yudao.module.business.enums.SysRefundStatusEnum;
import cn.iocoder.yudao.module.business.enums.SysSettlementStatusEnum;
import cn.iocoder.yudao.module.infra.api.config.ConfigApi;
import cn.iocoder.yudao.module.infra.service.config.ConfigService;

import static cn.iocoder.yudao.framework.common.exception.util.ServiceExceptionUtil.exception;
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

    @Resource
    private OrderItemMapper orderItemMapper;

    @Resource
    private ShopProductSkuMapper shopProductSkuMapper;

    @Resource
    private ShopProductMapper shopProductMapper;

    @Resource
    private ProductMapper productMapper;

    @Resource
    private ShopMapper shopMapper;

    @Resource
    private ConfigApi configApi;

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

    private Map<String, ProductDO> getProductMap(List<String> shopSkus) {
        // 查询sku关联的itemId
        List<ShopProductSkuDO> shopProductSkuList = shopProductSkuMapper.selectList(new LambdaQueryWrapper<ShopProductSkuDO>()
                .in(ShopProductSkuDO::getShopSku, shopSkus));
        // 查询商品ID
        Set<Long> productIds = shopProductSkuList.stream().map(ShopProductSkuDO::getProductId).collect(Collectors.toSet());
      
        // 查询系统商品
        List<ProductDO> productList = productMapper.selectListByIds(new ArrayList<>(productIds));
        Map<Long, ProductDO> productMap = productList.stream().collect(Collectors.toMap(ProductDO::getId, Function.identity()));
        Map<String, ProductDO> resultMap = new HashMap<>();

        for (ShopProductSkuDO shopProductSku : shopProductSkuList) {
            resultMap.put(shopProductSku.getShopSku(), productMap.get(shopProductSku.getProductId()));
        }

        return resultMap;
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void syncOrderList(List<OrderSyncReqVO> syncReqVOList) {
        if (CollUtil.isEmpty(syncReqVOList)) {
            return;
        }
        // 查询配置的默认结算价格
        String defaultSettlementPrice = configApi.getConfigValueByKey("business_default_settlement_fee");
        if (defaultSettlementPrice == null) {
            throw exception(ORDER_DEFAULT_SETTLEMENT_PRICE_CONFIG_NOT_EXISTS);
        }
        BigDecimal defaultSettlementPriceBigDecimal = new BigDecimal(defaultSettlementPrice);
        // 查询订单是否已经存在
        List<String> tidList = syncReqVOList.stream().map(OrderSyncReqVO::getTid).collect(Collectors.toList());
        List<OrderDO> orderList = orderMapper.selectList(new LambdaQueryWrapper<OrderDO>().in(OrderDO::getTid, tidList));

        // 以tid为key，将orderList转换为map
        Map<String, OrderDO> orderMap = orderList.stream().collect(Collectors.toMap(OrderDO::getTid, Function.identity()));
        // 查询关联的所有订单条目
        List<OrderItemDO> orderItemList = orderItemMapper.selectList(new LambdaQueryWrapper<OrderItemDO>().in(OrderItemDO::getTid, tidList));
        // 按照tid分组订单条目
        Map<String, List<OrderItemDO>> orderItemMap = orderItemList.stream().collect(Collectors.groupingBy(OrderItemDO::getTid));

        // 获取所有的sku
        Set<String> skuIds = new HashSet<>();
        for (OrderSyncReqVO item : syncReqVOList) {
            skuIds.addAll(item.getOrderItems().stream().map(oi -> item.getPlatformId() + oi.getSkuId()).collect(Collectors.toList()));
        }
       
        Map<String, ProductDO> productMap = getProductMap(new ArrayList<>(skuIds));
        
        // 更新/新增
        List<OrderDO> updateList = new ArrayList<>();
        List<OrderDO> insertList = new ArrayList<>();

        // 订单条目更新/新增
        List<OrderItemDO> updateOrderItemList = new ArrayList<>();
        List<OrderItemDO> insertOrderItemList = new ArrayList<>();
        List<OrderItemDO> deleteOrderItemList = new ArrayList<>();

        // 订单条目更新/新增分组
        // 属于新增的，此时没有orderId，需要等到保存订单后再设置
        Map<String, List<OrderItemDO>> saveOrderItemMap = new HashMap<>();
        Map<String, OrderDO> newOrderMap = new HashMap<>();

        for (OrderSyncReqVO syncReqVO : syncReqVOList) { 
            if ("P772540030311112181".equals(syncReqVO.getTid())) {
                System.out.println("tid为空");
            }
            // 获取订单
            OrderDO order = orderMap.get(syncReqVO.getTid());
            // 转换订单条目
            List<OrderItemDO> newOrderItemList = BeanUtils.toBean(syncReqVO.getOrderItems(), OrderItemDO.class);
            // 设置订单条目成本价和结算价
            newOrderItemList.forEach(item -> {
                ProductDO product = productMap.get(syncReqVO.getPlatformId() + item.getSkuId());
                if (product != null) {
                    item.setCostPrice(product.getCostPrice());
                    item.setSettlementPrice(product.getSettlementPrice());
                } else {
                    item.setCostPrice(item.getPayment().subtract(defaultSettlementPriceBigDecimal));
                    item.setSettlementPrice(item.getPayment().subtract(defaultSettlementPriceBigDecimal));
                }
            });

            if (order == null) {

                OrderDO newOrder = BeanUtils.toBean(syncReqVO, OrderDO.class);
                // 设置初始结算状态和退款状态
                newOrder.setSysSettlementStatus(SysSettlementStatusEnum.UNSETTLED.getCode());
                newOrder.setSysRefundStatus(SysRefundStatusEnum.NO_REFUND.getCode()); // 订单暂直接设置为没有，主要看item的状态
                insertList.add(newOrder);
               
                saveOrderItemMap.put(syncReqVO.getTid(), newOrderItemList);
                newOrderMap.put(syncReqVO.getTid(), newOrder);
                
            } else {
                // 存在的，更新订单
                BeanUtils.copyProperties(syncReqVO, order);
                updateList.add(order);
                // 判断现有订单和原有的订单条目是否一致，找出更新/新增/删除的订单条目
                Map<String, OrderItemDO> newOrderItemMap = newOrderItemList.stream().collect(Collectors.toMap(OrderItemDO::getOid, Function.identity()));
                List<OrderItemDO> oldOrderItemList = orderItemMap.get(syncReqVO.getTid());
                // 找出更新/新增/删除的订单条目
                List<OrderItemDO> tempUpdateOrderItemList = new ArrayList<>();
                List<OrderItemDO> tempInsertOrderItemList = new ArrayList<>();
                List<OrderItemDO> tempDeleteOrderItemList = new ArrayList<>();

                // 遍历存在的订单条目
                for (OrderItemDO oldOrderItem : oldOrderItemList) {
                    // 通过oid从新订单条目map中获取
                    OrderItemDO newOrderItem = newOrderItemMap.get(oldOrderItem.getOid());
                    if (newOrderItem == null) { // 如果获取不到，说明这个已经不存在了，删除
                        tempDeleteOrderItemList.add(oldOrderItem);
                    } else { 
                        // 标记，如果订单条目状态为退款成功，则标记状态为待退款，除非状态已经是退款成功
                        if( newOrderItem.getRefundStatus() != null && 
                            newOrderItem.getRefundStatus().equals(OrderRefundStatusEnum.REFUND_SUCCESS.getCode()) && 
                            oldOrderItem.getSysRefundStatus() != SysRefundStatusEnum.REFUND_SUCCESS.getCode()) {
                            oldOrderItem.setSysRefundStatus(SysRefundStatusEnum.WAIT_REFUND.getCode());
                        }
                        // 避免属性被覆盖，新增的属性单独赋值
                        newOrderItem.setId(oldOrderItem.getId());
                        newOrderItem.setSysRefundStatus(oldOrderItem.getSysRefundStatus());
                        // 存在，则复制属性，用于更新，并从新订单条目map中删除
                        BeanUtils.copyProperties(newOrderItem, oldOrderItem);

                        tempUpdateOrderItemList.add(oldOrderItem);
                        newOrderItemMap.remove(oldOrderItem.getOid());
                    }
                }
                // 遍历新订单条目map，将剩余的条目作为新增
                for (OrderItemDO newOrderItem : newOrderItemMap.values()) {
                    newOrderItem.setOrderId(order.getId());
                    tempInsertOrderItemList.add(newOrderItem);
                }
                updateOrderItemList.addAll(tempUpdateOrderItemList);
                insertOrderItemList.addAll(tempInsertOrderItemList);
                deleteOrderItemList.addAll(tempDeleteOrderItemList);
            }
        }

        // 插入
        if (CollUtil.isNotEmpty(insertList)) {
            orderMapper.insertBatch(insertList);
        }

        // 更新
        if (CollUtil.isNotEmpty(updateList)) {
            orderMapper.updateBatch(updateList);
        }

        // 设置新增item的订单id
        for (Map.Entry<String, List<OrderItemDO>> entry : saveOrderItemMap.entrySet()) {
            Long orderId = newOrderMap.get(entry.getKey()).getId();
            List<OrderItemDO> orderItems = entry.getValue();
            for (OrderItemDO orderItem : orderItems) {
                orderItem.setOrderId(orderId);
                // 设置初始结算状态和退款状态
                orderItem.setSysSettlementStatus(SysSettlementStatusEnum.UNSETTLED.getCode());
                if (OrderRefundStatusEnum.REFUND_SUCCESS.getCode().equals(orderItem.getRefundStatus())) {
                    orderItem.setSysRefundStatus(SysRefundStatusEnum.WAIT_REFUND.getCode());
                } else {
                    orderItem.setSysRefundStatus(SysRefundStatusEnum.NO_REFUND.getCode());
                }
                // 添加到新增的订单条目列表
                insertOrderItemList.add(orderItem);
            }
        }

        // 插入
        if (CollUtil.isNotEmpty(insertOrderItemList)) {
            orderItemMapper.insertBatch(insertOrderItemList);
        }   

        // 删除
        if (CollUtil.isNotEmpty(deleteOrderItemList)) {
            orderItemMapper.deleteByIds(deleteOrderItemList.stream().map(OrderItemDO::getId).collect(Collectors.toList()));
        }       

        // 更新
        if (CollUtil.isNotEmpty(updateOrderItemList)) {
            orderItemMapper.updateBatch(updateOrderItemList);
        }


    }

    @Override
    public OrderSumRespVO getOrderSum(OrderPageReqVO pageReqVO) {
        List<OrderDO> orderList = orderMapper.selectList(pageReqVO);
        OrderSumRespVO result = new OrderSumRespVO()
            .setTotalPayPrice(BigDecimal.ZERO)
            .setTotalSettlementPrice(BigDecimal.ZERO);
        
        if (CollUtil.isEmpty(orderList)) {
            return result;
        }

        // 查询订单所有子条目
        List<OrderItemDO> orderItemList = orderItemMapper.selectList(new LambdaQueryWrapper<OrderItemDO>().in(OrderItemDO::getOrderId, orderList.stream().map(OrderDO::getId).collect(Collectors.toList())));

        // 分组
        Map<Long, List<OrderItemDO>> orderItemMap = orderItemList.stream().collect(Collectors.groupingBy(OrderItemDO::getOrderId));

        for (OrderDO order : orderList) {
            result.setTotalPayPrice(result.getTotalPayPrice().add(order.getPayment()));
            List<OrderItemDO> itemList = orderItemMap.get(order.getId());
            if (CollUtil.isNotEmpty(itemList)) {
                for (OrderItemDO item : itemList) {
                    if (item.getSettlementPrice() == null) {
                        continue;
                    }
                    result.setTotalSettlementPrice(
                        result.getTotalSettlementPrice().add(item.getSettlementPrice()
                            .multiply(new BigDecimal(item.getNum())))
                        );
                }
            }
        }

        return result;
    }

    @Override
    public String getShipTimeByTid(String tid) {
        OrderDO order = orderMapper.selectOne(new LambdaQueryWrapper<OrderDO>().eq(OrderDO::getTid, tid));
        if (order == null) {
            return null;
        }
        if (order.getShipTime() == null) {
            return null;
        }
        return order.getShipTime().format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss"));
    }


    @Override
    public List<OrderBillOfLadingRespVO> getBillOfLading(OrderPageReqVO pageReqVO) {
        pageReqVO.setPageSize(PageParam.PAGE_SIZE_NONE);
        List<OrderDO> orderList = orderMapper.selectList(pageReqVO);
        if (CollUtil.isEmpty(orderList)) {
            return new ArrayList<>();
        }
        List<Long> orderIds = orderList.stream().map(OrderDO::getId).collect(Collectors.toList());
        List<OrderItemDO> orderItemList = orderItemMapper.selectList(new LambdaQueryWrapper<OrderItemDO>().in(OrderItemDO::getOrderId, orderIds));
        Map<String, Map<String, Integer>> countMap = new HashMap<>();

        

        for (OrderItemDO item : orderItemList) {
            if (item.getRefundStatus() != null && !"".equals(item.getRefundStatus())) {
                continue;
            }
            Map<String, Integer> skuMap = countMap.get(item.getOuterSkuId());
            if (skuMap == null) {
                skuMap = new HashMap<>();
                countMap.put(item.getOuterSkuId(), skuMap);
            }
            Integer num = skuMap.getOrDefault(item.getSkuShortPropertiesName(), 0);
            if (item.getNum() != null) {
                num += item.getNum();
            }
            skuMap.put(item.getSkuShortPropertiesName(), num);
        }

        List<OrderBillOfLadingRespVO> result = new ArrayList<>();
        for (Map.Entry<String, Map<String, Integer>> entry : countMap.entrySet()) {
            for (Map.Entry<String, Integer> skuEntry : entry.getValue().entrySet()) {
                OrderBillOfLadingRespVO respVO = new OrderBillOfLadingRespVO();
                respVO.setSkuCode(entry.getKey());
                respVO.setAttr(skuEntry.getKey());
                respVO.setNum(skuEntry.getValue());
                result.add(respVO);
            }
        }
        
        // 根据 skuCode 按字母序排序（支持中文）
        result.sort((o1, o2) -> {
            Collator collator = Collator.getInstance(Locale.CHINA);
            return collator.compare(o1.getSkuCode(), o2.getSkuCode());
        });

        return result;
    }

}