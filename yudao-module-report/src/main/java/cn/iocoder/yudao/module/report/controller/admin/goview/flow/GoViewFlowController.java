package cn.iocoder.yudao.module.report.controller.admin.goview.flow;

import cn.iocoder.yudao.framework.common.pojo.CommonResult;
import cn.iocoder.yudao.module.report.controller.admin.goview.flow.vo.GoViewFlowRespVO;
import cn.iocoder.yudao.module.report.controller.admin.goview.flow.vo.GoViewFlowSaveReqVO;
import cn.iocoder.yudao.module.report.convert.goview.flow.GoViewFlowConvert;
import cn.iocoder.yudao.module.report.dal.dataobject.goview.flow.GoViewFlowDO;
import cn.iocoder.yudao.module.report.service.goview.flow.GoViewFlowService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import jakarta.annotation.Resource;
import jakarta.validation.Valid;
import java.util.List;
import cn.iocoder.yudao.module.report.controller.admin.goview.flow.vo.GoViewFlowExecuteReqVO;
import cn.iocoder.yudao.module.report.controller.admin.goview.flow.vo.GoViewFlowExecutionRespVO;
import cn.iocoder.yudao.module.report.controller.admin.goview.flow.vo.GoViewFlowNodeLogRespVO;
import cn.iocoder.yudao.module.report.service.goview.flow.GoViewFlowExecutionService;
import static cn.iocoder.yudao.framework.common.pojo.CommonResult.success;

@Tag(name = "管理后台 - GoView 流程编排")
@RestController
@RequestMapping("/report/go-view/flow")
@Validated
public class GoViewFlowController {

    @Resource
    private GoViewFlowService goViewFlowService;
    @Resource
    private GoViewFlowExecutionService goViewFlowExecutionService;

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
    public CommonResult<List<GoViewFlowRespVO>> getFlowList(
            @RequestParam(value = "workspaceId", required = false) Long workspaceId) {
        return success(GoViewFlowConvert.INSTANCE.convertList(goViewFlowService.getFlowList(workspaceId)));
    }

    @PostMapping("/execute")
    @Operation(summary = "执行数据工作流")
    @PreAuthorize("@ss.hasPermission('report:go-view-flow:update')")
    public CommonResult<GoViewFlowExecutionRespVO> executeFlow(@Valid @RequestBody GoViewFlowExecuteReqVO reqVO) {
        return success(goViewFlowExecutionService.execute(reqVO));
    }

    @GetMapping("/execution-list")
    @Operation(summary = "获得数据工作流执行记录")
    @PreAuthorize("@ss.hasPermission('report:go-view-flow:query')")
    public CommonResult<List<GoViewFlowExecutionRespVO>> getExecutionList(@RequestParam("flowId") Long flowId) {
        return success(goViewFlowExecutionService.getExecutionList(flowId));
    }

    @GetMapping("/node-log-list")
    @Operation(summary = "获得数据工作流节点日志")
    @PreAuthorize("@ss.hasPermission('report:go-view-flow:query')")
    public CommonResult<List<GoViewFlowNodeLogRespVO>> getNodeLogList(@RequestParam("executionId") Long executionId) {
        return success(goViewFlowExecutionService.getNodeLogList(executionId));
    }
}
