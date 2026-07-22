package cn.iocoder.yudao.module.hrm.enums.attendance;

import lombok.AllArgsConstructor;
import lombok.Getter;

/**
 * HRM 考勤节假日类型
 */
@Getter
@AllArgsConstructor
public enum HrmAttendanceHolidayTypeEnum {

    WORK(1, "上班"),
    REST(2, "休息");

    private final Integer type;
    private final String name;

}
