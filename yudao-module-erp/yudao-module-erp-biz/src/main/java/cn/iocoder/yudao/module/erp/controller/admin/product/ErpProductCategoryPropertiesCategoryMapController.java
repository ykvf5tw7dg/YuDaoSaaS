package cn.iocoder.yudao.module.erp.controller.admin.product;

import cn.iocoder.yudao.module.erp.controller.admin.product.vo.properties.ErpProductCategoryPropertiesCategoryMapPageReqVO;
import cn.iocoder.yudao.module.erp.controller.admin.product.vo.properties.ErpProductCategoryPropertiesCategoryMapRespVO;
import cn.iocoder.yudao.module.erp.controller.admin.product.vo.properties.ErpProductCategoryPropertiesCategoryMapSaveReqVO;
import cn.iocoder.yudao.module.erp.dal.dataobject.product.ErpProductCategoryDO;
import cn.iocoder.yudao.module.erp.service.product.ErpProductCategoryService;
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
import java.util.stream.Collectors;

import cn.iocoder.yudao.framework.common.pojo.PageParam;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.common.pojo.CommonResult;
import cn.iocoder.yudao.framework.common.util.object.BeanUtils;

import static cn.iocoder.yudao.framework.common.pojo.CommonResult.success;

import cn.iocoder.yudao.framework.excel.core.util.ExcelUtils;

import cn.iocoder.yudao.framework.apilog.core.annotation.ApiAccessLog;

import static cn.iocoder.yudao.framework.apilog.core.enums.OperateTypeEnum.*;

import cn.iocoder.yudao.module.erp.dal.dataobject.product.ErpProductCategoryPropertiesCategoryMapDO;
import cn.iocoder.yudao.module.erp.service.propertiescategorymap.ErpProductCategoryPropertiesCategoryMapService;

@Tag(name = "管理后台 - ERP 产品分类属性绑定")
@RestController
@RequestMapping("/erp/product-category-properties-category-map")
@Validated
public class ErpProductCategoryPropertiesCategoryMapController {

    @Resource
    private ErpProductCategoryPropertiesCategoryMapService productCategoryPropertiesCategoryMapService;

    @Resource
    private ErpProductCategoryService erpProductCategoryService;

    @PostMapping("/create")
    @Operation(summary = "创建ERP 产品分类属性绑定")
    @PreAuthorize("@ss.hasPermission('erp:product-category-properties-category-map:create')")
    public CommonResult<Long> createProductCategoryPropertiesCategoryMap(@Valid @RequestBody ErpProductCategoryPropertiesCategoryMapSaveReqVO createReqVO) {
        return success(productCategoryPropertiesCategoryMapService.createProductCategoryPropertiesCategoryMap(createReqVO));
    }

    @PutMapping("/update")
    @Operation(summary = "更新ERP 产品分类属性绑定")
    @PreAuthorize("@ss.hasPermission('erp:product-category-properties-category-map:update')")
    public CommonResult<Boolean> updateProductCategoryPropertiesCategoryMap(@Valid @RequestBody ErpProductCategoryPropertiesCategoryMapSaveReqVO updateReqVO) {
        productCategoryPropertiesCategoryMapService.updateProductCategoryPropertiesCategoryMap(updateReqVO);
        return success(true);
    }

    @DeleteMapping("/delete")
    @Operation(summary = "删除ERP 产品分类属性绑定")
    @Parameter(name = "id", description = "编号", required = true)
    @PreAuthorize("@ss.hasPermission('erp:product-category-properties-category-map:delete')")
    public CommonResult<Boolean> deleteProductCategoryPropertiesCategoryMap(@RequestParam("id") Long id) {
        productCategoryPropertiesCategoryMapService.deleteProductCategoryPropertiesCategoryMap(id);
        return success(true);
    }

    @GetMapping("/get")
    @Operation(summary = "获得ERP 产品分类属性绑定")
    @Parameter(name = "id", description = "编号", required = true, example = "1024")
    @PreAuthorize("@ss.hasPermission('erp:product-category-properties-category-map:query')")
    public CommonResult<ErpProductCategoryPropertiesCategoryMapRespVO> getProductCategoryPropertiesCategoryMap(@RequestParam("id") Long id) {
        ErpProductCategoryPropertiesCategoryMapDO productCategoryPropertiesCategoryMap = productCategoryPropertiesCategoryMapService.getProductCategoryPropertiesCategoryMap(id);
        return success(BeanUtils.toBean(productCategoryPropertiesCategoryMap, ErpProductCategoryPropertiesCategoryMapRespVO.class));
    }

    @GetMapping("/page")
    @Operation(summary = "获得ERP 产品分类属性绑定分页")
    @PreAuthorize("@ss.hasPermission('erp:product-category-properties-category-map:query')")
    public CommonResult<PageResult<ErpProductCategoryPropertiesCategoryMapRespVO>> getProductCategoryPropertiesCategoryMapPage(@Valid ErpProductCategoryPropertiesCategoryMapPageReqVO pageReqVO) {
        PageResult<ErpProductCategoryPropertiesCategoryMapDO> pageResult = productCategoryPropertiesCategoryMapService.getProductCategoryPropertiesCategoryMapPage(pageReqVO);
        PageResult<ErpProductCategoryPropertiesCategoryMapRespVO> mapRespVOPageResult = BeanUtils.toBean(pageResult, ErpProductCategoryPropertiesCategoryMapRespVO.class);
        //获取所有的分类id
        Set<Long> categoryIds = mapRespVOPageResult.getList().stream().map(ErpProductCategoryPropertiesCategoryMapRespVO::getProductCategoryId).collect(Collectors.toSet());
        if (categoryIds.isEmpty()){
            return success(new PageResult<>(Collections.emptyList(), pageResult.getTotal()));
        }
        //通过分类id获取所有分类
        Map<Long, ErpProductCategoryDO> productCategoryMap = erpProductCategoryService.getProductCategoryMap(categoryIds);
        //设置分类名称
        mapRespVOPageResult.getList().forEach(productCategoryPropertiesCategoryMap -> {
            ErpProductCategoryDO productCategory = productCategoryMap.get(productCategoryPropertiesCategoryMap.getProductCategoryId());
            if (productCategory != null) {
                productCategoryPropertiesCategoryMap.setProductCategoryValue(productCategory.getName());
            }
        });
        return success(mapRespVOPageResult);
    }

    @GetMapping("/export-excel")
    @Operation(summary = "导出ERP 产品分类属性绑定 Excel")
    @PreAuthorize("@ss.hasPermission('erp:product-category-properties-category-map:export')")
    @ApiAccessLog(operateType = EXPORT)
    public void exportProductCategoryPropertiesCategoryMapExcel(@Valid ErpProductCategoryPropertiesCategoryMapPageReqVO pageReqVO,
                                                                HttpServletResponse response) throws IOException {
        pageReqVO.setPageSize(PageParam.PAGE_SIZE_NONE);
        List<ErpProductCategoryPropertiesCategoryMapDO> list = productCategoryPropertiesCategoryMapService.getProductCategoryPropertiesCategoryMapPage(pageReqVO).getList();
        // 导出 Excel
        ExcelUtils.write(response, "ERP 产品分类属性绑定.xls", "数据", ErpProductCategoryPropertiesCategoryMapRespVO.class,
                BeanUtils.toBean(list, ErpProductCategoryPropertiesCategoryMapRespVO.class));
    }

}