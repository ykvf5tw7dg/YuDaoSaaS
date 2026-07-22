package cn.iocoder.yudao.module.hrm.controller.admin.attendance.vo.report;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.time.LocalDate;

@Schema(description = "管理后台 - HRM 团队每日考勤汇总 Response VO")
@Data
public class HrmAttendanceTeamDailyTotalRespVO {

    @Schema(description = "考勤日期")
    private LocalDate attendanceDate;

    @Schema(description = "员工总数")
    private Long totalEmployeeCount;

    @Schema(description = "出勤员工人数")
    private Long attendEmployeeCount;

    @Schema(description = "正常员工人数")
    private Long normalEmployeeCount;

    @Schema(description = "迟到员工人数")
    private Long lateEmployeeCount;

    @Schema(description = "早退员工人数")
    private Long earlyEmployeeCount;

    @Schema(description = "缺卡员工人数")
    private Long misscardEmployeeCount;

    @Schema(description = "旷工员工人数")
    private Long absenteeismEmployeeCount;

    @Schema(description = "请假员工人数")
    private Long leaveEmployeeCount;

    @Schema(description = "加班员工人数")
    private Long overtimeEmployeeCount;

    @Schema(description = "外勤员工人数")
    private Long outWorkEmployeeCount;

    @Schema(description = "休息员工人数")
    private Long restEmployeeCount;

    @Schema(description = "未排班员工人数")
    private Long unassignedEmployeeCount;

    @Schema(description = "正常次数")
    private Long normalCount;

    @Schema(description = "迟到次数")
    private Long lateCount;

    @Schema(description = "早退次数")
    private Long earlyCount;

    @Schema(description = "外勤次数")
    private Long outWorkCount;

    @Schema(description = "打卡员工人数")
    private Long clockEmployeeCount;

}
