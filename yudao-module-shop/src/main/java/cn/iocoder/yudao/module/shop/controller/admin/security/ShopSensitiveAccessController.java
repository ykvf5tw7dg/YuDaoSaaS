package cn.iocoder.yudao.module.shop.controller.admin.security;

import cn.iocoder.yudao.framework.common.pojo.CommonResult;
import cn.iocoder.yudao.module.shop.controller.admin.security.vo.ShopSensitiveAccessUnlockReqVO;
import cn.iocoder.yudao.module.shop.controller.admin.security.vo.ShopSensitiveAccessUnlockRespVO;
import cn.iocoder.yudao.module.shop.framework.security.ShopSensitiveAccessService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.annotation.Resource;
import jakarta.validation.Valid;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import static cn.iocoder.yudao.framework.common.pojo.CommonResult.success;

@Tag(name = "管理后台 - Shop 敏感访问")
@RestController
@RequestMapping("/shop/sensitive-access")
@Validated
public class ShopSensitiveAccessController {

    @Resource
    private ShopSensitiveAccessService sensitiveAccessService;

    @PostMapping("/unlock")
    @Operation(summary = "解锁敏感模块访问")
    @PreAuthorize("@ss.hasAnyPermissions('shop:purchase-order:query', 'shop:supplier:query')")
    public CommonResult<ShopSensitiveAccessUnlockRespVO> unlock(
            @Valid @RequestBody ShopSensitiveAccessUnlockReqVO reqVO) {
        return success(new ShopSensitiveAccessUnlockRespVO(sensitiveAccessService.issueToken(reqVO.getPassword())));
    }

}
