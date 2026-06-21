package cn.iocoder.yudao.module.shop.controller.admin.sale.vo;

import cn.iocoder.yudao.module.shop.controller.admin.purchase.vo.ShopPurchaseOrderPageReqVO;
import cn.iocoder.yudao.module.shop.controller.admin.purchase.vo.ShopPurchasePaymentPageReqVO;
import org.junit.jupiter.api.Test;
import org.springframework.beans.MutablePropertyValues;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.format.support.DefaultFormattingConversionService;
import org.springframework.validation.DataBinder;

import java.time.LocalDateTime;

import static cn.iocoder.yudao.framework.common.util.date.DateUtils.FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;

class ShopSaleOrderPageReqVOTest {

    @Test
    void orderTime_shouldAcceptDefaultDateTimeRangeFormat() throws Exception {
        assertDateTimeFormat(ShopSaleOrderPageReqVO.class, "orderTime");
    }

    @Test
    void orderTime_shouldBindIndexedDateTimeRange() {
        ShopSaleOrderPageReqVO reqVO = new ShopSaleOrderPageReqVO();
        DataBinder binder = new DataBinder(reqVO);
        binder.setConversionService(new DefaultFormattingConversionService());
        MutablePropertyValues values = new MutablePropertyValues();
        values.add("orderTime[0]", "2026-06-01 00:00:00");
        values.add("orderTime[1]", "2026-06-30 23:59:59");

        binder.bind(values);

        assertFalse(binder.getBindingResult().hasErrors(), binder.getBindingResult().toString());
        assertEquals(LocalDateTime.of(2026, 6, 1, 0, 0, 0), reqVO.getOrderTime()[0]);
        assertEquals(LocalDateTime.of(2026, 6, 30, 23, 59, 59), reqVO.getOrderTime()[1]);
    }

    @Test
    void purchaseTime_shouldAcceptDefaultDateTimeRangeFormat() throws Exception {
        assertDateTimeFormat(ShopPurchaseOrderPageReqVO.class, "purchaseTime");
    }

    @Test
    void paymentTime_shouldAcceptDefaultDateTimeRangeFormat() throws Exception {
        assertDateTimeFormat(ShopPurchasePaymentPageReqVO.class, "paymentTime");
    }

    private void assertDateTimeFormat(Class<?> reqVOClass, String fieldName) throws Exception {
        DateTimeFormat annotation = reqVOClass.getDeclaredField(fieldName).getAnnotation(DateTimeFormat.class);
        assertNotNull(annotation);
        assertEquals(FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND, annotation.pattern());
    }

}
