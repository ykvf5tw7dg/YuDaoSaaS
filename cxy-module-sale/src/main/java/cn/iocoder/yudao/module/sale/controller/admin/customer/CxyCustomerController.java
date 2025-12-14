package cn.iocoder.yudao.module.sale.controller.admin.customer;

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

import cn.iocoder.yudao.module.sale.controller.admin.customer.vo.*;
import cn.iocoder.yudao.module.sale.dal.dataobject.customer.CxyCustomerDO;
import cn.iocoder.yudao.module.sale.service.customer.CxyCustomerService;

@Tag(name = "管理后台 - 创新院集团客户")
@RestController
@RequestMapping("/cxy/customer")
@Validated
public class CxyCustomerController {

    @Resource
    private CxyCustomerService cxyCustomerService;

    @PostMapping("/create")
    @Operation(summary = "创建集团客户")
    @PreAuthorize("@ss.hasPermission('cxy:customer:create')")
    public CommonResult<Long> createCustomer(@Valid @RequestBody CxyCustomerReqVO createReqVO) {
        return success(cxyCustomerService.createCustomer(createReqVO));
    }

    @PutMapping("/update")
    @Operation(summary = "更新集团客户")
    @PreAuthorize("@ss.hasPermission('cxy:customer:update')")
    public CommonResult<Boolean> updateCustomer(@Valid @RequestBody CxyCustomerReqVO updateReqVO) {
        cxyCustomerService.updateCustomer(updateReqVO);
        return success(true);
    }

    @DeleteMapping("/delete")
    @Operation(summary = "删除集团客户")
    @Parameter(name = "id", description = "编号", required = true)
    @PreAuthorize("@ss.hasPermission('cxy:customer:delete')")
    public CommonResult<Boolean> deleteCustomer(@RequestParam("id") Long id) {
        cxyCustomerService.deleteCustomer(id);
        return success(true);
    }

    @DeleteMapping("/delete-list")
    @Parameter(name = "ids", description = "编号", required = true)
    @Operation(summary = "批量删除集团客户")
                @PreAuthorize("@ss.hasPermission('cxy:customer:delete')")
    public CommonResult<Boolean> deleteCustomerList(@RequestParam("ids") List<Long> ids) {
        cxyCustomerService.deleteCustomerListByIds(ids);
        return success(true);
    }

    @GetMapping("/get")
    @Operation(summary = "获得集团客户")
    @Parameter(name = "id", description = "编号", required = true, example = "1024")
    @PreAuthorize("@ss.hasPermission('cxy:customer:query')")
    public CommonResult<CxyCustomerRespVO> getCustomer(@RequestParam("id") Long id) {
        CxyCustomerDO order = cxyCustomerService.getCustomer(id);
        return success(BeanUtils.toBean(order, CxyCustomerRespVO.class));
    }

    @GetMapping("/page")
    @Operation(summary = "获得集团客户分页")
    @PreAuthorize("@ss.hasPermission('cxy:customer:query')")
    public CommonResult<PageResult<CxyCustomerRespVO>> getCustomerPage(@Valid CxyCustomerPageReqVO pageReqVO) {
        PageResult<CxyCustomerDO> pageResult = cxyCustomerService.getCustomerPage(pageReqVO);
        return success(BeanUtils.toBean(pageResult, CxyCustomerRespVO.class));
    }

    @GetMapping("/export-excel")
    @Operation(summary = "导出集团客户 Excel")
    @PreAuthorize("@ss.hasPermission('cxy:customer:export')")
    @ApiAccessLog(operateType = EXPORT)
    public void exportCustomerExcel(@Valid CxyCustomerPageReqVO pageReqVO,
              HttpServletResponse response) throws IOException {
        pageReqVO.setPageSize(PageParam.PAGE_SIZE_NONE);
        List<CxyCustomerDO> list = cxyCustomerService.getCustomerPage(pageReqVO).getList();
        // 导出 Excel
        ExcelUtils.write(response, "集团客户.xls", "数据", CxyCustomerRespVO.class,
                        BeanUtils.toBean(list, CxyCustomerRespVO.class));
    }

    @GetMapping("/get-import-template")
    @Operation(summary = "获得导入集团模板")
    public void importTemplate(HttpServletResponse response) throws IOException {
        // 手动创建导出 demo
        List<CxyCustomerImportExcelVO> list = Arrays.asList(
                CxyCustomerImportExcelVO.builder().name("xx").id(1L).tier(0).build()
        );
        // 输出
        ExcelUtils.write(response, "集团导入模板.xls", "集团列表", CxyCustomerImportExcelVO.class, list);
    }

    @PostMapping("/import")
    @Operation(summary = "导入客户")
    @PreAuthorize("@ss.hasPermission('cxy:customer:import')")
    public CommonResult<CxyCustomerImportRespVO> importExcel(@Valid CxyCustomerImportReqVO importReqVO)
            throws Exception {
        List<CxyCustomerImportExcelVO> list = ExcelUtils.read(importReqVO.getFile(), CxyCustomerImportExcelVO.class);
        return success(cxyCustomerService.importCustomerList(list, importReqVO));
    }


}
