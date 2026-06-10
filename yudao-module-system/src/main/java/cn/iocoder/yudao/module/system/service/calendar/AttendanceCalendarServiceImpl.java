package cn.iocoder.yudao.module.system.service.calendar;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.StrUtil;
import cn.iocoder.yudao.framework.common.util.http.HttpUtils;
import cn.iocoder.yudao.framework.common.util.json.JsonUtils;
import cn.iocoder.yudao.framework.common.util.object.BeanUtils;
import cn.iocoder.yudao.module.system.controller.admin.calendar.vo.calendar.AttendanceCalendarListReqVO;
import cn.iocoder.yudao.module.system.controller.admin.calendar.vo.calendar.AttendanceCalendarSaveReqVO;
import cn.iocoder.yudao.module.system.dal.dataobject.calendar.AttendanceCalendarDO;
import cn.iocoder.yudao.module.system.dal.mysql.calendar.AttendanceCalendarMapper;
import com.fasterxml.jackson.core.type.TypeReference;
import jakarta.annotation.Resource;
import lombok.Data;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.validation.annotation.Validated;

import java.time.DayOfWeek;
import java.time.LocalDate;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

@Service
@Validated
@Slf4j
public class AttendanceCalendarServiceImpl implements AttendanceCalendarService {

    private static final String HOLIDAY_CN_RAW_URL = "https://raw.githubusercontent.com/NateScarlet/holiday-cn/master/%d.json";
    private static final String HOLIDAY_CN_CDN_URL = "https://cdn.jsdelivr.net/gh/NateScarlet/holiday-cn@master/%d.json";

    @Resource
    private AttendanceCalendarMapper attendanceCalendarMapper;

    @Override
    public List<AttendanceCalendarDO> getAttendanceCalendarList(AttendanceCalendarListReqVO reqVO) {
        int year = reqVO.getYear() == null ? LocalDate.now().getYear() : reqVO.getYear();
        LocalDate startDate = LocalDate.of(year, 1, 1);
        LocalDate endDate = LocalDate.of(year, 12, 31);
        return attendanceCalendarMapper.selectList(reqVO, startDate, endDate);
    }

    @Override
    public void saveAttendanceCalendars(List<AttendanceCalendarSaveReqVO> reqVOList) {
        if (CollUtil.isEmpty(reqVOList)) {
            return;
        }
        for (AttendanceCalendarSaveReqVO reqVO : reqVOList) {
            AttendanceCalendarDO existed = attendanceCalendarMapper.selectByOrgIdAndWorkDate(reqVO.getOrgId(), reqVO.getWorkDate());
            AttendanceCalendarDO data = BeanUtils.toBean(reqVO, AttendanceCalendarDO.class);
            if (existed == null) {
                attendanceCalendarMapper.insert(data);
            } else {
                data.setCalendarId(existed.getCalendarId());
                attendanceCalendarMapper.updateById(data);
            }
        }
    }

    @Override
    public void generateYearCalendar(Integer year, Long orgId) {
        LocalDate cursor = LocalDate.of(year, 1, 1);
        LocalDate end = LocalDate.of(year, 12, 31);
        while (!cursor.isAfter(end)) {
            AttendanceCalendarDO existed = attendanceCalendarMapper.selectByOrgIdAndWorkDate(orgId, cursor);
            AttendanceCalendarDO data = new AttendanceCalendarDO();
            data.setWorkDate(cursor);
            data.setOrgId(orgId);
            data.setDayType(isWeekend(cursor) ? 2 : 1);
            data.setHolidayName(null);
            data.setIsPaid(!isWeekend(cursor));
            data.setShiftId(null);
            if (existed == null) {
                attendanceCalendarMapper.insert(data);
            } else {
                data.setCalendarId(existed.getCalendarId());
                attendanceCalendarMapper.updateById(data);
            }
            cursor = cursor.plusDays(1);
        }
    }

    @Override
    public void syncLegalHoliday(Integer year, Long orgId) {
        generateYearCalendar(year, orgId);
        Map<LocalDate, HolidayCnDay> holidayMap = fetchHolidayMap(year);
        LocalDate cursor = LocalDate.of(year, 1, 1);
        LocalDate end = LocalDate.of(year, 12, 31);
        while (!cursor.isAfter(end)) {
            AttendanceCalendarDO existed = attendanceCalendarMapper.selectByOrgIdAndWorkDate(orgId, cursor);
            if (existed != null) {
                HolidayCnDay holiday = holidayMap.get(cursor);
                if (holiday != null && Boolean.TRUE.equals(holiday.getIsOffDay())) {
                    existed.setDayType(3);
                    existed.setHolidayName(holiday.getName());
                    existed.setIsPaid(Boolean.TRUE);
                } else if (holiday != null) {
                    existed.setDayType(1);
                    existed.setHolidayName(null);
                    existed.setIsPaid(Boolean.TRUE);
                } else if (isWeekend(cursor)) {
                    existed.setDayType(2);
                    existed.setHolidayName(null);
                    existed.setIsPaid(Boolean.FALSE);
                } else {
                    existed.setDayType(1);
                    existed.setHolidayName(null);
                    existed.setIsPaid(Boolean.TRUE);
                }
                attendanceCalendarMapper.updateById(existed);
            }
            cursor = cursor.plusDays(1);
        }
    }

    private Map<LocalDate, HolidayCnDay> fetchHolidayMap(Integer year) {
        HolidayCnResponse response = fetchHolidayCnResponse(year, HOLIDAY_CN_RAW_URL);
        if (response == null) {
            response = fetchHolidayCnResponse(year, HOLIDAY_CN_CDN_URL);
        }
        if (response == null || CollUtil.isEmpty(response.getDays())) {
            log.warn("[fetchHolidayMap][year({}) 未获取到 holiday-cn 节假日数据，保留本地周末规则]", year);
            return Collections.emptyMap();
        }
        Map<LocalDate, HolidayCnDay> result = new LinkedHashMap<>();
        for (HolidayCnDay day : response.getDays()) {
            if (StrUtil.isBlank(day.getDate())) {
                continue;
            }
            result.put(LocalDate.parse(day.getDate()), day);
        }
        return result;
    }

    private HolidayCnResponse fetchHolidayCnResponse(Integer year, String urlTemplate) {
        String url = String.format(urlTemplate, year);
        try {
            String body = HttpUtils.get(url, Collections.emptyMap());
            if (StrUtil.isBlank(body)) {
                return null;
            }
            return JsonUtils.parseObject(body, new TypeReference<HolidayCnResponse>() {});
        } catch (Exception ex) {
            log.warn("[fetchHolidayCnResponse][year({}) url({}) 获取节假日数据失败]", year, url, ex);
            return null;
        }
    }

    private boolean isWeekend(LocalDate date) {
        return date.getDayOfWeek() == DayOfWeek.SATURDAY || date.getDayOfWeek() == DayOfWeek.SUNDAY;
    }

    @Data
    public static class HolidayCnResponse {

        private Integer year;

        private List<HolidayCnDay> days;
    }

    @Data
    public static class HolidayCnDay {

        private String name;

        private String date;

        private Boolean isOffDay;
    }
}
