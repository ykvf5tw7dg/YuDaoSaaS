package cn.iocoder.yudao.module.shop.service.sale;

import cn.iocoder.yudao.framework.common.enums.CommonStatusEnum;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.common.util.json.JsonUtils;
import cn.iocoder.yudao.framework.security.core.util.SecurityFrameworkUtils;
import cn.iocoder.yudao.module.shop.controller.admin.sale.vo.ShopSaleOrderCancelReqVO;
import cn.iocoder.yudao.module.shop.controller.admin.sale.vo.ShopSaleOrderCreateReqVO;
import cn.iocoder.yudao.module.shop.controller.admin.sale.vo.ShopSaleOrderPageReqVO;
import cn.iocoder.yudao.module.shop.dal.dataobject.category.ShopCategoryDO;
import cn.iocoder.yudao.module.shop.dal.dataobject.member.ShopMemberDO;
import cn.iocoder.yudao.module.shop.dal.dataobject.point.ShopMemberPointRecordDO;
import cn.iocoder.yudao.module.shop.dal.dataobject.point.ShopPointRuleDO;
import cn.iocoder.yudao.module.shop.dal.dataobject.product.ShopProductDO;
import cn.iocoder.yudao.module.shop.dal.dataobject.product.ShopStockRecordDO;
import cn.iocoder.yudao.module.shop.dal.dataobject.sale.ShopSaleOrderDO;
import cn.iocoder.yudao.module.shop.dal.dataobject.sale.ShopSaleOrderItemDO;
import cn.iocoder.yudao.module.shop.dal.mysql.category.ShopCategoryMapper;
import cn.iocoder.yudao.module.shop.dal.mysql.member.ShopMemberMapper;
import cn.iocoder.yudao.module.shop.dal.mysql.point.ShopMemberPointRecordMapper;
import cn.iocoder.yudao.module.shop.dal.mysql.point.ShopPointRuleMapper;
import cn.iocoder.yudao.module.shop.dal.mysql.product.ShopProductMapper;
import cn.iocoder.yudao.module.shop.dal.mysql.product.ShopStockRecordMapper;
import cn.iocoder.yudao.module.shop.dal.mysql.sale.ShopSaleOrderItemMapper;
import cn.iocoder.yudao.module.shop.dal.mysql.sale.ShopSaleOrderMapper;
import cn.iocoder.yudao.module.shop.enums.point.ShopPointBizTypeEnum;
import cn.iocoder.yudao.module.shop.enums.point.ShopPointRoundingModeEnum;
import cn.iocoder.yudao.module.shop.enums.sale.ShopSaleOrderStatusEnum;
import com.mzt.logapi.context.LogRecordContext;
import com.mzt.logapi.starter.annotation.LogRecord;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.StringUtils;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

import static cn.iocoder.yudao.framework.common.exception.util.ServiceExceptionUtil.exception;
import static cn.iocoder.yudao.module.shop.enums.ErrorCodeConstants.*;
import static cn.iocoder.yudao.module.shop.enums.ShopLogRecordConstants.*;

/**
 * 出售订单 Service 实现类。
 */
@Service
public class ShopSaleOrderServiceImpl implements ShopSaleOrderService {

    private static final DateTimeFormatter NO_TIME_FORMATTER = DateTimeFormatter.ofPattern("yyyyMMddHHmmssSSS");

    @Resource
    private ShopSaleOrderMapper saleOrderMapper;
    @Resource
    private ShopSaleOrderItemMapper saleOrderItemMapper;
    @Resource
    private ShopProductMapper productMapper;
    @Resource
    private ShopCategoryMapper categoryMapper;
    @Resource
    private ShopMemberMapper memberMapper;
    @Resource
    private ShopPointRuleMapper pointRuleMapper;
    @Resource
    private ShopMemberPointRecordMapper memberPointRecordMapper;
    @Resource
    private ShopStockRecordMapper stockRecordMapper;

    @Override
    @Transactional(rollbackFor = Exception.class)
    @LogRecord(type = SHOP_SALE_ORDER_TYPE, subType = SHOP_SALE_ORDER_CREATE_SUB_TYPE, bizNo = "{{#order.id}}",
            success = "创建出售订单 {{#order.no}}，实付 {{#order.paidAmount}}")
    public Long createSaleOrder(ShopSaleOrderCreateReqVO createReqVO) {
        if (createReqVO.getItems() == null || createReqVO.getItems().isEmpty()) {
            throw exception(SHOP_SALE_ORDER_ITEM_EMPTY);
        }
        Long operatorId = getOperatorId();
        ShopMemberDO member = validateAndGetMember(createReqVO.getMemberId());
        OrderBuildResult buildResult = buildOrderItems(createReqVO.getItems());
        BigDecimal finalPaidAmount = createReqVO.getPaidAmount() != null
                ? createReqVO.getPaidAmount()
                : buildResult.paidAmount();
        BigDecimal paidAdjustmentAmount = buildResult.paidAmount().subtract(finalPaidAmount);
        validatePaidAdjustment(paidAdjustmentAmount, createReqVO.getPaidAdjustmentReason());

        ShopPointRuleDO pointRule = member != null ? pointRuleMapper.selectEnabledRuleExcludeId(null) : null;
        Integer givePoint = calculateGivePoint(finalPaidAmount, pointRule);
        String pointRuleSnapshot = pointRule != null ? JsonUtils.toJsonString(pointRule) : null;

        LocalDateTime orderTime = LocalDateTime.now();
        ShopSaleOrderDO order = new ShopSaleOrderDO();
        order.setNo(generateSaleOrderNo(orderTime));
        order.setMemberId(member != null ? member.getId() : null);
        order.setMemberNameSnapshot(member != null ? member.getName() : null);
        order.setMemberMobileSnapshot(member != null ? member.getMobile() : null);
        order.setStatus(ShopSaleOrderStatusEnum.NORMAL.getStatus());
        order.setTotalAmount(buildResult.totalAmount());
        order.setPaidAmount(finalPaidAmount);
        order.setPaidAdjustmentAmount(paidAdjustmentAmount);
        order.setPaidAdjustmentReason(StringUtils.hasText(createReqVO.getPaidAdjustmentReason())
                ? createReqVO.getPaidAdjustmentReason().trim()
                : null);
        order.setGivePoint(givePoint);
        order.setPointRuleSnapshot(pointRuleSnapshot);
        order.setOrderTime(orderTime);
        order.setOperatorId(operatorId);
        order.setRemark(createReqVO.getRemark());
        saleOrderMapper.insert(order);

        for (ShopSaleOrderItemDO item : buildResult.items()) {
            item.setOrderId(order.getId());
            saleOrderItemMapper.insert(item);
        }
        decreaseProductStock(buildResult.productCounts(), buildResult.products(), order, operatorId);
        grantMemberPoint(member, order, pointRule, givePoint, operatorId);
        LogRecordContext.putVariable("order", order);
        return order.getId();
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    @LogRecord(type = SHOP_SALE_ORDER_TYPE, subType = SHOP_SALE_ORDER_CANCEL_SUB_TYPE, bizNo = "{{#cancelReqVO.id}}",
            success = "取消出售订单 {{#cancelReqVO.id}}")
    public void cancelSaleOrder(ShopSaleOrderCancelReqVO cancelReqVO) {
        ShopSaleOrderDO order = saleOrderMapper.selectById(cancelReqVO.getId());
        if (order == null) {
            throw exception(SHOP_SALE_ORDER_NOT_EXISTS);
        }
        if (ShopSaleOrderStatusEnum.CANCELED.getStatus().equals(order.getStatus())) {
            throw exception(SHOP_SALE_ORDER_CANCELLED);
        }

        List<ShopSaleOrderItemDO> items = saleOrderItemMapper.selectListByOrderId(order.getId());
        Long operatorId = getOperatorId();
        for (ShopSaleOrderItemDO item : items) {
            productMapper.increaseStock(item.getProductId(), item.getCount());
            createStockRecord(item.getProductId(), item.getProductNameSnapshot(),
                    ShopStockBizType.SALE_CANCEL, order.getId(), order.getNo(), item.getCount(), operatorId);
        }
        rollbackMemberPoint(order, operatorId);

        ShopSaleOrderDO updateObj = new ShopSaleOrderDO();
        updateObj.setId(order.getId());
        updateObj.setStatus(ShopSaleOrderStatusEnum.CANCELED.getStatus());
        updateObj.setCancelTime(LocalDateTime.now());
        updateObj.setCancelReason(cancelReqVO.getCancelReason());
        saleOrderMapper.updateById(updateObj);
    }

    @Override
    public PageResult<ShopSaleOrderDO> getSaleOrderPage(ShopSaleOrderPageReqVO pageReqVO) {
        return saleOrderMapper.selectPage(pageReqVO);
    }

    @Override
    public ShopSaleOrderDO getSaleOrder(Long id) {
        return saleOrderMapper.selectById(id);
    }

    @Override
    public List<ShopSaleOrderItemDO> getSaleOrderItemList(Long orderId) {
        return saleOrderItemMapper.selectListByOrderId(orderId);
    }

    private ShopMemberDO validateAndGetMember(Long memberId) {
        if (memberId == null) {
            return null;
        }
        ShopMemberDO member = memberMapper.selectById(memberId);
        if (member == null) {
            throw exception(SHOP_MEMBER_NOT_EXISTS);
        }
        if (CommonStatusEnum.isDisable(member.getStatus())) {
            throw exception(SHOP_MEMBER_DISABLED, member.getName());
        }
        return member;
    }

    private OrderBuildResult buildOrderItems(List<ShopSaleOrderCreateReqVO.Item> reqItems) {
        Map<Long, Integer> productCounts = new LinkedHashMap<>();
        for (ShopSaleOrderCreateReqVO.Item reqItem : reqItems) {
            productCounts.merge(reqItem.getProductId(), reqItem.getCount(), Integer::sum);
        }

        Map<Long, ShopProductDO> products = new LinkedHashMap<>();
        for (Long productId : productCounts.keySet()) {
            ShopProductDO product = productMapper.selectById(productId);
            if (product == null) {
                throw exception(SHOP_PRODUCT_NOT_EXISTS);
            }
            if (CommonStatusEnum.isDisable(product.getStatus())) {
                throw exception(SHOP_PRODUCT_DISABLED, product.getName());
            }
            products.put(productId, product);
        }

        BigDecimal totalAmount = BigDecimal.ZERO;
        BigDecimal paidAmount = BigDecimal.ZERO;
        List<ShopSaleOrderItemDO> items = new ArrayList<>(reqItems.size());
        for (ShopSaleOrderCreateReqVO.Item reqItem : reqItems) {
            ShopProductDO product = products.get(reqItem.getProductId());
            ShopCategoryDO category = categoryMapper.selectById(product.getCategoryId());
            BigDecimal count = BigDecimal.valueOf(reqItem.getCount());
            BigDecimal saleTotalAmount = product.getSalePrice().multiply(count);
            BigDecimal actualTotalAmount = reqItem.getActualPrice().multiply(count);
            totalAmount = totalAmount.add(saleTotalAmount);
            paidAmount = paidAmount.add(actualTotalAmount);

            ShopSaleOrderItemDO item = new ShopSaleOrderItemDO();
            item.setProductId(product.getId());
            item.setProductNameSnapshot(product.getName());
            item.setProductImageSnapshot(product.getImageUrl());
            item.setCategoryIdSnapshot(product.getCategoryId());
            item.setCategoryNameSnapshot(category != null ? category.getName() : null);
            item.setSalePriceSnapshot(product.getSalePrice());
            item.setActualPrice(reqItem.getActualPrice());
            item.setCount(reqItem.getCount());
            item.setTotalAmount(actualTotalAmount);
            items.add(item);
        }
        return new OrderBuildResult(items, products, productCounts, totalAmount, paidAmount);
    }

    private void decreaseProductStock(Map<Long, Integer> productCounts, Map<Long, ShopProductDO> products,
                                      ShopSaleOrderDO order, Long operatorId) {
        for (Map.Entry<Long, Integer> entry : productCounts.entrySet()) {
            int updateCount = productMapper.decreaseStock(entry.getKey(), entry.getValue());
            if (updateCount == 0) {
                throw exception(SHOP_PRODUCT_STOCK_NOT_ENOUGH, products.get(entry.getKey()).getName());
            }
            ShopProductDO product = products.get(entry.getKey());
            createStockRecord(entry.getKey(), product != null ? product.getName() : null,
                    ShopStockBizType.SALE, order.getId(), order.getNo(), -entry.getValue(), operatorId);
        }
    }

    private void validatePaidAdjustment(BigDecimal paidAdjustmentAmount, String paidAdjustmentReason) {
        if (paidAdjustmentAmount.compareTo(BigDecimal.ZERO) != 0 && !StringUtils.hasText(paidAdjustmentReason)) {
            throw exception(SHOP_SALE_ORDER_PAID_ADJUSTMENT_REASON_REQUIRED);
        }
    }

    private void createStockRecord(Long productId, String productName, ShopStockBizType bizType,
                                   Long bizId, String bizNo, Integer stockDelta, Long operatorId) {
        ShopStockRecordDO record = new ShopStockRecordDO();
        record.setProductId(productId);
        record.setProductNameSnapshot(productName);
        record.setBizType(bizType.type);
        record.setBizId(String.valueOf(bizId));
        record.setBizNo(bizNo);
        record.setStockDelta(stockDelta);
        record.setOperatorId(operatorId);
        stockRecordMapper.insert(record);
    }

    private Integer calculateGivePoint(BigDecimal paidAmount, ShopPointRuleDO pointRule) {
        if (pointRule == null) {
            return 0;
        }
        return paidAmount.multiply(pointRule.getRate())
                .setScale(0, ShopPointRoundingModeEnum.getRoundingMode(pointRule.getRoundingMode()))
                .intValue();
    }

    private void grantMemberPoint(ShopMemberDO member, ShopSaleOrderDO order, ShopPointRuleDO pointRule,
                                  Integer givePoint, Long operatorId) {
        if (member == null || pointRule == null) {
            return;
        }
        Integer pointAfter = member.getPoint() + givePoint;
        memberMapper.adjustPoint(member.getId(), givePoint);

        ShopMemberPointRecordDO record = new ShopMemberPointRecordDO();
        record.setMemberId(member.getId());
        record.setBizType(ShopPointBizTypeEnum.SALE_ORDER.getType());
        record.setBizId(order.getId().toString());
        record.setBizNo(order.getNo());
        record.setPointDelta(givePoint);
        record.setPointAfter(pointAfter);
        record.setReason(ShopPointBizTypeEnum.SALE_ORDER.getName());
        record.setPaidAmount(order.getPaidAmount());
        record.setRuleId(pointRule.getId());
        record.setRuleName(pointRule.getName());
        record.setRuleRate(pointRule.getRate());
        record.setRoundingMode(pointRule.getRoundingMode());
        record.setRuleSnapshot(order.getPointRuleSnapshot());
        record.setOperatorId(operatorId);
        memberPointRecordMapper.insert(record);
    }

    private void rollbackMemberPoint(ShopSaleOrderDO order, Long operatorId) {
        if (order.getMemberId() == null || order.getGivePoint() == null || order.getGivePoint() == 0) {
            return;
        }
        ShopMemberDO member = memberMapper.selectById(order.getMemberId());
        if (member == null) {
            return;
        }
        Integer pointAfter = Math.max(0, member.getPoint() - order.getGivePoint());
        memberMapper.adjustPoint(member.getId(), -order.getGivePoint());

        ShopMemberPointRecordDO record = new ShopMemberPointRecordDO();
        record.setMemberId(member.getId());
        record.setBizType(ShopPointBizTypeEnum.SALE_ORDER_CANCEL.getType());
        record.setBizId(order.getId().toString());
        record.setBizNo(order.getNo());
        record.setPointDelta(-order.getGivePoint());
        record.setPointAfter(pointAfter);
        record.setReason(ShopPointBizTypeEnum.SALE_ORDER_CANCEL.getName());
        record.setPaidAmount(order.getPaidAmount());
        record.setRuleSnapshot(order.getPointRuleSnapshot());
        record.setOperatorId(operatorId);
        memberPointRecordMapper.insert(record);
    }

    String generateSaleOrderNo(LocalDateTime orderTime) {
        return "S" + orderTime.format(NO_TIME_FORMATTER);
    }

    String generateSaleOrderNo(LocalDate orderDate) {
        return generateSaleOrderNo(orderDate.atStartOfDay());
    }

    private String generateSaleOrderNo() {
        return generateSaleOrderNo(LocalDateTime.now());
    }

    private Long getOperatorId() {
        Long loginUserId = SecurityFrameworkUtils.getLoginUserId();
        return loginUserId != null ? loginUserId : 0L;
    }

    private record OrderBuildResult(List<ShopSaleOrderItemDO> items,
                                    Map<Long, ShopProductDO> products,
                                    Map<Long, Integer> productCounts,
                                    BigDecimal totalAmount,
                                    BigDecimal paidAmount) {
    }

    private enum ShopStockBizType {
        SALE(10),
        SALE_CANCEL(20);

        private final int type;

        ShopStockBizType(int type) {
            this.type = type;
        }
    }

}
