package cn.iocoder.yudao.module.fire.controller.admin.alarmlog;

import org.springframework.web.bind.annotation.*;
import jakarta.annotation.Resource;
import org.springframework.validation.annotation.Validated;
import org.springframework.security.access.prepost.PreAuthorize;
import io.swagger.v3.oas.annotations.tags.Tag;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.Operation;

import jakarta.validation.*;
import jakarta.servlet.http.*;
import java.io.IOException;

import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.common.pojo.CommonResult;
import static cn.iocoder.yudao.framework.common.pojo.CommonResult.success;
import cn.iocoder.yudao.framework.security.core.util.SecurityFrameworkUtils;

import cn.iocoder.yudao.framework.apilog.core.annotation.ApiAccessLog;
import static cn.iocoder.yudao.framework.apilog.core.enums.OperateTypeEnum.*;

import cn.iocoder.yudao.module.fire.controller.admin.firelog.vo.*;
import cn.iocoder.yudao.module.fire.service.firelog.FireAlarmLogService;

@Tag(name = "管理后台 - 报警日志")
@RestController
@RequestMapping("/fire/alarmlog")
@Validated
public class AlarmlogController {

    @Resource
    private FireAlarmLogService fireAlarmLogService;

    @GetMapping("/page")
    @Operation(summary = "获得报警日志分页")
    @PreAuthorize("@ss.hasPermission('fire:alarmlog:query')")
    public CommonResult<PageResult<FireAlarmLogRespVO>> getAlarmlogPage(@Valid FireAlarmLogPageReqVO pageReqVO) {
        return success(fireAlarmLogService.getAlarmLogPage(pageReqVO));
    }

    @GetMapping("/export-excel")
    @Operation(summary = "导出报警日志 Excel")
    @PreAuthorize("@ss.hasPermission('fire:alarmlog:export')")
    @ApiAccessLog(operateType = EXPORT)
    public void exportAlarmlogExcel(@Valid FireAlarmLogPageReqVO pageReqVO,
              HttpServletResponse response) throws IOException {
        fireAlarmLogService.exportAlarmLogExcel(pageReqVO, response);
    }

    @PostMapping("/confirm")
    @Operation(summary = "人工确认报警")
    @Parameter(name = "deviceId", description = "设备编号", required = true)
    @Parameter(name = "alarmTs", description = "报警时间戳", required = true)
    @Parameter(name = "handleResult", description = "处理结果：真实/误报/测试", required = true)
    @PreAuthorize("@ss.hasPermission('fire:alarmlog:confirm')")
    public CommonResult<Boolean> confirmAlarm(@RequestParam("deviceId") Long deviceId,
                                              @RequestParam("alarmTs") Long alarmTs,
                                              @RequestParam("handleResult") String handleResult) {
        String operator = SecurityFrameworkUtils.getLoginUserNickname();
        fireAlarmLogService.confirmAlarm(deviceId, alarmTs, handleResult, operator);
        return success(true);
    }

}
