package cn.iocoder.yudao.module.report.controller.admin.goview.component;

import cn.iocoder.yudao.framework.common.pojo.CommonResult;
import cn.iocoder.yudao.module.report.controller.admin.goview.component.vo.GoViewComponentRespVO;
import cn.iocoder.yudao.module.report.controller.admin.goview.component.vo.GoViewComponentSaveReqVO;
import cn.iocoder.yudao.module.report.convert.goview.component.GoViewComponentConvert;
import cn.iocoder.yudao.module.report.dal.dataobject.goview.component.GoViewComponentDO;
import cn.iocoder.yudao.module.report.service.goview.component.GoViewComponentService;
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

@Tag(name = "管理后台 - GoView 自定义组件")
@RestController
@RequestMapping("/report/go-view/component")
@Validated
public class GoViewComponentController {

    @Resource
    private GoViewComponentService goViewComponentService;

    @PostMapping("/create")
    @Operation(summary = "创建自定义组件")
    @PreAuthorize("@ss.hasPermission('report:go-view-component:create')")
    public CommonResult<Long> createComponent(@Valid @RequestBody GoViewComponentSaveReqVO reqVO) {
        return success(goViewComponentService.createComponent(reqVO));
    }

    @PutMapping("/update")
    @Operation(summary = "更新自定义组件")
    @PreAuthorize("@ss.hasPermission('report:go-view-component:update')")
    public CommonResult<Boolean> updateComponent(@Valid @RequestBody GoViewComponentSaveReqVO reqVO) {
        goViewComponentService.updateComponent(reqVO);
        return success(true);
    }

    @DeleteMapping("/delete")
    @Operation(summary = "删除自定义组件")
    @Parameter(name = "id", description = "编号", required = true, example = "1024")
    @PreAuthorize("@ss.hasPermission('report:go-view-component:delete')")
    public CommonResult<Boolean> deleteComponent(@RequestParam("id") Long id) {
        goViewComponentService.deleteComponent(id);
        return success(true);
    }

    @GetMapping("/get")
    @Operation(summary = "获得自定义组件")
    @Parameter(name = "id", description = "编号", required = true, example = "1024")
    @PreAuthorize("@ss.hasPermission('report:go-view-component:query')")
    public CommonResult<GoViewComponentRespVO> getComponent(@RequestParam("id") Long id) {
        GoViewComponentDO component = goViewComponentService.getComponent(id);
        return success(GoViewComponentConvert.INSTANCE.convert(component));
    }

    @GetMapping("/list")
    @Operation(summary = "获得自定义组件列表")
    @PreAuthorize("@ss.hasPermission('report:go-view-component:query')")
    public CommonResult<List<GoViewComponentRespVO>> getComponentList(
            @RequestParam(value = "workspaceId", required = false) Long workspaceId) {
        return success(GoViewComponentConvert.INSTANCE.convertList(goViewComponentService.getComponentList(workspaceId)));
    }
}
