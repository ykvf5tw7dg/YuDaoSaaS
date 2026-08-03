package cn.iocoder.yudao.module.fire.controller.admin.device;

import org.springframework.web.bind.annotation.*;
import jakarta.annotation.Resource;
import org.springframework.validation.annotation.Validated;
import org.springframework.security.access.prepost.PreAuthorize;
import io.swagger.v3.oas.annotations.tags.Tag;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.Operation;

import jakarta.validation.constraints.*;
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

import cn.iocoder.yudao.module.fire.controller.admin.device.vo.*;
import cn.iocoder.yudao.module.fire.dal.dataobject.device.DeviceDO;
import cn.iocoder.yudao.module.fire.service.device.DeviceService;

@Tag(name = "管理后台 - 消防设备")
@RestController
@RequestMapping("/fire/device")
@Validated
public class DeviceController {

    @Resource
    private DeviceService deviceService;

    @PostMapping("/create")
    @Operation(summary = "创建消防设备")
    @PreAuthorize("@ss.hasPermission('fire:device:create')")
    public CommonResult<Long> createDevice(@Valid @RequestBody DeviceSaveReqVO createReqVO) {
        return success(deviceService.createDevice(createReqVO));
    }

    @PutMapping("/update")
    @Operation(summary = "更新消防设备")
    @PreAuthorize("@ss.hasPermission('fire:device:update')")
    public CommonResult<Boolean> updateDevice(@Valid @RequestBody DeviceSaveReqVO updateReqVO) {
        deviceService.updateDevice(updateReqVO);
        return success(true);
    }

    @DeleteMapping("/delete")
    @Operation(summary = "删除消防设备")
    @Parameter(name = "id", description = "编号", required = true)
    @PreAuthorize("@ss.hasPermission('fire:device:delete')")
    public CommonResult<Boolean> deleteDevice(@RequestParam("id") Long id) {
        deviceService.deleteDevice(id);
        return success(true);
    }

    @DeleteMapping("/delete-list")
    @Parameter(name = "ids", description = "编号", required = true)
    @Operation(summary = "批量删除消防设备")
                @PreAuthorize("@ss.hasPermission('fire:device:delete')")
    public CommonResult<Boolean> deleteDeviceList(@RequestParam("ids") List<Long> ids) {
        deviceService.deleteDeviceListByIds(ids);
        return success(true);
    }

    @GetMapping("/get")
    @Operation(summary = "获得消防设备")
    @Parameter(name = "id", description = "编号", required = true, example = "1024")
    @PreAuthorize("@ss.hasPermission('fire:device:query')")
    public CommonResult<DeviceRespVO> getDevice(@RequestParam("id") Long id) {
        DeviceDO device = deviceService.getDevice(id);
        return success(convertToRespVO(device));
    }

    @GetMapping("/page")
    @Operation(summary = "获得消防设备分页")
    @PreAuthorize("@ss.hasPermission('fire:device:query')")
    public CommonResult<PageResult<DeviceRespVO>> getDevicePage(@Valid DevicePageReqVO pageReqVO) {
        PageResult<DeviceDO> pageResult = deviceService.getDevicePage(pageReqVO);
        return success(new PageResult<>(convertToRespVOList(pageResult.getList()), pageResult.getTotal()));
    }

    @GetMapping("/statistics")
    @Operation(summary = "获得消防设备统计")
    @PreAuthorize("@ss.hasPermission('fire:device:query')")
    public CommonResult<DeviceStatisticsRespVO> getDeviceStatistics(
            @RequestParam(value = "enterpriseName", required = false) String enterpriseName) {
        return success(deviceService.getDeviceStatistics(enterpriseName));
    }

    @GetMapping("/export-excel")
    @Operation(summary = "导出消防设备 Excel")
    @PreAuthorize("@ss.hasPermission('fire:device:export')")
    @ApiAccessLog(operateType = EXPORT)
    public void exportDeviceExcel(@Valid DevicePageReqVO pageReqVO,
              @RequestParam(value = "ids", required = false) List<Long> ids,
              HttpServletResponse response) throws IOException {
        // 勾选了行：按勾选的 id 导出；否则按查询条件导出
        List<DeviceDO> list;
        if (ids != null && !ids.isEmpty()) {
            list = deviceService.getDeviceListByIds(ids);
        } else {
            pageReqVO.setPageSize(PageParam.PAGE_SIZE_NONE);
            list = deviceService.getDevicePage(pageReqVO).getList();
        }
        ExcelUtils.write(response, "消防设备.xls", "数据", DeviceRespVO.class,
                        convertToRespVOList(list));
    }

    // ========== 内部转换方法：处理 BigDecimal → String ==========

    private DeviceRespVO convertToRespVO(DeviceDO device) {
        if (device == null) {
            return null;
        }
        DeviceRespVO vo = BeanUtils.toBean(device, DeviceRespVO.class);
        // BigDecimal → String 转换
        if (device.getLatitude() != null) {
            vo.setLatitude(device.getLatitude().toPlainString());
        }
        if (device.getLongitude() != null) {
            vo.setLongitude(device.getLongitude().toPlainString());
        }
        return vo;
    }

    private List<DeviceRespVO> convertToRespVOList(List<DeviceDO> list) {
        if (list == null) {
            return Collections.emptyList();
        }
        List<DeviceRespVO> result = new ArrayList<>(list.size());
        for (DeviceDO device : list) {
            result.add(convertToRespVO(device));
        }
        return result;
    }

}