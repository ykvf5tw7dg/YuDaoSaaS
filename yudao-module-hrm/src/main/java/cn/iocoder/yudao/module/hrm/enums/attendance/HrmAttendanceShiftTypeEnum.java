package cn.iocoder.yudao.module.hrm.enums.attendance;

import lombok.AllArgsConstructor;
import lombok.Getter;

/**
 * HRM 考勤班次类型
 */
@Getter
@AllArgsConstructor
public enum HrmAttendanceShiftTypeEnum {

    REST(0, "休息"),
    COMMON(1, "早晚打卡"),
    SEGMENT(2, "分段打卡");

    private final Integer type;
    private final String name;

}
