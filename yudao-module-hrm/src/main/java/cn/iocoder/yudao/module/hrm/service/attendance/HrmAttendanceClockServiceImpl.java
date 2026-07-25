package cn.iocoder.yudao.module.hrm.service.attendance;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.ObjUtil;
import cn.hutool.core.util.StrUtil;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.common.util.object.BeanUtils;
import cn.iocoder.yudao.module.hrm.controller.admin.attendance.vo.clock.HrmAttendanceClockPageReqVO;
import cn.iocoder.yudao.module.hrm.controller.admin.attendance.vo.clock.HrmAttendanceClockRespVO;
import cn.iocoder.yudao.module.hrm.controller.admin.attendance.vo.clock.HrmAttendanceClockSaveReqVO;
import cn.iocoder.yudao.module.hrm.controller.admin.attendance.vo.clock.HrmAttendanceClockShiftReqVO;
import cn.iocoder.yudao.module.hrm.controller.admin.attendance.vo.clock.HrmAttendanceClockShiftRespVO;
import cn.iocoder.yudao.module.hrm.controller.admin.employee.vo.employee.HrmEmployeeListReqVO;
import cn.iocoder.yudao.module.hrm.dal.dataobject.attendance.HrmAttendanceClockDO;
import cn.iocoder.yudao.module.hrm.dal.dataobject.attendance.HrmAttendanceGroupDO;
import cn.iocoder.yudao.module.hrm.dal.dataobject.employee.HrmEmployeeDO;
import cn.iocoder.yudao.module.hrm.dal.mysql.attendance.HrmAttendanceClockMapper;
import cn.iocoder.yudao.module.hrm.enums.attendance.HrmAttendanceClockSourceEnum;
import cn.iocoder.yudao.module.hrm.enums.attendance.HrmAttendanceClockStageEnum;
import cn.iocoder.yudao.module.hrm.enums.attendance.HrmAttendanceClockStatusEnum;
import cn.iocoder.yudao.module.hrm.enums.attendance.HrmAttendanceClockTypeEnum;
import cn.iocoder.yudao.module.hrm.service.employee.HrmEmployeeService;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.validation.annotation.Validated;

import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.Set;

import static cn.iocoder.yudao.framework.common.exception.util.ServiceExceptionUtil.exception;
import static cn.iocoder.yudao.framework.common.util.collection.CollectionUtils.convertList;
import static cn.iocoder.yudao.framework.common.util.collection.CollectionUtils.convertSet;
import static cn.iocoder.yudao.framework.common.util.date.LocalDateTimeUtils.isBetween;
import static cn.iocoder.yudao.module.hrm.enums.ErrorCodeConstants.ATTENDANCE_CLOCK_NON_MANUAL_MODIFY_FORBIDDEN;
import static cn.iocoder.yudao.module.hrm.enums.ErrorCodeConstants.ATTENDANCE_CLOCK_NOT_EXISTS;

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
        // 1. 校验员工存在
        employeeService.validateEmployeeExists(createReqVO.getEmployeeId());

        // 2. 创建手工打卡记录，来源和状态均由后端确定
        HrmAttendanceClockDO clock = BeanUtils.toBean(createReqVO, HrmAttendanceClockDO.class)
                .setSourceType(HrmAttendanceClockSourceEnum.MANUAL.getSource()).setStatus(null);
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

        // 2. 更新手工打卡记录，重新计算状态
        HrmAttendanceClockDO clock = BeanUtils.toBean(updateReqVO, HrmAttendanceClockDO.class)
                .setSourceType(HrmAttendanceClockSourceEnum.MANUAL.getSource()).setStatus(null);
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

    // TODO @AI：是不是去掉这个方法，在 Controller 实现噢？
    @Override
    public HrmAttendanceClockShiftRespVO getAttendanceClockShift(HrmAttendanceClockShiftReqVO reqVO) {
        HrmAttendanceGroupDO.Shift shift = attendanceGroupService.getEmployeeAttendanceShift(
                reqVO.getEmployeeId(), reqVO.getAttendanceTime());
        if (shift == null) {
            return null;
        }

        LocalDateTime startTime = reqVO.getAttendanceTime().toLocalDate().atTime(shift.getStartTime());
        LocalDateTime endTime = buildRangeEndTime(startTime, shift.getEndTime());
        LocalDateTime[] clockInTimeRange = buildClockTimeRange(
                reqVO.getAttendanceTime(), shift.getClockInStartTime(),
                shift.getClockInEndTime(), startTime);
        LocalDateTime[] clockOutTimeRange = buildClockTimeRange(
                reqVO.getAttendanceTime(), shift.getClockOutStartTime(),
                shift.getClockOutEndTime(), endTime);
        return new HrmAttendanceClockShiftRespVO()
                .setStartTime(startTime).setEndTime(endTime)
                .setClockInStartTime(clockInTimeRange[0]).setClockInEndTime(clockInTimeRange[1])
                .setClockOutStartTime(clockOutTimeRange[0]).setClockOutEndTime(clockOutTimeRange[1]);
    }

    @Override
    public List<HrmAttendanceClockDO> getAttendanceClockListByEmployeeIdAndClockTimeBetween(
            Long employeeId, LocalDateTime beginClockTime, LocalDateTime endClockTime) {
        return attendanceClockMapper.selectListByEmployeeIdAndClockTimeBetween(
                employeeId, beginClockTime, endClockTime);
    }

    @Override
    public List<HrmAttendanceClockDO> getAttendanceClockListByEmployeeIdsAndClockTimeBetween(
            Collection<Long> employeeIds, LocalDateTime beginClockTime, LocalDateTime endClockTime) {
        if (CollUtil.isEmpty(employeeIds)) {
            return Collections.emptyList();
        }
        return attendanceClockMapper.selectListByEmployeeIdsAndClockTimeBetween(
                employeeIds, beginClockTime, endClockTime);
    }

    @Override
    public PageResult<HrmAttendanceClockRespVO> getAttendanceClockPage(HrmAttendanceClockPageReqVO pageReqVO) {
        Collection<Long> employeeIds = getClockEmployeeIds(pageReqVO);
        if (employeeIds != null && CollUtil.isEmpty(employeeIds)) {
            return PageResult.empty();
        }
        pageReqVO.setEmployeeIds(employeeIds);
        PageResult<HrmAttendanceClockDO> pageResult = attendanceClockMapper.selectPage(pageReqVO);
        return new PageResult<>(buildClockRespList(pageResult.getList()), pageResult.getTotal());
    }

    @Override
    public List<HrmAttendanceClockRespVO> getAttendanceClockList(HrmAttendanceClockPageReqVO reqVO) {
        Collection<Long> employeeIds = getClockEmployeeIds(reqVO);
        if (employeeIds != null && CollUtil.isEmpty(employeeIds)) {
            return Collections.emptyList();
        }
        reqVO.setEmployeeIds(employeeIds);
        return buildClockRespList(attendanceClockMapper.selectList(reqVO));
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
        if (clock.getSourceType() == null) {
            clock.setSourceType(HrmAttendanceClockSourceEnum.MANUAL.getSource());
        }
        if (clock.getStage() == null) {
            clock.setStage(HrmAttendanceClockStageEnum.FIRST.getStage());
        }
        if (clock.getStatus() == null) {
            clock.setStatus(calculateClockStatus(clock));
        }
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

    private List<HrmAttendanceClockRespVO> buildClockRespList(List<HrmAttendanceClockDO> clockList) {
        if (CollUtil.isEmpty(clockList)) {
            return Collections.emptyList();
        }
        Map<Long, HrmEmployeeDO> employeeMap = employeeService.getEmployeeMap(
                convertSet(clockList, HrmAttendanceClockDO::getEmployeeId));
        clockList.sort(Comparator.comparing(HrmAttendanceClockDO::getClockTime));
        return convertList(clockList,
                clock -> buildClockRespVO(clock, employeeMap.get(clock.getEmployeeId())));
    }

    private HrmAttendanceClockRespVO buildClockRespVO(HrmAttendanceClockDO clock, HrmEmployeeDO employee) {
        HrmAttendanceClockRespVO respVO = BeanUtils.toBean(clock, HrmAttendanceClockRespVO.class);
        if (employee != null) {
            respVO.setEmployeeName(employee.getName()).setJobNumber(employee.getJobNumber())
                    .setDeptId(employee.getDeptId()).setPostName(employee.getPostName());
        }
        return respVO;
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

    // TODO @AI：相信数据是干净的，不用做这个兜底；
    private LocalDateTime buildRangeEndTime(LocalDateTime beginTime, LocalTime endTime) {
        LocalDateTime result = beginTime.toLocalDate().atTime(endTime);
        return result.isAfter(beginTime) ? result : result.plusDays(1);
    }

    private LocalDateTime[] buildClockTimeRange(
            LocalDateTime attendanceTime, LocalTime beginTime, LocalTime endTime,
            LocalDateTime scheduledTime) {
        LocalDateTime rangeBeginTime = attendanceTime.toLocalDate().atTime(beginTime);
        LocalDateTime rangeEndTime = buildRangeEndTime(rangeBeginTime, endTime);
        if (isInTimeRange(scheduledTime, rangeBeginTime, rangeEndTime)) {
            return new LocalDateTime[]{rangeBeginTime, rangeEndTime};
        }
        if (isInTimeRange(scheduledTime, rangeBeginTime.minusDays(1), rangeEndTime.minusDays(1))) {
            return new LocalDateTime[]{rangeBeginTime.minusDays(1), rangeEndTime.minusDays(1)};
        }
        if (isInTimeRange(scheduledTime, rangeBeginTime.plusDays(1), rangeEndTime.plusDays(1))) {
            return new LocalDateTime[]{rangeBeginTime.plusDays(1), rangeEndTime.plusDays(1)};
        }
        return new LocalDateTime[]{rangeBeginTime, rangeEndTime};
    }

    // TODO @AI：一次性的就不要抽了。
    private boolean isInTimeRange(
            LocalDateTime time, LocalDateTime beginTime, LocalDateTime endTime) {
        return isBetween(beginTime, endTime, time);
    }

}
