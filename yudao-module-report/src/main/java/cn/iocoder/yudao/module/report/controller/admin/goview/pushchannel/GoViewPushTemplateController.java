package cn.iocoder.yudao.module.report.controller.admin.goview.pushchannel;

import cn.iocoder.yudao.framework.common.pojo.CommonResult;
import cn.iocoder.yudao.module.report.controller.admin.goview.pushchannel.vo.GoViewPushTemplateRespVO;
import cn.iocoder.yudao.module.report.controller.admin.goview.pushchannel.vo.GoViewPushTemplateSaveReqVO;
import cn.iocoder.yudao.module.report.convert.goview.pushchannel.GoViewPushTemplateConvert;
import cn.iocoder.yudao.module.report.dal.dataobject.goview.pushchannel.GoViewPushTemplateDO;
import cn.iocoder.yudao.module.report.service.goview.pushchannel.GoViewPushTemplateService;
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

@Tag(name = "管理后台 - GoView 推送模板")
@RestController
@RequestMapping("/report/go-view/push-template")
@Validated
public class GoViewPushTemplateController {

    @Resource
    private GoViewPushTemplateService goViewPushTemplateService;

    @PostMapping("/create")
    @Operation(summary = "创建推送模板")
    @PreAuthorize("@ss.hasPermission('report:go-view-push-template:create')")
    public CommonResult<Long> createPushTemplate(@Valid @RequestBody GoViewPushTemplateSaveReqVO reqVO) {
        return success(goViewPushTemplateService.createPushTemplate(reqVO));
    }

    @PutMapping("/update")
    @Operation(summary = "更新推送模板")
    @PreAuthorize("@ss.hasPermission('report:go-view-push-template:update')")
    public CommonResult<Boolean> updatePushTemplate(@Valid @RequestBody GoViewPushTemplateSaveReqVO reqVO) {
        goViewPushTemplateService.updatePushTemplate(reqVO);
        return success(true);
    }

    @DeleteMapping("/delete")
    @Operation(summary = "删除推送模板")
    @Parameter(name = "id", description = "编号", required = true, example = "1024")
    @PreAuthorize("@ss.hasPermission('report:go-view-push-template:delete')")
    public CommonResult<Boolean> deletePushTemplate(@RequestParam("id") Long id) {
        goViewPushTemplateService.deletePushTemplate(id);
        return success(true);
    }

    @GetMapping("/get")
    @Operation(summary = "获得推送模板")
    @Parameter(name = "id", description = "编号", required = true, example = "1024")
    @PreAuthorize("@ss.hasPermission('report:go-view-push-template:query')")
    public CommonResult<GoViewPushTemplateRespVO> getPushTemplate(@RequestParam("id") Long id) {
        GoViewPushTemplateDO pushTemplate = goViewPushTemplateService.getPushTemplate(id);
        return success(GoViewPushTemplateConvert.INSTANCE.convert(pushTemplate));
    }

    @GetMapping("/list")
    @Operation(summary = "获得推送模板列表")
    @PreAuthorize("@ss.hasPermission('report:go-view-push-template:query')")
    public CommonResult<List<GoViewPushTemplateRespVO>> getPushTemplateList() {
        return success(GoViewPushTemplateConvert.INSTANCE.convertList(goViewPushTemplateService.getPushTemplateList()));
    }
}
