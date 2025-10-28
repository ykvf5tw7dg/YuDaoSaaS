package cn.iocoder.yudao.module.business.controller.admin.producttype;

import org.springframework.web.bind.annotation.*;
import jakarta.annotation.Resource;
import jakarta.annotation.security.PermitAll;

import org.springframework.validation.annotation.Validated;
import org.springframework.security.access.prepost.PreAuthorize;
import io.swagger.v3.oas.annotations.tags.Tag;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.Operation;

import jakarta.validation.constraints.*;
import jakarta.validation.*;
import jakarta.servlet.http.*;
import java.util.*;
import java.util.stream.Collectors;
import java.io.IOException;

import cn.iocoder.yudao.framework.common.pojo.PageParam;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.common.pojo.CommonResult;
import cn.iocoder.yudao.framework.common.util.object.BeanUtils;
import static cn.iocoder.yudao.framework.common.pojo.CommonResult.success;

import cn.iocoder.yudao.framework.excel.core.util.ExcelUtils;

import cn.iocoder.yudao.framework.apilog.core.annotation.ApiAccessLog;
import static cn.iocoder.yudao.framework.apilog.core.enums.OperateTypeEnum.*;

import cn.iocoder.yudao.module.business.controller.admin.producttype.vo.*;
import cn.iocoder.yudao.module.business.dal.dataobject.producttype.ProductTypeDO;
import cn.iocoder.yudao.module.business.service.producttype.ProductTypeService;

@Tag(name = "管理后台 - 产品分类")
@RestController
@RequestMapping("/business/product-type")
@Validated
public class ProductTypeController {

    @Resource
    private ProductTypeService productTypeService;

    @PostMapping("/create")
    @Operation(summary = "创建产品分类")
    @PreAuthorize("@ss.hasPermission('business:product-type:create')")
    public CommonResult<Long> createProductType(@Valid @RequestBody ProductTypeSaveReqVO createReqVO) {
        return success(productTypeService.createProductType(createReqVO));
    }

    @PutMapping("/update")
    @Operation(summary = "更新产品分类")
    @PreAuthorize("@ss.hasPermission('business:product-type:update')")
    public CommonResult<Boolean> updateProductType(@Valid @RequestBody ProductTypeSaveReqVO updateReqVO) {
        productTypeService.updateProductType(updateReqVO);
        return success(true);
    }

    @DeleteMapping("/delete")
    @Operation(summary = "删除产品分类")
    @Parameter(name = "id", description = "编号", required = true)
    @PreAuthorize("@ss.hasPermission('business:product-type:delete')")
    public CommonResult<Boolean> deleteProductType(@RequestParam("id") Long id) {
        productTypeService.deleteProductType(id);
        return success(true);
    }

    @DeleteMapping("/delete-list")
    @Parameter(name = "ids", description = "编号", required = true)
    @Operation(summary = "批量删除产品分类")
                @PreAuthorize("@ss.hasPermission('business:product-type:delete')")
    public CommonResult<Boolean> deleteProductTypeList(@RequestParam("ids") List<Long> ids) {
        productTypeService.deleteProductTypeListByIds(ids);
        return success(true);
    }

    @GetMapping("/get")
    @Operation(summary = "获得产品分类")
    @Parameter(name = "id", description = "编号", required = true, example = "1024")
    @PreAuthorize("@ss.hasPermission('business:product-type:query')")
    public CommonResult<ProductTypeRespVO> getProductType(@RequestParam("id") Long id) {
        ProductTypeDO productType = productTypeService.getProductType(id);
        return success(BeanUtils.toBean(productType, ProductTypeRespVO.class));
    }

    @GetMapping("/page")
    @Operation(summary = "获得产品分类分页")
    @PreAuthorize("@ss.hasPermission('business:product-type:query')")
    public CommonResult<PageResult<ProductTypeRespVO>> getProductTypePage(@Valid ProductTypePageReqVO pageReqVO) {
        PageResult<ProductTypeDO> pageResult = productTypeService.getProductTypePage(pageReqVO);
        return success(BeanUtils.toBean(pageResult, ProductTypeRespVO.class));
    }

    @GetMapping("/list")
    @Operation(summary = "获得产品分类分页")
    @PreAuthorize("@ss.hasPermission('business:product-type:query')")
    public CommonResult<List<ProductTypeRespVO>> getProductTypeList(@Valid ProductTypePageReqVO listReqVO) {
        listReqVO.setPageSize(PageParam.PAGE_SIZE_NONE);
        PageResult<ProductTypeDO> pageResult = productTypeService.getProductTypePage(listReqVO);
        return success(BeanUtils.toBean(pageResult.getList(), ProductTypeRespVO.class));
    }

    @GetMapping("/export-excel")
    @Operation(summary = "导出产品分类 Excel")
    @PreAuthorize("@ss.hasPermission('business:product-type:export')")
    @ApiAccessLog(operateType = EXPORT)
    public void exportProductTypeExcel(@Valid ProductTypePageReqVO pageReqVO,
              HttpServletResponse response) throws IOException {
        pageReqVO.setPageSize(PageParam.PAGE_SIZE_NONE);
        List<ProductTypeDO> list = productTypeService.getProductTypePage(pageReqVO).getList();
        // 导出 Excel
        ExcelUtils.write(response, "产品分类.xls", "数据", ProductTypeRespVO.class,
                        BeanUtils.toBean(list, ProductTypeRespVO.class));
    }


    @GetMapping("/select-list")
    @Operation(summary = "获得产品分类分页")
    public CommonResult<List<ProductTypeRespVO>> getProductTypeSelectList(@Valid ProductTypePageReqVO pageReqVO) {
        pageReqVO.setPageSize(PageParam.PAGE_SIZE_NONE);
        List<ProductTypeDO> pageResult = productTypeService.getProductTypePage(pageReqVO).getList();
        // 只保留id和name
        List<ProductTypeRespVO> list = pageResult.stream().map(productType -> {
            ProductTypeRespVO respVO = new ProductTypeRespVO();
            respVO.setId(productType.getId());
            respVO.setName(productType.getName());
            return respVO;
        }).collect(Collectors.toList());
        return success(list);
    }

}