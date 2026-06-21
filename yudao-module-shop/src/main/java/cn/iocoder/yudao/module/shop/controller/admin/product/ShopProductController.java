package cn.iocoder.yudao.module.shop.controller.admin.product;

import cn.iocoder.yudao.framework.common.pojo.CommonResult;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.common.util.object.BeanUtils;
import cn.iocoder.yudao.module.shop.controller.admin.product.vo.ShopProductPageReqVO;
import cn.iocoder.yudao.module.shop.controller.admin.product.vo.ShopProductRespVO;
import cn.iocoder.yudao.module.shop.controller.admin.product.vo.ShopProductSaveReqVO;
import cn.iocoder.yudao.module.shop.dal.dataobject.product.ShopProductDO;
import cn.iocoder.yudao.module.shop.service.product.ShopProductService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.annotation.Resource;
import jakarta.validation.Valid;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

import static cn.iocoder.yudao.framework.common.pojo.CommonResult.success;

@Tag(name = "管理后台 - Shop 商品信息")
@RestController
@RequestMapping("/shop/product")
@Validated
public class ShopProductController {

    @Resource
    private ShopProductService productService;

    @PostMapping("/create")
    @Operation(summary = "创建商品")
    @PreAuthorize("@ss.hasPermission('shop:product:create')")
    public CommonResult<Long> createProduct(@Valid @RequestBody ShopProductSaveReqVO createReqVO) {
        return success(productService.createProduct(createReqVO));
    }

    @PutMapping("/update")
    @Operation(summary = "修改商品")
    @PreAuthorize("@ss.hasPermission('shop:product:update')")
    public CommonResult<Boolean> updateProduct(@Valid @RequestBody ShopProductSaveReqVO updateReqVO) {
        productService.updateProduct(updateReqVO);
        return success(true);
    }

    @PostMapping("/upload-picture")
    @Operation(summary = "上传商品图片")
    @PreAuthorize("@ss.hasPermission('shop:product:update')")
    public CommonResult<String> uploadProductPicture(@RequestParam("id") Long id,
                                                     @RequestParam("file") MultipartFile file) {
        return success(productService.updateProductPicture(id, file));
    }

    @DeleteMapping("/delete-picture")
    @Operation(summary = "删除商品图片")
    @PreAuthorize("@ss.hasPermission('shop:product:update')")
    public CommonResult<Boolean> deleteProductPicture(@RequestParam("id") Long id) {
        productService.deleteProductPicture(id);
        return success(true);
    }

    @DeleteMapping("/delete")
    @Operation(summary = "删除商品")
    @Parameter(name = "id", description = "商品编号", required = true, example = "1024")
    @PreAuthorize("@ss.hasPermission('shop:product:delete')")
    public CommonResult<Boolean> deleteProduct(@RequestParam("id") Long id) {
        productService.deleteProduct(id);
        return success(true);
    }

    @DeleteMapping("/delete-list")
    @Operation(summary = "批量删除商品")
    @Parameter(name = "ids", description = "商品编号列表", required = true)
    @PreAuthorize("@ss.hasPermission('shop:product:delete')")
    public CommonResult<Boolean> deleteProductList(@RequestParam("ids") List<Long> ids) {
        productService.deleteProductList(ids);
        return success(true);
    }

    @GetMapping("/page")
    @Operation(summary = "获取商品分页")
    @PreAuthorize("@ss.hasPermission('shop:product:query')")
    public CommonResult<PageResult<ShopProductRespVO>> getProductPage(@Validated ShopProductPageReqVO pageReqVO) {
        PageResult<ShopProductDO> pageResult = productService.getProductPage(pageReqVO);
        return success(BeanUtils.toBean(pageResult, ShopProductRespVO.class));
    }

    @GetMapping("/get")
    @Operation(summary = "获得商品")
    @Parameter(name = "id", description = "商品编号", required = true, example = "1024")
    @PreAuthorize("@ss.hasPermission('shop:product:query')")
    public CommonResult<ShopProductRespVO> getProduct(@RequestParam("id") Long id) {
        ShopProductDO product = productService.getProduct(id);
        return success(BeanUtils.toBean(product, ShopProductRespVO.class));
    }

}
