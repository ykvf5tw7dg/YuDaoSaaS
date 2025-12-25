package cn.iocoder.yudao.module.iot.controller.admin.config;

import cn.iocoder.yudao.framework.common.pojo.CommonResult;
import cn.iocoder.yudao.module.iot.controller.admin.config.vo.IotOtaConfigRespVO;
import cn.iocoder.yudao.module.iot.controller.admin.config.vo.IotOtaConfigSaveReqVO;
import cn.iocoder.yudao.module.iot.service.config.IotConfigService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.annotation.Resource;
import jakarta.validation.Valid;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import static cn.iocoder.yudao.framework.common.pojo.CommonResult.success;

@Tag(name = "管理后台 - IoT OTA 配置")
@RestController
@RequestMapping("/iot/ota/config")
@Validated
public class IotOtaConfigController {

    @Resource
    private IotConfigService configService;

    @GetMapping("/get")
    @Operation(summary = "获取 OTA 配置")
    @PreAuthorize("@ss.hasPermission('iot:ota-config:query')")
    public CommonResult<IotOtaConfigRespVO> getOtaConfig() {
        IotOtaConfigRespVO respVO = new IotOtaConfigRespVO();
        respVO.setAllowOfflinePush(configService.isAllowOtaOfflinePush());
        return success(respVO);
    }

    @PutMapping("/update")
    @Operation(summary = "更新 OTA 配置")
    @PreAuthorize("@ss.hasPermission('iot:ota-config:update')")
    public CommonResult<Boolean> updateOtaConfig(@Valid @RequestBody IotOtaConfigSaveReqVO reqVO) {
        configService.updateOtaOfflinePushConfig(reqVO.getAllowOfflinePush());
        return success(true);
    }

}
