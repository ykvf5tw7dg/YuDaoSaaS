package cn.iocoder.yudao.module.report.controller.admin.goview.nav;

import cn.iocoder.yudao.framework.common.pojo.CommonResult;
import cn.iocoder.yudao.module.report.controller.admin.goview.nav.vo.GoViewNavRespVO;
import cn.iocoder.yudao.module.report.controller.admin.goview.nav.vo.GoViewNavSaveReqVO;
import cn.iocoder.yudao.module.report.convert.goview.nav.GoViewNavConvert;
import cn.iocoder.yudao.module.report.dal.dataobject.goview.nav.GoViewNavDO;
import cn.iocoder.yudao.module.report.service.goview.nav.GoViewNavService;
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

@Tag(name = "管理后台 - GoView 导航")
@RestController
@RequestMapping("/report/go-view/nav")
@Validated
public class GoViewNavController {

    @Resource
    private GoViewNavService goViewNavService;

    @PostMapping("/create")
    @Operation(summary = "创建导航")
    @PreAuthorize("@ss.hasPermission('report:go-view-nav:create')")
    public CommonResult<Long> createNav(@Valid @RequestBody GoViewNavSaveReqVO reqVO) {
        return success(goViewNavService.createNav(reqVO));
    }

    @PutMapping("/update")
    @Operation(summary = "更新导航")
    @PreAuthorize("@ss.hasPermission('report:go-view-nav:update')")
    public CommonResult<Boolean> updateNav(@Valid @RequestBody GoViewNavSaveReqVO reqVO) {
        goViewNavService.updateNav(reqVO);
        return success(true);
    }

    @DeleteMapping("/delete")
    @Operation(summary = "删除导航")
    @Parameter(name = "id", description = "编号", required = true, example = "1024")
    @PreAuthorize("@ss.hasPermission('report:go-view-nav:delete')")
    public CommonResult<Boolean> deleteNav(@RequestParam("id") Long id) {
        goViewNavService.deleteNav(id);
        return success(true);
    }

    @GetMapping("/get")
    @Operation(summary = "获得导航")
    @Parameter(name = "id", description = "编号", required = true, example = "1024")
    @PreAuthorize("@ss.hasPermission('report:go-view-nav:query')")
    public CommonResult<GoViewNavRespVO> getNav(@RequestParam("id") Long id) {
        GoViewNavDO nav = goViewNavService.getNav(id);
        return success(GoViewNavConvert.INSTANCE.convert(nav));
    }

    @GetMapping("/list")
    @Operation(summary = "获得导航列表")
    @PreAuthorize("@ss.hasPermission('report:go-view-nav:query')")
    public CommonResult<List<GoViewNavRespVO>> getNavList() {
        return success(GoViewNavConvert.INSTANCE.convertList(goViewNavService.getNavList()));
    }
}
