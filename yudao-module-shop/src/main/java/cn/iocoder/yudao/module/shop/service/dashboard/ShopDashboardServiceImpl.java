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
import cn.iocoder.yudao.module.shop.service.setting.ShopSettingService;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;

import jakarta.annotation.Resource;
import java.math.BigDecimal;
import java.sql.Date;
import java.sql.Timestamp;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.YearMonth;
import java.time.temporal.TemporalAdjusters;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Shop 仪表盘 Service 实现类。
 */
@Service
public class ShopDashboardServiceImpl implements ShopDashboardService {

    @Resource
    private JdbcTemplate jdbcTemplate;
    @Resource
    private ShopSettingService settingService;

    @Override
    public ShopDashboardSummaryRespVO getSummary() {
        LocalDate today = LocalDate.now();
        LocalDate quarterBeginDate = today.with(today.getMonth().firstMonthOfQuarter()).withDayOfMonth(1);
        LocalDate quarterEndDate = today.with(today.getMonth().firstMonthOfQuarter()).plusMonths(2)
                .with(TemporalAdjusters.lastDayOfMonth());

        ShopDashboardSummaryRespVO summary = new ShopDashboardSummaryRespVO();
        Long tenantId = getCurrentTenantId();
        summary.setProductCount(queryLong("SELECT COUNT(*) FROM shop_product WHERE deleted = false AND tenant_id = ?",
                tenantId));
        summary.setMemberCount(queryLong("SELECT COUNT(*) FROM shop_member WHERE deleted = false AND tenant_id = ?",
                tenantId));
        summary.setTodaySaleAmount(querySaleAmount(today.atStartOfDay(), today.plusDays(1).atStartOfDay()));
        summary.setMonthSaleAmount(querySaleAmount(today.withDayOfMonth(1).atStartOfDay(),
                today.withDayOfMonth(1).plusMonths(1).atStartOfDay()));
        summary.setQuarterSaleAmount(querySaleAmount(quarterBeginDate.atStartOfDay(), quarterEndDate.plusDays(1).atStartOfDay()));
        summary.setQuarterBeginDate(quarterBeginDate);
        summary.setQuarterEndDate(quarterEndDate);
        summary.setYearSaleAmount(querySaleAmount(today.withDayOfYear(1).atStartOfDay(),
                today.withDayOfYear(1).plusYears(1).atStartOfDay()));
        return summary;
    }

    @Override
    public List<ShopDashboardSaleTrendRespVO> getSaleTrend(ShopDashboardSaleTrendReqVO reqVO) {
        TrendRange range = resolveTrendRange(reqVO);
        Long tenantId = getCurrentTenantId();
        List<Map<String, Object>> rows = jdbcTemplate.queryForList("""
                SELECT order_time,
                       paid_amount
                  FROM shop_sale_order
                 WHERE deleted = false
                   AND status = 10
                   AND tenant_id = ?
                   AND order_time >= ?
                   AND order_time < ?
                """, tenantId, range.beginTime(), range.endTime());

        Map<String, ShopDashboardSaleTrendRespVO> trendMap = new HashMap<>();
        for (Map<String, Object> row : rows) {
            LocalDateTime orderTime = toLocalDateTime(row.get("order_time"));
            String date = range.yearScope()
                    ? YearMonth.from(orderTime).toString()
                    : orderTime.toLocalDate().toString();
            ShopDashboardSaleTrendRespVO item = new ShopDashboardSaleTrendRespVO();
            item = trendMap.computeIfAbsent(date, key -> {
                ShopDashboardSaleTrendRespVO created = new ShopDashboardSaleTrendRespVO();
                created.setDate(key);
                created.setSaleAmount(BigDecimal.ZERO);
                created.setOrderCount(0L);
                return created;
            });
            item.setSaleAmount(item.getSaleAmount().add(toBigDecimal(row.get("paid_amount"))));
            item.setOrderCount(item.getOrderCount() + 1);
            trendMap.put(date, item);
        }

        List<ShopDashboardSaleTrendRespVO> result = new ArrayList<>();
        if (range.yearScope()) {
            YearMonth begin = YearMonth.from(range.beginTime());
            YearMonth end = YearMonth.from(range.endTime().minusDays(1));
            for (YearMonth month = begin; !month.isAfter(end); month = month.plusMonths(1)) {
                result.add(trendMap.getOrDefault(month.toString(), emptyTrend(month.toString())));
            }
            return result;
        }
        LocalDate beginDate = range.beginTime().toLocalDate();
        LocalDate endDate = range.endTime().minusDays(1).toLocalDate();
        for (LocalDate date = beginDate; !date.isAfter(endDate); date = date.plusDays(1)) {
            result.add(trendMap.getOrDefault(date.toString(), emptyTrend(date.toString())));
        }
        return result;
    }

    private ShopDashboardSaleTrendRespVO emptyTrend(String date) {
        ShopDashboardSaleTrendRespVO item = new ShopDashboardSaleTrendRespVO();
        item.setDate(date);
        item.setSaleAmount(BigDecimal.ZERO);
        item.setOrderCount(0L);
        return item;
    }

    private TrendRange resolveTrendRange(ShopDashboardSaleTrendReqVO reqVO) {
        LocalDate today = LocalDate.now();
        boolean yearScope = reqVO != null && "year".equalsIgnoreCase(reqVO.getScope());
        if (yearScope) {
            int year = reqVO.getYear() != null ? reqVO.getYear() : today.getYear();
            LocalDate beginDate = LocalDate.of(year, 1, 1);
            return new TrendRange(beginDate.atStartOfDay(), beginDate.plusYears(1).atStartOfDay(), true);
        }
        int year = reqVO != null && reqVO.getYear() != null ? reqVO.getYear() : today.getYear();
        int month = reqVO != null && reqVO.getMonth() != null ? reqVO.getMonth() : today.getMonthValue();
        if (reqVO == null || reqVO.getYear() == null || reqVO.getMonth() == null) {
            LocalDate beginDate = today.minusDays(29);
            return new TrendRange(beginDate.atStartOfDay(), today.plusDays(1).atStartOfDay(), false);
        }
        LocalDate beginDate = LocalDate.of(year, month, 1);
        return new TrendRange(beginDate.atStartOfDay(), beginDate.plusMonths(1).atStartOfDay(), false);
    }

    private TimeRange resolveActiveOrderRange(ShopDashboardActiveSaleOrderPageReqVO reqVO) {
        LocalDate today = LocalDate.now();
        if (reqVO != null && "year".equalsIgnoreCase(reqVO.getScope())) {
            int year = reqVO.getYear() != null ? reqVO.getYear() : today.getYear();
            LocalDate beginDate = LocalDate.of(year, 1, 1);
            return new TimeRange(beginDate.atStartOfDay(), beginDate.plusYears(1).atStartOfDay());
        }
        if (reqVO != null && "month".equalsIgnoreCase(reqVO.getScope())
                && reqVO.getYear() != null && reqVO.getMonth() != null) {
            LocalDate beginDate = LocalDate.of(reqVO.getYear(), reqVO.getMonth(), 1);
            return new TimeRange(beginDate.atStartOfDay(), beginDate.plusMonths(1).atStartOfDay());
        }
        return new TimeRange(today.minusMonths(1).atStartOfDay(), today.plusDays(1).atStartOfDay());
    }

    private record TrendRange(LocalDateTime beginTime, LocalDateTime endTime, boolean yearScope) {
    }

    private record TimeRange(LocalDateTime beginTime, LocalDateTime endTime) {
    }

    @Override
    public PageResult<ShopDashboardWarningProductRespVO> getWarningProductPage(ShopDashboardWarningProductPageReqVO reqVO) {
        List<Object> args = new ArrayList<>();
        Integer warningStockCount = settingService.getDefaultWarningStockCount();
        String whereSql = buildWarningProductWhereSql(reqVO, args, warningStockCount);
        Long total = queryLong("SELECT COUNT(*) FROM shop_product p " + whereSql, args.toArray());
        if (total == 0L) {
            return new PageResult<>(List.of(), 0L);
        }
        args.add(reqVO.getPageSize());
        args.add((reqVO.getPageNo() - 1) * reqVO.getPageSize());
        List<ShopDashboardWarningProductRespVO> list = jdbcTemplate.query("""
                        SELECT p.id, p.image_url, p.name, p.category_id, c.name AS category_name,
                               p.stock_count, p.status
                          FROM shop_product p
                          LEFT JOIN shop_category c ON c.id = p.category_id
                           AND c.deleted = false
                           AND c.tenant_id = p.tenant_id
                        """ + whereSql + """
                         ORDER BY p.stock_count ASC, p.id DESC
                         LIMIT ? OFFSET ?
                        """,
                (rs, rowNum) -> {
                    ShopDashboardWarningProductRespVO item = new ShopDashboardWarningProductRespVO();
                    item.setId(rs.getLong("id"));
                    item.setImageUrl(rs.getString("image_url"));
                    item.setName(rs.getString("name"));
                    item.setCategoryId(rs.getObject("category_id", Long.class));
                    item.setCategoryName(rs.getString("category_name"));
                    item.setStockCount(rs.getInt("stock_count"));
                    item.setWarningStockCount(warningStockCount);
                    item.setStatus(rs.getInt("status"));
                    return item;
                },
                args.toArray());
        return new PageResult<>(list, total);
    }

    @Override
    public PageResult<ShopSaleOrderRespVO> getActiveSaleOrderPage(ShopDashboardActiveSaleOrderPageReqVO reqVO) {
        List<Object> args = new ArrayList<>();
        String whereSql = buildActiveSaleOrderWhereSql(reqVO, args);
        Long total = queryLong("SELECT COUNT(*) FROM shop_sale_order " + whereSql, args.toArray());
        if (total == 0L) {
            return new PageResult<>(List.of(), 0L);
        }
        args.add(reqVO.getPageSize());
        args.add((reqVO.getPageNo() - 1) * reqVO.getPageSize());
        List<ShopSaleOrderRespVO> list = jdbcTemplate.query("""
                        SELECT id, no, member_id, member_name_snapshot, member_mobile_snapshot, status,
                               total_amount, paid_amount, give_point, point_rule_snapshot, order_time, create_time
                          FROM shop_sale_order
                        """ + whereSql + """
                         ORDER BY order_time DESC, id DESC
                         LIMIT ? OFFSET ?
                        """,
                (rs, rowNum) -> {
                    ShopSaleOrderRespVO item = new ShopSaleOrderRespVO();
                    item.setId(rs.getLong("id"));
                    item.setNo(rs.getString("no"));
                    Long memberId = rs.getObject("member_id", Long.class);
                    item.setMemberId(memberId);
                    item.setMemberNameSnapshot(rs.getString("member_name_snapshot"));
                    item.setMemberMobileSnapshot(rs.getString("member_mobile_snapshot"));
                    item.setStatus(rs.getInt("status"));
                    item.setTotalAmount(rs.getBigDecimal("total_amount"));
                    item.setPaidAmount(rs.getBigDecimal("paid_amount"));
                    item.setGivePoint(rs.getInt("give_point"));
                    item.setPointRuleSnapshot(rs.getString("point_rule_snapshot"));
                    item.setOrderTime(toLocalDateTime(rs.getObject("order_time")));
                    item.setCreateTime(toLocalDateTime(rs.getObject("create_time")));
                    return item;
                },
                args.toArray());
        return new PageResult<>(list, total);
    }

    private BigDecimal querySaleAmount(LocalDateTime beginTime, LocalDateTime endTime) {
        return queryBigDecimal("""
                SELECT COALESCE(SUM(paid_amount), 0)
                  FROM shop_sale_order
                 WHERE deleted = false
                   AND status = 10
                   AND tenant_id = ?
                   AND order_time >= ?
                   AND order_time < ?
                """, getCurrentTenantId(), beginTime, endTime);
    }

    private String buildWarningProductWhereSql(ShopDashboardWarningProductPageReqVO reqVO, List<Object> args,
                                               Integer warningStockCount) {
        StringBuilder sql = new StringBuilder("WHERE p.deleted = false AND p.tenant_id = ? AND p.stock_count <= ?");
        args.add(getCurrentTenantId());
        args.add(warningStockCount);
        if (StringUtils.hasText(reqVO.getName())) {
            sql.append(" AND p.name LIKE ?");
            args.add("%" + reqVO.getName() + "%");
        }
        return sql.toString();
    }

    private String buildActiveSaleOrderWhereSql(ShopDashboardActiveSaleOrderPageReqVO reqVO, List<Object> args) {
        TimeRange range = resolveActiveOrderRange(reqVO);
        StringBuilder sql = new StringBuilder("""
                WHERE deleted = false
                  AND status = 10
                  AND tenant_id = ?
                  AND order_time >= ?
                  AND order_time < ?
                """);
        args.add(getCurrentTenantId());
        args.add(range.beginTime());
        args.add(range.endTime());
        if (StringUtils.hasText(reqVO.getNo())) {
            sql.append(" AND no LIKE ?");
            args.add("%" + reqVO.getNo() + "%");
        }
        if (StringUtils.hasText(reqVO.getMemberKeyword())) {
            sql.append(" AND (member_name_snapshot LIKE ? OR member_mobile_snapshot LIKE ?)");
            args.add("%" + reqVO.getMemberKeyword() + "%");
            args.add("%" + reqVO.getMemberKeyword() + "%");
        }
        return sql.toString();
    }

    private Long getCurrentTenantId() {
        return TenantContextHolder.getRequiredTenantId();
    }

    private Long queryLong(String sql, Object... args) {
        Long value = jdbcTemplate.queryForObject(sql, Long.class, args);
        return value != null ? value : 0L;
    }

    private BigDecimal queryBigDecimal(String sql, Object... args) {
        BigDecimal value = jdbcTemplate.queryForObject(sql, BigDecimal.class, args);
        return value != null ? value : BigDecimal.ZERO;
    }

    private BigDecimal toBigDecimal(Object value) {
        if (value == null) {
            return BigDecimal.ZERO;
        }
        if (value instanceof BigDecimal bigDecimal) {
            return bigDecimal;
        }
        if (value instanceof Number number) {
            return BigDecimal.valueOf(number.doubleValue());
        }
        return new BigDecimal(value.toString());
    }

    private Long toLong(Object value) {
        if (value == null) {
            return 0L;
        }
        if (value instanceof Number number) {
            return number.longValue();
        }
        return Long.valueOf(value.toString());
    }

    private LocalDate toLocalDate(Object value) {
        if (value instanceof LocalDate localDate) {
            return localDate;
        }
        if (value instanceof Date date) {
            return date.toLocalDate();
        }
        return LocalDate.parse(value.toString());
    }

    private LocalDateTime toLocalDateTime(Object value) {
        if (value instanceof LocalDateTime localDateTime) {
            return localDateTime;
        }
        if (value instanceof Timestamp timestamp) {
            return timestamp.toLocalDateTime();
        }
        return LocalDateTime.parse(value.toString().replace(" ", "T"));
    }

}
