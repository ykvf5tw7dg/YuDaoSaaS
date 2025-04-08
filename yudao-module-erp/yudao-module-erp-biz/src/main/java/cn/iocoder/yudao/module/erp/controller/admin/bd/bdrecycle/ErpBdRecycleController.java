package cn.iocoder.yudao.module.erp.controller.admin.bd.bdrecycle;

import cn.iocoder.yudao.module.erp.controller.admin.bd.bdrecycle.vo.*;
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

import cn.iocoder.yudao.module.erp.dal.dataobject.bd.bdrecycle.ErpBdRecycleDO;
import cn.iocoder.yudao.module.erp.service.bd.bdrecycle.ErpBdRecycleService;

@Tag(name = "管理后台 - ERP 回收单")
@RestController
@RequestMapping("/erp/bd-recycle")
@Validated
public class ErpBdRecycleController {

    @Resource
    private ErpBdRecycleService bdRecycleService;

    @PostMapping("/create")
    @Operation(summary = "创建ERP 回收单")
    @PreAuthorize("@ss.hasPermission('erp:bd-recycle:create')")
    public CommonResult<Long> createBdRecycle(@Valid @RequestBody ErpBdRecycleSaveReqVO createReqVO) {
        return success(bdRecycleService.createBdRecycle(createReqVO));
    }

    @PutMapping("/update")
    @Operation(summary = "更新ERP 回收单")
    @PreAuthorize("@ss.hasPermission('erp:bd-recycle:update')")
    public CommonResult<Boolean> updateBdRecycle(@Valid @RequestBody ErpBdRecycleSaveReqVO updateReqVO) {
        bdRecycleService.updateBdRecycle(updateReqVO);
        return success(true);
    }

    @DeleteMapping("/delete")
    @Operation(summary = "删除ERP 回收单")
    @Parameter(name = "id", description = "编号", required = true)
    @PreAuthorize("@ss.hasPermission('erp:bd-recycle:delete')")
    public CommonResult<Boolean> deleteBdRecycle(@RequestParam("id") Long id) {
        bdRecycleService.deleteBdRecycle(id);
        return success(true);
    }

    @GetMapping("/get")
    @Operation(summary = "获得ERP 回收单")
    @Parameter(name = "id", description = "编号", required = true, example = "1024")
    @PreAuthorize("@ss.hasPermission('erp:bd-recycle:query')")
    public CommonResult<ErpBdRecycleRespVO> getBdRecycle(@RequestParam("id") Long id) {
        ErpBdRecycleDO bdRecycle = bdRecycleService.getBdRecycle(id);
        return success(BeanUtils.toBean(bdRecycle, ErpBdRecycleRespVO.class));
    }

    @GetMapping("/page")
    @Operation(summary = "获得ERP 回收单分页")
    @PreAuthorize("@ss.hasPermission('erp:bd-recycle:query')")
    public CommonResult<PageResult<ErpBdRecycleRespVO>> getBdRecyclePage(@Valid ErpBdRecyclePageReqVO pageReqVO) {
        PageResult<ErpBdRecycleDO> pageResult = bdRecycleService.getBdRecyclePage(pageReqVO);
        return success(BeanUtils.toBean(pageResult, ErpBdRecycleRespVO.class));
    }

    @GetMapping("/export-excel")
    @Operation(summary = "导出ERP 回收单 Excel")
    @PreAuthorize("@ss.hasPermission('erp:bd-recycle:export')")
    @ApiAccessLog(operateType = EXPORT)
    public void exportBdRecycleExcel(@Valid ErpBdRecyclePageReqVO pageReqVO,
              HttpServletResponse response) throws IOException {
        pageReqVO.setPageSize(PageParam.PAGE_SIZE_NONE);
        List<ErpBdRecycleDO> list = bdRecycleService.getBdRecyclePage(pageReqVO).getList();
        // 导出 Excel
        ExcelUtils.write(response, "ERP 回收单.xls", "数据", ErpBdRecycleRespVO.class,
                        BeanUtils.toBean(list, ErpBdRecycleRespVO.class));
    }

    @PutMapping("/update-fp")
    @Operation(summary = "更新ERP 分配回收人")
    @PreAuthorize("@ss.hasPermission('erp:bd-recycle:update')")
    public CommonResult<Boolean> updateBdRecycleFp(@Valid @RequestBody ErpBdRecycleFpSaveReqVo updateReqVO) {
        bdRecycleService.updateBdRecycleFp(updateReqVO);
        return success(true);
    }
    @PutMapping("/update-weight")
    @Operation(summary = "更新ERP 回收单 重量")
    @PreAuthorize("@ss.hasPermission('erp:bd-recycle:update')")
    public CommonResult<Boolean> updateBdRecycleWeight(@Valid @RequestBody ErpBdRecycleWeightSaveReqVo updateReqVO) {
        bdRecycleService.updateBdRecycleWeight(updateReqVO);
        return success(true);
    }

    @PutMapping("/update-time")
    @Operation(summary = "更新ERP 回收单 时间")
    @PreAuthorize("@ss.hasPermission('erp:bd-recycle:update')")
    public CommonResult<Boolean> updateBdRecycleWeight(@Valid @RequestBody ErpBdRecycleTimeSaveReqVo updateReqVO) {
        bdRecycleService.updateBdRecycleTime(updateReqVO);
        return success(true);
    }


}