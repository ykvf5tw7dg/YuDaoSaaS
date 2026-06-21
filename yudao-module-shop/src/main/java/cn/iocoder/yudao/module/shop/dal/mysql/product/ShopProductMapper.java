package cn.iocoder.yudao.module.shop.dal.mysql.product;

import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.mybatis.core.mapper.BaseMapperX;
import cn.iocoder.yudao.framework.mybatis.core.query.LambdaQueryWrapperX;
import cn.iocoder.yudao.module.shop.controller.admin.product.vo.ShopProductPageReqVO;
import cn.iocoder.yudao.module.shop.dal.dataobject.product.ShopProductDO;
import com.baomidou.mybatisplus.core.conditions.update.LambdaUpdateWrapper;
import org.apache.ibatis.annotations.Mapper;

/**
 * 商品信息 Mapper。
 */
@Mapper
public interface ShopProductMapper extends BaseMapperX<ShopProductDO> {

    /**
     * 分页查询商品信息。
     *
     * @param reqVO 商品分页查询条件
     * @return 商品分页结果
     */
    default PageResult<ShopProductDO> selectPage(ShopProductPageReqVO reqVO) {
        return selectPage(reqVO, new LambdaQueryWrapperX<ShopProductDO>()
                .likeIfPresent(ShopProductDO::getName, reqVO.getName())
                .eqIfPresent(ShopProductDO::getCategoryId, reqVO.getCategoryId())
                .eqIfPresent(ShopProductDO::getStatus, reqVO.getStatus())
                .orderByAsc(ShopProductDO::getSort)
                .orderByDesc(ShopProductDO::getId));
    }

    /**
     * 统计分类下商品数量。
     *
     * @param categoryId 分类编号
     * @return 商品数量
     */
    default Long selectCountByCategoryId(Long categoryId) {
        return selectCount(ShopProductDO::getCategoryId, categoryId);
    }

    /**
     * 原子扣减商品库存。
     *
     * @param id    商品编号
     * @param count 扣减数量
     * @return 更新行数
     */
    default int decreaseStock(Long id, Integer count) {
        return update(null, new LambdaUpdateWrapper<ShopProductDO>()
                .setSql("stock_count = stock_count - " + count)
                .eq(ShopProductDO::getId, id)
                .ge(ShopProductDO::getStockCount, count));
    }

    /**
     * 增加商品库存。
     *
     * @param id    商品编号
     * @param count 增加数量
     * @return 更新行数
     */
    default int increaseStock(Long id, Integer count) {
        return update(null, new LambdaUpdateWrapper<ShopProductDO>()
                .setSql("stock_count = stock_count + " + count)
                .eq(ShopProductDO::getId, id));
    }

    /**
     * 清空商品图片地址。
     *
     * @param id 商品编号
     */
    default void clearImageUrl(Long id) {
        update(null, new LambdaUpdateWrapper<ShopProductDO>()
                .setSql("image_url = NULL")
                .eq(ShopProductDO::getId, id));
    }

}
