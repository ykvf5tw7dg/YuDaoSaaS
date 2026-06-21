package cn.iocoder.yudao.module.shop.service.dashboard;

import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.tenant.core.context.TenantContextHolder;
import cn.iocoder.yudao.module.shop.controller.admin.dashboard.vo.ShopDashboardActiveSaleOrderPageReqVO;
import cn.iocoder.yudao.module.shop.controller.admin.dashboard.vo.ShopDashboardSaleTrendReqVO;
import cn.iocoder.yudao.module.shop.controller.admin.dashboard.vo.ShopDashboardSaleTrendRespVO;
import cn.iocoder.yudao.module.shop.controller.admin.dashboard.vo.ShopDashboardSummaryRespVO;
import cn.iocoder.yudao.module.shop.controller.admin.dashboard.vo.ShopDashboardWarningProductPageReqVO;
import cn.iocoder.yudao.module.shop.controller.admin.dashboard.vo.ShopDashboardWarningProductRespVO;
import cn.iocoder.yudao.module.shop.controller.admin.sale.vo.ShopSaleOrderRespVO;
import cn.iocoder.yudao.module.shop.controller.admin.setting.vo.ShopSettingRespVO;
import cn.iocoder.yudao.module.shop.controller.admin.setting.vo.ShopSettingSaveReqVO;
import cn.iocoder.yudao.module.shop.service.setting.ShopSettingService;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.datasource.DriverManagerDataSource;
import org.springframework.test.util.ReflectionTestUtils;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.temporal.TemporalAdjusters;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

class ShopDashboardServiceImplTest {

    private JdbcTemplate jdbcTemplate;
    private ShopDashboardServiceImpl dashboardService;

    @BeforeEach
    void setUp() {
        DriverManagerDataSource dataSource = new DriverManagerDataSource();
        dataSource.setDriverClassName("org.h2.Driver");
        dataSource.setUrl("jdbc:h2:mem:shop_dashboard;MODE=MYSQL;DATABASE_TO_UPPER=false;DB_CLOSE_DELAY=-1;NON_KEYWORDS=value");
        jdbcTemplate = new JdbcTemplate(dataSource);
        dashboardService = new ShopDashboardServiceImpl();
        ReflectionTestUtils.setField(dashboardService, "jdbcTemplate", jdbcTemplate);
        ReflectionTestUtils.setField(dashboardService, "settingService", new ShopSettingService() {
            @Override
            public ShopSettingRespVO getSetting() {
                ShopSettingRespVO respVO = new ShopSettingRespVO();
                respVO.setWarningStockCount(5);
                return respVO;
            }

            @Override
            public void updateSetting(ShopSettingSaveReqVO updateReqVO) {
            }

            @Override
            public Integer getDefaultWarningStockCount() {
                return 5;
            }

            @Override
            public void updateDefaultWarningStockCount(Integer warningStockCount) {
            }
        });
        createTables();
        TenantContextHolder.setTenantId(1L);
    }

    @AfterEach
    void tearDown() {
        TenantContextHolder.clear();
    }

    @Test
    void getDashboardData_onlyReturnsCurrentTenantData() {
        LocalDate today = LocalDate.now();
        insertCategory(11L, 1L, "租户一分类");
        insertCategory(12L, 2L, "租户二分类");
        insertProduct(1L, 1L, "租户一预警商品", 11L, 1, 5, 0);
        insertProduct(2L, 2L, "租户二预警商品", 12L, 2, 5, 0);
        insertMember(1L, 1L, "租户一会员", "13800000001", 0);
        insertMember(2L, 2L, "租户二会员", "13800000002", 0);
        insertSaleOrder(1L, 1L, "SO-T1", new BigDecimal("100.00"), today.atTime(10, 0), 10, 0);
        insertSaleOrder(2L, 2L, "SO-T2", new BigDecimal("30.00"), today.atTime(11, 0), 10, 0);
        TenantContextHolder.setTenantId(2L);

        ShopDashboardSummaryRespVO summary = dashboardService.getSummary();
        PageResult<ShopDashboardWarningProductRespVO> warningPage = dashboardService.getWarningProductPage(pageReq());
        List<ShopDashboardSaleTrendRespVO> trend = dashboardService.getSaleTrend(new ShopDashboardSaleTrendReqVO());
        PageResult<ShopSaleOrderRespVO> activeOrders = dashboardService.getActiveSaleOrderPage(activeOrderPageReq());

        assertEquals(1L, summary.getProductCount());
        assertEquals(1L, summary.getMemberCount());
        assertEquals(new BigDecimal("30.00"), summary.getTodaySaleAmount());
        assertEquals(1L, warningPage.getTotal());
        assertEquals("租户二预警商品", warningPage.getList().get(0).getName());
        assertEquals("租户二分类", warningPage.getList().get(0).getCategoryName());
        ShopDashboardSaleTrendRespVO todayPoint = trend.stream()
                .filter(item -> today.toString().equals(item.getDate()))
                .findFirst()
                .orElseThrow();
        assertEquals(new BigDecimal("30.00"), todayPoint.getSaleAmount());
        assertEquals(1L, todayPoint.getOrderCount());
        assertEquals(1L, activeOrders.getTotal());
        assertEquals("SO-T2", activeOrders.getList().get(0).getNo());
    }

    @Test
    void getSummary_returnsSalesPeriodsAndCardMetricsOnly() {
        LocalDate today = LocalDate.now();
        insertProduct(1L, "预警商品", 3, 5, 0);
        insertProduct(2L, "正常商品", 30, 5, 0);
        insertMember(1L, "张三", "13800000001", 0);
        insertMember(2L, "李四", "13800000002", 0);
        insertSaleOrder(1L, "SO-001", new BigDecimal("100.00"), today.atTime(10, 0), 10, 0);
        insertSaleOrder(2L, "SO-002", new BigDecimal("200.00"), today.minusDays(1).atTime(10, 0), 10, 0);
        insertSaleOrder(3L, "SO-003", new BigDecimal("300.00"),
                today.with(today.getMonth().firstMonthOfQuarter()).withDayOfMonth(1).plusDays(1).atTime(10, 0), 10, 0);
        insertSaleOrder(4L, "SO-004", new BigDecimal("400.00"), today.withDayOfYear(15).atTime(10, 0), 10, 0);
        insertSaleOrder(5L, "SO-005", new BigDecimal("999.00"), today.atTime(11, 0), 20, 0);

        ShopDashboardSummaryRespVO summary = dashboardService.getSummary();

        assertEquals(2L, summary.getProductCount());
        assertEquals(2L, summary.getMemberCount());
        assertEquals(new BigDecimal("100.00"), summary.getTodaySaleAmount());
        assertEquals(new BigDecimal("300.00"), summary.getMonthSaleAmount());
        assertEquals(new BigDecimal("600.00"), summary.getQuarterSaleAmount());
        assertEquals(new BigDecimal("1000.00"), summary.getYearSaleAmount());
        assertEquals(today.with(today.getMonth().firstMonthOfQuarter()).withDayOfMonth(1), summary.getQuarterBeginDate());
        assertEquals(today.with(today.getMonth().firstMonthOfQuarter()).plusMonths(2)
                .with(TemporalAdjusters.lastDayOfMonth()), summary.getQuarterEndDate());
    }

    @Test
    void getWarningProductPage_returnsOnlyWarningProductsWithPagination() {
        insertProduct(1L, "严重预警", 1, 5, 0);
        insertProduct(2L, "等于预警", 5, 5, 0);
        insertProduct(3L, "库存充足", 6, 5, 0);
        ShopDashboardWarningProductPageReqVO reqVO = new ShopDashboardWarningProductPageReqVO();
        reqVO.setPageNo(1);
        reqVO.setPageSize(10);

        PageResult<ShopDashboardWarningProductRespVO> page = dashboardService.getWarningProductPage(reqVO);

        assertEquals(2L, page.getTotal());
        assertEquals(List.of("严重预警", "等于预警"), page.getList().stream()
                .map(ShopDashboardWarningProductRespVO::getName).toList());
    }

    @Test
    void getSaleTrend_returnsLastThirtyDaysSalesAmountAndOrderCount() {
        LocalDate today = LocalDate.now();
        insertSaleOrder(1L, "SO-001", new BigDecimal("100.00"), today.atTime(10, 0), 10, 0);
        insertSaleOrder(2L, "SO-002", new BigDecimal("50.00"), today.atTime(12, 0), 10, 0);
        insertSaleOrder(3L, "SO-003", new BigDecimal("80.00"), today.minusDays(1).atTime(10, 0), 10, 0);
        insertSaleOrder(4L, "SO-004", new BigDecimal("999.00"), today.minusDays(31).atTime(10, 0), 10, 0);
        insertSaleOrder(5L, "SO-005", new BigDecimal("999.00"), today.atTime(13, 0), 20, 0);

        List<ShopDashboardSaleTrendRespVO> trend = dashboardService.getSaleTrend(new ShopDashboardSaleTrendReqVO());

        ShopDashboardSaleTrendRespVO todayPoint = trend.stream()
                .filter(item -> today.toString().equals(item.getDate()))
                .findFirst()
                .orElseThrow();
        assertEquals(new BigDecimal("150.00"), todayPoint.getSaleAmount());
        assertEquals(2L, todayPoint.getOrderCount());
        assertTrue(trend.stream().noneMatch(item -> today.minusDays(31).toString().equals(item.getDate())));
    }

    @Test
    void getSaleTrend_whenScopeYear_returnsMonthlySalesAmountAndOrderCount() {
        insertSaleOrder(1L, "SO-JAN-1", new BigDecimal("100.00"),
                LocalDate.of(2026, 1, 9).atTime(10, 0), 10, 0);
        insertSaleOrder(2L, "SO-JAN-2", new BigDecimal("50.00"),
                LocalDate.of(2026, 1, 20).atTime(10, 0), 10, 0);
        insertSaleOrder(3L, "SO-FEB", new BigDecimal("80.00"),
                LocalDate.of(2026, 2, 1).atTime(10, 0), 10, 0);
        insertSaleOrder(4L, "SO-OTHER-YEAR", new BigDecimal("999.00"),
                LocalDate.of(2025, 12, 31).atTime(10, 0), 10, 0);
        ShopDashboardSaleTrendReqVO reqVO = new ShopDashboardSaleTrendReqVO();
        reqVO.setScope("year");
        reqVO.setYear(2026);

        List<ShopDashboardSaleTrendRespVO> trend = dashboardService.getSaleTrend(reqVO);

        assertEquals(12, trend.size());
        assertEquals("2026-01", trend.get(0).getDate());
        assertEquals(new BigDecimal("150.00"), trend.get(0).getSaleAmount());
        assertEquals(2L, trend.get(0).getOrderCount());
        assertEquals("2026-02", trend.get(1).getDate());
        assertEquals(new BigDecimal("80.00"), trend.get(1).getSaleAmount());
        assertEquals(1L, trend.get(1).getOrderCount());
    }

    @Test
    void getActiveSaleOrderPage_returnsNormalOrdersInRecentMonth() {
        LocalDate today = LocalDate.now();
        insertSaleOrder(1L, "SO-OLD", new BigDecimal("100.00"), today.minusDays(40).atTime(10, 0), 10, 0);
        insertSaleOrder(2L, "SO-CANCEL", new BigDecimal("100.00"), today.atTime(10, 0), 20, 0);
        insertSaleOrder(3L, "SO-NEW", new BigDecimal("100.00"), today.atTime(11, 0), 10, 0);
        ShopDashboardActiveSaleOrderPageReqVO reqVO = new ShopDashboardActiveSaleOrderPageReqVO();
        reqVO.setPageNo(1);
        reqVO.setPageSize(10);

        PageResult<ShopSaleOrderRespVO> page = dashboardService.getActiveSaleOrderPage(reqVO);

        assertEquals(1L, page.getTotal());
        assertEquals("SO-NEW", page.getList().get(0).getNo());
    }

    @Test
    void getActiveSaleOrderPage_whenYearAndMonthProvided_returnsSelectedMonthOrders() {
        insertSaleOrder(1L, "SO-MAY", new BigDecimal("100.00"), LocalDate.of(2026, 5, 31).atTime(23, 0), 10, 0);
        insertSaleOrder(2L, "SO-JUNE", new BigDecimal("100.00"), LocalDate.of(2026, 6, 1).atTime(9, 0), 10, 0);
        insertSaleOrder(3L, "SO-JULY", new BigDecimal("100.00"), LocalDate.of(2026, 7, 1).atTime(0, 0), 10, 0);
        ShopDashboardActiveSaleOrderPageReqVO reqVO = new ShopDashboardActiveSaleOrderPageReqVO();
        reqVO.setPageNo(1);
        reqVO.setPageSize(10);
        reqVO.setScope("month");
        reqVO.setYear(2026);
        reqVO.setMonth(6);

        PageResult<ShopSaleOrderRespVO> page = dashboardService.getActiveSaleOrderPage(reqVO);

        assertEquals(1L, page.getTotal());
        assertEquals("SO-JUNE", page.getList().get(0).getNo());
    }

    private void createTables() {
        jdbcTemplate.execute("DROP TABLE IF EXISTS shop_sale_order_item");
        jdbcTemplate.execute("DROP TABLE IF EXISTS shop_sale_order");
        jdbcTemplate.execute("DROP TABLE IF EXISTS shop_member");
        jdbcTemplate.execute("DROP TABLE IF EXISTS shop_product");
        jdbcTemplate.execute("DROP TABLE IF EXISTS shop_category");
        jdbcTemplate.execute("""
                CREATE TABLE shop_category (
                  id bigint PRIMARY KEY,
                  name varchar(100),
                  tenant_id bigint DEFAULT 1,
                  deleted boolean
                )
                """);
        jdbcTemplate.update("INSERT INTO shop_category(id, name, deleted) VALUES (1, '默认分类', false)");
        jdbcTemplate.execute("""
                CREATE TABLE shop_product (
                  id bigint PRIMARY KEY,
                  image_url varchar(512),
                  name varchar(100),
                  category_id bigint,
                  sale_price decimal(18,2),
                  stock_count int,
                  warning_stock_count int,
                  status tinyint,
                  create_time datetime,
                  tenant_id bigint DEFAULT 1,
                  deleted boolean
                )
                """);
        jdbcTemplate.execute("""
                CREATE TABLE shop_member (
                  id bigint PRIMARY KEY,
                  name varchar(100),
                  mobile varchar(20),
                  point int,
                  status tinyint,
                  create_time datetime,
                  tenant_id bigint DEFAULT 1,
                  deleted boolean
                )
                """);
        jdbcTemplate.execute("""
                CREATE TABLE shop_sale_order (
                  id bigint PRIMARY KEY,
                  no varchar(64),
                  member_id bigint,
                  member_name_snapshot varchar(100),
                  member_mobile_snapshot varchar(20),
                  status tinyint,
                  total_amount decimal(18,2),
                  paid_amount decimal(18,2),
                  give_point int,
                  point_rule_snapshot text,
                  order_time datetime,
                  create_time datetime,
                  tenant_id bigint DEFAULT 1,
                  deleted boolean
                )
                """);
        jdbcTemplate.execute("""
                CREATE TABLE shop_sale_order_item (
                  id bigint AUTO_INCREMENT PRIMARY KEY,
                  order_id bigint,
                  product_id bigint,
                  product_name_snapshot varchar(100),
                  count int,
                  tenant_id bigint DEFAULT 1,
                  deleted boolean
                )
                """);
    }

    private void insertProduct(Long id, String name, Integer stockCount, Integer warningStockCount, Integer status) {
        insertProduct(id, 1L, name, 1L, stockCount, warningStockCount, status);
    }

    private void insertProduct(Long id, Long tenantId, String name, Long categoryId,
                               Integer stockCount, Integer warningStockCount, Integer status) {
        jdbcTemplate.update("""
                        INSERT INTO shop_product(id, image_url, name, sale_price, stock_count, warning_stock_count,
                          category_id, status, create_time, tenant_id, deleted)
                        VALUES (?, ?, ?, 10.00, ?, ?, ?, ?, NOW(), ?, false)
                        """,
                id, "https://example.com/" + id + ".png", name, stockCount, warningStockCount,
                categoryId, status, tenantId);
    }

    private void insertMember(Long id, String name, String mobile, Integer status) {
        insertMember(id, 1L, name, mobile, status);
    }

    private void insertMember(Long id, Long tenantId, String name, String mobile, Integer status) {
        jdbcTemplate.update("""
                        INSERT INTO shop_member(id, name, mobile, point, status, create_time, tenant_id, deleted)
                        VALUES (?, ?, ?, 0, ?, NOW(), ?, false)
                        """,
                id, name, mobile, status, tenantId);
    }

    private void insertSaleOrder(Long id, String no, BigDecimal paidAmount, LocalDateTime orderTime,
                                 Integer status, Integer deleted) {
        insertSaleOrder(id, 1L, no, paidAmount, orderTime, status, deleted);
    }

    private void insertSaleOrder(Long id, Long tenantId, String no, BigDecimal paidAmount, LocalDateTime orderTime,
                                 Integer status, Integer deleted) {
        jdbcTemplate.update("""
                        INSERT INTO shop_sale_order(id, no, member_id, member_name_snapshot, member_mobile_snapshot,
                          status, total_amount, paid_amount, give_point, point_rule_snapshot, order_time, create_time,
                          tenant_id, deleted)
                        VALUES (?, ?, NULL, NULL, NULL, ?, ?, ?, 0, NULL, ?, ?, ?, ?)
                        """,
                id, no, status, paidAmount, paidAmount, orderTime, orderTime, tenantId, deleted != 0);
        jdbcTemplate.update("""
                        INSERT INTO shop_sale_order_item(order_id, product_id, product_name_snapshot, count, deleted)
                        VALUES (?, ?, ?, 1, false)
                        """,
                id, id, "商品" + id);
    }

    private void insertCategory(Long id, Long tenantId, String name) {
        jdbcTemplate.update("INSERT INTO shop_category(id, name, tenant_id, deleted) VALUES (?, ?, ?, false)",
                id, name, tenantId);
    }

    private ShopDashboardWarningProductPageReqVO pageReq() {
        ShopDashboardWarningProductPageReqVO reqVO = new ShopDashboardWarningProductPageReqVO();
        reqVO.setPageNo(1);
        reqVO.setPageSize(10);
        return reqVO;
    }

    private ShopDashboardActiveSaleOrderPageReqVO activeOrderPageReq() {
        ShopDashboardActiveSaleOrderPageReqVO reqVO = new ShopDashboardActiveSaleOrderPageReqVO();
        reqVO.setPageNo(1);
        reqVO.setPageSize(10);
        return reqVO;
    }

}
