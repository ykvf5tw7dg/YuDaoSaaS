package cn.iocoder.yudao.module.report.controller.admin.goview;

import cn.iocoder.yudao.framework.common.pojo.CommonResult;
import cn.iocoder.yudao.module.report.controller.admin.goview.vo.publish.GoViewPublishRespVO;
import cn.iocoder.yudao.module.report.convert.goview.GoViewPublishConvert;
import cn.iocoder.yudao.module.report.service.goview.GoViewPublishService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import jakarta.annotation.Resource;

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
    public CommonResult<GoViewPublishRespVO> getPublishByCode(@RequestParam("code") String code) {
        return success(GoViewPublishConvert.INSTANCE.convert(
                goViewPublishService.getPublishByCode(code)));
    }

    @PostMapping("/verify-password")
    @Operation(summary = "校验预览密码")
    public CommonResult<Boolean> verifyPassword(@RequestParam("code") String code,
                                                 @RequestParam("password") String password) {
        return success(goViewPublishService.verifyPassword(code, password));
    }
}
