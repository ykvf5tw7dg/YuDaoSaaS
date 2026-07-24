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
import static cn.iocoder.yudao.module.hrm.enums.ErrorCodeConstants.ATTENDANCE_GROUP_POINT_INVALID;
import static cn.iocoder.yudao.module.hrm.enums.ErrorCodeConstants.ATTENDANCE_GROUP_SCOPE_REQUIRED;
import static cn.iocoder.yudao.module.hrm.enums.ErrorCodeConstants.ATTENDANCE_GROUP_WIFI_INVALID;
import static cn.iocoder.yudao.module.hrm.enums.ErrorCodeConstants.ATTENDANCE_NAME_DUPLICATE;
import static cn.iocoder.yudao.module.hrm.enums.ErrorCodeConstants.ATTENDANCE_GROUP_SHIFT_INVALID;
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
        HrmAttendanceGroupDO group = attendanceGroupMapper.selectById(id);
        if (group == null) {
            return null;
        }
        return group;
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
        // TODO @AI：方法块内的注释
        if (attendanceGroup == null || CollUtil.isEmpty(attendanceDates)) {
            return Collections.emptyMap();
        }
        Map<LocalDate, HrmAttendanceGroupDO.SpecialDate> specialDateMap = convertMap(
                CollUtil.emptyIfNull(attendanceGroup.getSpecialDates()),
                specialDate -> specialDate.getDate().toLocalDate(), Function.identity(),
                (first, second) -> second);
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

    // TODO @AI：方法注释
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

    // TODO @AI：方法注释
    private HrmAttendanceGroupDO.Shift getWorkShift(
            HrmAttendanceGroupDO group, LocalDate attendanceDate) {
        HrmAttendanceGroupDO.Shift shift = getWeeklyShift(group, attendanceDate);
        if (shift != null || CollUtil.isEmpty(group.getShifts())) {
            return shift;
        }
        return CollUtil.getFirst(group.getShifts());
    }

    // TODO @AI：方法注释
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
        // 1.1 校验不同班次不能配置重复工作日
        Set<Integer> weeks = new HashSet<>();
        boolean duplicateWeek = reqVO.getShifts().stream()
                .flatMap(shift -> shift.getWeeks().stream())
                .anyMatch(week -> !weeks.add(week));
        if (duplicateWeek) {
            throw exception(ATTENDANCE_GROUP_SHIFT_INVALID);
        }
        // 1.2 校验特殊日期不能重复
        // TODO DONE @AI：字段合法性由 Bean Validation 负责，Service 只校验跨元素的日期唯一性。
        // TODO @AI：validator 是不是也可以校验这个日期噢；
        Set<LocalDate> specialDates = new HashSet<>();
        boolean duplicateSpecialDate = reqVO.getSpecialDates().stream()
                .anyMatch(specialDate -> !specialDates.add(specialDate.getDate().toLocalDate()));
        if (duplicateSpecialDate) {
            throw exception(ATTENDANCE_GROUP_SHIFT_INVALID);
        }

        // 2. 校验适用范围
        // TODO DONE @AI：集合非空与元素非空由 Bean Validation 负责，Service 保留跨集合至少选择一项的校验。
        Set<Long> deptIds = new HashSet<>(reqVO.getDeptIds());
        Set<Long> employeeIds = new HashSet<>(reqVO.getEmployeeIds());
        if (CollUtil.isEmpty(deptIds) && CollUtil.isEmpty(employeeIds)) {
            throw exception(ATTENDANCE_GROUP_SCOPE_REQUIRED);
        }
        // TODO DONE @AI：部门和员工的业务存在性仍由对应服务校验。
        deptApi.validateDeptList(deptIds);
        if (employeeService.getEmployeeMap(employeeIds).size() != employeeIds.size()) {
            throw exception(EMPLOYEE_NOT_EXISTS);
        }

        // 3. 校验已启用的定位和 WiFi 打卡配置
        // TODO DONE @AI：地点字段格式由 Bean Validation 负责，Service 只校验启用定位打卡后的配置必填关系。
        // TODO @AI：validator 是不是也可以校验这个噢
        if (Boolean.TRUE.equals(reqVO.getOpenPointCard()) && CollUtil.isEmpty(reqVO.getPoints())) {
            throw exception(ATTENDANCE_GROUP_POINT_INVALID);
        }
        // TODO DONE @AI：WiFi 字段格式由 Bean Validation 负责，Service 只校验启用 WiFi 打卡后的配置必填关系。
        // TODO @AI：validator 是不是也可以校验这个噢
        if (Boolean.TRUE.equals(reqVO.getOpenWifiCard()) && CollUtil.isEmpty(reqVO.getWifis())) {
            throw exception(ATTENDANCE_GROUP_WIFI_INVALID);
        }
    }

    // TODO DONE @AI：同一部门或员工只能归属一个考勤组，保存时接管范围是必要的业务约束。
    // TODO @AI：在确定下，这个是需要对齐的么？
    private void transferAttendanceGroupScope(Long attendanceGroupId, HrmAttendanceGroupSaveReqVO reqVO) {
        // 1. 新组接管所选部门及全部子部门，清理其它组的冲突部门范围
        Set<Long> deptIds = new HashSet<>(CollUtil.emptyIfNull(reqVO.getDeptIds()));
        deptIds.remove(null);
        Set<Long> deptScope = getDeptScope(deptIds);
        if (CollUtil.isNotEmpty(deptScope)) {
            for (HrmAttendanceGroupDO attendanceGroup : attendanceGroupMapper.selectListByDeptIds(deptScope)) {
                if (Objects.equals(attendanceGroup.getId(), attendanceGroupId)) {
                    continue;
                }
                List<Long> remainDeptIds = CollUtil.emptyIfNull(attendanceGroup.getDeptIds()).stream()
                        .filter(deptId -> !deptScope.contains(deptId)).collect(Collectors.toList());
                attendanceGroupMapper.updateById(new HrmAttendanceGroupDO()
                        .setId(attendanceGroup.getId()).setDeptIds(remainDeptIds));
            }
        }

        // 2. 新组接管显式员工及部门范围内员工，清理其它组的冲突员工范围
        Set<Long> employeeIds = new HashSet<>(CollUtil.emptyIfNull(reqVO.getEmployeeIds()));
        employeeIds.remove(null);
        if (CollUtil.isNotEmpty(deptScope)) {
            employeeService.getEmployeeListByDeptIds(deptScope).stream()
                    .map(HrmEmployeeDO::getId).filter(Objects::nonNull).forEach(employeeIds::add);
        }
        if (CollUtil.isNotEmpty(employeeIds)) {
            for (HrmAttendanceGroupDO attendanceGroup : attendanceGroupMapper.selectListByEmployeeIds(employeeIds)) {
                if (Objects.equals(attendanceGroup.getId(), attendanceGroupId)) {
                    continue;
                }
                List<Long> remainEmployeeIds = CollUtil.emptyIfNull(attendanceGroup.getEmployeeIds()).stream()
                        .filter(employeeId -> !employeeIds.contains(employeeId)).collect(Collectors.toList());
                attendanceGroupMapper.updateById(new HrmAttendanceGroupDO()
                        .setId(attendanceGroup.getId()).setEmployeeIds(remainEmployeeIds));
            }
        }
    }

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

    // TODO @芋艿：需要判断下；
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
