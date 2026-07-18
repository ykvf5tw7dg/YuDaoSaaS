package cn.iocoder.yudao.module.report.controller.admin.goview.ai;

import cn.iocoder.yudao.framework.common.pojo.CommonResult;
import cn.iocoder.yudao.module.report.controller.admin.goview.ai.vo.GoViewAiGenerateScreenReqVO;
import cn.iocoder.yudao.module.report.controller.admin.goview.ai.vo.GoViewAiGenerateComponentReqVO;
import cn.iocoder.yudao.module.report.controller.admin.goview.ai.vo.GoViewAiDatasourceReqVO;
import cn.iocoder.yudao.module.report.controller.admin.goview.ai.vo.GoViewAiSessionRespVO;
import cn.iocoder.yudao.module.report.convert.goview.ai.GoViewAiSessionConvert;
import cn.iocoder.yudao.module.report.service.goview.ai.GoViewAiSessionService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import jakarta.annotation.Resource;
import jakarta.validation.Valid;

import static cn.iocoder.yudao.framework.common.pojo.CommonResult.success;

@Tag(name = "管理后台 - GoView AI 生成")
@RestController
@RequestMapping("/report/go-view/ai")
@Validated
public class GoViewAiSessionController {

    @Resource
    private GoViewAiSessionService goViewAiSessionService;

    @PostMapping("/generate-screen")
    @Operation(summary = "AI 生成大屏")
    @PreAuthorize("@ss.hasPermission('report:go-view-ai:generate')")
    public CommonResult<GoViewAiSessionRespVO> generateScreen(@Valid @RequestBody GoViewAiGenerateScreenReqVO reqVO) {
        return success(GoViewAiSessionConvert.INSTANCE.convert(
                goViewAiSessionService.generateScreen(reqVO)));
    }

    @PostMapping("/generate-component")
    @Operation(summary = "AI 生成组件配置")
    @PreAuthorize("@ss.hasPermission('report:go-view-ai:generate')")
    public CommonResult<String> generateComponent(@Valid @RequestBody GoViewAiGenerateComponentReqVO reqVO) {
        return success(goViewAiSessionService.generateComponent(reqVO));
    }

    @PostMapping("/datasource")
    @Operation(summary = "AI 生成数据源描述或分析数据库")
    @PreAuthorize("@ss.hasPermission('report:go-view-ai:generate')")
    public CommonResult<String> processDatasource(@Valid @RequestBody GoViewAiDatasourceReqVO reqVO) {
        return success(goViewAiSessionService.processDatasource(reqVO));
    }
}
