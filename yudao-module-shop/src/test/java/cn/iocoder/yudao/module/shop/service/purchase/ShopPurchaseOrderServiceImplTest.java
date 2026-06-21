package cn.iocoder.yudao.module.shop.service.purchase;

import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.module.shop.controller.admin.purchase.vo.ShopPurchaseOrderCreateReqVO;
import cn.iocoder.yudao.module.shop.controller.admin.purchase.vo.ShopPurchaseOrderPageReqVO;
import cn.iocoder.yudao.module.shop.controller.admin.purchase.vo.ShopPurchasePaymentCreateReqVO;
import cn.iocoder.yudao.module.shop.controller.admin.purchase.vo.ShopPurchasePaymentUpdateReqVO;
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
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.ArgumentCaptor;
import org.springframework.test.util.ReflectionTestUtils;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

class ShopPurchaseOrderServiceImplTest {

    private ShopPurchaseOrderMapper purchaseOrderMapper;
    private ShopPurchaseOrderItemMapper purchaseOrderItemMapper;
    private ShopSupplierMapper supplierMapper;
    private ShopProductMapper productMapper;
    private ShopStockRecordMapper stockRecordMapper;
    private ShopCategoryMapper categoryMapper;
    private ShopPurchasePaymentRecordMapper purchasePaymentRecordMapper;
    private ShopSettingService settingService;
    private ShopPurchaseOrderServiceImpl purchaseOrderService;

    @BeforeEach
    void setUp() {
        purchaseOrderMapper = mock(ShopPurchaseOrderMapper.class);
        purchaseOrderItemMapper = mock(ShopPurchaseOrderItemMapper.class);
        purchasePaymentRecordMapper = mock(ShopPurchasePaymentRecordMapper.class);
        supplierMapper = mock(ShopSupplierMapper.class);
        productMapper = mock(ShopProductMapper.class);
        stockRecordMapper = mock(ShopStockRecordMapper.class);
        categoryMapper = mock(ShopCategoryMapper.class);
        settingService = mock(ShopSettingService.class);

        purchaseOrderService = new ShopPurchaseOrderServiceImpl();
        ReflectionTestUtils.setField(purchaseOrderService, "purchaseOrderMapper", purchaseOrderMapper);
        ReflectionTestUtils.setField(purchaseOrderService, "purchaseOrderItemMapper", purchaseOrderItemMapper);
        ReflectionTestUtils.setField(purchaseOrderService, "purchasePaymentRecordMapper", purchasePaymentRecordMapper);
        ReflectionTestUtils.setField(purchaseOrderService, "supplierMapper", supplierMapper);
        ReflectionTestUtils.setField(purchaseOrderService, "productMapper", productMapper);
        ReflectionTestUtils.setField(purchaseOrderService, "stockRecordMapper", stockRecordMapper);
        ReflectionTestUtils.setField(purchaseOrderService, "categoryMapper", categoryMapper);
        ReflectionTestUtils.setField(purchaseOrderService, "settingService", settingService);
    }

    @Test
    void createPurchaseOrder_whenNewProduct_createsProductThenIncreasesStock() {
        ShopSupplierDO supplier = new ShopSupplierDO();
        supplier.setId(1L);
        supplier.setName("默认供应商");
        supplier.setStatus(0);
        supplier.setTotalPurchaseAmount(BigDecimal.ZERO);
        supplier.setDebtAmount(BigDecimal.ZERO);
        when(supplierMapper.selectById(1L)).thenReturn(supplier);

        ShopCategoryDO category = new ShopCategoryDO();
        category.setId(2L);
        when(categoryMapper.selectById(2L)).thenReturn(category);
        when(settingService.getDefaultWarningStockCount()).thenReturn(7);
        when(productMapper.insert(any(ShopProductDO.class))).thenAnswer(invocation -> {
            ShopProductDO product = invocation.getArgument(0);
            product.setId(100L);
            return 1;
        });
        when(purchaseOrderMapper.insert(any(ShopPurchaseOrderDO.class))).thenAnswer(invocation -> {
            ShopPurchaseOrderDO order = invocation.getArgument(0);
            order.setId(200L);
            return 1;
        });

        ShopPurchaseOrderCreateReqVO reqVO = new ShopPurchaseOrderCreateReqVO();
        reqVO.setSupplierId(1L);
        reqVO.setPaidAmount(BigDecimal.ZERO);
        ShopPurchaseOrderCreateReqVO.Item item = new ShopPurchaseOrderCreateReqVO.Item();
        item.setNewProductName("端午礼盒");
        item.setNewProductCategoryId(2L);
        item.setNewProductSalePrice(new BigDecimal("39.90"));
        item.setNewProductImageUrl("/product-picture/duanwu.png");
        item.setPurchasePrice(new BigDecimal("20.00"));
        item.setCount(3);
        reqVO.setItems(List.of(item));

        Long orderId = purchaseOrderService.createPurchaseOrder(reqVO);

        assertEquals(200L, orderId);
        ArgumentCaptor<ShopProductDO> productCaptor = ArgumentCaptor.forClass(ShopProductDO.class);
        verify(productMapper).insert(productCaptor.capture());
        ShopProductDO createdProduct = productCaptor.getValue();
        assertEquals("端午礼盒", createdProduct.getName());
        assertEquals(2L, createdProduct.getCategoryId());
        assertEquals(new BigDecimal("39.90"), createdProduct.getSalePrice());
        assertEquals(0, createdProduct.getStockCount());
        assertEquals(7, createdProduct.getWarningStockCount());
        verify(productMapper).increaseStock(100L, 3);
        ArgumentCaptor<ShopStockRecordDO> stockRecordCaptor = ArgumentCaptor.forClass(ShopStockRecordDO.class);
        verify(stockRecordMapper).insert(stockRecordCaptor.capture());
        assertEquals(100L, stockRecordCaptor.getValue().getProductId());
        assertEquals(3, stockRecordCaptor.getValue().getStockDelta());
        assertEquals(30, stockRecordCaptor.getValue().getBizType());

        ArgumentCaptor<ShopPurchaseOrderItemDO> itemCaptor = ArgumentCaptor.forClass(ShopPurchaseOrderItemDO.class);
        verify(purchaseOrderItemMapper).insert(itemCaptor.capture());
        assertEquals(100L, itemCaptor.getValue().getProductId());
        assertEquals("端午礼盒", itemCaptor.getValue().getProductNameSnapshot());
    }

    @Test
    void createPurchaseOrder_whenPaidAmountGreaterThanZero_createsInitialPaymentRecord() {
        ShopSupplierDO supplier = new ShopSupplierDO();
        supplier.setId(1L);
        supplier.setName("默认供应商");
        supplier.setContactName("李四");
        supplier.setPhone("13800138000");
        supplier.setAddress("批发市场 1 号");
        supplier.setStatus(0);
        supplier.setTotalPurchaseAmount(BigDecimal.ZERO);
        supplier.setDebtAmount(BigDecimal.ZERO);
        when(supplierMapper.selectById(1L)).thenReturn(supplier);

        ShopProductDO product = new ShopProductDO();
        product.setId(100L);
        product.setName("纸杯");
        product.setImageUrl("/product-picture/cup.png");
        when(productMapper.selectById(100L)).thenReturn(product);
        when(purchaseOrderMapper.insert(any(ShopPurchaseOrderDO.class))).thenAnswer(invocation -> {
            ShopPurchaseOrderDO order = invocation.getArgument(0);
            order.setId(200L);
            return 1;
        });

        LocalDateTime purchaseTime = LocalDateTime.of(2026, 6, 9, 10, 30);
        ShopPurchaseOrderCreateReqVO reqVO = new ShopPurchaseOrderCreateReqVO();
        reqVO.setSupplierId(1L);
        reqVO.setPurchaseTime(purchaseTime);
        reqVO.setPaidAmount(new BigDecimal("30.00"));
        ShopPurchaseOrderCreateReqVO.Item item = new ShopPurchaseOrderCreateReqVO.Item();
        item.setProductId(100L);
        item.setPurchasePrice(new BigDecimal("20.00"));
        item.setCount(3);
        reqVO.setItems(List.of(item));

        purchaseOrderService.createPurchaseOrder(reqVO);

        ArgumentCaptor<ShopPurchaseOrderDO> orderCaptor = ArgumentCaptor.forClass(ShopPurchaseOrderDO.class);
        verify(purchaseOrderMapper).insert(orderCaptor.capture());
        ShopPurchaseOrderDO order = orderCaptor.getValue();
        assertEquals("默认供应商", order.getSupplierNameSnapshot());
        assertEquals("李四", order.getSupplierContactNameSnapshot());
        assertEquals("13800138000", order.getSupplierPhoneSnapshot());
        assertEquals("批发市场 1 号", order.getSupplierAddressSnapshot());

        ArgumentCaptor<ShopPurchasePaymentRecordDO> paymentCaptor = ArgumentCaptor.forClass(ShopPurchasePaymentRecordDO.class);
        verify(purchasePaymentRecordMapper).insert(paymentCaptor.capture());
        ShopPurchasePaymentRecordDO payment = paymentCaptor.getValue();
        assertEquals(200L, payment.getPurchaseOrderId());
        assertEquals(1L, payment.getSupplierId());
        assertEquals(new BigDecimal("30.00"), payment.getAmount());
        assertEquals(purchaseTime, payment.getPaymentTime());
        verify(supplierMapper).adjustAmounts(1L, new BigDecimal("60.00"), new BigDecimal("30.00"));
        verify(supplierMapper, never()).updateById(any(ShopSupplierDO.class));
        assertEquals("进货首付款", payment.getRemark());
    }

    @Test
    void getPurchaseOrderPage_whenSupplierSnapshotMissing_fillsSupplierContactFields() {
        ShopPurchaseOrderDO order = new ShopPurchaseOrderDO();
        order.setId(10L);
        order.setSupplierId(1L);
        order.setSupplierNameSnapshot("默认供应商");
        when(purchaseOrderMapper.selectPage(any(ShopPurchaseOrderPageReqVO.class)))
                .thenReturn(new PageResult<>(List.of(order), 1L));

        ShopSupplierDO supplier = new ShopSupplierDO();
        supplier.setId(1L);
        supplier.setContactName("李四");
        supplier.setPhone("13800138000");
        supplier.setAddress("批发市场 1 号");
        when(supplierMapper.selectById(1L)).thenReturn(supplier);

        PageResult<ShopPurchaseOrderDO> pageResult = purchaseOrderService.getPurchaseOrderPage(new ShopPurchaseOrderPageReqVO());

        ShopPurchaseOrderDO result = pageResult.getList().get(0);
        assertEquals("李四", result.getSupplierContactNameSnapshot());
        assertEquals("13800138000", result.getSupplierPhoneSnapshot());
        assertEquals("批发市场 1 号", result.getSupplierAddressSnapshot());
    }

    @Test
    void updatePurchasePayment_adjustsOrderAndSupplierByDelta() {
        ShopPurchasePaymentRecordDO payment = new ShopPurchasePaymentRecordDO();
        payment.setId(5L);
        payment.setPurchaseOrderId(10L);
        payment.setSupplierId(1L);
        payment.setAmount(new BigDecimal("30.00"));
        when(purchasePaymentRecordMapper.selectById(5L)).thenReturn(payment);

        ShopPurchaseOrderDO order = new ShopPurchaseOrderDO();
        order.setId(10L);
        order.setSupplierId(1L);
        order.setStatus(10);
        order.setPaidAmount(new BigDecimal("30.00"));
        order.setDebtAmount(new BigDecimal("70.00"));
        when(purchaseOrderMapper.selectById(10L)).thenReturn(order);

        ShopSupplierDO supplier = new ShopSupplierDO();
        supplier.setId(1L);
        supplier.setTotalPurchaseAmount(new BigDecimal("100.00"));
        supplier.setDebtAmount(new BigDecimal("70.00"));
        when(supplierMapper.selectById(1L)).thenReturn(supplier);

        ShopPurchasePaymentUpdateReqVO reqVO = new ShopPurchasePaymentUpdateReqVO();
        reqVO.setId(5L);
        reqVO.setAmount(new BigDecimal("50.00"));
        reqVO.setRemark("改为转账");

        purchaseOrderService.updatePurchasePayment(reqVO);

        ArgumentCaptor<ShopPurchasePaymentRecordDO> paymentCaptor = ArgumentCaptor.forClass(ShopPurchasePaymentRecordDO.class);
        verify(purchasePaymentRecordMapper).updateById(paymentCaptor.capture());
        assertEquals(5L, paymentCaptor.getValue().getId());
        assertEquals(new BigDecimal("50.00"), paymentCaptor.getValue().getAmount());

        verify(purchaseOrderMapper).adjustPaymentAmounts(10L, new BigDecimal("20.00"),
                ShopPurchaseOrderStatusEnum.UNPAID.getStatus(), ShopPurchaseOrderStatusEnum.PAID.getStatus());
        verify(purchaseOrderMapper, never()).updateById(any(ShopPurchaseOrderDO.class));

        verify(supplierMapper).adjustAmounts(1L, BigDecimal.ZERO, new BigDecimal("-20.00"));
        verify(supplierMapper, never()).updateById(any(ShopSupplierDO.class));
    }

    @Test
    void createPurchasePayment_recordsPaymentTimeAndMethod() {
        ShopPurchaseOrderDO order = new ShopPurchaseOrderDO();
        order.setId(10L);
        order.setSupplierId(1L);
        order.setStatus(10);
        order.setPaidAmount(new BigDecimal("30.00"));
        order.setDebtAmount(new BigDecimal("70.00"));
        when(purchaseOrderMapper.selectById(10L)).thenReturn(order);

        ShopSupplierDO supplier = new ShopSupplierDO();
        supplier.setId(1L);
        supplier.setTotalPurchaseAmount(new BigDecimal("100.00"));
        supplier.setDebtAmount(new BigDecimal("70.00"));
        when(supplierMapper.selectById(1L)).thenReturn(supplier);

        ShopPurchasePaymentCreateReqVO reqVO = new ShopPurchasePaymentCreateReqVO();
        reqVO.setPurchaseOrderId(10L);
        reqVO.setAmount(new BigDecimal("20.00"));
        reqVO.setPaymentTime(LocalDateTime.of(2026, 6, 9, 18, 30));
        reqVO.setPaymentMethod(20);
        reqVO.setRemark("支付宝还款");

        purchaseOrderService.createPurchasePayment(reqVO);

        ArgumentCaptor<ShopPurchasePaymentRecordDO> paymentCaptor = ArgumentCaptor.forClass(ShopPurchasePaymentRecordDO.class);
        verify(purchasePaymentRecordMapper).insert(paymentCaptor.capture());
        assertEquals(LocalDateTime.of(2026, 6, 9, 18, 30), paymentCaptor.getValue().getPaymentTime());
        assertEquals(20, paymentCaptor.getValue().getPaymentMethod());
        verify(purchaseOrderMapper).adjustPaymentAmounts(10L, new BigDecimal("20.00"),
                ShopPurchaseOrderStatusEnum.UNPAID.getStatus(), ShopPurchaseOrderStatusEnum.PAID.getStatus());
        verify(supplierMapper).adjustAmounts(1L, BigDecimal.ZERO, new BigDecimal("-20.00"));
    }

    @Test
    void deletePurchasePayment_rollsBackPaidAndDebtAmounts() {
        ShopPurchasePaymentRecordDO payment = new ShopPurchasePaymentRecordDO();
        payment.setId(5L);
        payment.setPurchaseOrderId(10L);
        payment.setSupplierId(1L);
        payment.setAmount(new BigDecimal("30.00"));
        when(purchasePaymentRecordMapper.selectById(5L)).thenReturn(payment);

        ShopPurchaseOrderDO order = new ShopPurchaseOrderDO();
        order.setId(10L);
        order.setSupplierId(1L);
        order.setStatus(20);
        order.setPaidAmount(new BigDecimal("100.00"));
        order.setDebtAmount(BigDecimal.ZERO);
        when(purchaseOrderMapper.selectById(10L)).thenReturn(order);

        ShopSupplierDO supplier = new ShopSupplierDO();
        supplier.setId(1L);
        supplier.setTotalPurchaseAmount(new BigDecimal("100.00"));
        supplier.setDebtAmount(BigDecimal.ZERO);
        when(supplierMapper.selectById(1L)).thenReturn(supplier);

        purchaseOrderService.deletePurchasePayment(5L);

        verify(purchasePaymentRecordMapper).deleteById(5L);
        verify(purchaseOrderMapper).adjustPaymentAmounts(10L, new BigDecimal("-30.00"),
                ShopPurchaseOrderStatusEnum.UNPAID.getStatus(), ShopPurchaseOrderStatusEnum.PAID.getStatus());
        verify(purchaseOrderMapper, never()).updateById(any(ShopPurchaseOrderDO.class));

        verify(supplierMapper).adjustAmounts(1L, BigDecimal.ZERO, new BigDecimal("30.00"));
        verify(supplierMapper, never()).updateById(any(ShopSupplierDO.class));
    }

}
