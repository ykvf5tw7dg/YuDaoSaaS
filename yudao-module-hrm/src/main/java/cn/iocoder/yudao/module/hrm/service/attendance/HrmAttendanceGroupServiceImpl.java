package cn.iocoder.yudao.module.hrm.service.attendance;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.StrUtil;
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

import java.math.BigDecimal;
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
import java.util.regex.Pattern;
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

// TODO @AI：attendanceGroup 改成 group
/**
 * HRM 考勤组 Service 实现类
 *
 * @author 芋道源码
 */
@Service
@Validated
public class HrmAttendanceGroupServiceImpl implements HrmAttendanceGroupService {

    // TODO @AI：validator
    private static final BigDecimal MIN_LATITUDE = new BigDecimal("-90");
    private static final BigDecimal MAX_LATITUDE = new BigDecimal("90");
    private static final BigDecimal MIN_LONGITUDE = new BigDecimal("-180");
    private static final BigDecimal MAX_LONGITUDE = new BigDecimal("180");

    // TODO @AI：validator
    private static final int MAX_POINT_NAME_LENGTH = 50;
    private static final int MAX_POINT_ADDRESS_LENGTH = 255;
    private static final int MAX_WIFI_SSID_LENGTH = 50;
    private static final int MAX_DEPT_HIERARCHY_DEPTH = 20;
    private static final Pattern WIFI_MAC_PATTERN = Pattern.compile(
            "^((([0-9a-f]{2}:){5})|(([0-9a-f]{2}-){5}))[0-9a-f]{2}$", Pattern.CASE_INSENSITIVE);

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
        HrmAttendanceGroupDO attendanceGroup = BeanUtils.toBean(createReqVO, HrmAttendanceGroupDO.class);
        fillAttendanceGroupDefaultValue(attendanceGroup);
        attendanceGroup.setDefaultSetting(false);
        attendanceGroupMapper.insert(attendanceGroup);

        // 3. 接管考勤组适用范围
        transferAttendanceGroupScope(attendanceGroup.getId(), createReqVO);
        return attendanceGroup.getId();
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
        HrmAttendanceGroupDO attendanceGroup = BeanUtils.toBean(updateReqVO, HrmAttendanceGroupDO.class);
        fillAttendanceGroupDefaultValue(attendanceGroup);
        attendanceGroupMapper.updateById(attendanceGroup);

        // 3. 接管考勤组适用范围
        transferAttendanceGroupScope(updateReqVO.getId(), updateReqVO);
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void deleteAttendanceGroup(Long id) {
        // 1. 校验考勤组是否存在且不是默认考勤组
        HrmAttendanceGroupDO attendanceGroup = validateAttendanceGroupExists(id);
        if (Boolean.TRUE.equals(attendanceGroup.getDefaultSetting())) {
            throw exception(ATTENDANCE_DEFAULT_CANNOT_DELETE);
        }

        // 2. 删除考勤组
        attendanceGroupMapper.deleteById(id);
    }

    @Override
    public HrmAttendanceGroupDO getAttendanceGroup(Long id) {
        HrmAttendanceGroupDO attendanceGroup = attendanceGroupMapper.selectById(id);
        if (attendanceGroup == null) {
            return null;
        }
        return attendanceGroup;
    }

    @Override
    public HrmAttendanceGroupDO getMyAttendanceGroup(Long employeeId) {
        // 1. 校验员工是否存在
        Long deptId = employeeService.validateEmployeeExists(employeeId).getDeptId();

        // 2.1 优先按员工关联匹配考勤组
        HrmAttendanceGroupDO attendanceGroup = attendanceGroupMapper.selectByEmployeeId(employeeId);
        // 2.2 其次按直属部门到父部门的顺序匹配，最近的部门优先
        if (attendanceGroup == null && deptId != null) {
            List<Long> deptHierarchy = getDeptHierarchy(deptId);
            Map<Long, HrmAttendanceGroupDO> deptGroupMap = new HashMap<>();
            if (CollUtil.isNotEmpty(deptHierarchy)) {
                for (HrmAttendanceGroupDO group : attendanceGroupMapper.selectListByDeptIds(deptHierarchy)) {
                    for (Long groupDeptId : CollUtil.emptyIfNull(group.getDeptIds())) {
                        deptGroupMap.putIfAbsent(groupDeptId, group);
                    }
                }
            }
            for (Long currentDeptId : deptHierarchy) {
                attendanceGroup = deptGroupMap.get(currentDeptId);
                if (attendanceGroup != null) {
                    break;
                }
            }
        }
        // 2.3 最后使用默认考勤组
        if (attendanceGroup == null) {
            attendanceGroup = attendanceGroupMapper.selectDefaultGroup();
        }

        // 3. 返回考勤组详情
        return attendanceGroup;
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
        for (HrmAttendanceGroupDO attendanceGroup : attendanceGroupMapper.selectListOrderByDefaultSettingAndId()) {
            if (defaultGroup == null && Boolean.TRUE.equals(attendanceGroup.getDefaultSetting())) {
                defaultGroup = attendanceGroup;
            }
            for (Long employeeId : CollUtil.emptyIfNull(attendanceGroup.getEmployeeIds())) {
                if (employeeMap.containsKey(employeeId)) {
                    employeeGroupMap.putIfAbsent(employeeId, attendanceGroup);
                }
            }
            for (Long deptId : CollUtil.emptyIfNull(attendanceGroup.getDeptIds())) {
                deptGroupMap.putIfAbsent(deptId, attendanceGroup);
            }
        }

        // 2. 按员工、最近上级部门、默认考勤组的顺序匹配
        Map<Long, HrmAttendanceGroupDO> result = new HashMap<>();
        Map<Long, List<Long>> deptHierarchyMap = new HashMap<>();
        for (HrmEmployeeDO employee : employeeMap.values()) {
            HrmAttendanceGroupDO attendanceGroup = employeeGroupMap.get(employee.getId());
            if (attendanceGroup == null && employee.getDeptId() != null) {
                List<Long> deptHierarchy = deptHierarchyMap.computeIfAbsent(
                        employee.getDeptId(), this::getDeptHierarchy);
                for (Long deptId : deptHierarchy) {
                    attendanceGroup = deptGroupMap.get(deptId);
                    if (attendanceGroup != null) {
                        break;
                    }
                }
            }
            if (attendanceGroup == null) {
                attendanceGroup = defaultGroup;
            }
            if (attendanceGroup != null) {
                result.put(employee.getId(), attendanceGroup);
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
        return attendanceGroupMapper.selectListOrderByDefaultSettingAndId();
    }

    @Override
    public HrmAttendanceGroupDO validateAttendanceGroupExists(Long id) {
        HrmAttendanceGroupDO attendanceGroup = attendanceGroupMapper.selectById(id);
        if (attendanceGroup == null) {
            throw exception(ATTENDANCE_GROUP_NOT_EXISTS);
        }
        return attendanceGroup;
    }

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

    private HrmAttendanceGroupDO.Shift getWorkShift(
            HrmAttendanceGroupDO group, LocalDate attendanceDate) {
        HrmAttendanceGroupDO.Shift shift = getWeeklyShift(group, attendanceDate);
        if (shift != null || CollUtil.isEmpty(group.getShifts())) {
            return shift;
        }
        return CollUtil.getFirst(group.getShifts());
    }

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
        // 1. 校验班次和特殊日期配置
        if (!isShiftSettingValid(reqVO.getShifts())) {
            throw exception(ATTENDANCE_GROUP_SHIFT_INVALID);
        }
        // TODO @AI：validator 校验？
        Set<LocalDate> specialDates = new HashSet<>();
        boolean invalidSpecialDate = CollUtil.emptyIfNull(reqVO.getSpecialDates()).stream()
                .anyMatch(specialDate -> specialDate == null || specialDate.getDate() == null
                        || HrmAttendanceHolidayTypeEnum.valueOf(specialDate.getType()) == null
                        || !specialDates.add(specialDate.getDate().toLocalDate()));
        if (invalidSpecialDate) {
            throw exception(ATTENDANCE_GROUP_SHIFT_INVALID);
        }

        // 2. 校验适用范围
        // TODO @AI：validator 校验？
        Set<Long> deptIds = new HashSet<>(CollUtil.emptyIfNull(reqVO.getDeptIds()));
        deptIds.remove(null);
        Set<Long> employeeIds = new HashSet<>(CollUtil.emptyIfNull(reqVO.getEmployeeIds()));
        employeeIds.remove(null);
        if (CollUtil.isEmpty(deptIds) && CollUtil.isEmpty(employeeIds)) {
            throw exception(ATTENDANCE_GROUP_SCOPE_REQUIRED);
        }
        // TODO @AI：如下的校验没问题；
        deptApi.validateDeptList(deptIds);
        if (employeeService.getEmployeeMap(employeeIds).size() != employeeIds.size()) {
            throw exception(EMPLOYEE_NOT_EXISTS);
        }

        // 3. 校验已启用的定位和 WiFi 打卡配置
        validateAttendancePointList(reqVO);
        validateAttendanceWifiList(reqVO);
    }

    // TODO @AI：validator 校验？
    private boolean isShiftSettingValid(List<HrmAttendanceGroupDO.Shift> shifts) {
        if (CollUtil.isEmpty(shifts)) {
            return false;
        }
        Set<Integer> weeks = new HashSet<>();
        for (HrmAttendanceGroupDO.Shift shift : shifts) {
            if (shift == null || CollUtil.isEmpty(shift.getWeeks())
                    || shift.getStartTime() == null || shift.getEndTime() == null
                    || shift.getClockInStartTime() == null || shift.getClockInEndTime() == null
                    || shift.getClockOutStartTime() == null || shift.getClockOutEndTime() == null
                    || shift.getRestStartTime() == null || shift.getRestEndTime() == null
                    || shift.getWeeks().stream().anyMatch(week -> week == null || week < 1 || week > 7
                            || !weeks.add(week))) {
                return false;
            }
        }
        return true;
    }

    // TODO @AI：validator 校验？
    private void validateAttendancePointList(HrmAttendanceGroupSaveReqVO reqVO) {
        if (!Boolean.TRUE.equals(reqVO.getOpenPointCard())) {
            return;
        }
        if (CollUtil.isEmpty(reqVO.getPoints())) {
            throw exception(ATTENDANCE_GROUP_POINT_INVALID);
        }
        for (HrmAttendanceGroupDO.Point point : reqVO.getPoints()) {
            if (point == null || StrUtil.hasBlank(point.getName(), point.getAddress())
                    || point.getName().length() > MAX_POINT_NAME_LENGTH
                    || point.getAddress().length() > MAX_POINT_ADDRESS_LENGTH
                    || point.getLatitude() == null || point.getLongitude() == null
                    || point.getRadius() == null || point.getRadius() <= 0
                    || !isCoordinateInRange(point.getLatitude(), MIN_LATITUDE, MAX_LATITUDE)
                    || !isCoordinateInRange(point.getLongitude(), MIN_LONGITUDE, MAX_LONGITUDE)) {
                throw exception(ATTENDANCE_GROUP_POINT_INVALID);
            }
        }
    }

    private boolean isCoordinateInRange(BigDecimal value, BigDecimal min, BigDecimal max) {
        return value.compareTo(min) >= 0 && value.compareTo(max) <= 0;
    }

    private void validateAttendanceWifiList(HrmAttendanceGroupSaveReqVO reqVO) {
        if (!Boolean.TRUE.equals(reqVO.getOpenWifiCard())) {
            return;
        }
        if (CollUtil.isEmpty(reqVO.getWifis())) {
            throw exception(ATTENDANCE_GROUP_WIFI_INVALID);
        }
        for (HrmAttendanceGroupDO.Wifi wifi : reqVO.getWifis()) {
            if (wifi == null || StrUtil.hasBlank(wifi.getSsid(), wifi.getMac())
                    || wifi.getSsid().length() > MAX_WIFI_SSID_LENGTH
                    || !WIFI_MAC_PATTERN.matcher(wifi.getMac()).matches()) {
                throw exception(ATTENDANCE_GROUP_WIFI_INVALID);
            }
        }
    }

    // TODO @AI：看看哪些是非必须的，不要过度；一般前端都需要传递的；
    private void fillAttendanceGroupDefaultValue(HrmAttendanceGroupDO attendanceGroup) {
        // TODO @AI：下面这些判断，没有啥必要把。类似别的模块，都不处理的呀。
        List<HrmAttendanceGroupDO.Shift> shifts = CollUtil.emptyIfNull(attendanceGroup.getShifts()).stream()
                .filter(Objects::nonNull).collect(Collectors.toList());
        shifts.forEach(shift -> shift.setWeeks(normalizeIntegerList(shift.getWeeks())));
        attendanceGroup.setShifts(shifts);
        attendanceGroup.setSpecialDates(CollUtil.emptyIfNull(attendanceGroup.getSpecialDates()).stream()
                .filter(Objects::nonNull)
                .peek(specialDate -> specialDate.setDate(specialDate.getDate().toLocalDate().atStartOfDay()))
                .collect(Collectors.toList()));
        if (attendanceGroup.getPoints() == null) {
            attendanceGroup.setPoints(Collections.emptyList());
        }
        if (attendanceGroup.getWifis() == null) {
            attendanceGroup.setWifis(Collections.emptyList());
        }
        attendanceGroup.setDeptIds(normalizeLongList(attendanceGroup.getDeptIds()));
        attendanceGroup.setEmployeeIds(normalizeLongList(attendanceGroup.getEmployeeIds()));
        // TODO @AI：前端需要传递，下面三个；
        if (attendanceGroup.getOpenWifiCard() == null) {
            attendanceGroup.setOpenWifiCard(false);
        }
        if (attendanceGroup.getOpenPointCard() == null) {
            attendanceGroup.setOpenPointCard(false);
        }
        if (attendanceGroup.getRest() == null) {
            attendanceGroup.setRest(true);
        }
    }

    // TODO @AI：这个是必须的么？还是自己额外增加的？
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

    // TODO @AI：这种不需要哈
    private List<Long> normalizeLongList(List<Long> values) {
        if (CollUtil.isEmpty(values)) {
            return Collections.emptyList();
        }
        return values.stream().filter(Objects::nonNull).distinct().collect(Collectors.toList());
    }

    // TODO @AI：这种不需要哈
    private List<Integer> normalizeIntegerList(List<Integer> values) {
        if (CollUtil.isEmpty(values)) {
            return Collections.emptyList();
        }
        return values.stream().filter(Objects::nonNull).collect(Collectors.toList());
    }

}
