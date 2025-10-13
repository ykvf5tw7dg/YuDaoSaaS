package cn.iocoder.yudao.module.business.controller.admin.shopproduct;

import org.springframework.web.bind.annotation.*;
import jakarta.annotation.Resource;
import jakarta.annotation.security.PermitAll;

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

import cn.iocoder.yudao.module.business.controller.admin.shopproduct.vo.*;
import cn.iocoder.yudao.module.business.dal.dataobject.shopproduct.ShopProductDO;
import cn.iocoder.yudao.module.business.service.shopproduct.ShopProductService;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;



@Tag(name = "管理后台 - 店铺商品")
@RestController
@RequestMapping("/business/shop-product")
@Validated
public class ShopProductController {

    @Resource
    private ShopProductService shopProductService;

    @PostMapping("/create")
    @Operation(summary = "创建店铺商品")
    @PreAuthorize("@ss.hasPermission('business:shop-product:create')")
    public CommonResult<Long> createShopProduct(@Valid @RequestBody ShopProductSaveReqVO createReqVO) {
        return success(shopProductService.createShopProduct(createReqVO));
    }

    @PutMapping("/update")
    @Operation(summary = "更新店铺商品")
    @PreAuthorize("@ss.hasPermission('business:shop-product:update')")
    public CommonResult<Boolean> updateShopProduct(@Valid @RequestBody ShopProductSaveReqVO updateReqVO) {
        shopProductService.updateShopProduct(updateReqVO);
        return success(true);
    }

    @DeleteMapping("/delete")
    @Operation(summary = "删除店铺商品")
    @Parameter(name = "id", description = "编号", required = true)
    @PreAuthorize("@ss.hasPermission('business:shop-product:delete')")
    public CommonResult<Boolean> deleteShopProduct(@RequestParam("id") Long id) {
        shopProductService.deleteShopProduct(id);
        return success(true);
    }

    @DeleteMapping("/delete-list")
    @Parameter(name = "ids", description = "编号", required = true)
    @Operation(summary = "批量删除店铺商品")
                @PreAuthorize("@ss.hasPermission('business:shop-product:delete')")
    public CommonResult<Boolean> deleteShopProductList(@RequestParam("ids") List<Long> ids) {
        shopProductService.deleteShopProductListByIds(ids);
        return success(true);
    }

    @GetMapping("/get")
    @Operation(summary = "获得店铺商品")
    @Parameter(name = "id", description = "编号", required = true, example = "1024")
    @PreAuthorize("@ss.hasPermission('business:shop-product:query')")
    public CommonResult<ShopProductRespVO> getShopProduct(@RequestParam("id") Long id) {
        ShopProductDO shopProduct = shopProductService.getShopProduct(id);
        return success(BeanUtils.toBean(shopProduct, ShopProductRespVO.class));
    }

    @GetMapping("/page")
    @Operation(summary = "获得店铺商品分页")
    @PreAuthorize("@ss.hasPermission('business:shop-product:query')")
    public CommonResult<PageResult<ShopProductRespVO>> getShopProductPage(@Valid ShopProductPageReqVO pageReqVO) {
        PageResult<ShopProductDO> pageResult = shopProductService.getShopProductPage(pageReqVO);
        return success(BeanUtils.toBean(pageResult, ShopProductRespVO.class));
    }


    @GetMapping("/list")
    @Operation(summary = "获得店铺商品分页")
    @PreAuthorize("@ss.hasPermission('business:shop-product:query')")
    public CommonResult<PageResult<ShopProductRespVO>> getShopProductList(@Valid ShopProductPageReqVO pageReqVO) {
        pageReqVO.setPageSize(PageParam.PAGE_SIZE_NONE);
        PageResult<ShopProductDO> pageResult = shopProductService.getShopProductPage(pageReqVO);
        return success(BeanUtils.toBean(pageResult, ShopProductRespVO.class));
    }

    @GetMapping("/export-excel")
    @Operation(summary = "导出店铺商品 Excel")
    @PreAuthorize("@ss.hasPermission('business:shop-product:export')")
    @ApiAccessLog(operateType = EXPORT)
    public void exportShopProductExcel(@Valid ShopProductPageReqVO pageReqVO,
              HttpServletResponse response) throws IOException {
        pageReqVO.setPageSize(PageParam.PAGE_SIZE_NONE);
        List<ShopProductDO> list = shopProductService.getShopProductPage(pageReqVO).getList();
        // 导出 Excel
        ExcelUtils.write(response, "店铺商品.xls", "数据", ShopProductRespVO.class,
                        BeanUtils.toBean(list, ShopProductRespVO.class));
    }


    @PostMapping("/import-excel")
    @Operation(summary = "导入店铺商品 Excel")
    @PreAuthorize("@ss.hasPermission('business:shop-product:import')")
    @ApiAccessLog(operateType = IMPORT)
    public String importExcel(@RequestParam("file") MultipartFile file, @RequestParam("shopId") Long shopId) throws IOException {
        List<ShopProductImportVO> list = ExcelUtils.read(file, ShopProductImportVO.class);
        shopProductService.importShopProduct(list, shopId);
        return "success";
    }

    @GetMapping("/shop-product-ids")
    @Operation(summary = "获取店铺商品ID列表")
    @PermitAll
    public CommonResult<List<String>> getShopProductIds(@RequestParam("shopId") Long shopId) {
        return success(shopProductService.getShopProductIds(shopId));
    }

    @GetMapping("/note-images")
    @Operation(summary = "获取商品笔记图片")
    @PermitAll
    public CommonResult<List<String>> getNoteImages(@RequestParam String itemId) {
        // 查询店铺商品信息
        return success(shopProductService.getNoteImages(itemId));
    }

    @GetMapping("/publish-info")
    @Operation(summary = "获取商品发布信息")
    // @PermitAll
    public CommonResult<ShopProductPublishVO> getPublishInfo(@RequestParam String itemId) {
        return success(shopProductService.getPublishInfo(itemId));
    }

    @GetMapping("/select-list")
    @Operation(summary = "获取店铺商品选择列表")
    // @PermitAll
    public CommonResult<List<ShopProductSelectVO>> getSelectList(@RequestParam("shopId") String shopId) {
        return success(shopProductService.getSelectList(shopId));
    }   


}