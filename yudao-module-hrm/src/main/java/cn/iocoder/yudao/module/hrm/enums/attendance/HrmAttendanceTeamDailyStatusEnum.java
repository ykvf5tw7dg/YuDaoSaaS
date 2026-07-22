package cn.iocoder.yudao.module.hrm.enums.attendance;

import lombok.AllArgsConstructor;
import lombok.Getter;

/**
 * HRM 团队每日考勤筛选状态，与悟空团队日报状态保持一致
 */
@Getter
@AllArgsConstructor
public enum HrmAttendanceTeamDailyStatusEnum {

    ALL(-1, "全部"),
    NORMAL(0, "正常"),
    LATE(1, "迟到"),
    EARLY(2, "早退"),
    MISS_CARD(3, "缺卡"),
    ABSENTEEISM(4, "旷工"),
    OUT_WORK(5, "外勤"),
    LEAVE(6, "请假"),
    OVERTIME(7, "加班"),
    REST(9, "休息"),
    UNASSIGNED(10, "未排班");

    private final Integer status;
    private final String name;

}
