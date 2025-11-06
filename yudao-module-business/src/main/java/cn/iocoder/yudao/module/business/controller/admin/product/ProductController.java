package cn.iocoder.yudao.module.business.controller.admin.product;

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

import cn.iocoder.yudao.module.business.controller.admin.product.vo.*;
import cn.iocoder.yudao.module.business.dal.dataobject.product.ProductDO;
import cn.iocoder.yudao.module.business.service.product.ProductService;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;


@Tag(name = "管理后台 - 产品管理")
@RestController
@RequestMapping("/business/product")
@Validated
public class ProductController {

    @Resource
    private ProductService productService;

    @PostMapping("/create")
    @Operation(summary = "创建产品管理")
    @PreAuthorize("@ss.hasPermission('business:product:create')")
    public CommonResult<Long> createProduct(@Valid @RequestBody ProductSaveReqVO createReqVO) {
        return success(productService.createProduct(createReqVO));
    }

    @PutMapping("/update")
    @Operation(summary = "更新产品管理")
    @PreAuthorize("@ss.hasPermission('business:product:update')")
    public CommonResult<Boolean> updateProduct(@Valid @RequestBody ProductSaveReqVO updateReqVO) {
        productService.updateProduct(updateReqVO);
        return success(true);
    }

    @DeleteMapping("/delete")
    @Operation(summary = "删除产品管理")
    @Parameter(name = "id", description = "编号", required = true)
    @PreAuthorize("@ss.hasPermission('business:product:delete')")
    public CommonResult<Boolean> deleteProduct(@RequestParam("id") Long id) {
        productService.deleteProduct(id);
        return success(true);
    }

    @DeleteMapping("/delete-list")
    @Parameter(name = "ids", description = "编号", required = true)
    @Operation(summary = "批量删除产品管理")
                @PreAuthorize("@ss.hasPermission('business:product:delete')")
    public CommonResult<Boolean> deleteProductList(@RequestParam("ids") List<Long> ids) {
        productService.deleteProductListByIds(ids);
        return success(true);
    }

    @GetMapping("/get")
    @Operation(summary = "获得产品管理")
    @Parameter(name = "id", description = "编号", required = true, example = "1024")
    @PreAuthorize("@ss.hasPermission('business:product:query')")
    public CommonResult<ProductRespVO> getProduct(@RequestParam("id") Long id) {
        ProductDO product = productService.getProduct(id);
        return success(BeanUtils.toBean(product, ProductRespVO.class));
    }

    @GetMapping("/get-by-name")
    @Operation(summary = "根据名称获得产品管理")
    @Parameter(name = "name", description = "名称", required = true, example = "1024")
    @PreAuthorize("@ss.hasPermission('business:product:query')")
    public CommonResult<ProductRespVO> getProductByName(@RequestParam("name") String name) {
        ProductDO product = productService.getProductByName(name);
        return success(BeanUtils.toBean(product, ProductRespVO.class));
    }

    @GetMapping("/page")
    @Operation(summary = "获得产品管理分页")
    @PreAuthorize("@ss.hasPermission('business:product:query')")
    public CommonResult<PageResult<ProductRespVO>> getProductPage(@Valid ProductPageReqVO pageReqVO) {
        PageResult<ProductDO> pageResult = productService.getProductPage(pageReqVO);
        return success(BeanUtils.toBean(pageResult, ProductRespVO.class));
    }

    @GetMapping("/list")
    @Operation(summary = "获得产品管理分页")
    @PreAuthorize("@ss.hasPermission('business:product:query')")
    public CommonResult<PageResult<ProductRespVO>> getProductList(@Valid ProductPageReqVO pageReqVO) {
        pageReqVO.setPageSize(PageParam.PAGE_SIZE_NONE);
        PageResult<ProductDO> pageResult = productService.getProductPage(pageReqVO);
        return success(BeanUtils.toBean(pageResult, ProductRespVO.class));
    }

    @GetMapping("/export-excel")
    @Operation(summary = "导出产品管理 Excel")
    @PreAuthorize("@ss.hasPermission('business:product:export')")
    @ApiAccessLog(operateType = EXPORT)
    public void exportProductExcel(@Valid ProductPageReqVO pageReqVO,
              HttpServletResponse response) throws IOException {
        pageReqVO.setPageSize(PageParam.PAGE_SIZE_NONE);
        List<ProductDO> list = productService.getProductPage(pageReqVO).getList();
        // 导出 Excel
        ExcelUtils.write(response, "产品管理.xls", "数据", ProductRespVO.class,
                        BeanUtils.toBean(list, ProductRespVO.class));
    }

    @PostMapping("/batch-update-status")
    @Operation(summary = "批量更新状态")
    @PreAuthorize("@ss.hasPermission('business:product:update')")
    public CommonResult<Boolean> batchUpdateStatus(@RequestBody ProductBatchUpdateStatusVO productBatchUpdateStatusVO) {
        productService.batchUpdateStatus(productBatchUpdateStatusVO.getIds(), productBatchUpdateStatusVO.getStatus());
        return success(true);
    }


    @PostMapping("/17-add")
    @Operation(summary = "17网上架商品")
    public CommonResult<Long> add17Product(@RequestBody ProductSaveReqVO createReqVO) {
        return success(productService.add17Product(createReqVO));
    }
    
    @PostMapping("/xhs-sync")
    @Operation(summary = "小红书同步商品")
    public CommonResult<Boolean> xhsSyncProduct(@RequestBody ProductXhsSyncReqVO createReqVO) {
        productService.xhsSyncProduct(createReqVO);
        return success(true);
    }


    @PostMapping("/expand-image")
    @Operation(summary = "扩展图片")
    public CommonResult<ProductExpandRespVO> expandImage(@RequestBody ProductExpandReqVO expandReqVO) {
        ProductExpandRespVO expandRespVO = productService.expandImage(expandReqVO);
        return success(expandRespVO);
    }
    

}