package cn.iocoder.yudao.module.shop.service.category;

import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.module.shop.controller.admin.category.vo.ShopCategoryPageReqVO;
import cn.iocoder.yudao.module.shop.controller.admin.category.vo.ShopCategorySaveReqVO;
import cn.iocoder.yudao.module.shop.dal.dataobject.category.ShopCategoryDO;

import java.util.List;

/**
 * 商品分类 Service 接口。
 */
public interface ShopCategoryService {

    /**
     * 创建商品分类。
     *
     * @param createReqVO 商品分类创建参数
     * @return 商品分类编号
     */
    Long createCategory(ShopCategorySaveReqVO createReqVO);

    /**
     * 更新商品分类。
     *
     * @param updateReqVO 商品分类更新参数
     */
    void updateCategory(ShopCategorySaveReqVO updateReqVO);

    /**
     * 删除商品分类。
     *
     * @param id 商品分类编号
     */
    void deleteCategory(Long id);

    /**
     * 批量删除商品分类。
     *
     * @param ids 商品分类编号列表
     */
    void deleteCategoryList(List<Long> ids);

    /**
     * 获取商品分类分页。
     *
     * @param pageReqVO 商品分类分页查询参数
     * @return 商品分类分页
     */
    PageResult<ShopCategoryDO> getCategoryPage(ShopCategoryPageReqVO pageReqVO);

    /**
     * 获取商品分类列表。
     *
     * @param listReqVO 商品分类查询参数
     * @return 商品分类列表
     */
    List<ShopCategoryDO> getCategoryList(ShopCategoryPageReqVO listReqVO);

    /**
     * 获取商品分类。
     *
     * @param id 商品分类编号
     * @return 商品分类
     */
    ShopCategoryDO getCategory(Long id);

    /**
     * 校验商品分类存在。
     *
     * @param id 商品分类编号
     */
    void validateCategoryExists(Long id);

}
