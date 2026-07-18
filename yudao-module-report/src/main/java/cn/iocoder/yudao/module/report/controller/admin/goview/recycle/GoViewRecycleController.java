package cn.iocoder.yudao.module.report.controller.admin.goview.recycle;

import cn.iocoder.yudao.framework.common.pojo.CommonResult;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.module.report.controller.admin.goview.recycle.vo.*;
import cn.iocoder.yudao.module.report.service.goview.recycle.GoViewRecycleService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import jakarta.annotation.Resource;
import jakarta.validation.Valid;

import static cn.iocoder.yudao.framework.common.pojo.CommonResult.success;

@Tag(name = "管理后台 - GoView 回收站")
@RestController
@RequestMapping("/report/go-view/recycle")
@Validated
public class GoViewRecycleController {

    @Resource
    private GoViewRecycleService goViewRecycleService;

    @GetMapping("/page")
    @Operation(summary = "回收站分页")
    @PreAuthorize("@ss.hasPermission('report:go-view-recycle:query')")
    public CommonResult<PageResult<GoViewRecycleItemRespVO>> getRecyclePage(@Valid GoViewRecyclePageReqVO reqVO) {
        return success(goViewRecycleService.getRecyclePage(reqVO));
    }

    @PutMapping("/restore")
    @Operation(summary = "恢复回收站数据")
    @PreAuthorize("@ss.hasPermission('report:go-view-recycle:restore')")
    public CommonResult<Boolean> restore(@Valid @RequestBody GoViewRecycleRestoreReqVO reqVO) {
        goViewRecycleService.restore(reqVO.getType(), reqVO.getIds());
        return success(true);
    }

    @DeleteMapping("/purge")
    @Operation(summary = "彻底删除回收站数据")
    @PreAuthorize("@ss.hasPermission('report:go-view-recycle:delete')")
    public CommonResult<Boolean> purge(@Valid @RequestBody GoViewRecyclePurgeReqVO reqVO) {
        goViewRecycleService.purge(reqVO.getType(), reqVO.getIds());
        return success(true);
    }
}
