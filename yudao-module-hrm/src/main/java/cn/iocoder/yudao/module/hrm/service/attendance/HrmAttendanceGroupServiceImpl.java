package cn.iocoder.yudao.module.hrm.service.attendance;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.ObjUtil;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.common.util.object.BeanUtils;
import cn.iocoder.yudao.module.hrm.controller.admin.attendance.vo.group.HrmAttendanceGroupPageReqVO;
import cn.iocoder.yudao.module.hrm.controller.admin.attendance.vo.group.HrmAttendanceGroupSaveReqVO;
import cn.iocoder.yudao.module.hrm.dal.dataobject.attendance.HrmAttendanceGroupDO;
import cn.iocoder.yudao.module.hrm.dal.dataobject.attendance.HrmAttendanceHolidayDO;
import cn.iocoder.yudao.module.hrm.dal.dataobject.employee.HrmEmployeeDO;
import cn.iocoder.yudao.module.hrm.dal.mysql.attendance.HrmAttendanceGroupMapper;
import cn.iocoder.yudao.module.hrm.enums.attendance.HrmAttendanceHolidayTypeEnum;
import cn.iocoder.yudao.module.hrm.service.employee.HrmEmployeeService;
import cn.iocoder.yudao.module.system.api.dept.DeptApi;
import cn.iocoder.yudao.module.system.api.dept.dto.DeptRespDTO;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.validation.annotation.Validated;

import java.time.LocalDate;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.function.Function;

import static cn.iocoder.yudao.framework.common.exception.util.ServiceExceptionUtil.exception;
import static cn.iocoder.yudao.framework.common.util.collection.CollectionUtils.convertList;
import static cn.iocoder.yudao.framework.common.util.collection.CollectionUtils.convertMap;
import static cn.iocoder.yudao.framework.common.util.collection.CollectionUtils.convertSet;
import static cn.iocoder.yudao.module.hrm.enums.ErrorCodeConstants.ATTENDANCE_DEFAULT_CANNOT_DELETE;
import static cn.iocoder.yudao.module.hrm.enums.ErrorCodeConstants.ATTENDANCE_GROUP_NOT_EXISTS;
import static cn.iocoder.yudao.module.hrm.enums.ErrorCodeConstants.ATTENDANCE_NAME_DUPLICATE;

/**
 * HRM 考勤组 Service 实现类
 *
 * @author 芋道源码
 */
@Service
@Validated
public class HrmAttendanceGroupServiceImpl implements HrmAttendanceGroupService {

    @Resource
    private HrmAttendanceGroupMapper attendanceGroupMapper;

    @Resource
    private HrmEmployeeService employeeService;

    @Resource
    private DeptApi deptApi;

    @Override
    @Transactional(rollbackFor = Exception.class)
    public Long createAttendanceGroup(HrmAttendanceGroupSaveReqVO createReqVO) {
        // 1.1 校验考勤组名称唯一
        validateAttendanceGroupNameUnique(null, createReqVO.getName());
        // 1.2 校验班次、特殊日期和适用范围
        validateAttendanceGroup(createReqVO);

        // 2. 创建考勤组
        HrmAttendanceGroupDO group = BeanUtils.toBean(createReqVO, HrmAttendanceGroupDO.class)
                .setDefaultStatus(false);
        attendanceGroupMapper.insert(group);

        // 3. 接管考勤组适用范围
        transferAttendanceGroupScope(group.getId(), createReqVO);
        return group.getId();
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void updateAttendanceGroup(HrmAttendanceGroupSaveReqVO updateReqVO) {
        // 1.1 校验考勤组是否存在
        validateAttendanceGroupExists(updateReqVO.getId());
        // 1.2 校验考勤组名称唯一
        validateAttendanceGroupNameUnique(updateReqVO.getId(), updateReqVO.getName());
        // 1.3 校验班次、特殊日期和适用范围
        validateAttendanceGroup(updateReqVO);

        // 2. 更新考勤组
        HrmAttendanceGroupDO group = BeanUtils.toBean(updateReqVO, HrmAttendanceGroupDO.class);
        attendanceGroupMapper.updateById(group);

        // 3. 接管考勤组适用范围
        transferAttendanceGroupScope(updateReqVO.getId(), updateReqVO);
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void deleteAttendanceGroup(Long id) {
        // 1. 校验考勤组是否存在且不是默认考勤组
        HrmAttendanceGroupDO group = validateAttendanceGroupExists(id);
        if (Boolean.TRUE.equals(group.getDefaultStatus())) {
            throw exception(ATTENDANCE_DEFAULT_CANNOT_DELETE);
        }

        // 2. 删除考勤组
        attendanceGroupMapper.deleteById(id);
    }

    @Override
    public HrmAttendanceGroupDO getAttendanceGroup(Long id) {
        return attendanceGroupMapper.selectById(id);
    }

    @Override
    public HrmAttendanceGroupDO getMyAttendanceGroup(Long employeeId) {
        // 1. 校验员工是否存在
        Long deptId = employeeService.validateEmployeeExists(employeeId).getDeptId();

        // 2.1 优先按员工关联匹配考勤组
        HrmAttendanceGroupDO group = attendanceGroupMapper.selectByEmployeeId(employeeId);
        // 2.2 其次按直属部门到父部门的顺序匹配，最近的部门优先
        if (group == null && deptId != null) {
            List<Long> deptHierarchy = getDeptHierarchy(deptId);
            Map<Long, HrmAttendanceGroupDO> deptGroupMap = new HashMap<>();
            if (CollUtil.isNotEmpty(deptHierarchy)) {
                for (HrmAttendanceGroupDO deptGroup : attendanceGroupMapper.selectListByDeptIds(deptHierarchy)) {
                    for (Long groupDeptId : CollUtil.emptyIfNull(deptGroup.getDeptIds())) {
                        deptGroupMap.putIfAbsent(groupDeptId, deptGroup);
                    }
                }
            }
            for (Long currentDeptId : deptHierarchy) {
                group = deptGroupMap.get(currentDeptId);
                if (group != null) {
                    break;
                }
            }
        }
        // 2.3 最后使用默认考勤组
        if (group == null) {
            group = attendanceGroupMapper.selectByDefaultStatus();
        }

        // 3. 返回考勤组详情
        return group;
    }

    @Override
    public Map<Long, HrmAttendanceGroupDO> getAttendanceGroupMap(Collection<Long> employeeIds) {
        if (CollUtil.isEmpty(employeeIds)) {
            return Collections.emptyMap();
        }
        Map<Long, HrmEmployeeDO> employeeMap = employeeService.getEmployeeMap(employeeIds);
        if (CollUtil.isEmpty(employeeMap)) {
            return Collections.emptyMap();
        }

        // 1. 按考勤组优先级归集员工、部门和默认考勤组
        Map<Long, HrmAttendanceGroupDO> employeeGroupMap = new HashMap<>();
        Map<Long, HrmAttendanceGroupDO> deptGroupMap = new HashMap<>();
        HrmAttendanceGroupDO defaultGroup = null;
        for (HrmAttendanceGroupDO group : attendanceGroupMapper.selectListOrderByDefaultStatusAndId()) {
            if (defaultGroup == null && Boolean.TRUE.equals(group.getDefaultStatus())) {
                defaultGroup = group;
            }
            for (Long employeeId : CollUtil.emptyIfNull(group.getEmployeeIds())) {
                if (employeeMap.containsKey(employeeId)) {
                    employeeGroupMap.putIfAbsent(employeeId, group);
                }
            }
            for (Long deptId : CollUtil.emptyIfNull(group.getDeptIds())) {
                deptGroupMap.putIfAbsent(deptId, group);
            }
        }

        // 2. 按员工、最近上级部门、默认考勤组的顺序匹配
        Map<Long, HrmAttendanceGroupDO> result = new HashMap<>();
        Map<Long, List<Long>> deptHierarchyMap = new HashMap<>();
        for (HrmEmployeeDO employee : employeeMap.values()) {
            HrmAttendanceGroupDO group = employeeGroupMap.get(employee.getId());
            if (group == null && employee.getDeptId() != null) {
                List<Long> deptHierarchy = deptHierarchyMap.computeIfAbsent(
                        employee.getDeptId(), this::getDeptHierarchy);
                for (Long deptId : deptHierarchy) {
                    group = deptGroupMap.get(deptId);
                    if (group != null) {
                        break;
                    }
                }
            }
            if (group == null) {
                group = defaultGroup;
            }
            if (group != null) {
                result.put(employee.getId(), group);
            }
        }
        return result;
    }

    @Override
    public Map<LocalDate, HrmAttendanceGroupDO.Shift> getAttendanceGroupShiftMap(
            HrmAttendanceGroupDO attendanceGroup, Collection<LocalDate> attendanceDates,
            Map<LocalDate, HrmAttendanceHolidayDO> holidayMap) {
        if (attendanceGroup == null || CollUtil.isEmpty(attendanceDates)) {
            return Collections.emptyMap();
        }

        // 1. 将考勤组特殊日期按自然日归集，便于优先匹配
        Map<LocalDate, HrmAttendanceGroupDO.SpecialDate> specialDateMap = convertMap(
                CollUtil.emptyIfNull(attendanceGroup.getSpecialDates()),
                specialDate -> specialDate.getDate().toLocalDate(), Function.identity(),
                (first, second) -> second);

        // 2. 逐日结合特殊日期、法定节假日和每周班次解析实际班次
        Map<LocalDate, HrmAttendanceGroupDO.Shift> result = new LinkedHashMap<>();
        for (LocalDate attendanceDate : attendanceDates) {
            if (attendanceDate == null) {
                continue;
            }
            HrmAttendanceHolidayDO holiday = holidayMap == null ? null : holidayMap.get(attendanceDate);
            HrmAttendanceGroupDO.Shift shift = resolveAttendanceGroupShift(
                    attendanceGroup, attendanceDate, holiday, specialDateMap.get(attendanceDate));
            result.put(attendanceDate, shift);
        }
        return result;
    }

    @Override
    public PageResult<HrmAttendanceGroupDO> getAttendanceGroupPage(HrmAttendanceGroupPageReqVO pageReqVO) {
        return attendanceGroupMapper.selectPage(pageReqVO);
    }

    @Override
    public List<HrmAttendanceGroupDO> getAttendanceGroupList() {
        return attendanceGroupMapper.selectListOrderByDefaultStatusAndId();
    }

    @Override
    public HrmAttendanceGroupDO validateAttendanceGroupExists(Long id) {
        HrmAttendanceGroupDO group = attendanceGroupMapper.selectById(id);
        if (group == null) {
            throw exception(ATTENDANCE_GROUP_NOT_EXISTS);
        }
        return group;
    }

    /**
     * 解析指定日期实际执行的考勤班次：特殊日期优先于法定节假日，法定节假日优先于每周班次
     *
     * @param group 考勤组
     * @param attendanceDate 考勤日期
     * @param holiday 法定节假日
     * @param specialDate 考勤组特殊日期
     * @return 实际班次；休息日返回 {@code null}
     */
    private HrmAttendanceGroupDO.Shift resolveAttendanceGroupShift(
            HrmAttendanceGroupDO group, LocalDate attendanceDate,
            HrmAttendanceHolidayDO holiday, HrmAttendanceGroupDO.SpecialDate specialDate) {
        // 命中特殊日期时，以考勤组的工作日或休息日配置为准
        if (specialDate != null) {
            return Objects.equals(specialDate.getType(), HrmAttendanceHolidayTypeEnum.WORK.getType())
                    ? getWorkShift(group, attendanceDate) : null;
        }
        // 未配置特殊日期时，再按法定节假日决定休息或补班
        if (holiday != null) {
            if (Objects.equals(holiday.getType(), HrmAttendanceHolidayTypeEnum.REST.getType())
                    && Boolean.TRUE.equals(group.getRest())) {
                return null;
            }
            if (Objects.equals(holiday.getType(), HrmAttendanceHolidayTypeEnum.WORK.getType())) {
                return getWorkShift(group, attendanceDate);
            }
        }
        return getWeeklyShift(group, attendanceDate);
    }

    /**
     * 获得指定工作日的班次：优先使用当天配置的每周班次；补班日期未命中时，回退到考勤组第一个班次
     *
     * @param group 考勤组
     * @param attendanceDate 考勤日期
     * @return 工作日班次
     */
    private HrmAttendanceGroupDO.Shift getWorkShift(
            HrmAttendanceGroupDO group, LocalDate attendanceDate) {
        HrmAttendanceGroupDO.Shift shift = getWeeklyShift(group, attendanceDate);
        if (shift != null || CollUtil.isEmpty(group.getShifts())) {
            return shift;
        }
        return CollUtil.getFirst(group.getShifts());
    }

    /**
     * 获得指定日期配置的每周班次
     *
     * @param group 考勤组
     * @param attendanceDate 考勤日期
     * @return 每周班次；未配置时返回 {@code null}
     */
    private HrmAttendanceGroupDO.Shift getWeeklyShift(
            HrmAttendanceGroupDO group, LocalDate attendanceDate) {
        if (CollUtil.isEmpty(group.getShifts())) {
            return null;
        }
        int week = attendanceDate.getDayOfWeek().getValue();
        return CollUtil.findOne(group.getShifts(),
                shift -> shift != null && CollUtil.contains(shift.getWeeks(), week));
    }

    private void validateAttendanceGroupNameUnique(Long id, String name) {
        HrmAttendanceGroupDO group = attendanceGroupMapper.selectByName(name);
        if (group != null && ObjUtil.notEqual(group.getId(), id)) {
            throw exception(ATTENDANCE_NAME_DUPLICATE);
        }
    }

    private void validateAttendanceGroup(HrmAttendanceGroupSaveReqVO reqVO) {
        // 1. 校验适用部门存在
        deptApi.validateDeptList(reqVO.getDeptIds());
        // 2. 校验适用员工存在
        employeeService.validateEmployeeListExists(reqVO.getEmployeeIds());
    }

    /**
     * 接管考勤组适用范围：同一部门或员工只能归属一个考勤组。当前考勤组保存后，从其它考勤组移除冲突的部门和员工
     *
     * @param attendanceGroupId 当前考勤组编号
     * @param reqVO 考勤组保存信息
     */
    private void transferAttendanceGroupScope(Long attendanceGroupId, HrmAttendanceGroupSaveReqVO reqVO) {
        // 1. 新组接管所选部门及全部子部门，清理其它组的冲突部门范围
        Set<Long> deptIds = new HashSet<>(reqVO.getDeptIds());
        Set<Long> deptScope = new HashSet<>(deptIds);
        deptScope.addAll(convertSet(deptApi.getChildDeptList(deptIds), DeptRespDTO::getId));
        if (CollUtil.isNotEmpty(deptScope)) {
            for (HrmAttendanceGroupDO group : attendanceGroupMapper.selectListByDeptIds(deptScope)) {
                if (Objects.equals(group.getId(), attendanceGroupId)) {
                    continue;
                }
                List<Long> remainDeptIds = CollUtil.subtractToList(
                        CollUtil.emptyIfNull(group.getDeptIds()), deptScope);
                attendanceGroupMapper.updateById(new HrmAttendanceGroupDO()
                        .setId(group.getId()).setDeptIds(remainDeptIds));
            }
        }

        // 2. 新组接管显式员工及部门范围内员工，清理其它组的冲突员工范围
        Set<Long> employeeIds = new HashSet<>(reqVO.getEmployeeIds());
        // 2.1 将适用部门下的员工并入接管范围
        if (CollUtil.isNotEmpty(deptScope)) {
            List<HrmEmployeeDO> deptEmployees = employeeService.getEmployeeListByDeptIds(deptScope);
            employeeIds.addAll(convertSet(deptEmployees, HrmEmployeeDO::getId));
        }
        // 2.2 从其它考勤组移除被当前组接管的员工
        if (CollUtil.isNotEmpty(employeeIds)) {
            for (HrmAttendanceGroupDO group : attendanceGroupMapper.selectListByEmployeeIds(employeeIds)) {
                if (Objects.equals(group.getId(), attendanceGroupId)) {
                    continue;
                }
                List<Long> remainEmployeeIds = CollUtil.subtractToList(
                        CollUtil.emptyIfNull(group.getEmployeeIds()), employeeIds);
                attendanceGroupMapper.updateById(new HrmAttendanceGroupDO()
                        .setId(group.getId()).setEmployeeIds(remainEmployeeIds));
            }
        }
    }

    /**
     * 获得指定部门及其全部父部门编号：按当前部门、直属父部门到根部门的顺序返回
     *
     * @param deptId 部门编号
     * @return 部门层级编号列表
     */
    private List<Long> getDeptHierarchy(Long deptId) {
        List<Long> deptIds = convertList(deptApi.getParentDeptList(deptId), DeptRespDTO::getId);
        deptIds.add(0, deptId);
        return deptIds;
    }

}
