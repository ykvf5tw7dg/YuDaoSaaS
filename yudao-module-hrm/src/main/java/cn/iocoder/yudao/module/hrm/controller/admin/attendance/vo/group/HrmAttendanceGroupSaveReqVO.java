package cn.iocoder.yudao.module.hrm.controller.admin.attendance.vo.group;

import cn.hutool.core.collection.CollUtil;
import cn.iocoder.yudao.framework.common.util.date.LocalDateTimeUtils;
import cn.iocoder.yudao.framework.common.util.date.LocalDateTimeUtils.TimeRange;
import cn.iocoder.yudao.module.hrm.dal.dataobject.attendance.config.HrmAttendanceGroupDO;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.mzt.logapi.starter.annotation.DiffLogField;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.Valid;
import jakarta.validation.constraints.AssertTrue;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Data;

import java.time.LocalDate;
import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

@Schema(description = "管理后台 - HRM 考勤组保存 Request VO")
@Data
public class HrmAttendanceGroupSaveReqVO {

    private static final Set<Integer> POINT_RADIUS_VALUES = new HashSet<>(
            Arrays.asList(100, 200, 300, 400, 500, 600, 700, 800, 900, 1000, 2000, 3000));

    @Schema(description = "考勤组编号", example = "1024")
    private Long id;

    @Schema(description = "名称", requiredMode = Schema.RequiredMode.REQUIRED, example = "总部考勤组")
    @NotBlank(message = "考勤组名称不能为空")
    @Size(max = 50, message = "考勤组名称不能超过 50 个字符")
    @DiffLogField(name = "考勤组名称")
    private String name;

    @Schema(description = "是否启用 WiFi 打卡", requiredMode = Schema.RequiredMode.REQUIRED, example = "true")
    @NotNull(message = "是否启用 WiFi 打卡不能为空")
    @DiffLogField(name = "是否启用 WiFi 打卡")
    private Boolean openWifiCard;

    @Schema(description = "是否启用定位打卡", requiredMode = Schema.RequiredMode.REQUIRED, example = "true")
    @NotNull(message = "是否启用定位打卡不能为空")
    @DiffLogField(name = "是否启用定位打卡")
    private Boolean openPointCard;

    @Schema(description = "是否法定节假日休息", requiredMode = Schema.RequiredMode.REQUIRED, example = "true")
    @NotNull(message = "是否法定节假日休息不能为空")
    @DiffLogField(name = "是否法定节假日休息")
    private Boolean rest;

    @Schema(description = "特殊日期设置数组", requiredMode = Schema.RequiredMode.REQUIRED)
    @Valid
    @NotNull(message = "特殊日期设置不能为空")
    @DiffLogField(name = "特殊日期设置")
    private List<HrmAttendanceGroupDO.SpecialDate> specialDates;

    @Schema(description = "部门范围", requiredMode = Schema.RequiredMode.REQUIRED, example = "[1024, 2048]")
    @NotNull(message = "部门范围不能为空")
    @DiffLogField(name = "适用部门")
    private List<@NotNull(message = "部门编号不能为空") Long> deptIds;

    @Schema(description = "员工范围", requiredMode = Schema.RequiredMode.REQUIRED, example = "[1024, 2048]")
    @NotNull(message = "员工范围不能为空")
    @DiffLogField(name = "适用员工")
    private List<@NotNull(message = "员工编号不能为空") Long> employeeIds;

    @Schema(description = "班次配置", requiredMode = Schema.RequiredMode.REQUIRED)
    @Valid
    @NotEmpty(message = "班次配置不能为空")
    @DiffLogField(name = "班次配置")
    private List<HrmAttendanceGroupDO.Shift> shifts;

    @Schema(description = "打卡地点", requiredMode = Schema.RequiredMode.REQUIRED)
    @Valid
    @NotNull(message = "打卡地点不能为空")
    @DiffLogField(name = "打卡地点")
    private List<HrmAttendanceGroupDO.Point> points;

    @Schema(description = "打卡 WiFi", requiredMode = Schema.RequiredMode.REQUIRED)
    @Valid
    @NotNull(message = "打卡 WiFi 不能为空")
    @DiffLogField(name = "打卡 WiFi")
    private List<HrmAttendanceGroupDO.Wifi> wifis;

    @Schema(description = "扣款规则", requiredMode = Schema.RequiredMode.REQUIRED)
    @Valid
    @NotNull(message = "扣款规则不能为空")
    @DiffLogField(name = "扣款规则")
    private HrmAttendanceGroupDO.DeductRule deductRule;

    @AssertTrue(message = "不同班次不能配置重复工作日")
    @JsonIgnore
    public boolean isShiftWeeksUnique() {
        if (CollUtil.isEmpty(shifts)) {
            return true;
        }
        Set<Integer> weeks = new HashSet<>();
        return shifts.stream().allMatch(shift -> shift != null && CollUtil.isNotEmpty(shift.getWeeks())
                && shift.getWeeks().stream().allMatch(weeks::add));
    }

    @AssertTrue(message = "班次上下班、打卡窗口或休息时间配置不正确")
    @JsonIgnore
    public boolean isShiftTimeValid() {
        if (CollUtil.isEmpty(shifts)) {
            return true;
        }
        return shifts.stream().allMatch(this::isShiftTimeValid);
    }

    private boolean isShiftTimeValid(HrmAttendanceGroupDO.Shift shift) {
        if (shift == null || shift.getStartTime() == null || shift.getEndTime() == null
                || shift.getClockInStartTime() == null || shift.getClockInEndTime() == null
                || shift.getClockOutStartTime() == null || shift.getClockOutEndTime() == null
                || shift.getRestStartTime() == null || shift.getRestEndTime() == null
                || shift.getExcludeRestTime() == null) {
            // 交由内嵌字段的 @NotNull 输出具体校验错误
            return true;
        }
        if (shift.getStartTime().equals(shift.getEndTime())
                || shift.getClockInStartTime().equals(shift.getClockInEndTime())
                || shift.getClockOutStartTime().equals(shift.getClockOutEndTime())) {
            return false;
        }
        LocalDate attendanceDate = LocalDate.of(2000, 1, 3);
        TimeRange shiftTimeRange = CollUtil.getFirst(LocalDateTimeUtils.buildDailyTimeRanges(
                attendanceDate, attendanceDate, shift.getStartTime(), shift.getEndTime()));
        return LocalDateTimeUtils.findDailyTimeRange(
                attendanceDate, shift.getClockInStartTime(), shift.getClockInEndTime(),
                shiftTimeRange.getStartTime()) != null
                && LocalDateTimeUtils.findDailyTimeRange(
                        attendanceDate, shift.getClockOutStartTime(), shift.getClockOutEndTime(),
                        shiftTimeRange.getEndTime()) != null
                && isRestTimeValid(attendanceDate, shift, shiftTimeRange);
    }

    private boolean isRestTimeValid(LocalDate attendanceDate, HrmAttendanceGroupDO.Shift shift,
                                    TimeRange shiftTimeRange) {
        if (Boolean.FALSE.equals(shift.getExcludeRestTime())) {
            return true;
        }
        if (shift.getRestStartTime().equals(shift.getRestEndTime())) {
            return false;
        }
        List<TimeRange> restTimeRanges = LocalDateTimeUtils.buildDailyTimeRanges(
                attendanceDate.minusDays(1), attendanceDate.plusDays(1),
                shift.getRestStartTime(), shift.getRestEndTime());
        return CollUtil.findOne(restTimeRanges, restTimeRange ->
                LocalDateTimeUtils.isAfterOrEqual(restTimeRange.getStartTime(), shiftTimeRange.getStartTime())
                        && LocalDateTimeUtils.isBeforeOrEqual(
                        restTimeRange.getEndTime(), shiftTimeRange.getEndTime())) != null;
    }

    @AssertTrue(message = "特殊日期不能重复")
    @JsonIgnore
    public boolean isSpecialDatesUnique() {
        if (CollUtil.isEmpty(specialDates)) {
            return true;
        }
        Set<LocalDate> dates = new HashSet<>();
        return specialDates.stream().allMatch(specialDate -> specialDate != null && specialDate.getDate() != null
                && dates.add(specialDate.getDate().toLocalDate()));
    }

    @AssertTrue(message = "考勤组至少需要选择一个适用部门或员工")
    @JsonIgnore
    public boolean isScopeValid() {
        if (deptIds == null || employeeIds == null) {
            return true;
        }
        return CollUtil.isNotEmpty(deptIds) || CollUtil.isNotEmpty(employeeIds);
    }

    @AssertTrue(message = "考勤组至少需要启用定位打卡或 WiFi 打卡")
    @JsonIgnore
    public boolean isClockMethodValid() {
        if (openPointCard == null || openWifiCard == null) {
            return true;
        }
        return openPointCard || openWifiCard;
    }

    @AssertTrue(message = "启用定位打卡时，打卡地点不能为空")
    @JsonIgnore
    public boolean isPointSettingValid() {
        if (Boolean.TRUE.equals(openPointCard)) {
            return CollUtil.isNotEmpty(points);
        }
        return true;
    }

    @AssertTrue(message = "启用 WiFi 打卡时，打卡 WiFi 不能为空")
    @JsonIgnore
    public boolean isWifiSettingValid() {
        if (Boolean.TRUE.equals(openWifiCard)) {
            return CollUtil.isNotEmpty(wifis);
        }
        return true;
    }

    @AssertTrue(message = "有效打卡半径必须是 100 至 1000 米（间隔 100 米），或 2000、3000 米")
    @JsonIgnore
    public boolean isPointRadiusValid() {
        if (CollUtil.isEmpty(points)) {
            return true;
        }
        return points.stream().allMatch(point -> point != null
                && point.getRadius() != null && POINT_RADIUS_VALUES.contains(point.getRadius()));
    }

}
