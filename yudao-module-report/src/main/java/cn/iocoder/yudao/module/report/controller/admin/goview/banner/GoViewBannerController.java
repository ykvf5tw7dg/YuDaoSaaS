package cn.iocoder.yudao.module.report.controller.admin.goview.banner;

import cn.iocoder.yudao.framework.common.pojo.CommonResult;
import cn.iocoder.yudao.module.report.controller.admin.goview.banner.vo.GoViewBannerRespVO;
import cn.iocoder.yudao.module.report.controller.admin.goview.banner.vo.GoViewBannerSaveReqVO;
import cn.iocoder.yudao.module.report.convert.goview.banner.GoViewBannerConvert;
import cn.iocoder.yudao.module.report.dal.dataobject.goview.banner.GoViewBannerDO;
import cn.iocoder.yudao.module.report.service.goview.banner.GoViewBannerService;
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

@Tag(name = "管理后台 - GoView 轮播")
@RestController
@RequestMapping("/report/go-view/banner")
@Validated
public class GoViewBannerController {

    @Resource
    private GoViewBannerService goViewBannerService;

    @PostMapping("/create")
    @Operation(summary = "创建轮播")
    @PreAuthorize("@ss.hasPermission('report:go-view-banner:create')")
    public CommonResult<Long> createBanner(@Valid @RequestBody GoViewBannerSaveReqVO reqVO) {
        return success(goViewBannerService.createBanner(reqVO));
    }

    @PutMapping("/update")
    @Operation(summary = "更新轮播")
    @PreAuthorize("@ss.hasPermission('report:go-view-banner:update')")
    public CommonResult<Boolean> updateBanner(@Valid @RequestBody GoViewBannerSaveReqVO reqVO) {
        goViewBannerService.updateBanner(reqVO);
        return success(true);
    }

    @DeleteMapping("/delete")
    @Operation(summary = "删除轮播")
    @Parameter(name = "id", description = "编号", required = true, example = "1024")
    @PreAuthorize("@ss.hasPermission('report:go-view-banner:delete')")
    public CommonResult<Boolean> deleteBanner(@RequestParam("id") Long id) {
        goViewBannerService.deleteBanner(id);
        return success(true);
    }

    @GetMapping("/get")
    @Operation(summary = "获得轮播")
    @Parameter(name = "id", description = "编号", required = true, example = "1024")
    @PreAuthorize("@ss.hasPermission('report:go-view-banner:query')")
    public CommonResult<GoViewBannerRespVO> getBanner(@RequestParam("id") Long id) {
        GoViewBannerDO banner = goViewBannerService.getBanner(id);
        return success(GoViewBannerConvert.INSTANCE.convert(banner));
    }

    @GetMapping("/list")
    @Operation(summary = "获得轮播列表")
    @PreAuthorize("@ss.hasPermission('report:go-view-banner:query')")
    public CommonResult<List<GoViewBannerRespVO>> getBannerList() {
        return success(GoViewBannerConvert.INSTANCE.convertList(goViewBannerService.getBannerList()));
    }
}
