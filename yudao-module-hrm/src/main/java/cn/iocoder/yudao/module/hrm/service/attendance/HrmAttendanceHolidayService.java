package cn.iocoder.yudao.module.hrm.service.attendance;

import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.module.hrm.controller.admin.attendance.vo.holiday.HrmAttendanceHolidayPageReqVO;
import cn.iocoder.yudao.module.hrm.controller.admin.attendance.vo.holiday.HrmAttendanceHolidaySaveReqVO;
import cn.iocoder.yudao.module.hrm.dal.dataobject.attendance.HrmAttendanceHolidayDO;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;

/**
 * HRM 考勤节假日 Service 接口
 *
 * @author 芋道源码
 */
public interface HrmAttendanceHolidayService {

    /**
     * 创建考勤节假日
     *
     * @param createReqVO 节假日信息
     * @return 节假日编号
     */
    Long createAttendanceHoliday(HrmAttendanceHolidaySaveReqVO createReqVO);

    /**
     * 更新考勤节假日
     *
     * @param updateReqVO 节假日信息
     */
    void updateAttendanceHoliday(HrmAttendanceHolidaySaveReqVO updateReqVO);

    /**
     * 删除考勤节假日
     *
     * @param id 节假日编号
     */
    void deleteAttendanceHoliday(Long id);

    /**
     * 获得考勤节假日
     *
     * @param id 节假日编号
     * @return 节假日
     */
    HrmAttendanceHolidayDO getAttendanceHoliday(Long id);

    /**
     * 检查指定日期的考勤节假日
     *
     * @param day 日期
     * @return 节假日
     */
    HrmAttendanceHolidayDO checkAttendanceHoliday(LocalDateTime day);

    /**
     * 获得日期范围内的考勤节假日列表
     *
     * @param beginTime 开始时间
     * @param endTime 结束时间，不包含
     * @return 节假日列表
     */
    List<HrmAttendanceHolidayDO> getAttendanceHolidayListByDateBetween(
            LocalDateTime beginTime, LocalDateTime endTime);

    /**
     * 获得日期范围内的考勤节假日 Map
     *
     * @param beginDate 开始日期
     * @param endDate 结束日期
     * @return 节假日 Map
     */
    Map<LocalDate, HrmAttendanceHolidayDO> getAttendanceHolidayMap(LocalDate beginDate, LocalDate endDate);

    /**
     * 获得考勤节假日分页
     *
     * @param pageReqVO 分页查询条件
     * @return 节假日分页
     */
    PageResult<HrmAttendanceHolidayDO> getAttendanceHolidayPage(HrmAttendanceHolidayPageReqVO pageReqVO);

}
