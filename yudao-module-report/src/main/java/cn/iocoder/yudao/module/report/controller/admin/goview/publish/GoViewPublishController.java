package cn.iocoder.yudao.module.report.controller.admin.goview.publish;

import cn.iocoder.yudao.framework.common.pojo.CommonResult;
import cn.iocoder.yudao.module.report.controller.admin.goview.publish.vo.GoViewPublishRespVO;
import cn.iocoder.yudao.module.report.controller.admin.goview.publish.vo.GoViewPublishAccessReqVO;
import cn.iocoder.yudao.module.report.controller.admin.goview.publish.vo.GoViewPublishedProjectRespVO;
import cn.iocoder.yudao.module.report.convert.goview.publish.GoViewPublishConvert;
import cn.iocoder.yudao.module.report.service.goview.publish.GoViewPublishService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import jakarta.annotation.Resource;
import jakarta.annotation.security.PermitAll;
import jakarta.validation.Valid;

import static cn.iocoder.yudao.framework.common.pojo.CommonResult.success;

@Tag(name = "管理后台 - GoView 发布管理")
@RestController
@RequestMapping("/report/go-view/publish")
@Validated
public class GoViewPublishController {

    @Resource
    private GoViewPublishService goViewPublishService;

    @GetMapping("/get-by-code")
    @Operation(summary = "通过短码获得发布记录（公开预览）")
    @Parameter(name = "code", description = "短码", required = true, example = "abc123")
    @PermitAll
    public CommonResult<GoViewPublishRespVO> getPublishByCode(@RequestParam("code") String code) {
        var publish = goViewPublishService.getPublishByCode(code);
        var result = GoViewPublishConvert.INSTANCE.convert(publish);
        result.setHasPassword(publish.getPasswordHash() != null);
        return success(result);
    }

    @PostMapping("/verify-password")
    @Operation(summary = "校验预览密码")
    @PermitAll
    public CommonResult<Boolean> verifyPassword(@Valid @RequestBody GoViewPublishAccessReqVO reqVO) {
        return success(goViewPublishService.verifyPassword(reqVO.getCode(), reqVO.getPassword()));
    }

    @PostMapping("/get-content")
    @Operation(summary = "获得公开预览项目内容")
    @PermitAll
    public CommonResult<GoViewPublishedProjectRespVO> getPublishedProject(
            @Valid @RequestBody GoViewPublishAccessReqVO reqVO) {
        return success(GoViewPublishConvert.INSTANCE.convert(
                goViewPublishService.getPublishedProject(reqVO.getCode(), reqVO.getPassword())));
    }
}
