package cn.iocoder.yudao.module.hrm.service.attendance;

import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.common.util.object.BeanUtils;
import cn.iocoder.yudao.module.hrm.controller.admin.attendance.vo.clock.HrmAttendanceClockPageReqVO;
import cn.iocoder.yudao.module.hrm.controller.admin.attendance.vo.clock.HrmAttendanceClockRespVO;
import cn.iocoder.yudao.module.hrm.controller.admin.attendance.vo.clock.HrmAttendanceClockSaveReqVO;
import cn.iocoder.yudao.module.hrm.controller.admin.employee.vo.employee.HrmEmployeePageReqVO;
import cn.iocoder.yudao.module.hrm.dal.dataobject.attendance.HrmAttendanceClockDO;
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
import org.springframework.util.StringUtils;
import org.springframework.validation.annotation.Validated;

import java.time.LocalDateTime;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.stream.Collectors;

import static cn.iocoder.yudao.framework.common.exception.util.ServiceExceptionUtil.exception;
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

    @Override
    public Long createAttendanceClock(HrmAttendanceClockSaveReqVO createReqVO) {
        // 1. 校验员工存在
        employeeService.validateEmployeeExists(createReqVO.getEmployeeId());

        // 2. 创建手工打卡记录，来源和状态均由后端确定
        // TODO @AI：可以简化为 clck；其他类似的变量也是；
        HrmAttendanceClockDO attendanceClock = BeanUtils.toBean(createReqVO, HrmAttendanceClockDO.class)
                .setSourceType(HrmAttendanceClockSourceEnum.MANUAL.getSource()).setStatus(null);
        fillAttendanceClockDefaultValue(attendanceClock);
        attendanceClockMapper.insert(attendanceClock);
        return attendanceClock.getId();
    }

    @Override
    public void updateAttendanceClock(HrmAttendanceClockSaveReqVO updateReqVO) {
        // 1.1 校验记录存在且为手工录入
        HrmAttendanceClockDO oldAttendanceClock = validateAttendanceClockExists(updateReqVO.getId());
        validateAttendanceClockManual(oldAttendanceClock);
        // 1.2 校验员工存在
        employeeService.validateEmployeeExists(updateReqVO.getEmployeeId());

        // 2. 更新手工打卡记录，重新计算状态
        HrmAttendanceClockDO attendanceClock = BeanUtils.toBean(updateReqVO, HrmAttendanceClockDO.class)
                .setSourceType(HrmAttendanceClockSourceEnum.MANUAL.getSource()).setStatus(null);
        fillAttendanceClockDefaultValue(attendanceClock);
        attendanceClockMapper.updateById(attendanceClock);
    }

    @Override
    public void deleteAttendanceClock(Long id) {
        // 1. 校验记录存在且为手工录入
        HrmAttendanceClockDO attendanceClock = validateAttendanceClockExists(id);
        validateAttendanceClockManual(attendanceClock);

        // 2. 删除手工打卡记录
        attendanceClockMapper.deleteById(id);
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void deleteAttendanceClockList(List<Long> ids) {
        // 1. 校验记录全部存在且均为手工录入，避免批量删除部分成功
        // TODO @AI：参考下 system user 模块？批量删除？
        // TODO @AI：convertSet？
        List<Long> distinctIds = ids == null ? Collections.emptyList() : ids.stream()
                .filter(Objects::nonNull).distinct().collect(Collectors.toList());
        // TODO @AI：CollUtil isEmpty
        if (distinctIds.isEmpty()) {
            throw exception(ATTENDANCE_CLOCK_NOT_EXISTS);
        }
        List<HrmAttendanceClockDO> attendanceClocks = attendanceClockMapper.selectByIds(distinctIds);
        if (attendanceClocks.size() != distinctIds.size()) {
            throw exception(ATTENDANCE_CLOCK_NOT_EXISTS);
        }
        attendanceClocks.forEach(this::validateAttendanceClockManual);

        // 2. 删除手工打卡记录
        attendanceClockMapper.deleteByIds(distinctIds);
    }

    @Override
    public HrmAttendanceClockDO getAttendanceClock(Long id) {
        return attendanceClockMapper.selectById(id);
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
        // TODO @AI：CollUtil isEmpty
        if (employeeIds == null || employeeIds.isEmpty()) {
            return Collections.emptyList();
        }
        return attendanceClockMapper.selectListByEmployeeIdsAndClockTimeBetween(
                employeeIds, beginClockTime, endClockTime);
    }

    @Override
    public PageResult<HrmAttendanceClockRespVO> getAttendanceClockPage(HrmAttendanceClockPageReqVO pageReqVO) {
        if (!resolveClockEmployeeIds(pageReqVO)) {
            return PageResult.empty();
        }
        PageResult<HrmAttendanceClockDO> pageResult = attendanceClockMapper.selectPage(pageReqVO);
        return new PageResult<>(buildClockRespList(pageResult.getList()), pageResult.getTotal());
    }

    @Override
    public List<HrmAttendanceClockRespVO> getAttendanceClockList(HrmAttendanceClockPageReqVO reqVO) {
        if (!resolveClockEmployeeIds(reqVO)) {
            return Collections.emptyList();
        }
        return buildClockRespList(attendanceClockMapper.selectList(reqVO));
    }

    private HrmAttendanceClockDO validateAttendanceClockExists(Long id) {
        HrmAttendanceClockDO attendanceClock = id == null ? null : attendanceClockMapper.selectById(id);
        if (attendanceClock == null) {
            throw exception(ATTENDANCE_CLOCK_NOT_EXISTS);
        }
        return attendanceClock;
    }

    private void validateAttendanceClockManual(HrmAttendanceClockDO attendanceClock) {
        // TODO @AI：notequals？
        if (!Objects.equals(attendanceClock.getSourceType(), HrmAttendanceClockSourceEnum.MANUAL.getSource())) {
            throw exception(ATTENDANCE_CLOCK_NON_MANUAL_MODIFY_FORBIDDEN);
        }
    }

    private void fillAttendanceClockDefaultValue(HrmAttendanceClockDO attendanceClock) {
        if (attendanceClock.getSourceType() == null) {
            attendanceClock.setSourceType(HrmAttendanceClockSourceEnum.MANUAL.getSource());
        }
        if (attendanceClock.getStage() == null) {
            attendanceClock.setStage(HrmAttendanceClockStageEnum.FIRST.getStage());
        }
        if (attendanceClock.getStatus() == null) {
            attendanceClock.setStatus(calculateClockStatus(attendanceClock));
        }
    }

    private Integer calculateClockStatus(HrmAttendanceClockDO attendanceClock) {
        ///  TODO @AI：方法注释
        if (Objects.equals(attendanceClock.getType(), HrmAttendanceClockTypeEnum.ON_DUTY.getType())
                && attendanceClock.getClockTime().isAfter(attendanceClock.getAttendanceTime())) {
            return HrmAttendanceClockStatusEnum.LATE.getStatus();
        }
        ///  TODO @AI：方法注释
        if (Objects.equals(attendanceClock.getType(), HrmAttendanceClockTypeEnum.OFF_DUTY.getType())
                && attendanceClock.getClockTime().isBefore(attendanceClock.getAttendanceTime())) {
            return HrmAttendanceClockStatusEnum.EARLY.getStatus();
        }
        return HrmAttendanceClockStatusEnum.NORMAL.getStatus();
    }

    private List<HrmAttendanceClockRespVO> buildClockRespList(List<HrmAttendanceClockDO> clockList) {
        if (clockList.isEmpty()) {
            return Collections.emptyList();
        }
        Set<Long> employeeIds = clockList.stream().map(HrmAttendanceClockDO::getEmployeeId).collect(Collectors.toSet());
        Map<Long, HrmEmployeeDO> employeeMap = employeeService.getEmployeeMap(employeeIds);
        return clockList.stream()
                .sorted(Comparator.comparing(HrmAttendanceClockDO::getClockTime))
                .map(clock -> buildClockRespVO(clock, employeeMap.get(clock.getEmployeeId())))
                .collect(Collectors.toList());
    }

    private HrmAttendanceClockRespVO buildClockRespVO(HrmAttendanceClockDO clock, HrmEmployeeDO employee) {
        HrmAttendanceClockRespVO respVO = BeanUtils.toBean(clock, HrmAttendanceClockRespVO.class);
        if (employee != null) {
            // TODO @AI：链式调用；
            respVO.setEmployeeName(employee.getName());
            respVO.setJobNumber(employee.getJobNumber());
            respVO.setDeptId(employee.getDeptId());
            respVO.setPostName(employee.getPostName());
        }
        return respVO;
    }

    // TODO @AI：是不是不返回 boolean；只返回 employeeIds；然后调用方处理；
    @SuppressWarnings("BooleanMethodIsAlwaysInverted")
    private boolean resolveClockEmployeeIds(HrmAttendanceClockPageReqVO reqVO) {
        if (!StringUtils.hasText(reqVO.getSearch()) && reqVO.getDeptId() == null) {
            return true;
        }
        // TODO @AI：convert？不需要声明这个变量；
        Collection<Long> employeeIds = selectEmployeeList(reqVO.getEmployeeId(), reqVO.getSearch(),
                reqVO.getDeptId()).stream()
                .map(HrmEmployeeDO::getId).collect(Collectors.toList());
        reqVO.setEmployeeIds(employeeIds);
        // TODO @AI：CollUtil isEmpty
        return !employeeIds.isEmpty();
    }

    // TODO @AI：一次性的，貌似不用愁方法哇！
    private List<HrmEmployeeDO> selectEmployeeList(Long employeeId, String search, Long deptId) {
        // TODO @AI：链式调用；
        HrmEmployeePageReqVO employeeReqVO = new HrmEmployeePageReqVO();
        employeeReqVO.setIds(employeeId == null ? null : Collections.singletonList(employeeId));
        employeeReqVO.setSearch(search);
        employeeReqVO.setDeptId(deptId);
        return employeeService.getEmployeeList(employeeReqVO);
    }

}
