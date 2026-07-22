package cn.iocoder.yudao.module.hrm.enums.attendance;

import lombok.AllArgsConstructor;
import lombok.Getter;

/**
 * HRM 考勤打卡状态
 */
@Getter
@AllArgsConstructor
public enum HrmAttendanceClockStatusEnum {

    NORMAL(0, "正常"),
    LATE(1, "迟到"),
    EARLY(2, "早退"),
    MISS_CARD(3, "缺卡"),
    OVERTIME(4, "加班");

    private final Integer status;
    private final String name;

}
