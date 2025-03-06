package cn.iocoder.yudao.module.erp.controller.admin.product;

import cn.iocoder.yudao.module.erp.controller.admin.product.vo.category.ErpProductCategoryPartPageReqVO;
import cn.iocoder.yudao.module.erp.controller.admin.product.vo.category.ErpProductCategoryPartRespVO;
import cn.iocoder.yudao.module.erp.controller.admin.product.vo.category.ErpProductCategoryPartSaveReqVO;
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

import cn.iocoder.yudao.module.erp.dal.dataobject.product.ErpProductCategoryPartDO;
import cn.iocoder.yudao.module.erp.service.product.ErpProductCategoryPartService;

@Tag(name = "管理后台 - ERP 产品分类部位")
@RestController
@RequestMapping("/erp/product-category-part")
@Validated
public class ErpProductCategoryPartController {

    @Resource
    private ErpProductCategoryPartService productCategoryPartService;

    @PostMapping("/create")
    @Operation(summary = "创建ERP 产品分类部位")
    @PreAuthorize("@ss.hasPermission('erp:product-category-part:create')")
    public CommonResult<Long> createProductCategoryPart(@Valid @RequestBody ErpProductCategoryPartSaveReqVO createReqVO) {
        return success(productCategoryPartService.createProductCategoryPart(createReqVO));
    }

    @PutMapping("/update")
    @Operation(summary = "更新ERP 产品分类部位")
    @PreAuthorize("@ss.hasPermission('erp:product-category-part:update')")
    public CommonResult<Boolean> updateProductCategoryPart(@Valid @RequestBody ErpProductCategoryPartSaveReqVO updateReqVO) {
        productCategoryPartService.updateProductCategoryPart(updateReqVO);
        return success(true);
    }

    @DeleteMapping("/delete")
    @Operation(summary = "删除ERP 产品分类部位")
    @Parameter(name = "id", description = "编号", required = true)
    @PreAuthorize("@ss.hasPermission('erp:product-category-part:delete')")
    public CommonResult<Boolean> deleteProductCategoryPart(@RequestParam("id") Long id) {
        productCategoryPartService.deleteProductCategoryPart(id);
        return success(true);
    }

    @GetMapping("/get")
    @Operation(summary = "获得ERP 产品分类部位")
    @Parameter(name = "id", description = "编号", required = true, example = "1024")
    @PreAuthorize("@ss.hasPermission('erp:product-category-part:query')")
    public CommonResult<ErpProductCategoryPartRespVO> getProductCategoryPart(@RequestParam("id") Long id) {
        ErpProductCategoryPartDO productCategoryPart = productCategoryPartService.getProductCategoryPart(id);
        return success(BeanUtils.toBean(productCategoryPart, ErpProductCategoryPartRespVO.class));
    }

    @GetMapping("/page")
    @Operation(summary = "获得ERP 产品分类部位分页")
    @PreAuthorize("@ss.hasPermission('erp:product-category-part:query')")
    public CommonResult<PageResult<ErpProductCategoryPartRespVO>> getProductCategoryPartPage(@Valid ErpProductCategoryPartPageReqVO pageReqVO) {
        PageResult<ErpProductCategoryPartDO> pageResult = productCategoryPartService.getProductCategoryPartPage(pageReqVO);
        return success(BeanUtils.toBean(pageResult, ErpProductCategoryPartRespVO.class));
    }

    @GetMapping("/export-excel")
    @Operation(summary = "导出ERP 产品分类部位 Excel")
    @PreAuthorize("@ss.hasPermission('erp:product-category-part:export')")
    @ApiAccessLog(operateType = EXPORT)
    public void exportProductCategoryPartExcel(@Valid ErpProductCategoryPartPageReqVO pageReqVO,
              HttpServletResponse response) throws IOException {
        pageReqVO.setPageSize(PageParam.PAGE_SIZE_NONE);
        List<ErpProductCategoryPartDO> list = productCategoryPartService.getProductCategoryPartPage(pageReqVO).getList();
        // 导出 Excel
        ExcelUtils.write(response, "ERP 产品分类部位.xls", "数据", ErpProductCategoryPartRespVO.class,
                        BeanUtils.toBean(list, ErpProductCategoryPartRespVO.class));
    }

}