package cn.iocoder.yudao.module.hrm.enums.attendance;

import lombok.AllArgsConstructor;
import lombok.Getter;

/**
 * HRM 考勤打卡类型
 */
@Getter
@AllArgsConstructor
public enum HrmAttendanceClockTypeEnum {

    ON_DUTY(1, "上班打卡"),
    OFF_DUTY(2, "下班打卡");

    private final Integer type;
    private final String name;

}
