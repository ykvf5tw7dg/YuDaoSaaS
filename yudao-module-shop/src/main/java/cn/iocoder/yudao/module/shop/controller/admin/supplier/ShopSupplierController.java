package cn.iocoder.yudao.module.shop.controller.admin.supplier;

import cn.iocoder.yudao.framework.common.pojo.CommonResult;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.common.util.object.BeanUtils;
import cn.iocoder.yudao.module.shop.controller.admin.supplier.vo.ShopSupplierPageReqVO;
import cn.iocoder.yudao.module.shop.controller.admin.supplier.vo.ShopSupplierRespVO;
import cn.iocoder.yudao.module.shop.controller.admin.supplier.vo.ShopSupplierSaveReqVO;
import cn.iocoder.yudao.module.shop.dal.dataobject.supplier.ShopSupplierDO;
import cn.iocoder.yudao.module.shop.framework.security.ShopSensitiveAccess;
import cn.iocoder.yudao.module.shop.service.supplier.ShopSupplierService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.annotation.Resource;
import jakarta.validation.Valid;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;

import static cn.iocoder.yudao.framework.common.pojo.CommonResult.success;

@Tag(name = "管理后台 - Shop 供应商")
@RestController
@RequestMapping("/shop/supplier")
@Validated
@ShopSensitiveAccess
public class ShopSupplierController {

    @Resource
    private ShopSupplierService supplierService;

    @PostMapping("/create")
    @Operation(summary = "创建供应商")
    @PreAuthorize("@ss.hasPermission('shop:supplier:create')")
    public CommonResult<Long> createSupplier(@Valid @RequestBody ShopSupplierSaveReqVO createReqVO) {
        return success(supplierService.createSupplier(createReqVO));
    }

    @PutMapping("/update")
    @Operation(summary = "修改供应商")
    @PreAuthorize("@ss.hasPermission('shop:supplier:update')")
    public CommonResult<Boolean> updateSupplier(@Valid @RequestBody ShopSupplierSaveReqVO updateReqVO) {
        supplierService.updateSupplier(updateReqVO);
        return success(true);
    }

    @DeleteMapping("/delete")
    @Operation(summary = "删除供应商")
    @Parameter(name = "id", description = "供应商编号", required = true, example = "1024")
    @PreAuthorize("@ss.hasPermission('shop:supplier:delete')")
    public CommonResult<Boolean> deleteSupplier(@RequestParam("id") Long id) {
        supplierService.deleteSupplier(id);
        return success(true);
    }

    @DeleteMapping("/delete-list")
    @Operation(summary = "批量删除供应商")
    @Parameter(name = "ids", description = "供应商编号列表", required = true)
    @PreAuthorize("@ss.hasPermission('shop:supplier:delete')")
    public CommonResult<Boolean> deleteSupplierList(@RequestParam("ids") List<Long> ids) {
        supplierService.deleteSupplierList(ids);
        return success(true);
    }

    @GetMapping("/page")
    @Operation(summary = "获取供应商分页")
    @PreAuthorize("@ss.hasPermission('shop:supplier:query')")
    public CommonResult<PageResult<ShopSupplierRespVO>> getSupplierPage(@Validated ShopSupplierPageReqVO pageReqVO) {
        PageResult<ShopSupplierDO> pageResult = supplierService.getSupplierPage(pageReqVO);
        return success(BeanUtils.toBean(pageResult, ShopSupplierRespVO.class));
    }

    @GetMapping("/get")
    @Operation(summary = "获得供应商")
    @Parameter(name = "id", description = "供应商编号", required = true, example = "1024")
    @PreAuthorize("@ss.hasPermission('shop:supplier:query')")
    public CommonResult<ShopSupplierRespVO> getSupplier(@RequestParam("id") Long id) {
        ShopSupplierDO supplier = supplierService.getSupplier(id);
        return success(BeanUtils.toBean(supplier, ShopSupplierRespVO.class));
    }

}
