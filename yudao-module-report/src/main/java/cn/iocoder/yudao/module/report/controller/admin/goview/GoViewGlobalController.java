package cn.iocoder.yudao.module.report.controller.admin.goview;

import cn.iocoder.yudao.framework.common.pojo.CommonResult;
import cn.iocoder.yudao.module.report.controller.admin.goview.vo.global.GoViewGlobalRespVO;
import cn.iocoder.yudao.module.report.controller.admin.goview.vo.global.GoViewGlobalSaveReqVO;
import cn.iocoder.yudao.module.report.convert.goview.GoViewGlobalConvert;
import cn.iocoder.yudao.module.report.dal.dataobject.goview.GoViewGlobalDO;
import cn.iocoder.yudao.module.report.service.goview.GoViewGlobalService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import jakarta.annotation.Resource;
import jakarta.validation.Valid;
import java.util.List;

import static cn.iocoder.yudao.framework.common.pojo.CommonResult.success;

@Tag(name = "管理后台 - GoView 全局变量")
@RestController
@RequestMapping("/report/go-view/global")
@Validated
public class GoViewGlobalController {

    @Resource
    private GoViewGlobalService globalService;

    @PostMapping("/create")
    @Operation(summary = "创建全局变量")
    @PreAuthorize("@ss.hasPermission('report:go-view-global:create')")
    public CommonResult<Long> createGlobal(@Valid @RequestBody GoViewGlobalSaveReqVO reqVO) {
        return success(globalService.createGlobal(reqVO));
    }

    @PutMapping("/update")
    @Operation(summary = "更新全局变量")
    @PreAuthorize("@ss.hasPermission('report:go-view-global:update')")
    public CommonResult<Boolean> updateGlobal(@Valid @RequestBody GoViewGlobalSaveReqVO reqVO) {
        globalService.updateGlobal(reqVO);
        return success(true);
    }

    @DeleteMapping("/delete")
    @Operation(summary = "删除全局变量")
    @Parameter(name = "id", description = "编号", required = true, example = "1024")
    @PreAuthorize("@ss.hasPermission('report:go-view-global:delete')")
    public CommonResult<Boolean> deleteGlobal(@RequestParam("id") Long id) {
        globalService.deleteGlobal(id);
        return success(true);
    }

    @GetMapping("/get")
    @Operation(summary = "获得全局变量")
    @Parameter(name = "id", description = "编号", required = true, example = "1024")
    @PreAuthorize("@ss.hasPermission('report:go-view-global:query')")
    public CommonResult<GoViewGlobalRespVO> getGlobal(@RequestParam("id") Long id) {
        GoViewGlobalDO global = globalService.getGlobal(id);
        return success(GoViewGlobalConvert.INSTANCE.convert(global));
    }

    @GetMapping("/list")
    @Operation(summary = "获得全局变量列表")
    @PreAuthorize("@ss.hasPermission('report:go-view-global:query')")
    public CommonResult<List<GoViewGlobalRespVO>> getGlobalList() {
        return success(GoViewGlobalConvert.INSTANCE.convertList(globalService.getGlobalList()));
    }
}
