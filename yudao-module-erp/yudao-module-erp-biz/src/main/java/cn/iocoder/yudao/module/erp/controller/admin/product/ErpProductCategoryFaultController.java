package cn.iocoder.yudao.module.erp.controller.admin.product;

import cn.iocoder.yudao.module.erp.controller.admin.product.vo.ErpProductCategoryFaultPageReqVO;
import cn.iocoder.yudao.module.erp.controller.admin.product.vo.ErpProductCategoryFaultRespVO;
import cn.iocoder.yudao.module.erp.controller.admin.product.vo.ErpProductCategoryFaultSaveReqVO;
import cn.iocoder.yudao.module.erp.dal.dataobject.product.ErpProductCategoryFaultDO;
import cn.iocoder.yudao.module.erp.service.product.ErpProductCategoryFaultService;
import org.springframework.web.bind.annotation.*;
import jakarta.annotation.Resource;
import org.springframework.validation.annotation.Validated;
import org.springframework.security.access.prepost.PreAuthorize;
import io.swagger.v3.oas.annotations.tags.Tag;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.Operation;

import jakarta.validation.constraints.*;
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


@Tag(name = "管理后台 - ERP 产品分类故障")
@RestController
@RequestMapping("/erp/product-category-fault")
@Validated
public class ErpProductCategoryFaultController {

    @Resource
    private ErpProductCategoryFaultService productCategoryFaultService;

    @PostMapping("/create")
    @Operation(summary = "创建ERP 产品分类故障")
    @PreAuthorize("@ss.hasPermission('erp:product-category-fault:create')")
    public CommonResult<Long> createProductCategoryFault(@Valid @RequestBody ErpProductCategoryFaultSaveReqVO createReqVO) {
        return success(productCategoryFaultService.createProductCategoryFault(createReqVO));
    }

    @PutMapping("/update")
    @Operation(summary = "更新ERP 产品分类故障")
    @PreAuthorize("@ss.hasPermission('erp:product-category-fault:update')")
    public CommonResult<Boolean> updateProductCategoryFault(@Valid @RequestBody ErpProductCategoryFaultSaveReqVO updateReqVO) {
        productCategoryFaultService.updateProductCategoryFault(updateReqVO);
        return success(true);
    }

    @DeleteMapping("/delete")
    @Operation(summary = "删除ERP 产品分类故障")
    @Parameter(name = "id", description = "编号", required = true)
    @PreAuthorize("@ss.hasPermission('erp:product-category-fault:delete')")
    public CommonResult<Boolean> deleteProductCategoryFault(@RequestParam("id") Long id) {
        productCategoryFaultService.deleteProductCategoryFault(id);
        return success(true);
    }

    @GetMapping("/get")
    @Operation(summary = "获得ERP 产品分类故障")
    @Parameter(name = "id", description = "编号", required = true, example = "1024")
    @PreAuthorize("@ss.hasPermission('erp:product-category-fault:query')")
    public CommonResult<ErpProductCategoryFaultRespVO> getProductCategoryFault(@RequestParam("id") Long id) {
        ErpProductCategoryFaultDO productCategoryFault = productCategoryFaultService.getProductCategoryFault(id);
        return success(BeanUtils.toBean(productCategoryFault, ErpProductCategoryFaultRespVO.class));
    }

    @GetMapping("/page")
    @Operation(summary = "获得ERP 产品分类故障分页")
    @PreAuthorize("@ss.hasPermission('erp:product-category-fault:query')")
    public CommonResult<PageResult<ErpProductCategoryFaultRespVO>> getProductCategoryFaultPage(@Valid ErpProductCategoryFaultPageReqVO pageReqVO) {
        PageResult<ErpProductCategoryFaultDO> pageResult = productCategoryFaultService.getProductCategoryFaultPage(pageReqVO);
        return success(BeanUtils.toBean(pageResult, ErpProductCategoryFaultRespVO.class));
    }

    @GetMapping("/export-excel")
    @Operation(summary = "导出ERP 产品分类故障 Excel")
    @PreAuthorize("@ss.hasPermission('erp:product-category-fault:export')")
    @ApiAccessLog(operateType = EXPORT)
    public void exportProductCategoryFaultExcel(@Valid ErpProductCategoryFaultPageReqVO pageReqVO,
              HttpServletResponse response) throws IOException {
        pageReqVO.setPageSize(PageParam.PAGE_SIZE_NONE);
        List<ErpProductCategoryFaultDO> list = productCategoryFaultService.getProductCategoryFaultPage(pageReqVO).getList();
        // 导出 Excel
        ExcelUtils.write(response, "ERP 产品分类故障.xls", "数据", ErpProductCategoryFaultRespVO.class,
                        BeanUtils.toBean(list, ErpProductCategoryFaultRespVO.class));
    }

}