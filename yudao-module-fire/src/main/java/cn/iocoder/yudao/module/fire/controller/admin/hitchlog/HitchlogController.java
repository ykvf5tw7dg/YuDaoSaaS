package cn.iocoder.yudao.module.fire.controller.admin.hitchlog;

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

import cn.iocoder.yudao.module.fire.controller.admin.hitchlog.vo.*;
import cn.iocoder.yudao.module.fire.dal.dataobject.hitchlog.HitchlogDO;
import cn.iocoder.yudao.module.fire.service.hitchlog.HitchlogService;

@Tag(name = "管理后台 - 主机点位故障日志")
@RestController
@RequestMapping("/fire/hitchlog")
@Validated
public class HitchlogController {

    @Resource
    private HitchlogService hitchlogService;

    @PostMapping("/create")
    @Operation(summary = "创建主机点位故障日志")
    @PreAuthorize("@ss.hasPermission('fire:hitchlog:create')")
    public CommonResult<Long> createHitchlog(@Valid @RequestBody HitchlogSaveReqVO createReqVO) {
        return success(hitchlogService.createHitchlog(createReqVO));
    }

    @PutMapping("/update")
    @Operation(summary = "更新主机点位故障日志")
    @PreAuthorize("@ss.hasPermission('fire:hitchlog:update')")
    public CommonResult<Boolean> updateHitchlog(@Valid @RequestBody HitchlogSaveReqVO updateReqVO) {
        hitchlogService.updateHitchlog(updateReqVO);
        return success(true);
    }

    @DeleteMapping("/delete")
    @Operation(summary = "删除主机点位故障日志")
    @Parameter(name = "id", description = "编号", required = true)
    @PreAuthorize("@ss.hasPermission('fire:hitchlog:delete')")
    public CommonResult<Boolean> deleteHitchlog(@RequestParam("id") Long id) {
        hitchlogService.deleteHitchlog(id);
        return success(true);
    }

    @DeleteMapping("/delete-list")
    @Parameter(name = "ids", description = "编号", required = true)
    @Operation(summary = "批量删除主机点位故障日志")
    @PreAuthorize("@ss.hasPermission('fire:hitchlog:delete')")
    public CommonResult<Boolean> deleteHitchlogList(@RequestParam("ids") List<Long> ids) {
        hitchlogService.deleteHitchlogListByIds(ids);
        return success(true);
    }

    @GetMapping("/get")
    @Operation(summary = "获得主机点位故障日志")
    @Parameter(name = "id", description = "编号", required = true, example = "1024")
    @PreAuthorize("@ss.hasPermission('fire:hitchlog:query')")
    public CommonResult<HitchlogRespVO> getHitchlog(@RequestParam("id") Long id) {
        HitchlogDO hitchlog = hitchlogService.getHitchlog(id);
        return success(BeanUtils.toBean(hitchlog, HitchlogRespVO.class));
    }

    @GetMapping("/page")
    @Operation(summary = "获得主机点位故障日志分页")
    @PreAuthorize("@ss.hasPermission('fire:hitchlog:query')")
    public CommonResult<PageResult<HitchlogRespVO>> getHitchlogPage(@Valid HitchlogPageReqVO pageReqVO) {
        PageResult<HitchlogDO> pageResult = hitchlogService.getHitchlogPage(pageReqVO);
        return success(BeanUtils.toBean(pageResult, HitchlogRespVO.class));
    }

    @GetMapping("/export-excel")
    @Operation(summary = "导出主机点位故障日志 Excel")
    @PreAuthorize("@ss.hasPermission('fire:hitchlog:export')")
    @ApiAccessLog(operateType = EXPORT)
    public void exportHitchlogExcel(@Valid HitchlogPageReqVO pageReqVO,
              HttpServletResponse response) throws IOException {
        pageReqVO.setPageSize(PageParam.PAGE_SIZE_NONE);
        List<HitchlogDO> list = hitchlogService.getHitchlogPage(pageReqVO).getList();
        ExcelUtils.write(response, "主机点位故障日志.xls", "数据", HitchlogRespVO.class,
                        BeanUtils.toBean(list, HitchlogRespVO.class));
    }

}
