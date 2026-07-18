package cn.iocoder.yudao.module.report.controller.admin.goview.ai;

import cn.iocoder.yudao.framework.common.pojo.CommonResult;
import cn.iocoder.yudao.module.report.controller.admin.goview.ai.vo.GoViewAiPromptRespVO;
import cn.iocoder.yudao.module.report.controller.admin.goview.ai.vo.GoViewAiPromptSaveReqVO;
import cn.iocoder.yudao.module.report.convert.goview.ai.GoViewAiPromptConvert;
import cn.iocoder.yudao.module.report.dal.dataobject.goview.ai.GoViewAiPromptDO;
import cn.iocoder.yudao.module.report.service.goview.ai.GoViewAiPromptService;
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

@Tag(name = "管理后台 - GoView AI提示词")
@RestController
@RequestMapping("/report/go-view/ai-prompt")
@Validated
public class GoViewAiPromptController {

    @Resource
    private GoViewAiPromptService goViewAiPromptService;

    @PostMapping("/create")
    @Operation(summary = "创建AI提示词")
    @PreAuthorize("@ss.hasPermission('report:go-view-ai-prompt:create')")
    public CommonResult<Long> createAiPrompt(@Valid @RequestBody GoViewAiPromptSaveReqVO reqVO) {
        return success(goViewAiPromptService.createAiPrompt(reqVO));
    }

    @PutMapping("/update")
    @Operation(summary = "更新AI提示词")
    @PreAuthorize("@ss.hasPermission('report:go-view-ai-prompt:update')")
    public CommonResult<Boolean> updateAiPrompt(@Valid @RequestBody GoViewAiPromptSaveReqVO reqVO) {
        goViewAiPromptService.updateAiPrompt(reqVO);
        return success(true);
    }

    @DeleteMapping("/delete")
    @Operation(summary = "删除AI提示词")
    @Parameter(name = "id", description = "编号", required = true, example = "1024")
    @PreAuthorize("@ss.hasPermission('report:go-view-ai-prompt:delete')")
    public CommonResult<Boolean> deleteAiPrompt(@RequestParam("id") Long id) {
        goViewAiPromptService.deleteAiPrompt(id);
        return success(true);
    }

    @GetMapping("/get")
    @Operation(summary = "获得AI提示词")
    @Parameter(name = "id", description = "编号", required = true, example = "1024")
    @PreAuthorize("@ss.hasPermission('report:go-view-ai-prompt:query')")
    public CommonResult<GoViewAiPromptRespVO> getAiPrompt(@RequestParam("id") Long id) {
        GoViewAiPromptDO aiPrompt = goViewAiPromptService.getAiPrompt(id);
        return success(GoViewAiPromptConvert.INSTANCE.convert(aiPrompt));
    }

    @GetMapping("/list")
    @Operation(summary = "获得AI提示词列表")
    @PreAuthorize("@ss.hasPermission('report:go-view-ai-prompt:query')")
    public CommonResult<List<GoViewAiPromptRespVO>> getAiPromptList() {
        return success(GoViewAiPromptConvert.INSTANCE.convertList(goViewAiPromptService.getAiPromptList()));
    }
}
