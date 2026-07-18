package cn.iocoder.yudao.module.report.controller.admin.goview.template;

import cn.iocoder.yudao.framework.common.pojo.CommonResult;
import cn.iocoder.yudao.module.report.controller.admin.goview.template.vo.GoViewTemplateDataRespVO;
import cn.iocoder.yudao.module.report.controller.admin.goview.template.vo.GoViewTemplateDataSaveReqVO;
import cn.iocoder.yudao.module.report.convert.goview.template.GoViewTemplateDataConvert;
import cn.iocoder.yudao.module.report.dal.dataobject.goview.template.GoViewTemplateDataDO;
import cn.iocoder.yudao.module.report.service.goview.template.GoViewTemplateDataService;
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

@Tag(name = "管理后台 - GoView 模板数据")
@RestController
@RequestMapping("/report/go-view/template-data")
@Validated
public class GoViewTemplateDataController {

    @Resource
    private GoViewTemplateDataService goViewTemplateDataService;

    @PostMapping("/create")
    @Operation(summary = "创建模板数据")
    @PreAuthorize("@ss.hasPermission('report:go-view-template-data:create')")
    public CommonResult<Long> createTemplateData(@Valid @RequestBody GoViewTemplateDataSaveReqVO reqVO) {
        return success(goViewTemplateDataService.createTemplateData(reqVO));
    }

    @PutMapping("/update")
    @Operation(summary = "更新模板数据")
    @PreAuthorize("@ss.hasPermission('report:go-view-template-data:update')")
    public CommonResult<Boolean> updateTemplateData(@Valid @RequestBody GoViewTemplateDataSaveReqVO reqVO) {
        goViewTemplateDataService.updateTemplateData(reqVO);
        return success(true);
    }

    @DeleteMapping("/delete")
    @Operation(summary = "删除模板数据")
    @Parameter(name = "id", description = "编号", required = true, example = "1024")
    @PreAuthorize("@ss.hasPermission('report:go-view-template-data:delete')")
    public CommonResult<Boolean> deleteTemplateData(@RequestParam("id") Long id) {
        goViewTemplateDataService.deleteTemplateData(id);
        return success(true);
    }

    @GetMapping("/get")
    @Operation(summary = "获得模板数据")
    @Parameter(name = "id", description = "编号", required = true, example = "1024")
    @PreAuthorize("@ss.hasPermission('report:go-view-template-data:query')")
    public CommonResult<GoViewTemplateDataRespVO> getTemplateData(@RequestParam("id") Long id) {
        GoViewTemplateDataDO data = goViewTemplateDataService.getTemplateData(id);
        return success(GoViewTemplateDataConvert.INSTANCE.convert(data));
    }

    @GetMapping("/list-by-template-id")
    @Operation(summary = "获得指定模板的数据列表")
    @Parameter(name = "templateId", description = "模板编号", required = true, example = "1")
    @PreAuthorize("@ss.hasPermission('report:go-view-template-data:query')")
    public CommonResult<List<GoViewTemplateDataRespVO>> getTemplateDataListByTemplateId(@RequestParam("templateId") Long templateId) {
        return success(GoViewTemplateDataConvert.INSTANCE.convertList(goViewTemplateDataService.getTemplateDataListByTemplateId(templateId)));
    }
}
