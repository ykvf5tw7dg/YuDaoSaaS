package cn.iocoder.yudao.module.shop.service.purchase;

import cn.hutool.core.util.StrUtil;
import cn.hutool.core.util.RandomUtil;
import cn.iocoder.yudao.framework.common.enums.CommonStatusEnum;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.security.core.util.SecurityFrameworkUtils;
import cn.iocoder.yudao.module.shop.controller.admin.purchase.vo.*;
import cn.iocoder.yudao.module.shop.dal.dataobject.category.ShopCategoryDO;
import cn.iocoder.yudao.module.shop.dal.dataobject.product.ShopProductDO;
import cn.iocoder.yudao.module.shop.dal.dataobject.product.ShopStockRecordDO;
import cn.iocoder.yudao.module.shop.dal.dataobject.purchase.ShopPurchaseOrderDO;
import cn.iocoder.yudao.module.shop.dal.dataobject.purchase.ShopPurchaseOrderItemDO;
import cn.iocoder.yudao.module.shop.dal.dataobject.purchase.ShopPurchasePaymentRecordDO;
import cn.iocoder.yudao.module.shop.dal.dataobject.supplier.ShopSupplierDO;
import cn.iocoder.yudao.module.shop.dal.mysql.category.ShopCategoryMapper;
import cn.iocoder.yudao.module.shop.dal.mysql.product.ShopProductMapper;
import cn.iocoder.yudao.module.shop.dal.mysql.product.ShopStockRecordMapper;
import cn.iocoder.yudao.module.shop.dal.mysql.purchase.ShopPurchaseOrderItemMapper;
import cn.iocoder.yudao.module.shop.dal.mysql.purchase.ShopPurchaseOrderMapper;
import cn.iocoder.yudao.module.shop.dal.mysql.purchase.ShopPurchasePaymentRecordMapper;
import cn.iocoder.yudao.module.shop.dal.mysql.supplier.ShopSupplierMapper;
import cn.iocoder.yudao.module.shop.enums.purchase.ShopPurchaseOrderStatusEnum;
import cn.iocoder.yudao.module.shop.service.setting.ShopSettingService;
import com.mzt.logapi.context.LogRecordContext;
import com.mzt.logapi.starter.annotation.LogRecord;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.StringUtils;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;

import static cn.iocoder.yudao.framework.common.exception.util.ServiceExceptionUtil.exception;
import static cn.iocoder.yudao.module.shop.enums.ErrorCodeConstants.*;
import static cn.iocoder.yudao.module.shop.enums.ShopLogRecordConstants.*;

/**
 * 进货记录 Service 实现类。
 */
@Service
public class ShopPurchaseOrderServiceImpl implements ShopPurchaseOrderService {

    private static final DateTimeFormatter NO_TIME_FORMATTER = DateTimeFormatter.ofPattern("yyyyMMddHHmmssSSS");

    @Resource
    private ShopPurchaseOrderMapper purchaseOrderMapper;
    @Resource
    private ShopPurchaseOrderItemMapper purchaseOrderItemMapper;
    @Resource
    private ShopPurchasePaymentRecordMapper purchasePaymentRecordMapper;
    @Resource
    private ShopSupplierMapper supplierMapper;
    @Resource
    private ShopProductMapper productMapper;
    @Resource
    private ShopStockRecordMapper stockRecordMapper;
    @Resource
    private ShopCategoryMapper categoryMapper;
    @Resource
    private ShopSettingService settingService;

    @Override
    @Transactional(rollbackFor = Exception.class)
    @LogRecord(type = SHOP_PURCHASE_ORDER_TYPE, subType = SHOP_PURCHASE_ORDER_CREATE_SUB_TYPE, bizNo = "{{#order.id}}",
            success = "创建进货订单 {{#order.no}}，合计 {{#order.totalAmount}}")
    public Long createPurchaseOrder(ShopPurchaseOrderCreateReqVO createReqVO) {
        if (createReqVO.getItems() == null || createReqVO.getItems().isEmpty()) {
            throw exception(SHOP_PURCHASE_ORDER_ITEM_EMPTY);
        }
        ShopSupplierDO supplier = validateAndGetSupplier(createReqVO.getSupplierId());
        PurchaseBuildResult buildResult = buildPurchaseItems(createReqVO.getItems());
        if (createReqVO.getPaidAmount().compareTo(buildResult.totalAmount()) > 0) {
            throw exception(SHOP_PURCHASE_ORDER_PAYMENT_AMOUNT_INVALID);
        }
        BigDecimal debtAmount = buildResult.totalAmount().subtract(createReqVO.getPaidAmount());

        Long operatorId = getOperatorId();
        ShopPurchaseOrderDO order = new ShopPurchaseOrderDO();
        order.setNo(generatePurchaseOrderNo());
        order.setSupplierId(supplier.getId());
        order.setSupplierNameSnapshot(supplier.getName());
        order.setSupplierContactNameSnapshot(supplier.getContactName());
        order.setSupplierPhoneSnapshot(supplier.getPhone());
        order.setSupplierAddressSnapshot(supplier.getAddress());
        order.setStatus(resolvePurchaseStatus(debtAmount));
        order.setPurchaseTime(createReqVO.getPurchaseTime() != null ? createReqVO.getPurchaseTime() : LocalDateTime.now());
        order.setTotalAmount(buildResult.totalAmount());
        order.setPaidAmount(createReqVO.getPaidAmount());
        order.setDebtAmount(debtAmount);
        order.setOperatorId(operatorId);
        order.setRemark(createReqVO.getRemark());
        purchaseOrderMapper.insert(order);

        createInitialPaymentRecordIfNeeded(order, createReqVO.getPaidAmount());

        for (ShopPurchaseOrderItemDO item : buildResult.items()) {
            item.setOrderId(order.getId());
            purchaseOrderItemMapper.insert(item);
            productMapper.increaseStock(item.getProductId(), item.getCount());
            createStockRecord(item.getProductId(), item.getProductNameSnapshot(),
                    ShopStockBizType.PURCHASE, order.getId(), order.getNo(), item.getCount(), operatorId);
        }
        updateSupplierAmount(supplier, buildResult.totalAmount(), debtAmount);
        LogRecordContext.putVariable("order", order);
        return order.getId();
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    @LogRecord(type = SHOP_PURCHASE_ORDER_TYPE, subType = SHOP_PURCHASE_ORDER_CANCEL_SUB_TYPE, bizNo = "{{#cancelReqVO.id}}",
            success = "取消进货订单 {{#cancelReqVO.id}}")
    public void cancelPurchaseOrder(ShopPurchaseOrderCancelReqVO cancelReqVO) {
        ShopPurchaseOrderDO order = purchaseOrderMapper.selectById(cancelReqVO.getId());
        if (order == null) {
            throw exception(SHOP_PURCHASE_ORDER_NOT_EXISTS);
        }
        if (ShopPurchaseOrderStatusEnum.CANCELED.getStatus().equals(order.getStatus())) {
            throw exception(SHOP_PURCHASE_ORDER_CANCELLED);
        }

        List<ShopPurchaseOrderItemDO> items = purchaseOrderItemMapper.selectListByOrderId(order.getId());
        Long operatorId = getOperatorId();
        for (ShopPurchaseOrderItemDO item : items) {
            int updateCount = productMapper.decreaseStock(item.getProductId(), item.getCount());
            if (updateCount == 0) {
                throw exception(SHOP_PRODUCT_STOCK_NOT_ENOUGH, item.getProductNameSnapshot());
            }
            createStockRecord(item.getProductId(), item.getProductNameSnapshot(),
                    ShopStockBizType.PURCHASE_CANCEL, order.getId(), order.getNo(), -item.getCount(), operatorId);
        }

        ShopSupplierDO supplier = supplierMapper.selectById(order.getSupplierId());
        if (supplier != null) {
            updateSupplierAmount(supplier, order.getTotalAmount().negate(), order.getDebtAmount().negate());
        }
        ShopPurchaseOrderDO updateObj = new ShopPurchaseOrderDO();
        updateObj.setId(order.getId());
        updateObj.setStatus(ShopPurchaseOrderStatusEnum.CANCELED.getStatus());
        updateObj.setCancelTime(LocalDateTime.now());
        updateObj.setCancelReason(cancelReqVO.getCancelReason());
        purchaseOrderMapper.updateById(updateObj);
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    @LogRecord(type = SHOP_PURCHASE_PAYMENT_TYPE, subType = SHOP_PURCHASE_PAYMENT_CREATE_SUB_TYPE, bizNo = "{{#payment.id}}",
            success = "新增进货还款 {{#payment.id}}，金额 {{#createReqVO.amount}}")
    public Long createPurchasePayment(ShopPurchasePaymentCreateReqVO createReqVO) {
        ShopPurchaseOrderDO order = purchaseOrderMapper.selectById(createReqVO.getPurchaseOrderId());
        if (order == null) {
            throw exception(SHOP_PURCHASE_ORDER_NOT_EXISTS);
        }
        if (ShopPurchaseOrderStatusEnum.CANCELED.getStatus().equals(order.getStatus())) {
            throw exception(SHOP_PURCHASE_ORDER_CANCELLED);
        }
        if (createReqVO.getAmount().compareTo(order.getDebtAmount()) > 0) {
            throw exception(SHOP_PURCHASE_ORDER_PAYMENT_AMOUNT_INVALID);
        }

        ShopPurchasePaymentRecordDO payment = new ShopPurchasePaymentRecordDO();
        payment.setPurchaseOrderId(order.getId());
        payment.setSupplierId(order.getSupplierId());
        payment.setAmount(createReqVO.getAmount());
        payment.setPaymentTime(createReqVO.getPaymentTime() != null ? createReqVO.getPaymentTime() : LocalDateTime.now());
        payment.setPaymentMethod(createReqVO.getPaymentMethod());
        payment.setOperatorId(getOperatorId());
        payment.setRemark(createReqVO.getRemark());
        purchasePaymentRecordMapper.insert(payment);

        applyPaymentDelta(order, createReqVO.getAmount());
        LogRecordContext.putVariable("payment", payment);
        return payment.getId();
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    @LogRecord(type = SHOP_PURCHASE_PAYMENT_TYPE, subType = SHOP_PURCHASE_PAYMENT_UPDATE_SUB_TYPE, bizNo = "{{#updateReqVO.id}}",
            success = "修改进货还款 {{#updateReqVO.id}}，金额 {{#updateReqVO.amount}}")
    public void updatePurchasePayment(ShopPurchasePaymentUpdateReqVO updateReqVO) {
        ShopPurchasePaymentRecordDO payment = purchasePaymentRecordMapper.selectById(updateReqVO.getId());
        if (payment == null) {
            throw exception(SHOP_PURCHASE_PAYMENT_NOT_EXISTS);
        }
        ShopPurchaseOrderDO order = validateAndGetActivePurchaseOrder(payment.getPurchaseOrderId());
        BigDecimal maxAllowedAmount = order.getDebtAmount().add(payment.getAmount());
        if (updateReqVO.getAmount().compareTo(maxAllowedAmount) > 0) {
            throw exception(SHOP_PURCHASE_ORDER_PAYMENT_AMOUNT_INVALID);
        }

        BigDecimal deltaAmount = updateReqVO.getAmount().subtract(payment.getAmount());
        ShopPurchasePaymentRecordDO updatePayment = new ShopPurchasePaymentRecordDO();
        updatePayment.setId(payment.getId());
        updatePayment.setAmount(updateReqVO.getAmount());
        updatePayment.setPaymentTime(updateReqVO.getPaymentTime() != null ? updateReqVO.getPaymentTime() : payment.getPaymentTime());
        updatePayment.setPaymentMethod(updateReqVO.getPaymentMethod());
        updatePayment.setRemark(updateReqVO.getRemark());
        purchasePaymentRecordMapper.updateById(updatePayment);

        applyPaymentDelta(order, deltaAmount);
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    @LogRecord(type = SHOP_PURCHASE_PAYMENT_TYPE, subType = SHOP_PURCHASE_PAYMENT_DELETE_SUB_TYPE, bizNo = "{{#id}}",
            success = "删除进货还款 {{#id}}")
    public void deletePurchasePayment(Long id) {
        ShopPurchasePaymentRecordDO payment = purchasePaymentRecordMapper.selectById(id);
        if (payment == null) {
            throw exception(SHOP_PURCHASE_PAYMENT_NOT_EXISTS);
        }
        ShopPurchaseOrderDO order = validateAndGetActivePurchaseOrder(payment.getPurchaseOrderId());
        purchasePaymentRecordMapper.deleteById(id);
        applyPaymentDelta(order, payment.getAmount().negate());
    }

    @Override
    public PageResult<ShopPurchaseOrderDO> getPurchaseOrderPage(ShopPurchaseOrderPageReqVO pageReqVO) {
        PageResult<ShopPurchaseOrderDO> pageResult = purchaseOrderMapper.selectPage(pageReqVO);
        fillMissingSupplierSnapshots(pageResult.getList());
        return pageResult;
    }

    @Override
    public ShopPurchaseOrderDO getPurchaseOrder(Long id) {
        ShopPurchaseOrderDO order = purchaseOrderMapper.selectById(id);
        fillMissingSupplierSnapshot(order);
        return order;
    }

    @Override
    public List<ShopPurchaseOrderItemDO> getPurchaseOrderItemList(Long orderId) {
        return purchaseOrderItemMapper.selectListByOrderId(orderId);
    }

    @Override
    public PageResult<ShopPurchasePaymentRecordDO> getPurchasePaymentPage(ShopPurchasePaymentPageReqVO pageReqVO) {
        return purchasePaymentRecordMapper.selectPage(pageReqVO);
    }

    private ShopPurchaseOrderDO validateAndGetActivePurchaseOrder(Long id) {
        ShopPurchaseOrderDO order = purchaseOrderMapper.selectById(id);
        if (order == null) {
            throw exception(SHOP_PURCHASE_ORDER_NOT_EXISTS);
        }
        if (ShopPurchaseOrderStatusEnum.CANCELED.getStatus().equals(order.getStatus())) {
            throw exception(SHOP_PURCHASE_ORDER_CANCELLED);
        }
        return order;
    }

    private void fillMissingSupplierSnapshots(List<ShopPurchaseOrderDO> orders) {
        if (orders == null || orders.isEmpty()) {
            return;
        }
        orders.forEach(this::fillMissingSupplierSnapshot);
    }

    private void fillMissingSupplierSnapshot(ShopPurchaseOrderDO order) {
        if (order == null || order.getSupplierId() == null) {
            return;
        }
        if (StringUtils.hasText(order.getSupplierContactNameSnapshot())
                && StringUtils.hasText(order.getSupplierPhoneSnapshot())
                && StringUtils.hasText(order.getSupplierAddressSnapshot())) {
            return;
        }
        ShopSupplierDO supplier = supplierMapper.selectById(order.getSupplierId());
        if (supplier == null) {
            return;
        }
        if (!StringUtils.hasText(order.getSupplierContactNameSnapshot())) {
            order.setSupplierContactNameSnapshot(supplier.getContactName());
        }
        if (!StringUtils.hasText(order.getSupplierPhoneSnapshot())) {
            order.setSupplierPhoneSnapshot(supplier.getPhone());
        }
        if (!StringUtils.hasText(order.getSupplierAddressSnapshot())) {
            order.setSupplierAddressSnapshot(supplier.getAddress());
        }
    }

    private ShopSupplierDO validateAndGetSupplier(Long supplierId) {
        ShopSupplierDO supplier = supplierMapper.selectById(supplierId);
        if (supplier == null) {
            throw exception(SHOP_SUPPLIER_NOT_EXISTS);
        }
        if (CommonStatusEnum.isDisable(supplier.getStatus())) {
            throw exception(SHOP_SUPPLIER_DISABLED, supplier.getName());
        }
        return supplier;
    }

    private PurchaseBuildResult buildPurchaseItems(List<ShopPurchaseOrderCreateReqVO.Item> reqItems) {
        BigDecimal totalAmount = BigDecimal.ZERO;
        List<ShopPurchaseOrderItemDO> items = new ArrayList<>(reqItems.size());
        for (ShopPurchaseOrderCreateReqVO.Item reqItem : reqItems) {
            ShopProductDO product = resolvePurchaseProduct(reqItem);
            BigDecimal itemTotalAmount = reqItem.getPurchasePrice().multiply(BigDecimal.valueOf(reqItem.getCount()));
            totalAmount = totalAmount.add(itemTotalAmount);

            ShopPurchaseOrderItemDO item = new ShopPurchaseOrderItemDO();
            item.setProductId(product.getId());
            item.setProductNameSnapshot(product.getName());
            item.setProductImageSnapshot(product.getImageUrl());
            item.setPurchasePrice(reqItem.getPurchasePrice());
            item.setCount(reqItem.getCount());
            item.setTotalAmount(itemTotalAmount);
            items.add(item);
        }
        return new PurchaseBuildResult(items, totalAmount);
    }

    private void createInitialPaymentRecordIfNeeded(ShopPurchaseOrderDO order, BigDecimal paidAmount) {
        if (paidAmount.compareTo(BigDecimal.ZERO) <= 0) {
            return;
        }
        ShopPurchasePaymentRecordDO payment = new ShopPurchasePaymentRecordDO();
        payment.setPurchaseOrderId(order.getId());
        payment.setSupplierId(order.getSupplierId());
        payment.setAmount(paidAmount);
        payment.setPaymentTime(order.getPurchaseTime());
        payment.setOperatorId(order.getOperatorId());
        payment.setRemark("进货首付款");
        purchasePaymentRecordMapper.insert(payment);
    }

    private ShopProductDO resolvePurchaseProduct(ShopPurchaseOrderCreateReqVO.Item reqItem) {
        if (reqItem.getProductId() != null) {
            ShopProductDO product = productMapper.selectById(reqItem.getProductId());
            if (product == null) {
                throw exception(SHOP_PRODUCT_NOT_EXISTS);
            }
            return product;
        }
        if (StrUtil.isBlank(reqItem.getNewProductName())
                || reqItem.getNewProductCategoryId() == null
                || reqItem.getNewProductSalePrice() == null) {
            throw exception(SHOP_PURCHASE_ORDER_ITEM_PRODUCT_INVALID);
        }
        ShopCategoryDO category = categoryMapper.selectById(reqItem.getNewProductCategoryId());
        if (category == null) {
            throw exception(SHOP_CATEGORY_NOT_EXISTS);
        }

        ShopProductDO product = new ShopProductDO();
        product.setImageUrl(reqItem.getNewProductImageUrl());
        product.setName(reqItem.getNewProductName());
        product.setCategoryId(reqItem.getNewProductCategoryId());
        product.setSalePrice(reqItem.getNewProductSalePrice());
        product.setStockCount(0);
        product.setWarningStockCount(settingService.getDefaultWarningStockCount());
        product.setStatus(CommonStatusEnum.ENABLE.getStatus());
        product.setSort(0);
        productMapper.insert(product);
        return product;
    }

    private void updateSupplierAmount(ShopSupplierDO supplier, BigDecimal totalPurchaseDelta, BigDecimal debtDelta) {
        supplierMapper.adjustAmounts(supplier.getId(), totalPurchaseDelta, debtDelta);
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

    private void applyPaymentDelta(ShopPurchaseOrderDO order, BigDecimal deltaAmount) {
        purchaseOrderMapper.adjustPaymentAmounts(order.getId(), deltaAmount,
                ShopPurchaseOrderStatusEnum.UNPAID.getStatus(), ShopPurchaseOrderStatusEnum.PAID.getStatus());

        ShopSupplierDO supplier = supplierMapper.selectById(order.getSupplierId());
        if (supplier != null) {
            updateSupplierAmount(supplier, BigDecimal.ZERO, deltaAmount.negate());
        }
    }

    private Integer resolvePurchaseStatus(BigDecimal debtAmount) {
        return debtAmount.compareTo(BigDecimal.ZERO) > 0
                ? ShopPurchaseOrderStatusEnum.UNPAID.getStatus()
                : ShopPurchaseOrderStatusEnum.PAID.getStatus();
    }

    private String generatePurchaseOrderNo() {
        return "JH" + LocalDateTime.now().format(NO_TIME_FORMATTER) + RandomUtil.randomNumbers(3);
    }

    private Long getOperatorId() {
        Long loginUserId = SecurityFrameworkUtils.getLoginUserId();
        return loginUserId != null ? loginUserId : 0L;
    }

    private record PurchaseBuildResult(List<ShopPurchaseOrderItemDO> items, BigDecimal totalAmount) {
    }

    private enum ShopStockBizType {
        PURCHASE(30),
        PURCHASE_CANCEL(40);

        private final int type;

        ShopStockBizType(int type) {
            this.type = type;
        }
    }

}
