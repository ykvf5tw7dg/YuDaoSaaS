package cn.iocoder.yudao.module.hrm.service.attendance;

import cn.hutool.core.collection.CollUtil;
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
import java.util.ArrayList;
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
import java.util.stream.Collectors;

import static cn.iocoder.yudao.framework.common.exception.util.ServiceExceptionUtil.exception;
import static cn.iocoder.yudao.framework.common.util.collection.CollectionUtils.convertMap;
import static cn.iocoder.yudao.module.hrm.enums.ErrorCodeConstants.ATTENDANCE_DEFAULT_CANNOT_DELETE;
import static cn.iocoder.yudao.module.hrm.enums.ErrorCodeConstants.ATTENDANCE_GROUP_NOT_EXISTS;
import static cn.iocoder.yudao.module.hrm.enums.ErrorCodeConstants.ATTENDANCE_NAME_DUPLICATE;
import static cn.iocoder.yudao.module.hrm.enums.ErrorCodeConstants.EMPLOYEE_NOT_EXISTS;

// TODO DONE @AI：考勤组局部变量统一简化为 group，保留 Mapper 等成员的完整业务命名。
/**
 * HRM 考勤组 Service 实现类
 *
 * @author 芋道源码
 */
@Service
@Validated
public class HrmAttendanceGroupServiceImpl implements HrmAttendanceGroupService {

    private static final int MAX_DEPT_HIERARCHY_DEPTH = 20;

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
            result.put(attendanceDate, resolveAttendanceGroupShift(
                    attendanceGroup, attendanceDate, holiday, specialDateMap.get(attendanceDate)));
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
     * 解析指定日期实际执行的考勤班次
     *
     * 特殊日期优先于法定节假日，法定节假日优先于每周班次。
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
        if (specialDate != null) {
            return Objects.equals(specialDate.getType(), HrmAttendanceHolidayTypeEnum.WORK.getType())
                    ? getWorkShift(group, attendanceDate) : null;
        }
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
     * 获得指定工作日的班次
     *
     * 优先使用当天配置的每周班次；补班日期未命中时，回退到考勤组第一个班次。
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
        if (group != null && !Objects.equals(group.getId(), id)) {
            throw exception(ATTENDANCE_NAME_DUPLICATE);
        }
    }

    private void validateAttendanceGroup(HrmAttendanceGroupSaveReqVO reqVO) {
        // 1. 校验适用范围中的部门和员工存在
        // TODO @AI：是不是分成 1. 2. 一个校验员工、一个校验部门；
        // TODO @AI：是不是在 employeeService 支持一个 validateEmployeeListExists(Collection<Long> employeeIds) 方法，批量校验员工是否存在；这样更精简
        Set<Long> deptIds = new HashSet<>(reqVO.getDeptIds());
        Set<Long> employeeIds = new HashSet<>(reqVO.getEmployeeIds());
        deptApi.validateDeptList(deptIds);
        if (employeeService.getEmployeeMap(employeeIds).size() != employeeIds.size()) {
            throw exception(EMPLOYEE_NOT_EXISTS);
        }
    }

    // TODO @AI：这个方法上，增加一个注释噢；
    private void transferAttendanceGroupScope(Long attendanceGroupId, HrmAttendanceGroupSaveReqVO reqVO) {
        // 1. 新组接管所选部门及全部子部门，清理其它组的冲突部门范围
        Set<Long> deptIds = new HashSet<>(reqVO.getDeptIds());
        Set<Long> deptScope = getDeptScope(deptIds);
        if (CollUtil.isNotEmpty(deptScope)) {
            for (HrmAttendanceGroupDO group : attendanceGroupMapper.selectListByDeptIds(deptScope)) {
                if (Objects.equals(group.getId(), attendanceGroupId)) {
                    continue;
                }
                // TODO @AI：CollectionUtils filter
                List<Long> remainDeptIds = CollUtil.emptyIfNull(group.getDeptIds()).stream()
                        .filter(deptId -> !deptScope.contains(deptId)).collect(Collectors.toList());
                attendanceGroupMapper.updateById(new HrmAttendanceGroupDO()
                        .setId(group.getId()).setDeptIds(remainDeptIds));
            }
        }

        // TODO @AI：2.1 2.2 单独写下注释？
        // 2. 新组接管显式员工及部门范围内员工，清理其它组的冲突员工范围
        Set<Long> employeeIds = new HashSet<>(reqVO.getEmployeeIds());
        if (CollUtil.isNotEmpty(deptScope)) {
            // TODO @AI：这样写，会不会不好理解哈？写成多行，不用一次性这样 stream 操作；
            employeeService.getEmployeeListByDeptIds(deptScope).stream()
                    .map(HrmEmployeeDO::getId).filter(Objects::nonNull).forEach(employeeIds::add);
        }
        if (CollUtil.isNotEmpty(employeeIds)) {
            for (HrmAttendanceGroupDO group : attendanceGroupMapper.selectListByEmployeeIds(employeeIds)) {
                if (Objects.equals(group.getId(), attendanceGroupId)) {
                    continue;
                }
                // TODO @AI：这样写，会不会不好理解哈？写成多行，不用一次性这样 stream 操作；
                List<Long> remainEmployeeIds = CollUtil.emptyIfNull(group.getEmployeeIds()).stream()
                        .filter(employeeId -> !employeeIds.contains(employeeId)).collect(Collectors.toList());
                attendanceGroupMapper.updateById(new HrmAttendanceGroupDO()
                        .setId(group.getId()).setEmployeeIds(remainEmployeeIds));
            }
        }
    }

    // TODO @AI：这个是不是 deptApi 可以提供一个 API？额外有个数组的 deptIds
    private Set<Long> getDeptScope(Collection<Long> deptIds) {
        Set<Long> result = new HashSet<>(deptIds);
        for (Long deptId : deptIds) {
            List<DeptRespDTO> childDepts = deptApi.getChildDeptList(deptId);
            if (CollUtil.isNotEmpty(childDepts)) {
                childDepts.stream().map(DeptRespDTO::getId).filter(Objects::nonNull).forEach(result::add);
            }
        }
        return result;
    }

    // TODO @AI：是不是在 deptApi 可以增加下哈？
    private List<Long> getDeptHierarchy(Long deptId) {
        List<Long> result = new ArrayList<>();
        Set<Long> visitedDeptIds = new HashSet<>();
        Long currentDeptId = deptId;
        for (int i = 0; i < MAX_DEPT_HIERARCHY_DEPTH && currentDeptId != null && currentDeptId > 0
                && visitedDeptIds.add(currentDeptId); i++) {
            result.add(currentDeptId);
            DeptRespDTO dept = deptApi.getDept(currentDeptId);
            if (dept == null) {
                break;
            }
            currentDeptId = dept.getParentId();
        }
        return result;
    }

}
