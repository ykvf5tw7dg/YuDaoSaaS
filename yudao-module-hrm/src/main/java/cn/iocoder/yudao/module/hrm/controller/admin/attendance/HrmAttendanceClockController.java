package cn.iocoder.yudao.module.hrm.controller.admin.attendance;

import cn.iocoder.yudao.framework.apilog.core.annotation.ApiAccessLog;
import cn.iocoder.yudao.framework.common.pojo.CommonResult;
import cn.iocoder.yudao.framework.common.pojo.PageParam;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.common.util.collection.MapUtils;
import cn.iocoder.yudao.framework.common.util.http.HttpUtils;
import cn.iocoder.yudao.framework.common.util.object.BeanUtils;
import cn.iocoder.yudao.framework.excel.core.util.ExcelUtils;
import cn.idev.excel.FastExcelFactory;
import cn.iocoder.yudao.module.hrm.controller.admin.attendance.vo.clock.HrmAttendanceClockPageReqVO;
import cn.iocoder.yudao.module.hrm.controller.admin.attendance.vo.clock.HrmAttendanceClockRespVO;
import cn.iocoder.yudao.module.hrm.controller.admin.attendance.vo.clock.HrmAttendanceClockSaveReqVO;
import cn.iocoder.yudao.module.hrm.controller.admin.attendance.vo.report.HrmAttendanceDailyDetailReqVO;
import cn.iocoder.yudao.module.hrm.controller.admin.attendance.vo.report.HrmAttendanceDailyDetailRespVO;
import cn.iocoder.yudao.module.hrm.controller.admin.attendance.vo.report.HrmAttendanceMonthDetailRespVO;
import cn.iocoder.yudao.module.hrm.controller.admin.attendance.vo.report.HrmAttendanceMonthDailyOverviewRespVO;
import cn.iocoder.yudao.module.hrm.controller.admin.attendance.vo.report.HrmAttendanceMonthRecordPageReqVO;
import cn.iocoder.yudao.module.hrm.controller.admin.attendance.vo.report.HrmAttendanceMonthRecordRespVO;
import cn.iocoder.yudao.module.hrm.dal.dataobject.attendance.HrmAttendanceClockDO;
import cn.iocoder.yudao.module.hrm.service.attendance.HrmAttendanceClockService;
import cn.iocoder.yudao.module.hrm.service.attendance.HrmAttendanceReportService;
import cn.iocoder.yudao.module.system.api.dept.DeptApi;
import cn.iocoder.yudao.module.system.api.dept.dto.DeptRespDTO;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.annotation.Resource;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotEmpty;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.io.IOException;
import java.time.YearMonth;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;

import static cn.iocoder.yudao.framework.apilog.core.enums.OperateTypeEnum.EXPORT;
import static cn.iocoder.yudao.framework.common.pojo.CommonResult.success;
import static cn.iocoder.yudao.framework.common.util.collection.CollectionUtils.convertSet;

@Tag(name = "管理后台 - HRM 打卡记录")
@RestController
@RequestMapping("/hrm/attendance-clock")
@Validated
public class HrmAttendanceClockController {

    @Resource
    private HrmAttendanceClockService attendanceClockService;
    @Resource
    private HrmAttendanceReportService attendanceReportService;

    @Resource
    private DeptApi deptApi;

    @PostMapping("/create")
    @Operation(summary = "创建打卡记录")
    @PreAuthorize("@ss.hasPermission('hrm:attendance-clock:create')")
    public CommonResult<Long> createAttendanceClock(@Valid @RequestBody HrmAttendanceClockSaveReqVO createReqVO) {
        return success(attendanceClockService.createAttendanceClock(createReqVO));
    }

    @PutMapping("/update")
    @Operation(summary = "修改打卡记录")
    @PreAuthorize("@ss.hasPermission('hrm:attendance-clock:update')")
    public CommonResult<Boolean> updateAttendanceClock(@Valid @RequestBody HrmAttendanceClockSaveReqVO updateReqVO) {
        attendanceClockService.updateAttendanceClock(updateReqVO);
        return success(true);
    }

    @DeleteMapping("/delete")
    @Operation(summary = "删除打卡记录")
    @Parameter(name = "id", description = "打卡记录编号", required = true, example = "1024")
    @PreAuthorize("@ss.hasPermission('hrm:attendance-clock:delete')")
    public CommonResult<Boolean> deleteAttendanceClock(@RequestParam("id") Long id) {
        attendanceClockService.deleteAttendanceClock(id);
        return success(true);
    }

    @DeleteMapping("/delete-list")
    @Operation(summary = "批量删除打卡记录")
    @Parameter(name = "ids", description = "打卡记录编号列表", required = true)
    @PreAuthorize("@ss.hasPermission('hrm:attendance-clock:delete')")
    public CommonResult<Boolean> deleteAttendanceClockList(
            @RequestParam("ids") @NotEmpty(message = "打卡记录不能为空") List<Long> ids) {
        attendanceClockService.deleteAttendanceClockList(ids);
        return success(true);
    }

    @GetMapping("/get")
    @Operation(summary = "获得打卡记录")
    @PreAuthorize("@ss.hasPermission('hrm:attendance-clock:query')")
    public CommonResult<HrmAttendanceClockRespVO> getAttendanceClock(@RequestParam("id") Long id) {
        HrmAttendanceClockDO attendanceClock = attendanceClockService.getAttendanceClock(id);
        return success(BeanUtils.toBean(attendanceClock, HrmAttendanceClockRespVO.class));
    }

    @GetMapping("/page")
    @Operation(summary = "获得打卡记录分页")
    @PreAuthorize("@ss.hasPermission('hrm:attendance-clock:query')")
    public CommonResult<PageResult<HrmAttendanceClockRespVO>> getAttendanceClockPage(
            @Validated HrmAttendanceClockPageReqVO pageReqVO) {
        PageResult<HrmAttendanceClockRespVO> pageResult = attendanceClockService.getAttendanceClockPage(pageReqVO);
        fillAttendanceClockDeptName(pageResult.getList());
        return success(pageResult);
    }

    @GetMapping("/export-excel")
    @Operation(summary = "导出打卡记录")
    @PreAuthorize("@ss.hasPermission('hrm:attendance-clock:export')")
    @ApiAccessLog(operateType = EXPORT)
    public void exportAttendanceClock(@Validated HrmAttendanceClockPageReqVO exportReqVO,
                                      HttpServletResponse response) throws IOException {
        exportReqVO.setPageSize(PageParam.PAGE_SIZE_NONE);
        List<HrmAttendanceClockRespVO> list = attendanceClockService.getAttendanceClockList(exportReqVO);
        fillAttendanceClockDeptName(list);
        ExcelUtils.write(response, "打卡记录.xls", "数据", HrmAttendanceClockRespVO.class, list);
    }

    @GetMapping("/daily-detail")
    @Operation(summary = "查询员工每日打卡明细")
    @PreAuthorize("@ss.hasPermission('hrm:attendance-clock:query')")
    public CommonResult<HrmAttendanceDailyDetailRespVO> getAttendanceDailyDetail(
            @Valid HrmAttendanceDailyDetailReqVO reqVO) {
        return success(attendanceReportService.getAttendanceDailyDetail(reqVO));
    }

    @GetMapping("/month-record-page")
    @Operation(summary = "查询员工月度考勤汇总")
    @PreAuthorize("@ss.hasPermission('hrm:attendance-clock:query')")
    public CommonResult<PageResult<HrmAttendanceMonthRecordRespVO>> getAttendanceMonthRecordPage(
            @Valid HrmAttendanceMonthRecordPageReqVO reqVO) {
        PageResult<HrmAttendanceMonthRecordRespVO> pageResult =
                attendanceReportService.getAttendanceMonthRecordPage(reqVO);
        fillAttendanceMonthRecordDeptName(pageResult.getList());
        return success(pageResult);
    }

    @GetMapping("/month-daily-page")
    @Operation(summary = "查询员工月度打卡概况")
    @PreAuthorize("@ss.hasPermission('hrm:attendance-clock:query')")
    public CommonResult<PageResult<HrmAttendanceMonthDailyOverviewRespVO>> getAttendanceMonthDailyOverviewPage(
            @Valid HrmAttendanceMonthRecordPageReqVO reqVO) {
        PageResult<HrmAttendanceMonthDailyOverviewRespVO> pageResult =
                attendanceReportService.getAttendanceMonthDailyOverviewPage(reqVO);
        fillAttendanceMonthDailyOverviewDeptName(pageResult.getList());
        return success(pageResult);
    }

    @GetMapping("/month-record-export-excel")
    @Operation(summary = "导出员工月度考勤汇总")
    @PreAuthorize("@ss.hasPermission('hrm:attendance-clock:export')")
    @ApiAccessLog(operateType = EXPORT)
    public void exportAttendanceMonthRecord(@Validated HrmAttendanceMonthRecordPageReqVO exportReqVO,
                                            HttpServletResponse response) throws IOException {
        exportReqVO.setPageSize(PageParam.PAGE_SIZE_NONE);
        List<HrmAttendanceMonthRecordRespVO> list = attendanceReportService.getAttendanceMonthRecordList(exportReqVO);
        fillAttendanceMonthRecordDeptName(list);
        ExcelUtils.write(response, "员工月度考勤汇总.xls", "数据", HrmAttendanceMonthRecordRespVO.class, list);
    }

    @GetMapping("/month-daily-export-excel")
    @Operation(summary = "导出员工月度打卡概况")
    @PreAuthorize("@ss.hasPermission('hrm:attendance-clock:export')")
    @ApiAccessLog(operateType = EXPORT)
    public void exportAttendanceMonthDailyOverview(@Validated HrmAttendanceMonthRecordPageReqVO exportReqVO,
                                                   HttpServletResponse response) throws IOException {
        exportReqVO.setPageSize(PageParam.PAGE_SIZE_NONE);
        List<HrmAttendanceMonthDailyOverviewRespVO> list =
                attendanceReportService.getAttendanceMonthDailyOverviewList(exportReqVO);
        fillAttendanceMonthDailyOverviewDeptName(list);
        writeAttendanceMonthDailyOverview(response, exportReqVO.getMonth(), list);
    }

    @GetMapping("/month-detail")
    @Operation(summary = "查询员工月度考勤详情")
    @PreAuthorize("@ss.hasPermission('hrm:attendance-clock:query')")
    public CommonResult<HrmAttendanceMonthDetailRespVO> getAttendanceMonthDetail(
            @RequestParam("employeeId") Long employeeId, @RequestParam("month") YearMonth month) {
        HrmAttendanceMonthDetailRespVO detail = attendanceReportService.getAttendanceMonthDetail(employeeId, month);
        fillAttendanceMonthRecordDeptName(Collections.singletonList(detail.getSummary()));
        return success(detail);
    }

    private void writeAttendanceMonthDailyOverview(HttpServletResponse response, YearMonth month,
                                                   List<HrmAttendanceMonthDailyOverviewRespVO> list)
            throws IOException {
        // TODO @AI：可以封装成一个方法么？excelutils 不够用么？
        response.addHeader("Content-Disposition",
                "attachment;filename=" + HttpUtils.encodeUtf8("员工月度打卡概况.xls"));
        response.setContentType("application/vnd.ms-excel;charset=UTF-8");
        FastExcelFactory.write(response.getOutputStream())
                .autoCloseStream(false)
                .head(buildAttendanceMonthDailyOverviewHead(month))
                .sheet("打卡概况")
                .doWrite(buildAttendanceMonthDailyOverviewData(month, list));
    }

    // todo @AI：是不是一次性的，直接合并到上面的；
    // TODO @AI：看看怎么通过工具类，简化这个逻辑哈；
    private List<List<String>> buildAttendanceMonthDailyOverviewHead(YearMonth month) {
        List<List<String>> head = new ArrayList<>();
        head.add(Collections.singletonList("员工编号"));
        head.add(Collections.singletonList("员工姓名"));
        head.add(Collections.singletonList("工号"));
        head.add(Collections.singletonList("部门"));
        head.add(Collections.singletonList("岗位"));
        for (int day = 1; day <= month.lengthOfMonth(); day++) {
            head.add(Collections.singletonList(month.atDay(day).toString()));
        }
        return head;
    }

    private List<List<Object>> buildAttendanceMonthDailyOverviewData(YearMonth month,
                                                                     List<HrmAttendanceMonthDailyOverviewRespVO> list) {
        List<List<Object>> result = new ArrayList<>(list.size());
        for (HrmAttendanceMonthDailyOverviewRespVO row : list) {
            List<Object> data = new ArrayList<>();
            data.add(row.getEmployeeId());
            data.add(row.getEmployeeName());
            data.add(row.getJobNumber());
            data.add(row.getDeptName());
            data.add(row.getPostName());
            for (int day = 1; day <= month.lengthOfMonth(); day++) {
                data.add(row.getDailyClockMap().getOrDefault(month.atDay(day), ""));
            }
            result.add(data);
        }
        return result;
    }

    // ==================== 拼接 VO ====================

    private void fillAttendanceClockDeptName(List<HrmAttendanceClockRespVO> list) {
        Map<Long, DeptRespDTO> deptMap = deptApi.getDeptMap(convertSet(list, HrmAttendanceClockRespVO::getDeptId));
        list.forEach(vo -> MapUtils.findAndThen(deptMap, vo.getDeptId(), dept -> vo.setDeptName(dept.getName())));
    }

    private void fillAttendanceMonthDailyOverviewDeptName(List<HrmAttendanceMonthDailyOverviewRespVO> list) {
        Map<Long, DeptRespDTO> deptMap = deptApi.getDeptMap(
                convertSet(list, HrmAttendanceMonthDailyOverviewRespVO::getDeptId));
        list.forEach(vo -> MapUtils.findAndThen(deptMap, vo.getDeptId(), dept -> vo.setDeptName(dept.getName())));
    }

    private void fillAttendanceMonthRecordDeptName(List<HrmAttendanceMonthRecordRespVO> list) {
        Map<Long, DeptRespDTO> deptMap = deptApi.getDeptMap(
                convertSet(list, HrmAttendanceMonthRecordRespVO::getDeptId));
        list.forEach(vo -> MapUtils.findAndThen(deptMap, vo.getDeptId(), dept -> vo.setDeptName(dept.getName())));
    }

}
