package cn.iocoder.yudao.framework.common.util.date;

import cn.iocoder.yudao.framework.common.util.date.LocalDateTimeUtils.TimeRange;
import org.junit.jupiter.api.Test;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

/**
 * {@link LocalDateTimeUtils} 的单元测试
 */
public class LocalDateTimeUtilsTest {

    @Test
    public void testDateCompare() {
        LocalDate firstDate = LocalDate.of(2026, 7, 23);
        LocalDate secondDate = LocalDate.of(2026, 7, 24);

        assertTrue(LocalDateTimeUtils.isBeforeOrEqual(firstDate, secondDate));
        assertTrue(LocalDateTimeUtils.isBeforeOrEqual(secondDate, secondDate));
        assertFalse(LocalDateTimeUtils.isBeforeOrEqual(secondDate, firstDate));
        assertTrue(LocalDateTimeUtils.isAfterOrEqual(secondDate, firstDate));
        assertTrue(LocalDateTimeUtils.isAfterOrEqual(secondDate, secondDate));
        assertFalse(LocalDateTimeUtils.isAfterOrEqual(firstDate, secondDate));
    }

    @Test
    public void testDateTimeCompare() {
        LocalDateTime firstTime = LocalDateTime.of(2026, 7, 24, 9, 0);
        LocalDateTime secondTime = LocalDateTime.of(2026, 7, 24, 18, 0);

        assertTrue(LocalDateTimeUtils.isBeforeOrEqual(firstTime, secondTime));
        assertTrue(LocalDateTimeUtils.isBeforeOrEqual(secondTime, secondTime));
        assertFalse(LocalDateTimeUtils.isBeforeOrEqual(secondTime, firstTime));
        assertTrue(LocalDateTimeUtils.isAfterOrEqual(secondTime, firstTime));
        assertTrue(LocalDateTimeUtils.isAfterOrEqual(secondTime, secondTime));
        assertFalse(LocalDateTimeUtils.isAfterOrEqual(firstTime, secondTime));
    }

    @Test
    public void testIsTimeRangeValid() {
        LocalDateTime beginTime = LocalDateTime.of(2026, 7, 24, 9, 0);
        LocalDateTime endTime = LocalDateTime.of(2026, 7, 24, 18, 0);

        assertTrue(LocalDateTimeUtils.isTimeRangeValid(beginTime, endTime));
        assertFalse(LocalDateTimeUtils.isTimeRangeValid(beginTime, beginTime));
        assertFalse(LocalDateTimeUtils.isTimeRangeValid(endTime, beginTime));
        assertFalse(LocalDateTimeUtils.isTimeRangeValid(null, endTime));
        assertFalse(LocalDateTimeUtils.isTimeRangeValid(beginTime, null));
    }

    @Test
    public void testIsBetween() {
        LocalDate beginDate = LocalDate.of(2026, 7, 23);
        LocalDate endDate = LocalDate.of(2026, 7, 25);
        assertTrue(LocalDateTimeUtils.isBetween(beginDate, endDate, beginDate));
        assertTrue(LocalDateTimeUtils.isBetween(beginDate, endDate, LocalDate.of(2026, 7, 24)));
        assertTrue(LocalDateTimeUtils.isBetween(beginDate, endDate, endDate));
        assertFalse(LocalDateTimeUtils.isBetween(beginDate, endDate, LocalDate.of(2026, 7, 26)));
        assertFalse(LocalDateTimeUtils.isBetween(beginDate, endDate, null));

        LocalDateTime beginTime = beginDate.atTime(9, 0);
        LocalDateTime endTime = beginDate.atTime(18, 0);
        assertTrue(LocalDateTimeUtils.isBetween(beginTime, endTime, beginTime));
        assertTrue(LocalDateTimeUtils.isBetween(beginTime, endTime, beginDate.atTime(12, 0)));
        assertTrue(LocalDateTimeUtils.isBetween(beginTime, endTime, endTime));
        assertFalse(LocalDateTimeUtils.isBetween(beginTime, endTime, beginDate.atTime(18, 1)));
        assertFalse(LocalDateTimeUtils.isBetween(beginTime, endTime, (LocalDateTime) null));
    }

    @Test
    public void testSubtractTimeRanges() {
        LocalDate date = LocalDate.of(2026, 7, 24);
        TimeRange sourceRange = new TimeRange(date.atTime(9, 0), date.atTime(18, 0));

        List<TimeRange> result = LocalDateTimeUtils.subtractTimeRanges(
                Collections.singletonList(sourceRange),
                new TimeRange(date.atTime(12, 0), date.atTime(13, 0)));

        assertEquals(2, result.size());
        assertTimeRange(result.get(0), date.atTime(9, 0), date.atTime(12, 0));
        assertTimeRange(result.get(1), date.atTime(13, 0), date.atTime(18, 0));

        result = LocalDateTimeUtils.subtractTimeRanges(
                Collections.singletonList(sourceRange),
                new TimeRange(date.atTime(8, 0), date.atTime(19, 0)));
        assertTrue(result.isEmpty());

        result = LocalDateTimeUtils.subtractTimeRanges(
                Collections.singletonList(sourceRange),
                new TimeRange(date.atTime(18, 0), date.atTime(19, 0)));
        assertEquals(1, result.size());
        assertTimeRange(result.get(0), date.atTime(9, 0), date.atTime(18, 0));
    }

    @Test
    public void testMergeTimeRanges() {
        LocalDate date = LocalDate.of(2026, 7, 24);
        List<TimeRange> timeRanges = Arrays.asList(
                new TimeRange(date.atTime(13, 0), date.atTime(14, 0)),
                new TimeRange(date.atTime(9, 0), date.atTime(11, 0)),
                new TimeRange(date.atTime(10, 0), date.atTime(13, 0)),
                new TimeRange(date.atTime(16, 0), date.atTime(17, 0)));

        List<TimeRange> result = LocalDateTimeUtils.mergeTimeRanges(timeRanges);

        assertEquals(2, result.size());
        assertTimeRange(result.get(0), date.atTime(9, 0), date.atTime(14, 0));
        assertTimeRange(result.get(1), date.atTime(16, 0), date.atTime(17, 0));
        assertTrue(LocalDateTimeUtils.mergeTimeRanges(Collections.emptyList()).isEmpty());
    }

    @Test
    public void testIntersectTimeRanges() {
        LocalDate date = LocalDate.of(2026, 7, 24);
        List<TimeRange> firstRanges = Arrays.asList(
                new TimeRange(date.atTime(9, 0), date.atTime(12, 0)),
                new TimeRange(date.atTime(13, 0), date.atTime(18, 0)));
        List<TimeRange> secondRanges = Arrays.asList(
                new TimeRange(date.atTime(10, 0), date.atTime(14, 0)),
                new TimeRange(date.atTime(17, 0), date.atTime(19, 0)));

        List<TimeRange> result = LocalDateTimeUtils.intersectTimeRanges(firstRanges, secondRanges);

        assertEquals(3, result.size());
        assertTimeRange(result.get(0), date.atTime(10, 0), date.atTime(12, 0));
        assertTimeRange(result.get(1), date.atTime(13, 0), date.atTime(14, 0));
        assertTimeRange(result.get(2), date.atTime(17, 0), date.atTime(18, 0));
        assertNull(LocalDateTimeUtils.intersectTimeRange(
                new TimeRange(date.atTime(9, 0), date.atTime(10, 0)),
                new TimeRange(date.atTime(10, 0), date.atTime(11, 0))));
    }

    @Test
    public void testCalculateDurationMinutes() {
        LocalDate date = LocalDate.of(2026, 7, 24);
        List<TimeRange> timeRanges = Arrays.asList(
                new TimeRange(date.atTime(9, 0), date.atTime(10, 0)),
                new TimeRange(date.atTime(13, 0), date.atTime(14, 30)));

        assertEquals(150, LocalDateTimeUtils.calculateDurationMinutes(timeRanges));
        assertEquals(0, LocalDateTimeUtils.calculateDurationMinutes(Collections.emptyList()));
    }

    @Test
    public void testBuildDailyTimeRanges() {
        LocalDate beginDate = LocalDate.of(2026, 7, 24);
        LocalDate endDate = LocalDate.of(2026, 7, 25);

        List<TimeRange> result = LocalDateTimeUtils.buildDailyTimeRanges(
                beginDate, endDate, LocalTime.of(22, 0), LocalTime.of(6, 0));

        assertEquals(2, result.size());
        assertTimeRange(result.get(0), beginDate.atTime(22, 0), beginDate.plusDays(1).atTime(6, 0));
        assertTimeRange(result.get(1), endDate.atTime(22, 0), endDate.plusDays(1).atTime(6, 0));

        result = LocalDateTimeUtils.buildDailyTimeRanges(
                beginDate, beginDate, LocalTime.of(9, 0), LocalTime.of(9, 0));
        assertEquals(1, result.size());
        assertTimeRange(result.get(0), beginDate.atTime(9, 0), beginDate.plusDays(1).atTime(9, 0));

        assertTrue(LocalDateTimeUtils.buildDailyTimeRanges(
                endDate, beginDate, LocalTime.of(9, 0), LocalTime.of(18, 0)).isEmpty());
    }

    private static void assertTimeRange(TimeRange timeRange,
                                        LocalDateTime expectedStartTime,
                                        LocalDateTime expectedEndTime) {
        assertEquals(expectedStartTime, timeRange.getStartTime());
        assertEquals(expectedEndTime, timeRange.getEndTime());
    }

}
