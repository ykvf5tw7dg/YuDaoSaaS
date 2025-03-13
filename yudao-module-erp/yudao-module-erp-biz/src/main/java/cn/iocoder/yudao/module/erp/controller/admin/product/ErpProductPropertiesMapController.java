package cn.iocoder.yudao.module.erp.controller.admin.product;

import cn.iocoder.yudao.module.erp.controller.admin.product.vo.propertiesmap.ErpProductPropertiesMapPageReqVO;
import cn.iocoder.yudao.module.erp.controller.admin.product.vo.propertiesmap.ErpProductPropertiesMapRespVO;
import cn.iocoder.yudao.module.erp.controller.admin.product.vo.propertiesmap.ErpProductPropertiesMapSaveReqVO;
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

import cn.iocoder.yudao.module.erp.dal.dataobject.product.ErpProductPropertiesMapDO;
import cn.iocoder.yudao.module.erp.service.productpropertiesmap.ErpProductPropertiesMapService;

@Tag(name = "管理后台 - ERP 产品属性映射")
@RestController
@RequestMapping("/erp/product-properties-map")
@Validated
public class ErpProductPropertiesMapController {

    @Resource
    private ErpProductPropertiesMapService productPropertiesMapService;

    @PostMapping("/create")
    @Operation(summary = "创建ERP 产品属性映射")
    @PreAuthorize("@ss.hasPermission('erp:product-properties-map:create')")
    public CommonResult<Long> createProductPropertiesMap(@Valid @RequestBody ErpProductPropertiesMapSaveReqVO createReqVO) {
        return success(productPropertiesMapService.createProductPropertiesMap(createReqVO));
    }

    @PutMapping("/update")
    @Operation(summary = "更新ERP 产品属性映射")
    @PreAuthorize("@ss.hasPermission('erp:product-properties-map:update')")
    public CommonResult<Boolean> updateProductPropertiesMap(@Valid @RequestBody ErpProductPropertiesMapSaveReqVO updateReqVO) {
        productPropertiesMapService.updateProductPropertiesMap(updateReqVO);
        return success(true);
    }

    @DeleteMapping("/delete")
    @Operation(summary = "删除ERP 产品属性映射")
    @Parameter(name = "id", description = "编号", required = true)
    @PreAuthorize("@ss.hasPermission('erp:product-properties-map:delete')")
    public CommonResult<Boolean> deleteProductPropertiesMap(@RequestParam("id") Long id) {
        productPropertiesMapService.deleteProductPropertiesMap(id);
        return success(true);
    }

    @GetMapping("/get")
    @Operation(summary = "获得ERP 产品属性映射")
    @Parameter(name = "id", description = "编号", required = true, example = "1024")
    @PreAuthorize("@ss.hasPermission('erp:product-properties-map:query')")
    public CommonResult<ErpProductPropertiesMapRespVO> getProductPropertiesMap(@RequestParam("id") Long id) {
        ErpProductPropertiesMapDO productPropertiesMap = productPropertiesMapService.getProductPropertiesMap(id);
        return success(BeanUtils.toBean(productPropertiesMap, ErpProductPropertiesMapRespVO.class));
    }

    @GetMapping("/page")
    @Operation(summary = "获得ERP 产品属性映射分页")
    @PreAuthorize("@ss.hasPermission('erp:product-properties-map:query')")
    public CommonResult<PageResult<ErpProductPropertiesMapRespVO>> getProductPropertiesMapPage(@Valid ErpProductPropertiesMapPageReqVO pageReqVO) {
        PageResult<ErpProductPropertiesMapDO> pageResult = productPropertiesMapService.getProductPropertiesMapPage(pageReqVO);
        List<ErpProductPropertiesMapDO> pageResultList = pageResult.getList();
        List<ErpProductPropertiesMapRespVO> erpProductPropertiesMapRespVOS = productPropertiesMapService.buildProductPropertiesMapVOList(pageResultList);
        PageResult<ErpProductPropertiesMapRespVO> pageResultVO = new PageResult<>(erpProductPropertiesMapRespVOS, pageResult.getTotal());
        return success(pageResultVO);
    }

    @GetMapping("/export-excel")
    @Operation(summary = "导出ERP 产品属性映射 Excel")
    @PreAuthorize("@ss.hasPermission('erp:product-properties-map:export')")
    @ApiAccessLog(operateType = EXPORT)
    public void exportProductPropertiesMapExcel(@Valid ErpProductPropertiesMapPageReqVO pageReqVO,
              HttpServletResponse response) throws IOException {
        pageReqVO.setPageSize(PageParam.PAGE_SIZE_NONE);
        List<ErpProductPropertiesMapDO> list = productPropertiesMapService.getProductPropertiesMapPage(pageReqVO).getList();
        // 导出 Excel
        ExcelUtils.write(response, "ERP 产品属性映射.xls", "数据", ErpProductPropertiesMapRespVO.class,
                        BeanUtils.toBean(list, ErpProductPropertiesMapRespVO.class));
    }

}