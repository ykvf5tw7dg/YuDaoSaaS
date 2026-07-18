package cn.iocoder.yudao.module.report.controller.admin.goview;

import cn.iocoder.yudao.framework.common.pojo.CommonResult;
import cn.iocoder.yudao.module.report.controller.admin.goview.vo.ai.GoViewAiGenerateScreenReqVO;
import cn.iocoder.yudao.module.report.controller.admin.goview.vo.ai.GoViewAiSessionRespVO;
import cn.iocoder.yudao.module.report.convert.goview.GoViewAiSessionConvert;
import cn.iocoder.yudao.module.report.service.goview.GoViewAiSessionService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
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
    public CommonResult<GoViewAiSessionRespVO> generateScreen(@Valid @RequestBody GoViewAiGenerateScreenReqVO reqVO) {
        return success(GoViewAiSessionConvert.INSTANCE.convert(
                goViewAiSessionService.generateScreen(reqVO)));
    }
}
