package cn.iocoder.yudao.module.report.controller.admin.goview.ai;

import cn.iocoder.yudao.framework.common.pojo.CommonResult;
import cn.iocoder.yudao.module.report.controller.admin.goview.ai.vo.GoViewLlmRespVO;
import cn.iocoder.yudao.module.report.controller.admin.goview.ai.vo.GoViewLlmSaveReqVO;
import cn.iocoder.yudao.module.report.controller.admin.goview.ai.vo.GoViewLlmModelsReqVO;
import cn.iocoder.yudao.module.report.convert.goview.ai.GoViewLlmConvert;
import cn.iocoder.yudao.module.report.dal.dataobject.goview.ai.GoViewLlmDO;
import cn.iocoder.yudao.module.report.service.goview.ai.GoViewLlmService;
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

@Tag(name = "管理后台 - GoView 大模型配置")
@RestController
@RequestMapping("/report/go-view/llm")
@Validated
public class GoViewLlmController {

    @Resource
    private GoViewLlmService goViewLlmService;

    @PostMapping("/create")
    @Operation(summary = "创建大模型配置")
    @PreAuthorize("@ss.hasPermission('report:go-view-llm:create')")
    public CommonResult<Long> createLlm(@Valid @RequestBody GoViewLlmSaveReqVO reqVO) {
        return success(goViewLlmService.createLlm(reqVO));
    }

    @PutMapping("/update")
    @Operation(summary = "更新大模型配置")
    @PreAuthorize("@ss.hasPermission('report:go-view-llm:update')")
    public CommonResult<Boolean> updateLlm(@Valid @RequestBody GoViewLlmSaveReqVO reqVO) {
        goViewLlmService.updateLlm(reqVO);
        return success(true);
    }

    @DeleteMapping("/delete")
    @Operation(summary = "删除大模型配置")
    @Parameter(name = "id", description = "编号", required = true, example = "1024")
    @PreAuthorize("@ss.hasPermission('report:go-view-llm:delete')")
    public CommonResult<Boolean> deleteLlm(@RequestParam("id") Long id) {
        goViewLlmService.deleteLlm(id);
        return success(true);
    }

    @GetMapping("/get")
    @Operation(summary = "获得大模型配置")
    @Parameter(name = "id", description = "编号", required = true, example = "1024")
    @PreAuthorize("@ss.hasPermission('report:go-view-llm:query')")
    public CommonResult<GoViewLlmRespVO> getLlm(@RequestParam("id") Long id) {
        GoViewLlmDO llm = goViewLlmService.getLlm(id);
        return success(GoViewLlmConvert.INSTANCE.convert(llm));
    }

    @GetMapping("/list")
    @Operation(summary = "获得大模型配置列表")
    @PreAuthorize("@ss.hasPermission('report:go-view-llm:query')")
    public CommonResult<List<GoViewLlmRespVO>> getLlmList() {
        return success(GoViewLlmConvert.INSTANCE.convertList(goViewLlmService.getLlmList()));
    }

    @PostMapping("/models")
    @Operation(summary = "从模型厂家拉取可用模型")
    @PreAuthorize("@ss.hasPermission('report:go-view-llm:query')")
    public CommonResult<List<String>> getRemoteModels(@Valid @RequestBody GoViewLlmModelsReqVO reqVO) {
        return success(goViewLlmService.getRemoteModels(reqVO));
    }

    @PutMapping("/disable")
    @Operation(summary = "退出 AI 功能")
    @PreAuthorize("@ss.hasPermission('report:go-view-llm:update')")
    public CommonResult<Boolean> disableAi() {
        goViewLlmService.disableAi();
        return success(true);
    }
}
