package cn.iocoder.yudao.module.fire.controller.admin.hitchlog;

import org.springframework.web.bind.annotation.*;
import jakarta.annotation.Resource;
import org.springframework.validation.annotation.Validated;
import org.springframework.security.access.prepost.PreAuthorize;
import io.swagger.v3.oas.annotations.tags.Tag;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.Operation;

import jakarta.validation.*;
import jakarta.servlet.http.*;
import java.util.*;
import java.io.IOException;

import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.common.pojo.CommonResult;
import static cn.iocoder.yudao.framework.common.pojo.CommonResult.success;
import cn.iocoder.yudao.framework.security.core.util.SecurityFrameworkUtils;

import cn.iocoder.yudao.framework.apilog.core.annotation.ApiAccessLog;
import static cn.iocoder.yudao.framework.apilog.core.enums.OperateTypeEnum.*;

import cn.iocoder.yudao.module.fire.controller.admin.firelog.vo.*;
import cn.iocoder.yudao.module.fire.dal.dataobject.firelog.FireFaultLogDO;
import cn.iocoder.yudao.module.fire.service.firelog.FireFaultLogService;

@Tag(name = "管理后台 - 主机点位故障日志")
@RestController
@RequestMapping("/fire/hitchlog")
@Validated
public class HitchlogController {

    @Resource
    private FireFaultLogService fireFaultLogService;

    @GetMapping("/page")
    @Operation(summary = "获得主机点位故障日志分页")
    @PreAuthorize("@ss.hasPermission('fire:hitchlog:query')")
    public CommonResult<PageResult<FireFaultLogRespVO>> getHitchlogPage(@Valid FireFaultLogPageReqVO pageReqVO) {
        return success(fireFaultLogService.getFaultLogPage(pageReqVO));
    }

    @GetMapping("/export-excel")
    @Operation(summary = "导出主机点位故障日志 Excel")
    @PreAuthorize("@ss.hasPermission('fire:hitchlog:export')")
    @ApiAccessLog(operateType = EXPORT)
    public void exportHitchlogExcel(@Valid FireFaultLogPageReqVO pageReqVO,
              HttpServletResponse response) throws IOException {
        fireFaultLogService.exportFaultLogExcel(pageReqVO, response);
    }

    @PostMapping("/handle")
    @Operation(summary = "人工处理故障")
    @Parameter(name = "deviceId", description = "设备编号", required = true)
    @Parameter(name = "faultTs", description = "故障时间戳", required = true)
    @PreAuthorize("@ss.hasPermission('fire:hitchlog:handle')")
    public CommonResult<Boolean> handleFault(@RequestParam("deviceId") Long deviceId,
                                             @RequestParam("faultTs") Long faultTs) {
        String operator = SecurityFrameworkUtils.getLoginUserNickname();
        fireFaultLogService.handleFault(deviceId, faultTs, operator);
        return success(true);
    }

    @GetMapping("/detail")
    @Operation(summary = "获得故障详情（聚合故障的所有上报记录）")
    @Parameter(name = "deviceId", description = "设备编号", required = true)
    @Parameter(name = "deviceAddr", description = "控制器号", required = true)
    @Parameter(name = "loopAddr", description = "回路号", required = true)
    @Parameter(name = "pointAddr", description = "点位号", required = true)
    @Parameter(name = "startTime", description = "开始时间（毫秒时间戳）")
    @Parameter(name = "endTime", description = "结束时间（毫秒时间戳）")
    @PreAuthorize("@ss.hasPermission('fire:hitchlog:query')")
    public CommonResult<List<FireFaultLogDO>> getFaultDetail(
            @RequestParam("deviceId") Long deviceId,
            @RequestParam("deviceAddr") Integer deviceAddr,
            @RequestParam("loopAddr") Integer loopAddr,
            @RequestParam("pointAddr") Integer pointAddr,
            @RequestParam(value = "startTime", required = false) Long startTime,
            @RequestParam(value = "endTime", required = false) Long endTime) {
        Long[] tsRange = (startTime != null && endTime != null) ? new Long[]{startTime, endTime} : null;
        return success(fireFaultLogService.getFaultDetail(deviceId, deviceAddr, loopAddr, pointAddr, tsRange));
    }

}
