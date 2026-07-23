package cn.iocoder.yudao.module.hrm.service.attendance;

import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.common.util.object.BeanUtils;
import cn.iocoder.yudao.module.hrm.controller.admin.attendance.vo.holiday.HrmAttendanceHolidayPageReqVO;
import cn.iocoder.yudao.module.hrm.controller.admin.attendance.vo.holiday.HrmAttendanceHolidaySaveReqVO;
import cn.iocoder.yudao.module.hrm.dal.dataobject.attendance.HrmAttendanceHolidayDO;
import cn.iocoder.yudao.module.hrm.dal.mysql.attendance.HrmAttendanceHolidayMapper;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Service;
import org.springframework.validation.annotation.Validated;

import java.time.LocalDateTime;
import java.util.List;

import static cn.iocoder.yudao.framework.common.exception.util.ServiceExceptionUtil.exception;
import static cn.iocoder.yudao.module.hrm.enums.ErrorCodeConstants.ATTENDANCE_HOLIDAY_DATE_DUPLICATE;
import static cn.iocoder.yudao.module.hrm.enums.ErrorCodeConstants.ATTENDANCE_HOLIDAY_NOT_EXISTS;

/**
 * HRM 考勤节假日 Service 实现类
 *
 * @author 芋道源码
 */
@Service
@Validated
public class HrmAttendanceHolidayServiceImpl implements HrmAttendanceHolidayService {

    @Resource
    private HrmAttendanceHolidayMapper attendanceHolidayMapper;

    @Override
    public Long createAttendanceHoliday(HrmAttendanceHolidaySaveReqVO createReqVO) {
        // 1. 校验日期未配置
        validateAttendanceHolidayDateUnique(null, createReqVO.getDate());

        // 2. 新增节假日配置
        HrmAttendanceHolidayDO attendanceHoliday = BeanUtils.toBean(createReqVO, HrmAttendanceHolidayDO.class);
        attendanceHolidayMapper.insert(attendanceHoliday);
        return attendanceHoliday.getId();
    }

    @Override
    public void updateAttendanceHoliday(HrmAttendanceHolidaySaveReqVO updateReqVO) {
        // 1. 校验节假日配置存在
        validateAttendanceHolidayExists(updateReqVO.getId());
        validateAttendanceHolidayDateUnique(updateReqVO.getId(), updateReqVO.getDate());

        // 2. 更新节假日配置
        attendanceHolidayMapper.updateById(BeanUtils.toBean(updateReqVO, HrmAttendanceHolidayDO.class));
    }

    @Override
    public void deleteAttendanceHoliday(Long id) {
        // 1. 校验节假日配置存在
        validateAttendanceHolidayExists(id);

        // 2. 删除节假日配置
        attendanceHolidayMapper.deleteById(id);
    }

    @Override
    public HrmAttendanceHolidayDO getAttendanceHoliday(Long id) {
        return attendanceHolidayMapper.selectById(id);
    }

    @Override
    public HrmAttendanceHolidayDO checkAttendanceHoliday(LocalDateTime day) {
        return attendanceHolidayMapper.selectByDate(day);
    }

    @Override
    public List<HrmAttendanceHolidayDO> getAttendanceHolidayListByDateBetween(
            LocalDateTime beginDate, LocalDateTime endDate) {
        return attendanceHolidayMapper.selectListByDateBetween(beginDate, endDate);
    }

    @Override
    public PageResult<HrmAttendanceHolidayDO> getAttendanceHolidayPage(HrmAttendanceHolidayPageReqVO pageReqVO) {
        return attendanceHolidayMapper.selectPage(pageReqVO);
    }

    private void validateAttendanceHolidayExists(Long id) {
        if (attendanceHolidayMapper.selectById(id) == null) {
            throw exception(ATTENDANCE_HOLIDAY_NOT_EXISTS);
        }
    }

    private void validateAttendanceHolidayDateUnique(Long id, LocalDateTime date) {
        HrmAttendanceHolidayDO attendanceHoliday = attendanceHolidayMapper.selectByDate(date);
        // TODO @AI：ObjUtil notEquals
        if (attendanceHoliday != null && !attendanceHoliday.getId().equals(id)) {
            throw exception(ATTENDANCE_HOLIDAY_DATE_DUPLICATE);
        }
    }

}
