package cn.iocoder.yudao.module.hrm.controller.admin.attendance;

import cn.iocoder.yudao.framework.apilog.core.annotation.ApiAccessLog;
import cn.iocoder.yudao.framework.common.pojo.CommonResult;
import cn.iocoder.yudao.framework.common.pojo.PageParam;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.excel.core.util.ExcelUtils;
import cn.iocoder.yudao.module.hrm.controller.admin.attendance.vo.leave.HrmAttendanceLeaveRecordPageReqVO;
import cn.iocoder.yudao.module.hrm.controller.admin.attendance.vo.leave.HrmAttendanceLeaveRecordRespVO;
import cn.iocoder.yudao.module.hrm.service.attendance.HrmAttendanceLeaveService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.annotation.Resource;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.io.IOException;
import java.util.List;

import static cn.iocoder.yudao.framework.apilog.core.enums.OperateTypeEnum.EXPORT;
import static cn.iocoder.yudao.framework.common.pojo.CommonResult.success;
import static cn.iocoder.yudao.framework.security.core.util.SecurityFrameworkUtils.getLoginUserId;

@Tag(name = "管理后台 - HRM 请假记录")
@RestController
@RequestMapping("/hrm/attendance-leave")
@Validated
public class HrmAttendanceLeaveController {

    @Resource
    private HrmAttendanceLeaveService attendanceLeaveService;

    @GetMapping("/get")
    @Operation(summary = "获得请假记录")
    @PreAuthorize("@ss.hasAnyPermissions('hrm:attendance-leave:query', 'bpm:task:query', "
            + "'bpm:task:manager-query', 'bpm:process-instance:query', 'bpm:process-instance:manager-query')")
    public CommonResult<HrmAttendanceLeaveRecordRespVO> getLeaveRecord(@RequestParam("id") Long id) {
        return success(attendanceLeaveService.getLeaveRecordResp(getLoginUserId(), id));
    }

    @GetMapping("/page")
    @Operation(summary = "获得请假记录分页")
    @PreAuthorize("@ss.hasPermission('hrm:attendance-leave:query')")
    public CommonResult<PageResult<HrmAttendanceLeaveRecordRespVO>> getLeaveRecordPage(
            @Validated HrmAttendanceLeaveRecordPageReqVO pageReqVO) {
        return success(attendanceLeaveService.getLeaveRecordPage(pageReqVO));
    }

    @GetMapping("/export-excel")
    @Operation(summary = "导出请假记录")
    @PreAuthorize("@ss.hasPermission('hrm:attendance-leave:export')")
    @ApiAccessLog(operateType = EXPORT)
    public void exportLeaveRecord(@Validated HrmAttendanceLeaveRecordPageReqVO exportReqVO,
                                  HttpServletResponse response) throws IOException {
        exportReqVO.setPageSize(PageParam.PAGE_SIZE_NONE);
        List<HrmAttendanceLeaveRecordRespVO> list = attendanceLeaveService.getLeaveRecordList(exportReqVO);
        ExcelUtils.write(response, "请假记录.xls", "数据", HrmAttendanceLeaveRecordRespVO.class, list);
    }

    // TODO @AI：是不是搞成字典，更合理噢？
    @GetMapping("/type-list")
    @Operation(summary = "获得请假类型列表")
    @PreAuthorize("@ss.hasPermission('hrm:attendance-leave:query')")
    public CommonResult<List<String>> getLeaveTypeList() {
        return success(attendanceLeaveService.getLeaveTypeList());
    }

}
