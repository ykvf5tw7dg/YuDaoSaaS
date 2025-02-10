package cn.iocoder.yudao.module.erp.controller.admin.product;

import cn.iocoder.yudao.module.erp.controller.admin.product.vo.category.ErpProductCategoryPropertiesPageReqVO;
import cn.iocoder.yudao.module.erp.controller.admin.product.vo.category.ErpProductCategoryPropertiesRespVO;
import cn.iocoder.yudao.module.erp.controller.admin.product.vo.category.ErpProductCategoryPropertiesSaveReqVO;
import jakarta.annotation.Resource;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;
import org.springframework.validation.annotation.Validated;
import org.springframework.security.access.prepost.PreAuthorize;
import io.swagger.v3.oas.annotations.tags.Tag;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.Operation;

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

import cn.iocoder.yudao.module.erp.dal.dataobject.product.ErpProductCategoryPropertiesDO;
import cn.iocoder.yudao.module.erp.service.product.ErpProductCategoryPropertiesService;

@Tag(name = "管理后台 - ERP 产品分类属性")
@RestController
@RequestMapping("/erp/product-category-properties")
@Validated
public class ErpProductCategoryPropertiesController {

    @Resource
    private ErpProductCategoryPropertiesService erpProductCategoryPropertiesService;

    @PostMapping("/create")
    @Operation(summary = "创建ERP 产品分类属性")
    @PreAuthorize("@ss.hasPermission('erp:product-category-properties:create')")
    public CommonResult<Long> createProductCategoryProperties(@Valid @RequestBody ErpProductCategoryPropertiesSaveReqVO createReqVO) {
        return success(erpProductCategoryPropertiesService.createProductCategoryProperties(createReqVO));
    }

    @PutMapping("/update")
    @Operation(summary = "更新ERP 产品分类属性")
    @PreAuthorize("@ss.hasPermission('erp:product-category-properties:update')")
    public CommonResult<Boolean> updateProductCategoryProperties(@Valid @RequestBody ErpProductCategoryPropertiesSaveReqVO updateReqVO) {
        erpProductCategoryPropertiesService.updateProductCategoryProperties(updateReqVO);
        return success(true);
    }

    @DeleteMapping("/delete")
    @Operation(summary = "删除ERP 产品分类属性")
    @Parameter(name = "id", description = "编号", required = true)
    @PreAuthorize("@ss.hasPermission('erp:product-category-properties:delete')")
    public CommonResult<Boolean> deleteProductCategoryProperties(@RequestParam("id") Long id) {
        erpProductCategoryPropertiesService.deleteProductCategoryProperties(id);
        return success(true);
    }

    @GetMapping("/get")
    @Operation(summary = "获得ERP 产品分类属性")
    @Parameter(name = "id", description = "编号", required = true, example = "1024")
    @PreAuthorize("@ss.hasPermission('erp:product-category-properties:query')")
    public CommonResult<ErpProductCategoryPropertiesRespVO> getProductCategoryProperties(@RequestParam("id") Long id) {
        ErpProductCategoryPropertiesDO productCategoryProperties = erpProductCategoryPropertiesService.getProductCategoryProperties(id);
        return success(BeanUtils.toBean(productCategoryProperties, ErpProductCategoryPropertiesRespVO.class));
    }

    @GetMapping("/page")
    @Operation(summary = "获得ERP 产品分类属性分页")
    @PreAuthorize("@ss.hasPermission('erp:product-category-properties:query')")
    public CommonResult<PageResult<ErpProductCategoryPropertiesRespVO>> getProductCategoryPropertiesPage(@Valid ErpProductCategoryPropertiesPageReqVO pageReqVO) {
        PageResult<ErpProductCategoryPropertiesDO> pageResult = erpProductCategoryPropertiesService.getProductCategoryPropertiesPage(pageReqVO);
        return success(BeanUtils.toBean(pageResult, ErpProductCategoryPropertiesRespVO.class));
    }

    @GetMapping("/export-excel")
    @Operation(summary = "导出ERP 产品分类属性 Excel")
    @PreAuthorize("@ss.hasPermission('erp:product-category-properties:export')")
    @ApiAccessLog(operateType = EXPORT)
    public void exportProductCategoryPropertiesExcel(@Valid ErpProductCategoryPropertiesPageReqVO pageReqVO,
              HttpServletResponse response) throws IOException {
        pageReqVO.setPageSize(PageParam.PAGE_SIZE_NONE);
        List<ErpProductCategoryPropertiesDO> list = erpProductCategoryPropertiesService.getProductCategoryPropertiesPage(pageReqVO).getList();
        // 导出 Excel
        ExcelUtils.write(response, "ERP 产品分类属性.xls", "数据", ErpProductCategoryPropertiesRespVO.class,
                        BeanUtils.toBean(list, ErpProductCategoryPropertiesRespVO.class));
    }

}