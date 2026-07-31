package cn.iocoder.yudao.module.hrm.controller.admin.portal.attendance;

import cn.iocoder.yudao.framework.common.pojo.CommonResult;
import cn.iocoder.yudao.framework.common.util.object.BeanUtils;
import cn.iocoder.yudao.module.hrm.controller.admin.portal.attendance.vo.clock.HrmPortalAttendanceRecordRespVO;
import cn.iocoder.yudao.module.hrm.dal.dataobject.attendance.HrmAttendanceClockDO;
import cn.iocoder.yudao.module.hrm.dal.dataobject.employee.HrmEmployeeDO;
import cn.iocoder.yudao.module.hrm.service.attendance.HrmAttendanceClockService;
import cn.iocoder.yudao.module.hrm.service.employee.HrmEmployeeService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.annotation.Resource;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.YearMonth;
import java.util.List;

import static cn.iocoder.yudao.framework.common.pojo.CommonResult.success;
import static cn.iocoder.yudao.framework.security.core.util.SecurityFrameworkUtils.getLoginUserId;

@Tag(name = "管理后台 - HRM 员工端考勤记录")
@RestController
@RequestMapping("/hrm/portal/attendance")
@Validated
public class HrmPortalAttendanceClockController {

    @Resource
    private HrmEmployeeService employeeService;
    @Resource
    private HrmAttendanceClockService attendanceClockService;

    @GetMapping("/list")
    @Operation(summary = "获得我的考勤记录")
    @PreAuthorize("@ss.hasPermission('hrm:portal:query')")
    public CommonResult<List<HrmPortalAttendanceRecordRespVO>> getAttendanceRecordList(
            @RequestParam(value = "year", required = false) Integer year,
            @RequestParam(value = "month", required = false) Integer month) {
        HrmEmployeeDO employee = employeeService.validateEmployeeBySelf(getLoginUserId());
        // 1. 计算所选月份的起始时间和下一月起始时间
        YearMonth queryMonth = year == null || month == null
                ? YearMonth.now() : YearMonth.of(year, month);
        LocalDate monthBeginDate = queryMonth.atDay(1);
        LocalDateTime monthBeginTime = monthBeginDate.atStartOfDay();
        LocalDateTime nextMonthBeginTime = monthBeginDate.plusMonths(1).atStartOfDay();

        // 2. 查询当前员工在所选月份的打卡记录
        List<HrmAttendanceClockDO> list = attendanceClockService.getAttendanceClockListByEmployeeIdAndClockTimeBetween(
                        employee.getId(), monthBeginTime, nextMonthBeginTime);
        return success(BeanUtils.toBean(list, HrmPortalAttendanceRecordRespVO.class));
    }

}
