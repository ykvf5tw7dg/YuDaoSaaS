package cn.iocoder.yudao.module.erp.controller.admin.product;

import cn.iocoder.yudao.module.erp.controller.admin.product.vo.properties.value.ErpProductCategoryPropertiesValuePageReqVO;
import cn.iocoder.yudao.module.erp.controller.admin.product.vo.properties.value.ErpProductCategoryPropertiesValueRespVO;
import cn.iocoder.yudao.module.erp.controller.admin.product.vo.properties.value.ErpProductCategoryPropertiesValueSaveReqVO;
import org.springframework.web.bind.annotation.*;
import jakarta.annotation.Resource;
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

import cn.iocoder.yudao.module.erp.dal.dataobject.product.ErpProductCategoryPropertiesValueDO;
import cn.iocoder.yudao.module.erp.service.productcategorypropertiesvalue.ErpProductCategoryPropertiesValueService;

@Tag(name = "管理后台 - ERP 产品分类属性值")
@RestController
@RequestMapping("/erp/product-category-properties-value")
@Validated
public class ErpProductCategoryPropertiesValueController {

    @Resource
    private ErpProductCategoryPropertiesValueService productCategoryPropertiesValueService;

    @PostMapping("/create")
    @Operation(summary = "创建ERP 产品分类属性值")
    @PreAuthorize("@ss.hasPermission('erp:product-category-properties-value:create')")
    public CommonResult<Long> createProductCategoryPropertiesValue(@Valid @RequestBody ErpProductCategoryPropertiesValueSaveReqVO createReqVO) {
        return success(productCategoryPropertiesValueService.createProductCategoryPropertiesValue(createReqVO));
    }

    @PutMapping("/update")
    @Operation(summary = "更新ERP 产品分类属性值")
    @PreAuthorize("@ss.hasPermission('erp:product-category-properties-value:update')")
    public CommonResult<Boolean> updateProductCategoryPropertiesValue(@Valid @RequestBody ErpProductCategoryPropertiesValueSaveReqVO updateReqVO) {
        productCategoryPropertiesValueService.updateProductCategoryPropertiesValue(updateReqVO);
        return success(true);
    }

    @DeleteMapping("/delete")
    @Operation(summary = "删除ERP 产品分类属性值")
    @Parameter(name = "id", description = "编号", required = true)
    @PreAuthorize("@ss.hasPermission('erp:product-category-properties-value:delete')")
    public CommonResult<Boolean> deleteProductCategoryPropertiesValue(@RequestParam("id") Long id) {
        productCategoryPropertiesValueService.deleteProductCategoryPropertiesValue(id);
        return success(true);
    }

    @GetMapping("/get")
    @Operation(summary = "获得ERP 产品分类属性值")
    @Parameter(name = "id", description = "编号", required = true, example = "1024")
    @PreAuthorize("@ss.hasPermission('erp:product-category-properties-value:query')")
    public CommonResult<ErpProductCategoryPropertiesValueRespVO> getProductCategoryPropertiesValue(@RequestParam("id") Long id) {
        ErpProductCategoryPropertiesValueDO productCategoryPropertiesValue = productCategoryPropertiesValueService.getProductCategoryPropertiesValue(id);
        return success(BeanUtils.toBean(productCategoryPropertiesValue, ErpProductCategoryPropertiesValueRespVO.class));
    }

    @GetMapping("/page")
    @Operation(summary = "获得ERP 产品分类属性值分页")
    @PreAuthorize("@ss.hasPermission('erp:product-category-properties-value:query')")
    public CommonResult<PageResult<ErpProductCategoryPropertiesValueRespVO>> getProductCategoryPropertiesValuePage(@Valid ErpProductCategoryPropertiesValuePageReqVO pageReqVO) {
        PageResult<ErpProductCategoryPropertiesValueDO> pageResult = productCategoryPropertiesValueService.getProductCategoryPropertiesValuePage(pageReqVO);
        return success(BeanUtils.toBean(pageResult, ErpProductCategoryPropertiesValueRespVO.class));
    }

    @GetMapping("/export-excel")
    @Operation(summary = "导出ERP 产品分类属性值 Excel")
    @PreAuthorize("@ss.hasPermission('erp:product-category-properties-value:export')")
    @ApiAccessLog(operateType = EXPORT)
    public void exportProductCategoryPropertiesValueExcel(@Valid ErpProductCategoryPropertiesValuePageReqVO pageReqVO,
              HttpServletResponse response) throws IOException {
        pageReqVO.setPageSize(PageParam.PAGE_SIZE_NONE);
        List<ErpProductCategoryPropertiesValueDO> list = productCategoryPropertiesValueService.getProductCategoryPropertiesValuePage(pageReqVO).getList();
        // 导出 Excel
        ExcelUtils.write(response, "ERP 产品分类属性值.xls", "数据", ErpProductCategoryPropertiesValueRespVO.class,
                        BeanUtils.toBean(list, ErpProductCategoryPropertiesValueRespVO.class));
    }

}