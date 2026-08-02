package cn.iocoder.yudao.module.hrm.service.attendance.record;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.ObjUtil;
import cn.hutool.core.util.StrUtil;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.common.util.date.LocalDateTimeUtils;
import cn.iocoder.yudao.framework.common.util.date.LocalDateTimeUtils.TimeRange;
import cn.iocoder.yudao.framework.common.util.object.BeanUtils;
import cn.iocoder.yudao.module.hrm.controller.admin.attendance.vo.clock.HrmAttendanceClockPageReqVO;
import cn.iocoder.yudao.module.hrm.controller.admin.attendance.vo.clock.HrmAttendanceClockSaveReqVO;
import cn.iocoder.yudao.module.hrm.controller.admin.employee.vo.employee.HrmEmployeeListReqVO;
import cn.iocoder.yudao.module.hrm.dal.dataobject.attendance.config.HrmAttendanceGroupDO;
import cn.iocoder.yudao.module.hrm.dal.dataobject.attendance.record.HrmAttendanceClockDO;
import cn.iocoder.yudao.module.hrm.dal.dataobject.employee.info.HrmEmployeeDO;
import cn.iocoder.yudao.module.hrm.dal.mysql.attendance.record.HrmAttendanceClockMapper;
import cn.iocoder.yudao.module.hrm.enums.attendance.record.HrmAttendanceClockSourceEnum;
import cn.iocoder.yudao.module.hrm.enums.attendance.record.HrmAttendanceClockStageEnum;
import cn.iocoder.yudao.module.hrm.enums.attendance.record.HrmAttendanceClockStatusEnum;
import cn.iocoder.yudao.module.hrm.enums.attendance.record.HrmAttendanceClockTypeEnum;
import cn.iocoder.yudao.module.hrm.service.attendance.config.HrmAttendanceGroupService;
import cn.iocoder.yudao.module.hrm.service.employee.info.HrmEmployeeService;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.validation.annotation.Validated;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.Set;

import static cn.iocoder.yudao.framework.common.exception.util.ServiceExceptionUtil.exception;
import static cn.iocoder.yudao.framework.common.util.collection.CollectionUtils.convertList;
import static cn.iocoder.yudao.framework.common.util.collection.CollectionUtils.convertSet;
import static cn.iocoder.yudao.module.hrm.enums.ErrorCodeConstants.ATTENDANCE_CLOCK_NON_MANUAL_MODIFY_FORBIDDEN;
import static cn.iocoder.yudao.module.hrm.enums.ErrorCodeConstants.ATTENDANCE_CLOCK_NOT_EXISTS;
import static cn.iocoder.yudao.module.hrm.enums.ErrorCodeConstants.ATTENDANCE_CLOCK_TIME_INVALID;

/**
 * HRM 考勤打卡 Service 实现类
 *
 * @author 芋道源码
 */
@Service
@Validated
public class HrmAttendanceClockServiceImpl implements HrmAttendanceClockService {

    @Resource
    private HrmAttendanceClockMapper attendanceClockMapper;
    @Resource
    private HrmEmployeeService employeeService;
    @Resource
    private HrmAttendanceGroupService attendanceGroupService;

    @Override
    public Long createAttendanceClock(HrmAttendanceClockSaveReqVO createReqVO) {
        // 1.1 校验员工存在
        employeeService.validateEmployeeExists(createReqVO.getEmployeeId());
        // 1.2 校验应打卡时间和实际打卡时间位于员工班次窗口内
        validateAttendanceClockTime(createReqVO);

        // 2. 创建手工打卡记录，来源和状态均由后端确定
        HrmAttendanceClockDO clock = BeanUtils.toBean(createReqVO, HrmAttendanceClockDO.class);
        fillAttendanceClockDefaultValue(clock);
        attendanceClockMapper.insert(clock);
        return clock.getId();
    }

    @Override
    public void updateAttendanceClock(HrmAttendanceClockSaveReqVO updateReqVO) {
        // 1.1 校验记录存在且为手工录入
        HrmAttendanceClockDO oldClock = validateAttendanceClockExists(updateReqVO.getId());
        validateAttendanceClockManual(oldClock);
        // 1.2 校验员工存在
        employeeService.validateEmployeeExists(updateReqVO.getEmployeeId());
        // 1.3 校验应打卡时间和实际打卡时间位于员工班次窗口内
        validateAttendanceClockTime(updateReqVO);

        // 2. 更新手工打卡记录，重新计算状态
        HrmAttendanceClockDO clock = BeanUtils.toBean(updateReqVO, HrmAttendanceClockDO.class);
        fillAttendanceClockDefaultValue(clock);
        attendanceClockMapper.updateById(clock);
    }

    @Override
    public void deleteAttendanceClock(Long id) {
        // 1. 校验记录存在且为手工录入
        HrmAttendanceClockDO clock = validateAttendanceClockExists(id);
        validateAttendanceClockManual(clock);

        // 2. 删除手工打卡记录
        attendanceClockMapper.deleteById(id);
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void deleteAttendanceClockList(List<Long> ids) {
        // 1. 校验记录全部存在且均为手工录入，避免批量删除部分成功
        Set<Long> distinctIds = convertSet(ids);
        if (CollUtil.isEmpty(distinctIds)) {
            throw exception(ATTENDANCE_CLOCK_NOT_EXISTS);
        }
        List<HrmAttendanceClockDO> clocks = attendanceClockMapper.selectByIds(distinctIds);
        if (clocks.size() != distinctIds.size()) {
            throw exception(ATTENDANCE_CLOCK_NOT_EXISTS);
        }
        clocks.forEach(this::validateAttendanceClockManual);

        // 2. 删除手工打卡记录
        attendanceClockMapper.deleteByIds(distinctIds);
    }

    @Override
    public HrmAttendanceClockDO getAttendanceClock(Long id) {
        return attendanceClockMapper.selectById(id);
    }

    @Override
    public List<HrmAttendanceClockDO> getAttendanceClockListByEmployeeIdAndClockTime(
            Long employeeId, LocalDateTime[] clockTimes) {
        return attendanceClockMapper.selectListByEmployeeIdAndClockTime(employeeId, clockTimes);
    }

    @Override
    public List<HrmAttendanceClockDO> getAttendanceClockListByEmployeeIdsAndClockTime(
            Collection<Long> employeeIds, LocalDateTime[] clockTimes) {
        if (CollUtil.isEmpty(employeeIds)) {
            return Collections.emptyList();
        }
        return attendanceClockMapper.selectListByEmployeeIdsAndClockTime(employeeIds, clockTimes);
    }

    @Override
    public PageResult<HrmAttendanceClockDO> getAttendanceClockPage(HrmAttendanceClockPageReqVO pageReqVO) {
        Collection<Long> employeeIds = getClockEmployeeIds(pageReqVO);
        if (employeeIds != null && CollUtil.isEmpty(employeeIds)) {
            return PageResult.empty();
        }
        pageReqVO.setEmployeeIds(employeeIds);
        return attendanceClockMapper.selectPage(pageReqVO);
    }

    @Override
    public List<HrmAttendanceClockDO> getAttendanceClockList(HrmAttendanceClockPageReqVO reqVO) {
        Collection<Long> employeeIds = getClockEmployeeIds(reqVO);
        if (employeeIds != null && CollUtil.isEmpty(employeeIds)) {
            return Collections.emptyList();
        }
        reqVO.setEmployeeIds(employeeIds);
        return attendanceClockMapper.selectList(reqVO);
    }

    private HrmAttendanceClockDO validateAttendanceClockExists(Long id) {
        HrmAttendanceClockDO clock = id == null ? null : attendanceClockMapper.selectById(id);
        if (clock == null) {
            throw exception(ATTENDANCE_CLOCK_NOT_EXISTS);
        }
        return clock;
    }

    private void validateAttendanceClockManual(HrmAttendanceClockDO clock) {
        if (ObjUtil.notEqual(clock.getSourceType(), HrmAttendanceClockSourceEnum.MANUAL.getSource())) {
            throw exception(ATTENDANCE_CLOCK_NON_MANUAL_MODIFY_FORBIDDEN);
        }
    }

    private void fillAttendanceClockDefaultValue(HrmAttendanceClockDO clock) {
        clock.setSourceType(HrmAttendanceClockSourceEnum.MANUAL.getSource())
                .setStage(HrmAttendanceClockStageEnum.FIRST.getStage())
                .setStatus(calculateClockStatus(clock));
    }

    /**
     * 校验管理员补录的打卡时间
     *
     * @param reqVO 打卡信息
     */
    private void validateAttendanceClockTime(HrmAttendanceClockSaveReqVO reqVO) {
        LocalDate attendanceDate = reqVO.getAttendanceTime().toLocalDate();
        List<LocalDate> candidateDates = Arrays.asList(attendanceDate, attendanceDate.minusDays(1));
        boolean valid = candidateDates.stream().anyMatch(candidateDate ->
                isAttendanceClockTimeValid(reqVO, candidateDate));
        if (!valid) {
            throw exception(ATTENDANCE_CLOCK_TIME_INVALID);
        }
    }

    // TODO DONE @AI：已补充打卡时间有效性校验的方法说明。
    /**
     * 校验打卡时间是否匹配员工当日班次及打卡时间段
     *
     * @param reqVO 打卡保存参数
     * @param attendanceDate 考勤日期
     * @return 是否有效
     */
    private boolean isAttendanceClockTimeValid(
            HrmAttendanceClockSaveReqVO reqVO, LocalDate attendanceDate) {
        HrmAttendanceGroupDO.Shift shift = attendanceGroupService.getEmployeeAttendanceShift(
                reqVO.getEmployeeId(), attendanceDate.atStartOfDay());
        if (shift == null || shift.getStartTime() == null || shift.getEndTime() == null) {
            return false;
        }
        TimeRange shiftTimeRange = CollUtil.getFirst(LocalDateTimeUtils.buildDailyTimeRanges(
                attendanceDate, attendanceDate, shift.getStartTime(), shift.getEndTime()));
        boolean onDuty = ObjUtil.equals(reqVO.getType(), HrmAttendanceClockTypeEnum.ON_DUTY.getType());
        LocalDateTime scheduledTime = onDuty ? shiftTimeRange.getStartTime() : shiftTimeRange.getEndTime();
        if (ObjUtil.notEqual(reqVO.getAttendanceTime(), scheduledTime)) {
            return false;
        }
        LocalTime clockBeginTime = onDuty ? shift.getClockInStartTime() : shift.getClockOutStartTime();
        LocalTime clockEndTime = onDuty ? shift.getClockInEndTime() : shift.getClockOutEndTime();
        TimeRange clockTimeRange = LocalDateTimeUtils.findDailyTimeRange(
                attendanceDate, clockBeginTime, clockEndTime, scheduledTime);
        return clockTimeRange != null && LocalDateTimeUtils.isBetween(
                clockTimeRange.getStartTime(), clockTimeRange.getEndTime(), reqVO.getClockTime());
    }

    /**
     * 计算打卡状态
     *
     * @param clock 打卡记录
     * @return 打卡状态
     */
    private Integer calculateClockStatus(HrmAttendanceClockDO clock) {
        // 上班打卡晚于应打卡时间时，状态为迟到
        if (ObjUtil.equals(clock.getType(), HrmAttendanceClockTypeEnum.ON_DUTY.getType())
                && clock.getClockTime().isAfter(clock.getAttendanceTime())) {
            return HrmAttendanceClockStatusEnum.LATE.getStatus();
        }
        // 下班打卡早于应打卡时间时，状态为早退
        if (ObjUtil.equals(clock.getType(), HrmAttendanceClockTypeEnum.OFF_DUTY.getType())
                && clock.getClockTime().isBefore(clock.getAttendanceTime())) {
            return HrmAttendanceClockStatusEnum.EARLY.getStatus();
        }
        return HrmAttendanceClockStatusEnum.NORMAL.getStatus();
    }

    private Collection<Long> getClockEmployeeIds(HrmAttendanceClockPageReqVO reqVO) {
        if (StrUtil.isBlank(reqVO.getSearch()) && CollUtil.isEmpty(reqVO.getDeptIds())) {
            return null;
        }
        HrmEmployeeListReqVO listReqVO = new HrmEmployeeListReqVO()
                .setIds(reqVO.getEmployeeId() == null ? null : Collections.singletonList(reqVO.getEmployeeId()))
                .setSearch(reqVO.getSearch()).setDeptIds(reqVO.getDeptIds());
        List<HrmEmployeeDO> list = employeeService.getEmployeeList(listReqVO);
        return convertList(list, HrmEmployeeDO::getId);
    }

}
