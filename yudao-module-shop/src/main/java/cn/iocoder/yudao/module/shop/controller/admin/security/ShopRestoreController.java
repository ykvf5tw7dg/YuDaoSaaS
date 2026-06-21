package cn.iocoder.yudao.module.shop.controller.admin.security;

import cn.iocoder.yudao.framework.common.pojo.CommonResult;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.common.util.object.BeanUtils;
import cn.iocoder.yudao.module.shop.controller.admin.security.vo.ShopRestoreCreateReqVO;
import cn.iocoder.yudao.module.shop.controller.admin.security.vo.ShopRestoreCreateRespVO;
import cn.iocoder.yudao.module.shop.controller.admin.security.vo.ShopRestorePageReqVO;
import cn.iocoder.yudao.module.shop.controller.admin.security.vo.ShopRestoreRespVO;
import cn.iocoder.yudao.module.shop.dal.dataobject.security.ShopRestoreRecordDO;
import cn.iocoder.yudao.module.shop.service.security.ShopRestoreService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.annotation.Resource;
import jakarta.validation.Valid;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import static cn.iocoder.yudao.framework.common.pojo.CommonResult.success;

@Tag(name = "管理后台 - Shop 数据恢复")
@RestController
@RequestMapping("/shop/restore")
@Validated
public class ShopRestoreController {

    @Resource
    private ShopRestoreService restoreService;

    @PostMapping("/create")
    @Operation(summary = "创建数据恢复")
    @PreAuthorize("@ss.hasPermission('shop:restore:create')")
    public CommonResult<ShopRestoreCreateRespVO> createRestore(@Valid @RequestBody ShopRestoreCreateReqVO createReqVO) {
        return success(restoreService.createRestore(createReqVO));
    }

    @PostMapping("/validate-password")
    @Operation(summary = "验证备份文件密码")
    @PreAuthorize("@ss.hasPermission('shop:restore:create')")
    public CommonResult<Boolean> validateRestorePassword(@Valid @RequestBody ShopRestoreCreateReqVO createReqVO) {
        restoreService.validateRestorePassword(createReqVO);
        return success(true);
    }

    @GetMapping("/page")
    @Operation(summary = "获取数据恢复分页")
    @PreAuthorize("@ss.hasPermission('shop:restore:query')")
    public CommonResult<PageResult<ShopRestoreRespVO>> getRestorePage(@Validated ShopRestorePageReqVO pageReqVO) {
        PageResult<ShopRestoreRecordDO> pageResult = restoreService.getRestorePage(pageReqVO);
        return success(BeanUtils.toBean(pageResult, ShopRestoreRespVO.class));
    }

}
