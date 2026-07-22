package cn.iocoder.yudao.module.hrm.controller.admin.attendance.vo.report;

import cn.iocoder.yudao.module.hrm.controller.admin.attendance.vo.clock.HrmAttendanceClockRespVO;
import cn.iocoder.yudao.module.hrm.controller.admin.attendance.vo.record.HrmAttendanceLeaveRecordRespVO;
import cn.iocoder.yudao.module.hrm.controller.admin.attendance.vo.record.HrmAttendanceOvertimeRecordRespVO;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.util.List;

@Schema(description = "管理后台 - HRM 员工月度考勤详情 Response VO")
@Data
public class HrmAttendanceMonthDetailRespVO {

    @Schema(description = "月度汇总")
    private HrmAttendanceMonthRecordRespVO summary;

    @Schema(description = "每日打卡明细")
    private List<HrmAttendanceDailyDetailRespVO> dailyDetails;

    @Schema(description = "请假记录")
    private List<HrmAttendanceLeaveRecordRespVO> leaveRecords;

    @Schema(description = "加班记录")
    private List<HrmAttendanceOvertimeRecordRespVO> overtimeRecords;

    @Schema(description = "外勤打卡记录")
    private List<HrmAttendanceClockRespVO> outWorkRecords;

}
