package cn.iocoder.yudao.module.fire.controller.admin.device.pointcode;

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

import cn.iocoder.yudao.module.fire.controller.admin.device.pointcode.vo.*;
import cn.iocoder.yudao.module.fire.dal.dataobject.device.pointcode.PointCodeDO;
import cn.iocoder.yudao.module.fire.service.device.pointcode.PointCodeService;

import org.springframework.web.multipart.MultipartFile;

@Tag(name = "管理后台 - 点码表")
@RestController
@RequestMapping("/fire/device/pointcode")
@Validated
public class PointCodeController {

    @Resource
    private PointCodeService pointCodeService;

    @PostMapping("/create")
    @Operation(summary = "创建点码表")
    @PreAuthorize("@ss.hasPermission('fire:pointcode:create')")
    public CommonResult<Long> createPointCode(@Valid @RequestBody PointCodeSaveReqVO createReqVO) {
        return success(pointCodeService.createPointCode(createReqVO));
    }

    @PutMapping("/update")
    @Operation(summary = "更新点码表")
    @PreAuthorize("@ss.hasPermission('fire:pointcode:update')")
    public CommonResult<Boolean> updatePointCode(@Valid @RequestBody PointCodeSaveReqVO updateReqVO) {
        pointCodeService.updatePointCode(updateReqVO);
        return success(true);
    }

    @DeleteMapping("/delete")
    @Operation(summary = "删除点码表")
    @Parameter(name = "id", description = "编号", required = true)
    @PreAuthorize("@ss.hasPermission('fire:pointcode:delete')")
    public CommonResult<Boolean> deletePointCode(@RequestParam("id") Long id) {
        pointCodeService.deletePointCode(id);
        return success(true);
    }

    @DeleteMapping("/delete-list")
    @Parameter(name = "ids", description = "编号", required = true)
    @Operation(summary = "批量删除点码表")
    @PreAuthorize("@ss.hasPermission('fire:pointcode:delete')")
    public CommonResult<Boolean> deletePointCodeList(@RequestParam("ids") List<Long> ids) {
        pointCodeService.deletePointCodeListByIds(ids);
        return success(true);
    }

    @GetMapping("/get")
    @Operation(summary = "获得点码表")
    @Parameter(name = "id", description = "编号", required = true, example = "1024")
    @PreAuthorize("@ss.hasPermission('fire:pointcode:query')")
    public CommonResult<PointCodeRespVO> getPointCode(@RequestParam("id") Long id) {
        PointCodeDO pointCode = pointCodeService.getPointCode(id);
        return success(BeanUtils.toBean(pointCode, PointCodeRespVO.class));
    }

    @GetMapping("/page")
    @Operation(summary = "获得点码表分页")
    @PreAuthorize("@ss.hasPermission('fire:pointcode:query')")
    public CommonResult<PageResult<PointCodeRespVO>> getPointCodePage(@Valid PointCodePageReqVO pageReqVO) {
        PageResult<PointCodeDO> pageResult = pointCodeService.getPointCodePage(pageReqVO);
        return success(BeanUtils.toBean(pageResult, PointCodeRespVO.class));
    }

    @PostMapping("/import")
    @Operation(summary = "导入点码表")
    @PreAuthorize("@ss.hasPermission('fire:pointcode:import')")
    public CommonResult<String> importExcel(@RequestParam("file") MultipartFile file,
                                            @RequestParam(value = "updateSupport", required = false, defaultValue = "false") Boolean updateSupport) throws Exception {
        List<PointCodeImportVO> list = ExcelUtils.read(file, PointCodeImportVO.class);
        return success(pointCodeService.importPointCodeList(list, updateSupport));
    }

    @GetMapping("/export-excel")
    @Operation(summary = "导出点码表 Excel")
    @PreAuthorize("@ss.hasPermission('fire:pointcode:export')")
    @ApiAccessLog(operateType = EXPORT)
    public void exportPointCodeExcel(@Valid PointCodePageReqVO pageReqVO,
              HttpServletResponse response) throws IOException {
        pageReqVO.setPageSize(PageParam.PAGE_SIZE_NONE);
        List<PointCodeDO> list = pointCodeService.getPointCodePage(pageReqVO).getList();
        // 导出 Excel
        ExcelUtils.write(response, "点码表.xls", "数据", PointCodeRespVO.class,
                        BeanUtils.toBean(list, PointCodeRespVO.class));
    }

}
