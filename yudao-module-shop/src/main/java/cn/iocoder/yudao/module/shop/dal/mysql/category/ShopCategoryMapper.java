package cn.iocoder.yudao.module.shop.dal.mysql.category;

import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.mybatis.core.mapper.BaseMapperX;
import cn.iocoder.yudao.framework.mybatis.core.query.LambdaQueryWrapperX;
import cn.iocoder.yudao.module.shop.controller.admin.category.vo.ShopCategoryPageReqVO;
import cn.iocoder.yudao.module.shop.dal.dataobject.category.ShopCategoryDO;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

/**
 * 商品分类 Mapper。
 */
@Mapper
public interface ShopCategoryMapper extends BaseMapperX<ShopCategoryDO> {

    /**
     * 分页查询商品分类。
     *
     * @param reqVO 分类分页查询条件
     * @return 商品分类分页结果
     */
    default PageResult<ShopCategoryDO> selectPage(ShopCategoryPageReqVO reqVO) {
        return selectPage(reqVO, new LambdaQueryWrapperX<ShopCategoryDO>()
                .likeIfPresent(ShopCategoryDO::getName, reqVO.getName())
                .eqIfPresent(ShopCategoryDO::getParentId, reqVO.getParentId())
                .eqIfPresent(ShopCategoryDO::getStatus, reqVO.getStatus())
                .orderByAsc(ShopCategoryDO::getSort)
                .orderByAsc(ShopCategoryDO::getId));
    }

    /**
     * 查询商品分类列表。
     *
     * @param reqVO 分类查询条件
     * @return 商品分类列表
     */
    default List<ShopCategoryDO> selectList(ShopCategoryPageReqVO reqVO) {
        return selectList(new LambdaQueryWrapperX<ShopCategoryDO>()
                .likeIfPresent(ShopCategoryDO::getName, reqVO.getName())
                .eqIfPresent(ShopCategoryDO::getParentId, reqVO.getParentId())
                .eqIfPresent(ShopCategoryDO::getStatus, reqVO.getStatus())
                .orderByAsc(ShopCategoryDO::getSort)
                .orderByAsc(ShopCategoryDO::getId));
    }

    /**
     * 统计同名分类，更新时排除当前分类。
     *
     * @param name      分类名称
     * @param excludeId 需要排除的分类编号
     * @return 同名分类数量
     */
    default Long selectCountByNameExcludeId(String name, Long excludeId) {
        return selectCount(new LambdaQueryWrapperX<ShopCategoryDO>()
                .eq(ShopCategoryDO::getName, name)
                .neIfPresent(ShopCategoryDO::getId, excludeId));
    }

    /**
     * 统计子分类数量。
     *
     * @param parentId 父分类编号
     * @return 子分类数量
     */
    default Long selectCountByParentId(Long parentId) {
        return selectCount(ShopCategoryDO::getParentId, parentId);
    }

}
