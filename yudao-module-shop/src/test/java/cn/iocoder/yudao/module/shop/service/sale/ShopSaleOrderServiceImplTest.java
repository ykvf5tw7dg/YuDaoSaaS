package cn.iocoder.yudao.module.shop.service.sale;

import cn.iocoder.yudao.module.shop.controller.admin.sale.vo.ShopSaleOrderCreateReqVO;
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
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.ArgumentCaptor;
import org.springframework.test.util.ReflectionTestUtils;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

class ShopSaleOrderServiceImplTest {

    private ShopSaleOrderServiceImpl saleOrderService;
    private ShopSaleOrderMapper saleOrderMapper;
    private ShopSaleOrderItemMapper saleOrderItemMapper;
    private ShopProductMapper productMapper;
    private ShopCategoryMapper categoryMapper;
    private ShopMemberMapper memberMapper;
    private ShopPointRuleMapper pointRuleMapper;
    private ShopMemberPointRecordMapper memberPointRecordMapper;
    private ShopStockRecordMapper stockRecordMapper;

    @BeforeEach
    void setUp() {
        saleOrderMapper = mock(ShopSaleOrderMapper.class);
        saleOrderItemMapper = mock(ShopSaleOrderItemMapper.class);
        productMapper = mock(ShopProductMapper.class);
        categoryMapper = mock(ShopCategoryMapper.class);
        memberMapper = mock(ShopMemberMapper.class);
        pointRuleMapper = mock(ShopPointRuleMapper.class);
        memberPointRecordMapper = mock(ShopMemberPointRecordMapper.class);
        stockRecordMapper = mock(ShopStockRecordMapper.class);

        saleOrderService = new ShopSaleOrderServiceImpl();
        ReflectionTestUtils.setField(saleOrderService, "saleOrderMapper", saleOrderMapper);
        ReflectionTestUtils.setField(saleOrderService, "saleOrderItemMapper", saleOrderItemMapper);
        ReflectionTestUtils.setField(saleOrderService, "productMapper", productMapper);
        ReflectionTestUtils.setField(saleOrderService, "categoryMapper", categoryMapper);
        ReflectionTestUtils.setField(saleOrderService, "memberMapper", memberMapper);
        ReflectionTestUtils.setField(saleOrderService, "pointRuleMapper", pointRuleMapper);
        ReflectionTestUtils.setField(saleOrderService, "memberPointRecordMapper", memberPointRecordMapper);
        ReflectionTestUtils.setField(saleOrderService, "stockRecordMapper", stockRecordMapper);
    }

    @Test
    void generateSaleOrderNo_usesSalePrefixAndTimestamp() {
        LocalDateTime orderTime = LocalDateTime.of(2026, 6, 9, 10, 17, 16, 123_000_000);

        String no = saleOrderService.generateSaleOrderNo(orderTime);

        assertEquals("S20260609101716123", no);
    }

    @Test
    void generateSaleOrderNo_keepsDateOverloadForTests() {
        LocalDate orderDate = LocalDate.of(2026, 6, 9);

        String no = saleOrderService.generateSaleOrderNo(orderDate);

        assertEquals("S20260609000000000", no);
    }

    @Test
    void createSaleOrder_whenFinalPaidAmountProvided_usesItForOrderAndPoints() {
        ShopMemberDO member = new ShopMemberDO();
        member.setId(1L);
        member.setName("张三");
        member.setMobile("13800138000");
        member.setStatus(0);
        member.setPoint(5);
        when(memberMapper.selectById(1L)).thenReturn(member);

        ShopPointRuleDO pointRule = new ShopPointRuleDO();
        pointRule.setId(10L);
        pointRule.setName("会员积分");
        pointRule.setRate(new BigDecimal("2.0000"));
        pointRule.setRoundingMode(10);
        when(pointRuleMapper.selectEnabledRuleExcludeId(null)).thenReturn(pointRule);

        ShopProductDO product = new ShopProductDO();
        product.setId(100L);
        product.setName("牛奶");
        product.setCategoryId(20L);
        product.setSalePrice(new BigDecimal("10.00"));
        product.setStatus(0);
        when(productMapper.selectById(100L)).thenReturn(product);
        when(productMapper.decreaseStock(100L, 2)).thenReturn(1);

        ShopCategoryDO category = new ShopCategoryDO();
        category.setId(20L);
        category.setName("饮品");
        when(categoryMapper.selectById(20L)).thenReturn(category);
        when(saleOrderMapper.insert(any(ShopSaleOrderDO.class))).thenAnswer(invocation -> {
            ShopSaleOrderDO order = invocation.getArgument(0);
            order.setId(200L);
            return 1;
        });

        ShopSaleOrderCreateReqVO reqVO = new ShopSaleOrderCreateReqVO();
        reqVO.setMemberId(1L);
        reqVO.setPaidAmount(new BigDecimal("15.50"));
        reqVO.setPaidAdjustmentReason("manual checkout discount");
        ShopSaleOrderCreateReqVO.Item item = new ShopSaleOrderCreateReqVO.Item();
        item.setProductId(100L);
        item.setCount(2);
        item.setActualPrice(new BigDecimal("9.00"));
        reqVO.setItems(List.of(item));

        Long orderId = saleOrderService.createSaleOrder(reqVO);

        assertEquals(200L, orderId);
        ArgumentCaptor<ShopSaleOrderDO> orderCaptor = ArgumentCaptor.forClass(ShopSaleOrderDO.class);
        verify(saleOrderMapper).insert(orderCaptor.capture());
        ShopSaleOrderDO order = orderCaptor.getValue();
        assertEquals(new BigDecimal("20.00"), order.getTotalAmount());
        assertEquals(new BigDecimal("15.50"), order.getPaidAmount());
        assertEquals(new BigDecimal("2.50"), order.getPaidAdjustmentAmount());
        assertEquals("manual checkout discount", order.getPaidAdjustmentReason());
        assertEquals(31, order.getGivePoint());

        ArgumentCaptor<ShopSaleOrderItemDO> itemCaptor = ArgumentCaptor.forClass(ShopSaleOrderItemDO.class);
        verify(saleOrderItemMapper).insert(itemCaptor.capture());
        assertEquals(new BigDecimal("18.00"), itemCaptor.getValue().getTotalAmount());

        ArgumentCaptor<ShopStockRecordDO> stockRecordCaptor = ArgumentCaptor.forClass(ShopStockRecordDO.class);
        verify(stockRecordMapper).insert(stockRecordCaptor.capture());
        assertEquals(100L, stockRecordCaptor.getValue().getProductId());
        assertEquals(-2, stockRecordCaptor.getValue().getStockDelta());
        assertEquals(10, stockRecordCaptor.getValue().getBizType());

        verify(memberMapper).adjustPoint(1L, 31);
        verify(memberMapper, never()).updateById(any(ShopMemberDO.class));

        ArgumentCaptor<ShopMemberPointRecordDO> pointRecordCaptor = ArgumentCaptor.forClass(ShopMemberPointRecordDO.class);
        verify(memberPointRecordMapper).insert(pointRecordCaptor.capture());
        assertEquals(new BigDecimal("15.50"), pointRecordCaptor.getValue().getPaidAmount());
        assertEquals(31, pointRecordCaptor.getValue().getPointDelta());
    }

    @Test
    void createSaleOrder_whenFinalPaidAmountAdjustedWithoutReason_throwsException() {
        ShopProductDO product = new ShopProductDO();
        product.setId(100L);
        product.setName("milk");
        product.setCategoryId(20L);
        product.setSalePrice(new BigDecimal("10.00"));
        product.setStatus(0);
        when(productMapper.selectById(100L)).thenReturn(product);

        ShopSaleOrderCreateReqVO reqVO = new ShopSaleOrderCreateReqVO();
        reqVO.setPaidAmount(new BigDecimal("8.00"));
        ShopSaleOrderCreateReqVO.Item item = new ShopSaleOrderCreateReqVO.Item();
        item.setProductId(100L);
        item.setCount(1);
        item.setActualPrice(new BigDecimal("10.00"));
        reqVO.setItems(List.of(item));

        assertThrows(Exception.class, () -> saleOrderService.createSaleOrder(reqVO));
    }

}
