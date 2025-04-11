package cn.iocoder.yudao.module.erp.controller.admin.bd.bdorderprequotecommunicate;

import cn.iocoder.yudao.module.erp.controller.admin.bd.bdorderprequotecommunicate.vo.ErpBdOrderPreQuoteCommunicatePageReqVO;
import cn.iocoder.yudao.module.erp.controller.admin.bd.bdorderprequotecommunicate.vo.ErpBdOrderPreQuoteCommunicateRespVO;
import cn.iocoder.yudao.module.erp.controller.admin.bd.bdorderprequotecommunicate.vo.ErpBdOrderPreQuoteCommunicateSaveReqVO;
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

import cn.iocoder.yudao.module.erp.dal.dataobject.bd.bdorderprequotecommunicate.ErpBdOrderPreQuoteCommunicateDO;
import cn.iocoder.yudao.module.erp.service.bd.bdorderprequotecommunicate.ErpBdOrderPreQuoteCommunicateService;

@Tag(name = "管理后台 - erp商务预报价沟通")
@RestController
@RequestMapping("/erp/bd-order-pre-quote-communicate")
@Validated
public class ErpBdOrderPreQuoteCommunicateController {

    @Resource
    private ErpBdOrderPreQuoteCommunicateService bdOrderPreQuoteCommunicateService;

    @PostMapping("/create")
    @Operation(summary = "创建erp商务预报价沟通")
    @PreAuthorize("@ss.hasPermission('erp:bd-order-pre-quote-communicate:create')")
    public CommonResult<String> createBdOrderPreQuoteCommunicate(@Valid @RequestBody ErpBdOrderPreQuoteCommunicateSaveReqVO createReqVO) {
        return success(bdOrderPreQuoteCommunicateService.createBdOrderPreQuoteCommunicate(createReqVO));
    }

    @PutMapping("/update")
    @Operation(summary = "更新erp商务预报价沟通")
    @PreAuthorize("@ss.hasPermission('erp:bd-order-pre-quote-communicate:update')")
    public CommonResult<Boolean> updateBdOrderPreQuoteCommunicate(@Valid @RequestBody ErpBdOrderPreQuoteCommunicateSaveReqVO updateReqVO) {
        bdOrderPreQuoteCommunicateService.updateBdOrderPreQuoteCommunicate(updateReqVO);
        return success(true);
    }

    @DeleteMapping("/delete")
    @Operation(summary = "删除erp商务预报价沟通")
    @Parameter(name = "id", description = "编号", required = true)
    @PreAuthorize("@ss.hasPermission('erp:bd-order-pre-quote-communicate:delete')")
    public CommonResult<Boolean> deleteBdOrderPreQuoteCommunicate(@RequestParam("id") String id) {
        bdOrderPreQuoteCommunicateService.deleteBdOrderPreQuoteCommunicate(id);
        return success(true);
    }

    @GetMapping("/get")
    @Operation(summary = "获得erp商务预报价沟通")
    @Parameter(name = "id", description = "编号", required = true, example = "1024")
    @PreAuthorize("@ss.hasPermission('erp:bd-order-pre-quote-communicate:query')")
    public CommonResult<ErpBdOrderPreQuoteCommunicateRespVO> getBdOrderPreQuoteCommunicate(@RequestParam("id") String id) {
        ErpBdOrderPreQuoteCommunicateDO bdOrderPreQuoteCommunicate = bdOrderPreQuoteCommunicateService.getBdOrderPreQuoteCommunicate(id);
        return success(BeanUtils.toBean(bdOrderPreQuoteCommunicate, ErpBdOrderPreQuoteCommunicateRespVO.class));
    }

    @GetMapping("/page")
    @Operation(summary = "获得erp商务预报价沟通分页")
    @PreAuthorize("@ss.hasPermission('erp:bd-order-pre-quote-communicate:query')")
    public CommonResult<PageResult<ErpBdOrderPreQuoteCommunicateRespVO>> getBdOrderPreQuoteCommunicatePage(@Valid ErpBdOrderPreQuoteCommunicatePageReqVO pageReqVO) {
        PageResult<ErpBdOrderPreQuoteCommunicateDO> pageResult = bdOrderPreQuoteCommunicateService.getBdOrderPreQuoteCommunicatePage(pageReqVO);
        return success(BeanUtils.toBean(pageResult, ErpBdOrderPreQuoteCommunicateRespVO.class));
    }

    @GetMapping("/export-excel")
    @Operation(summary = "导出erp商务预报价沟通 Excel")
    @PreAuthorize("@ss.hasPermission('erp:bd-order-pre-quote-communicate:export')")
    @ApiAccessLog(operateType = EXPORT)
    public void exportBdOrderPreQuoteCommunicateExcel(@Valid ErpBdOrderPreQuoteCommunicatePageReqVO pageReqVO,
              HttpServletResponse response) throws IOException {
        pageReqVO.setPageSize(PageParam.PAGE_SIZE_NONE);
        List<ErpBdOrderPreQuoteCommunicateDO> list = bdOrderPreQuoteCommunicateService.getBdOrderPreQuoteCommunicatePage(pageReqVO).getList();
        // 导出 Excel
        ExcelUtils.write(response, "erp商务预报价沟通.xls", "数据", ErpBdOrderPreQuoteCommunicateRespVO.class,
                        BeanUtils.toBean(list, ErpBdOrderPreQuoteCommunicateRespVO.class));
    }

}