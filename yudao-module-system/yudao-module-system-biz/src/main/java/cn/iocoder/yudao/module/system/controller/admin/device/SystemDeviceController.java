package cn.iocoder.yudao.module.system.controller.admin.device;

import jakarta.annotation.security.PermitAll;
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

import cn.iocoder.yudao.framework.common.pojo.PageParam;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.common.pojo.CommonResult;
import cn.iocoder.yudao.framework.common.util.object.BeanUtils;
import static cn.iocoder.yudao.framework.common.pojo.CommonResult.success;

import cn.iocoder.yudao.framework.excel.core.util.ExcelUtils;

import cn.iocoder.yudao.framework.apilog.core.annotation.ApiAccessLog;
import static cn.iocoder.yudao.framework.apilog.core.enums.OperateTypeEnum.*;

import cn.iocoder.yudao.module.system.controller.admin.device.vo.*;
import cn.iocoder.yudao.module.system.dal.dataobject.device.SystemDeviceDO;
import cn.iocoder.yudao.module.system.service.device.SystemDeviceService;

@Tag(name = "管理后台 - 系统设备")
@RestController
@RequestMapping("/system/device")
@Validated
public class SystemDeviceController {

    @Resource
    private SystemDeviceService deviceService;

    @GetMapping("online")
    @Operation(summary = "设备在线")
    public CommonResult<Boolean> onlineDevice(@RequestParam String sn) {
        return success(deviceService.onlineDevice(sn));
    }

    @PermitAll
    @PostMapping("/register")
    @Operation(summary = "创建系统设备")
    public CommonResult<SystemDeviceDO> registerDevice(@Valid @RequestBody SystemDeviceRegReqVO createReqVO) {
        return success(deviceService.regDevice(createReqVO));
    }


    @PostMapping("/create")
    @Operation(summary = "创建系统设备")
    @PreAuthorize("@ss.hasPermission('system:device:create')")
    public CommonResult<Long> createDevice(@Valid @RequestBody SystemDeviceSaveReqVO createReqVO) {
        return success(deviceService.createDevice(createReqVO));
    }

    @PutMapping("/update")
    @Operation(summary = "更新系统设备")
    @PreAuthorize("@ss.hasPermission('system:device:update')")
    public CommonResult<Boolean> updateDevice(@Valid @RequestBody SystemDeviceSaveReqVO updateReqVO) {
        deviceService.updateDevice(updateReqVO);
        return success(true);
    }

    @DeleteMapping("/delete")
    @Operation(summary = "删除系统设备")
    @Parameter(name = "id", description = "编号", required = true)
    @PreAuthorize("@ss.hasPermission('system:device:delete')")
    public CommonResult<Boolean> deleteDevice(@RequestParam("id") Long id) {
        deviceService.deleteDevice(id);
        return success(true);
    }

    @GetMapping("/get")
    @Operation(summary = "获得系统设备")
    @Parameter(name = "id", description = "编号", required = true, example = "1024")
    @PreAuthorize("@ss.hasPermission('system:device:query')")
    public CommonResult<SystemDeviceRespVO> getDevice(@RequestParam("id") Long id) {
        SystemDeviceDO device = deviceService.getDevice(id);
        return success(BeanUtils.toBean(device, SystemDeviceRespVO.class));
    }

    @GetMapping("/page")
    @Operation(summary = "获得系统设备分页")
    @PreAuthorize("@ss.hasPermission('system:device:query')")
    public CommonResult<PageResult<SystemDeviceRespVO>> getDevicePage(@Valid SystemDevicePageReqVO pageReqVO) {
        PageResult<SystemDeviceDO> pageResult = deviceService.getDevicePage(pageReqVO);
        return success(BeanUtils.toBean(pageResult, SystemDeviceRespVO.class));
    }

    @GetMapping("/export-excel")
    @Operation(summary = "导出系统设备 Excel")
    @PreAuthorize("@ss.hasPermission('system:device:export')")
    @ApiAccessLog(operateType = EXPORT)
    public void exportDeviceExcel(@Valid SystemDevicePageReqVO pageReqVO,
              HttpServletResponse response) throws IOException {
        pageReqVO.setPageSize(PageParam.PAGE_SIZE_NONE);
        List<SystemDeviceDO> list = deviceService.getDevicePage(pageReqVO).getList();
        // 导出 Excel
        ExcelUtils.write(response, "系统设备.xls", "数据", SystemDeviceRespVO.class,
                        BeanUtils.toBean(list, SystemDeviceRespVO.class));
    }

}