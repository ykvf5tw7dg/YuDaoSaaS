package cn.iocoder.yudao.module.system.service.calendar;

import cn.iocoder.yudao.module.system.controller.admin.calendar.vo.calendar.AttendanceCalendarListReqVO;
import cn.iocoder.yudao.module.system.controller.admin.calendar.vo.calendar.AttendanceCalendarSaveReqVO;
import cn.iocoder.yudao.module.system.dal.dataobject.calendar.AttendanceCalendarDO;

import java.util.List;

public interface AttendanceCalendarService {

    List<AttendanceCalendarDO> getAttendanceCalendarList(AttendanceCalendarListReqVO reqVO);

    void saveAttendanceCalendars(List<AttendanceCalendarSaveReqVO> reqVOList);

    void generateYearCalendar(Integer year, Long orgId);

    void syncLegalHoliday(Integer year, Long orgId);
}
