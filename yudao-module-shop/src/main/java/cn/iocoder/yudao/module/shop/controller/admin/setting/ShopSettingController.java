package cn.iocoder.yudao.module.shop.controller.admin.setting;

import cn.iocoder.yudao.framework.common.pojo.CommonResult;
import cn.iocoder.yudao.module.shop.controller.admin.setting.vo.ShopSettingRespVO;
import cn.iocoder.yudao.module.shop.controller.admin.setting.vo.ShopSettingSaveReqVO;
import cn.iocoder.yudao.module.shop.service.setting.ShopSettingService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.annotation.Resource;
import jakarta.validation.Valid;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import static cn.iocoder.yudao.framework.common.pojo.CommonResult.success;

@Tag(name = "管理后台 - Shop 业务设置")
@RestController
@RequestMapping("/shop/setting")
@Validated
public class ShopSettingController {

    @Resource
    private ShopSettingService settingService;

    @GetMapping("/get")
    @Operation(summary = "获得业务设置")
    @PreAuthorize("@ss.hasPermission('shop:setting:query')")
    public CommonResult<ShopSettingRespVO> getSetting() {
        return success(settingService.getSetting());
    }

    @PutMapping("/update")
    @Operation(summary = "修改业务设置")
    @PreAuthorize("@ss.hasPermission('shop:setting:update')")
    public CommonResult<Boolean> updateSetting(@Valid @RequestBody ShopSettingSaveReqVO updateReqVO) {
        settingService.updateSetting(updateReqVO);
        return success(true);
    }

}
