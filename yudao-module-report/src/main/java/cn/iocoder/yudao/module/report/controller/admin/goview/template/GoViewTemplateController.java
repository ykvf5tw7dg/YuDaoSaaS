package cn.iocoder.yudao.module.report.controller.admin.goview.template;

import cn.iocoder.yudao.framework.common.pojo.CommonResult;
import cn.iocoder.yudao.module.report.controller.admin.goview.template.vo.GoViewTemplateRespVO;
import cn.iocoder.yudao.module.report.controller.admin.goview.template.vo.GoViewTemplateSaveReqVO;
import cn.iocoder.yudao.module.report.convert.goview.template.GoViewTemplateConvert;
import cn.iocoder.yudao.module.report.dal.dataobject.goview.template.GoViewTemplateDO;
import cn.iocoder.yudao.module.report.service.goview.template.GoViewTemplateService;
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

@Tag(name = "管理后台 - GoView 模板")
@RestController
@RequestMapping("/report/go-view/template")
@Validated
public class GoViewTemplateController {

    @Resource
    private GoViewTemplateService goViewTemplateService;

    @PostMapping("/create")
    @Operation(summary = "创建模板")
    @PreAuthorize("@ss.hasPermission('report:go-view-template:create')")
    public CommonResult<Long> createTemplate(@Valid @RequestBody GoViewTemplateSaveReqVO reqVO) {
        return success(goViewTemplateService.createTemplate(reqVO));
    }

    @PutMapping("/update")
    @Operation(summary = "更新模板")
    @PreAuthorize("@ss.hasPermission('report:go-view-template:update')")
    public CommonResult<Boolean> updateTemplate(@Valid @RequestBody GoViewTemplateSaveReqVO reqVO) {
        goViewTemplateService.updateTemplate(reqVO);
        return success(true);
    }

    @DeleteMapping("/delete")
    @Operation(summary = "删除模板")
    @Parameter(name = "id", description = "编号", required = true, example = "1024")
    @PreAuthorize("@ss.hasPermission('report:go-view-template:delete')")
    public CommonResult<Boolean> deleteTemplate(@RequestParam("id") Long id) {
        goViewTemplateService.deleteTemplate(id);
        return success(true);
    }

    @GetMapping("/get")
    @Operation(summary = "获得模板")
    @Parameter(name = "id", description = "编号", required = true, example = "1024")
    @PreAuthorize("@ss.hasPermission('report:go-view-template:query')")
    public CommonResult<GoViewTemplateRespVO> getTemplate(@RequestParam("id") Long id) {
        GoViewTemplateDO template = goViewTemplateService.getTemplate(id);
        return success(GoViewTemplateConvert.INSTANCE.convert(template));
    }

    @GetMapping("/list")
    @Operation(summary = "获得模板列表")
    @PreAuthorize("@ss.hasPermission('report:go-view-template:query')")
    public CommonResult<List<GoViewTemplateRespVO>> getTemplateList() {
        return success(GoViewTemplateConvert.INSTANCE.convertList(goViewTemplateService.getTemplateList()));
    }
}
