package cn.iocoder.yudao.module.fire.controller.admin.devicecontact;

import org.springframework.web.bind.annotation.*;
import jakarta.annotation.Resource;
import org.springframework.validation.annotation.Validated;
import org.springframework.security.access.prepost.PreAuthorize;
import io.swagger.v3.oas.annotations.tags.Tag;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.Operation;

import jakarta.validation.*;
import java.util.List;

import cn.iocoder.yudao.framework.common.pojo.CommonResult;
import cn.iocoder.yudao.framework.common.util.object.BeanUtils;
import static cn.iocoder.yudao.framework.common.pojo.CommonResult.success;

import cn.iocoder.yudao.module.fire.controller.admin.devicecontact.vo.*;
import cn.iocoder.yudao.module.fire.dal.dataobject.devicecontact.DeviceContactDO;
import cn.iocoder.yudao.module.fire.service.devicecontact.DeviceContactService;

@Tag(name = "管理后台 - 设备联系人")
@RestController
@RequestMapping("/fire/device-contact")
@Validated
public class DeviceContactController {

    @Resource
    private DeviceContactService deviceContactService;

    @PostMapping("/create")
    @Operation(summary = "创建设备联系人")
    @PreAuthorize("@ss.hasPermission('fire:device-contact:create')")
    public CommonResult<Long> createDeviceContact(@Valid @RequestBody DeviceContactSaveReqVO createReqVO) {
        return success(deviceContactService.createDeviceContact(createReqVO));
    }

    @PostMapping("/batch-create")
    @Operation(summary = "批量创建设备联系人")
    @Parameter(name = "deviceId", description = "设备编号", required = true, example = "2048")
    @PreAuthorize("@ss.hasPermission('fire:device-contact:create')")
    public CommonResult<Integer> batchCreateDeviceContact(@RequestParam("deviceId") Long deviceId,
                                                          @Valid @RequestBody List<DeviceContactBatchReqVO> list) {
        return success(deviceContactService.batchCreateDeviceContact(deviceId, list));
    }

    @PutMapping("/update")
    @Operation(summary = "更新设备联系人（仅设备级开关）")
    @PreAuthorize("@ss.hasPermission('fire:device-contact:update')")
    public CommonResult<Boolean> updateDeviceContact(@Valid @RequestBody DeviceContactSaveReqVO updateReqVO) {
        deviceContactService.updateDeviceContact(updateReqVO);
        return success(true);
    }

    @DeleteMapping("/delete")
    @Operation(summary = "删除设备联系人")
    @Parameter(name = "id", description = "编号", required = true)
    @PreAuthorize("@ss.hasPermission('fire:device-contact:delete')")
    public CommonResult<Boolean> deleteDeviceContact(@RequestParam("id") Long id) {
        deviceContactService.deleteDeviceContact(id);
        return success(true);
    }

    @GetMapping("/get")
    @Operation(summary = "获得设备联系人")
    @Parameter(name = "id", description = "编号", required = true, example = "1024")
    @PreAuthorize("@ss.hasPermission('fire:device-contact:query')")
    public CommonResult<DeviceContactRespVO> getDeviceContact(@RequestParam("id") Long id) {
        DeviceContactDO deviceContact = deviceContactService.getDeviceContact(id);
        return success(BeanUtils.toBean(deviceContact, DeviceContactRespVO.class));
    }

    @GetMapping("/list-by-device")
    @Operation(summary = "获得设备联系人列表（按设备编号，含企业级开关）")
    @Parameter(name = "deviceId", description = "设备编号", required = true, example = "2048")
    @PreAuthorize("@ss.hasPermission('fire:device-contact:query')")
    public CommonResult<List<DeviceContactRespVO>> getDeviceContactListByDeviceId(@RequestParam("deviceId") Long deviceId) {
        return success(deviceContactService.getDeviceContactRespListByDeviceId(deviceId));
    }

}
