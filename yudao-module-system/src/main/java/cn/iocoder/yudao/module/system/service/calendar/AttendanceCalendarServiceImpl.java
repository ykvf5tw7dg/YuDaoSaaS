package cn.iocoder.yudao.module.system.service.calendar;

import cn.hutool.core.collection.CollUtil;
import cn.iocoder.yudao.framework.common.util.object.BeanUtils;
import cn.iocoder.yudao.framework.security.core.util.SecurityFrameworkUtils;
import cn.iocoder.yudao.module.system.controller.admin.calendar.vo.calendar.AttendanceCalendarListReqVO;
import cn.iocoder.yudao.module.system.controller.admin.calendar.vo.calendar.AttendanceCalendarSaveReqVO;
import cn.iocoder.yudao.module.system.dal.dataobject.calendar.AttendanceCalendarDO;
import cn.iocoder.yudao.module.system.dal.mysql.calendar.AttendanceCalendarMapper;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Service;
import org.springframework.validation.annotation.Validated;

import java.time.DayOfWeek;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.MonthDay;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
@Validated
public class AttendanceCalendarServiceImpl implements AttendanceCalendarService {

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
                fillCreateFields(data);
                attendanceCalendarMapper.insert(data);
            } else {
                data.setCalendarId(existed.getCalendarId());
                fillUpdateFields(data);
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
                fillCreateFields(data);
                attendanceCalendarMapper.insert(data);
            } else {
                data.setCalendarId(existed.getCalendarId());
                fillUpdateFields(data);
                attendanceCalendarMapper.updateById(data);
            }
            cursor = cursor.plusDays(1);
        }
    }

    @Override
    public void syncLegalHoliday(Integer year, Long orgId) {
        generateYearCalendar(year, orgId);
        Map<MonthDay, String> holidayMap = buildHolidayMap();
        LocalDate cursor = LocalDate.of(year, 1, 1);
        LocalDate end = LocalDate.of(year, 12, 31);
        while (!cursor.isAfter(end)) {
            AttendanceCalendarDO existed = attendanceCalendarMapper.selectByOrgIdAndWorkDate(orgId, cursor);
            if (existed != null) {
                MonthDay monthDay = MonthDay.from(cursor);
                if (holidayMap.containsKey(monthDay)) {
                    existed.setDayType(3);
                    existed.setHolidayName(holidayMap.get(monthDay));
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
                fillUpdateFields(existed);
                attendanceCalendarMapper.updateById(existed);
            }
            cursor = cursor.plusDays(1);
        }
    }

    private Map<MonthDay, String> buildHolidayMap() {
        Map<MonthDay, String> map = new HashMap<>();
        map.put(MonthDay.of(1, 1), "元旦");
        map.put(MonthDay.of(5, 1), "劳动节");
        map.put(MonthDay.of(10, 1), "国庆节");
        map.put(MonthDay.of(10, 2), "国庆节");
        map.put(MonthDay.of(10, 3), "国庆节");
        return map;
    }

    private boolean isWeekend(LocalDate date) {
        return date.getDayOfWeek() == DayOfWeek.SATURDAY || date.getDayOfWeek() == DayOfWeek.SUNDAY;
    }

    private void fillCreateFields(AttendanceCalendarDO data) {
        LocalDateTime now = LocalDateTime.now();
        data.setCreateTime(now);
        data.setUpdateTime(now);
        data.setDeleted(Boolean.FALSE);
        Long userId = SecurityFrameworkUtils.getLoginUserId();
        if (userId != null) {
            data.setCreator(String.valueOf(userId));
            data.setUpdater(String.valueOf(userId));
        }
    }

    private void fillUpdateFields(AttendanceCalendarDO data) {
        data.setUpdateTime(LocalDateTime.now());
        Long userId = SecurityFrameworkUtils.getLoginUserId();
        if (userId != null) {
            data.setUpdater(String.valueOf(userId));
        }
    }
}
