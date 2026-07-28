package cn.iocoder.yudao.module.fire.controller.admin.devicemodel;

import org.springframework.web.bind.annotation.*;
import jakarta.annotation.Resource;
import org.springframework.validation.annotation.Validated;
import io.swagger.v3.oas.annotations.tags.Tag;
import io.swagger.v3.oas.annotations.Operation;

import java.util.*;

import cn.iocoder.yudao.framework.common.pojo.CommonResult;
import static cn.iocoder.yudao.framework.common.pojo.CommonResult.success;

import cn.iocoder.yudao.module.fire.controller.admin.devicemodel.vo.DeviceModelTreeRespVO;
import cn.iocoder.yudao.module.fire.service.devicemodel.DeviceModelService;

@Tag(name = "管理后台 - 设备型号分类")
@RestController
@RequestMapping("/fire/device-model")
@Validated
public class DeviceModelController {

    @Resource
    private DeviceModelService deviceModelService;

    @GetMapping("/tree")
    @Operation(summary = "获取设备型号树形结构")
    public CommonResult<List<DeviceModelTreeRespVO>> getDeviceModelTree() {
        return success(deviceModelService.getDeviceModelTree());
    }

}
