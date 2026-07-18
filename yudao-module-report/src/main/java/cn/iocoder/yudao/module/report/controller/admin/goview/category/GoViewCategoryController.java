package cn.iocoder.yudao.module.report.controller.admin.goview.category;

import cn.iocoder.yudao.framework.common.pojo.CommonResult;
import cn.iocoder.yudao.module.report.controller.admin.goview.category.vo.GoViewCategoryRespVO;
import cn.iocoder.yudao.module.report.controller.admin.goview.category.vo.GoViewCategorySaveReqVO;
import cn.iocoder.yudao.module.report.convert.goview.category.GoViewCategoryConvert;
import cn.iocoder.yudao.module.report.dal.dataobject.goview.category.GoViewCategoryDO;
import cn.iocoder.yudao.module.report.service.goview.category.GoViewCategoryService;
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

@Tag(name = "管理后台 - GoView 分类")
@RestController
@RequestMapping("/report/go-view/category")
@Validated
public class GoViewCategoryController {

    @Resource
    private GoViewCategoryService goViewCategoryService;

    @PostMapping("/create")
    @Operation(summary = "创建分类")
    @PreAuthorize("@ss.hasPermission('report:go-view-category:create')")
    public CommonResult<Long> createCategory(@Valid @RequestBody GoViewCategorySaveReqVO reqVO) {
        return success(goViewCategoryService.createCategory(reqVO));
    }

    @PutMapping("/update")
    @Operation(summary = "更新分类")
    @PreAuthorize("@ss.hasPermission('report:go-view-category:update')")
    public CommonResult<Boolean> updateCategory(@Valid @RequestBody GoViewCategorySaveReqVO reqVO) {
        goViewCategoryService.updateCategory(reqVO);
        return success(true);
    }

    @DeleteMapping("/delete")
    @Operation(summary = "删除分类")
    @Parameter(name = "id", description = "编号", required = true, example = "1024")
    @PreAuthorize("@ss.hasPermission('report:go-view-category:delete')")
    public CommonResult<Boolean> deleteCategory(@RequestParam("id") Long id) {
        goViewCategoryService.deleteCategory(id);
        return success(true);
    }

    @GetMapping("/get")
    @Operation(summary = "获得分类")
    @Parameter(name = "id", description = "编号", required = true, example = "1024")
    @PreAuthorize("@ss.hasPermission('report:go-view-category:query')")
    public CommonResult<GoViewCategoryRespVO> getCategory(@RequestParam("id") Long id) {
        GoViewCategoryDO category = goViewCategoryService.getCategory(id);
        return success(GoViewCategoryConvert.INSTANCE.convert(category));
    }

    @GetMapping("/list")
    @Operation(summary = "获得分类列表")
    @PreAuthorize("@ss.hasPermission('report:go-view-category:query')")
    public CommonResult<List<GoViewCategoryRespVO>> getCategoryList() {
        return success(GoViewCategoryConvert.INSTANCE.convertList(goViewCategoryService.getCategoryList()));
    }
}
