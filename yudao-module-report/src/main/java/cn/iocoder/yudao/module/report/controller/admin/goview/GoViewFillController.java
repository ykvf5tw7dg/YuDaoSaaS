package cn.iocoder.yudao.module.report.controller.admin.goview;

import cn.iocoder.yudao.framework.common.pojo.CommonResult;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.module.report.controller.admin.goview.vo.fill.*;
import cn.iocoder.yudao.module.report.convert.goview.GoViewFillConvert;
import cn.iocoder.yudao.module.report.dal.dataobject.goview.GoViewFillDO;
import cn.iocoder.yudao.module.report.dal.dataobject.goview.GoViewFillDataDO;
import cn.iocoder.yudao.module.report.service.goview.GoViewFillService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.annotation.Resource;
import jakarta.validation.Valid;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;

import static cn.iocoder.yudao.framework.common.pojo.CommonResult.success;

@Tag(name = "管理后台 - GoView 数据填报")
@RestController
@RequestMapping("/report/go-view/fill")
@Validated
public class GoViewFillController {

    @Resource
    private GoViewFillService fillService;

    @PostMapping("/create")
    @Operation(summary = "创建数据填报")
    @PreAuthorize("@ss.hasPermission('report:go-view-fill:create')")
    public CommonResult<Long> createFill(@Valid @RequestBody GoViewFillSaveReqVO reqVO) {
        return success(fillService.createFill(reqVO));
    }

    @PutMapping("/update")
    @Operation(summary = "更新数据填报")
    @PreAuthorize("@ss.hasPermission('report:go-view-fill:update')")
    public CommonResult<Boolean> updateFill(@Valid @RequestBody GoViewFillSaveReqVO reqVO) {
        fillService.updateFill(reqVO);
        return success(true);
    }

    @DeleteMapping("/delete")
    @Operation(summary = "删除数据填报及其数据")
    @PreAuthorize("@ss.hasPermission('report:go-view-fill:delete')")
    public CommonResult<Boolean> deleteFill(@RequestParam("id") Long id) {
        fillService.deleteFill(id);
        return success(true);
    }

    @GetMapping("/get")
    @Operation(summary = "获得数据填报")
    @PreAuthorize("@ss.hasPermission('report:go-view-fill:query')")
    public CommonResult<GoViewFillRespVO> getFill(@RequestParam("id") Long id) {
        return success(GoViewFillConvert.INSTANCE.convert(fillService.getFill(id)));
    }

    @GetMapping("/page")
    @Operation(summary = "获得数据填报分页")
    @PreAuthorize("@ss.hasPermission('report:go-view-fill:query')")
    public CommonResult<PageResult<GoViewFillRespVO>> getFillPage(@Valid GoViewFillPageReqVO reqVO) {
        return success(GoViewFillConvert.INSTANCE.convertPage(fillService.getFillPage(reqVO)));
    }

    @GetMapping("/simple-list")
    @Operation(summary = "获得启用的数据填报列表，用于编辑器选择")
    @PreAuthorize("@ss.hasPermission('report:go-view-fill:query')")
    public CommonResult<List<GoViewFillRespVO>> getSimpleList(@RequestParam(required = false) Long workspaceId) {
        return success(GoViewFillConvert.INSTANCE.convertList(fillService.getEnabledFillList(workspaceId)));
    }

    @PostMapping("/data/create")
    @Operation(summary = "提交填报数据")
    @PreAuthorize("@ss.hasPermission('report:go-view-fill-data:create')")
    public CommonResult<Long> createFillData(@Valid @RequestBody GoViewFillDataSaveReqVO reqVO) {
        return success(fillService.createFillData(reqVO));
    }

    @PutMapping("/data/update")
    @Operation(summary = "更新填报数据")
    @PreAuthorize("@ss.hasPermission('report:go-view-fill-data:update')")
    public CommonResult<Boolean> updateFillData(@Valid @RequestBody GoViewFillDataSaveReqVO reqVO) {
        fillService.updateFillData(reqVO);
        return success(true);
    }

    @DeleteMapping("/data/delete")
    @Operation(summary = "删除填报数据")
    @PreAuthorize("@ss.hasPermission('report:go-view-fill-data:delete')")
    public CommonResult<Boolean> deleteFillData(@RequestParam("id") Long id) {
        fillService.deleteFillData(id);
        return success(true);
    }

    @GetMapping("/data/get")
    @Operation(summary = "获得填报数据")
    @Parameter(name = "id", required = true)
    @PreAuthorize("@ss.hasPermission('report:go-view-fill-data:query')")
    public CommonResult<GoViewFillDataRespVO> getFillData(@RequestParam("id") Long id) {
        return success(GoViewFillConvert.INSTANCE.convert(fillService.getFillData(id)));
    }

    @GetMapping("/data/page")
    @Operation(summary = "获得填报数据分页")
    @PreAuthorize("@ss.hasPermission('report:go-view-fill-data:query')")
    public CommonResult<PageResult<GoViewFillDataRespVO>> getFillDataPage(@Valid GoViewFillDataPageReqVO reqVO) {
        PageResult<GoViewFillDataDO> page = fillService.getFillDataPage(reqVO);
        return success(GoViewFillConvert.INSTANCE.convertDataPage(page));
    }
}
