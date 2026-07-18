package cn.iocoder.yudao.module.report.controller.admin.goview;

import cn.iocoder.yudao.framework.common.pojo.CommonResult;
import cn.iocoder.yudao.module.report.controller.admin.goview.vo.flow.GoViewFlowRespVO;
import cn.iocoder.yudao.module.report.controller.admin.goview.vo.flow.GoViewFlowSaveReqVO;
import cn.iocoder.yudao.module.report.convert.goview.GoViewFlowConvert;
import cn.iocoder.yudao.module.report.dal.dataobject.goview.GoViewFlowDO;
import cn.iocoder.yudao.module.report.service.goview.GoViewFlowService;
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

@Tag(name = "管理后台 - GoView 流程编排")
@RestController
@RequestMapping("/report/go-view/flow")
@Validated
public class GoViewFlowController {

    @Resource
    private GoViewFlowService goViewFlowService;

    @PostMapping("/create")
    @Operation(summary = "创建流程编排")
    @PreAuthorize("@ss.hasPermission('report:go-view-flow:create')")
    public CommonResult<Long> createFlow(@Valid @RequestBody GoViewFlowSaveReqVO reqVO) {
        return success(goViewFlowService.createFlow(reqVO));
    }

    @PutMapping("/update")
    @Operation(summary = "更新流程编排")
    @PreAuthorize("@ss.hasPermission('report:go-view-flow:update')")
    public CommonResult<Boolean> updateFlow(@Valid @RequestBody GoViewFlowSaveReqVO reqVO) {
        goViewFlowService.updateFlow(reqVO);
        return success(true);
    }

    @DeleteMapping("/delete")
    @Operation(summary = "删除流程编排")
    @Parameter(name = "id", description = "编号", required = true, example = "1024")
    @PreAuthorize("@ss.hasPermission('report:go-view-flow:delete')")
    public CommonResult<Boolean> deleteFlow(@RequestParam("id") Long id) {
        goViewFlowService.deleteFlow(id);
        return success(true);
    }

    @GetMapping("/get")
    @Operation(summary = "获得流程编排")
    @Parameter(name = "id", description = "编号", required = true, example = "1024")
    @PreAuthorize("@ss.hasPermission('report:go-view-flow:query')")
    public CommonResult<GoViewFlowRespVO> getFlow(@RequestParam("id") Long id) {
        GoViewFlowDO flow = goViewFlowService.getFlow(id);
        return success(GoViewFlowConvert.INSTANCE.convert(flow));
    }

    @GetMapping("/list")
    @Operation(summary = "获得流程编排列表")
    @PreAuthorize("@ss.hasPermission('report:go-view-flow:query')")
    public CommonResult<List<GoViewFlowRespVO>> getFlowList() {
        return success(GoViewFlowConvert.INSTANCE.convertList(goViewFlowService.getFlowList()));
    }
}
