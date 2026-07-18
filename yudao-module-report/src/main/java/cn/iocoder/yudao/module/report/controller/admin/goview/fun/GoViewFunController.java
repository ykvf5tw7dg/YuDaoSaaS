package cn.iocoder.yudao.module.report.controller.admin.goview.fun;

import cn.iocoder.yudao.framework.common.pojo.CommonResult;
import cn.iocoder.yudao.module.report.controller.admin.goview.fun.vo.GoViewFunRespVO;
import cn.iocoder.yudao.module.report.controller.admin.goview.fun.vo.GoViewFunSaveReqVO;
import cn.iocoder.yudao.module.report.convert.goview.fun.GoViewFunConvert;
import cn.iocoder.yudao.module.report.dal.dataobject.goview.fun.GoViewFunDO;
import cn.iocoder.yudao.module.report.service.goview.fun.GoViewFunService;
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

@Tag(name = "管理后台 - GoView 函数库")
@RestController
@RequestMapping("/report/go-view/fun")
@Validated
public class GoViewFunController {

    @Resource
    private GoViewFunService goViewFunService;

    @PostMapping("/create")
    @Operation(summary = "创建函数")
    @PreAuthorize("@ss.hasPermission('report:go-view-fun:create')")
    public CommonResult<Long> createFun(@Valid @RequestBody GoViewFunSaveReqVO reqVO) {
        return success(goViewFunService.createFun(reqVO));
    }

    @PutMapping("/update")
    @Operation(summary = "更新函数")
    @PreAuthorize("@ss.hasPermission('report:go-view-fun:update')")
    public CommonResult<Boolean> updateFun(@Valid @RequestBody GoViewFunSaveReqVO reqVO) {
        goViewFunService.updateFun(reqVO);
        return success(true);
    }

    @DeleteMapping("/delete")
    @Operation(summary = "删除函数")
    @Parameter(name = "id", description = "编号", required = true, example = "1024")
    @PreAuthorize("@ss.hasPermission('report:go-view-fun:delete')")
    public CommonResult<Boolean> deleteFun(@RequestParam("id") Long id) {
        goViewFunService.deleteFun(id);
        return success(true);
    }

    @GetMapping("/get")
    @Operation(summary = "获得函数")
    @Parameter(name = "id", description = "编号", required = true, example = "1024")
    @PreAuthorize("@ss.hasPermission('report:go-view-fun:query')")
    public CommonResult<GoViewFunRespVO> getFun(@RequestParam("id") Long id) {
        GoViewFunDO fun = goViewFunService.getFun(id);
        return success(GoViewFunConvert.INSTANCE.convert(fun));
    }

    @GetMapping("/list")
    @Operation(summary = "获得函数列表")
    @PreAuthorize("@ss.hasPermission('report:go-view-fun:query')")
    public CommonResult<List<GoViewFunRespVO>> getFunList(
            @RequestParam(value = "workspaceId", required = false) Long workspaceId) {
        return success(GoViewFunConvert.INSTANCE.convertList(goViewFunService.getFunList(workspaceId)));
    }
}
