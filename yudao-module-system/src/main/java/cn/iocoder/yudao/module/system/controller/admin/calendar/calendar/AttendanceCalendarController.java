package cn.iocoder.yudao.module.system.controller.admin.calendar;

import cn.iocoder.yudao.framework.common.pojo.CommonResult;
import cn.iocoder.yudao.framework.common.util.object.BeanUtils;
import cn.iocoder.yudao.module.system.controller.admin.calendar.vo.calendar.AttendanceCalendarListReqVO;
import cn.iocoder.yudao.module.system.controller.admin.calendar.vo.calendar.AttendanceCalendarRespVO;
import cn.iocoder.yudao.module.system.controller.admin.calendar.vo.calendar.AttendanceCalendarSaveReqVO;
import cn.iocoder.yudao.module.system.service.calendar.AttendanceCalendarService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.annotation.Resource;
import jakarta.validation.Valid;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;

import static cn.iocoder.yudao.framework.common.pojo.CommonResult.success;

@Tag(name = "管理后台 - 出勤日历")
@RestController
@RequestMapping("/system/attendance-calendar")
@Validated
public class AttendanceCalendarController {

    @Resource
    private AttendanceCalendarService attendanceCalendarService;

    @GetMapping("list")
    @Operation(summary = "获取出勤日历列表")
    @PreAuthorize("@ss.hasPermission('system:attendance-calendar:query')")
    public CommonResult<List<AttendanceCalendarRespVO>> getAttendanceCalendarList(AttendanceCalendarListReqVO reqVO) {
        return success(BeanUtils.toBean(attendanceCalendarService.getAttendanceCalendarList(reqVO), AttendanceCalendarRespVO.class));
    }

    @PostMapping("save-batch")
    @Operation(summary = "批量保存出勤日历")
    @PreAuthorize("@ss.hasPermission('system:attendance-calendar:update')")
    public CommonResult<Boolean> saveAttendanceCalendars(@Valid @RequestBody List<AttendanceCalendarSaveReqVO> reqVOList) {
        attendanceCalendarService.saveAttendanceCalendars(reqVOList);
        return success(true);
    }

    @PostMapping("generate-year")
    @Operation(summary = "生成全年出勤日历")
    @PreAuthorize("@ss.hasPermission('system:attendance-calendar:create')")
    public CommonResult<Boolean> generateYearCalendar(@RequestParam("year") Integer year,
                                                       @RequestParam("orgId") Long orgId) {
        attendanceCalendarService.generateYearCalendar(year, orgId);
        return success(true);
    }

    @PostMapping("sync-legal-holiday")
    @Operation(summary = "同步法定节假日")
    @PreAuthorize("@ss.hasPermission('system:attendance-calendar:update')")
    public CommonResult<Boolean> syncLegalHoliday(@RequestParam("year") Integer year,
                                                  @RequestParam("orgId") Long orgId) {
        attendanceCalendarService.syncLegalHoliday(year, orgId);
        return success(true);
    }
}
