package cn.iocoder.yudao.module.shop.controller.admin.category;

import cn.iocoder.yudao.framework.common.pojo.CommonResult;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.common.util.object.BeanUtils;
import cn.iocoder.yudao.module.shop.controller.admin.category.vo.ShopCategoryPageReqVO;
import cn.iocoder.yudao.module.shop.controller.admin.category.vo.ShopCategoryRespVO;
import cn.iocoder.yudao.module.shop.controller.admin.category.vo.ShopCategorySaveReqVO;
import cn.iocoder.yudao.module.shop.dal.dataobject.category.ShopCategoryDO;
import cn.iocoder.yudao.module.shop.service.category.ShopCategoryService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.annotation.Resource;
import jakarta.validation.Valid;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;

import static cn.iocoder.yudao.framework.common.pojo.CommonResult.success;

@Tag(name = "管理后台 - Shop 商品分类")
@RestController
@RequestMapping("/shop/category")
@Validated
public class ShopCategoryController {

    @Resource
    private ShopCategoryService categoryService;

    @PostMapping("/create")
    @Operation(summary = "创建商品分类")
    @PreAuthorize("@ss.hasPermission('shop:category:create')")
    public CommonResult<Long> createCategory(@Valid @RequestBody ShopCategorySaveReqVO createReqVO) {
        return success(categoryService.createCategory(createReqVO));
    }

    @PutMapping("/update")
    @Operation(summary = "修改商品分类")
    @PreAuthorize("@ss.hasPermission('shop:category:update')")
    public CommonResult<Boolean> updateCategory(@Valid @RequestBody ShopCategorySaveReqVO updateReqVO) {
        categoryService.updateCategory(updateReqVO);
        return success(true);
    }

    @DeleteMapping("/delete")
    @Operation(summary = "删除商品分类")
    @Parameter(name = "id", description = "分类编号", required = true, example = "1024")
    @PreAuthorize("@ss.hasPermission('shop:category:delete')")
    public CommonResult<Boolean> deleteCategory(@RequestParam("id") Long id) {
        categoryService.deleteCategory(id);
        return success(true);
    }

    @DeleteMapping("/delete-list")
    @Operation(summary = "批量删除商品分类")
    @Parameter(name = "ids", description = "分类编号列表", required = true)
    @PreAuthorize("@ss.hasPermission('shop:category:delete')")
    public CommonResult<Boolean> deleteCategoryList(@RequestParam("ids") List<Long> ids) {
        categoryService.deleteCategoryList(ids);
        return success(true);
    }

    @GetMapping("/page")
    @Operation(summary = "获取商品分类分页")
    @PreAuthorize("@ss.hasPermission('shop:category:query')")
    public CommonResult<PageResult<ShopCategoryRespVO>> getCategoryPage(@Validated ShopCategoryPageReqVO pageReqVO) {
        PageResult<ShopCategoryDO> pageResult = categoryService.getCategoryPage(pageReqVO);
        return success(BeanUtils.toBean(pageResult, ShopCategoryRespVO.class));
    }

    @GetMapping("/list")
    @Operation(summary = "获取商品分类列表")
    @PreAuthorize("@ss.hasPermission('shop:category:query')")
    public CommonResult<List<ShopCategoryRespVO>> getCategoryList(@Validated ShopCategoryPageReqVO listReqVO) {
        List<ShopCategoryDO> list = categoryService.getCategoryList(listReqVO);
        return success(BeanUtils.toBean(list, ShopCategoryRespVO.class));
    }

    @GetMapping("/get")
    @Operation(summary = "获得商品分类")
    @Parameter(name = "id", description = "分类编号", required = true, example = "1024")
    @PreAuthorize("@ss.hasPermission('shop:category:query')")
    public CommonResult<ShopCategoryRespVO> getCategory(@RequestParam("id") Long id) {
        ShopCategoryDO category = categoryService.getCategory(id);
        return success(BeanUtils.toBean(category, ShopCategoryRespVO.class));
    }

}
