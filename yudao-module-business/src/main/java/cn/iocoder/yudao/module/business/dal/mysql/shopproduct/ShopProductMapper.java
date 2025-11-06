package cn.iocoder.yudao.module.business.dal.mysql.shopproduct;


import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.mybatis.core.query.MPJLambdaWrapperX;
import cn.iocoder.yudao.framework.mybatis.core.mapper.BaseMapperX;
import cn.iocoder.yudao.module.business.dal.dataobject.product.ProductDO;
import cn.iocoder.yudao.module.business.dal.dataobject.shopproduct.ShopProductDO;

import java.util.Collection;

import org.apache.ibatis.annotations.Delete;
import org.apache.ibatis.annotations.Mapper;
import cn.iocoder.yudao.module.business.controller.admin.shopproduct.vo.*;

/**
 * 店铺商品 Mapper
 *
 * @author 德鲁艾萌
 */
@Mapper
public interface ShopProductMapper extends BaseMapperX<ShopProductDO> {

    default PageResult<ShopProductDO> selectPage(ShopProductPageReqVO reqVO) {
        MPJLambdaWrapperX<ShopProductDO> wrapperX = new MPJLambdaWrapperX<ShopProductDO>()
            .leftJoin(ProductDO.class, ProductDO::getId, ShopProductDO::getProductId)
            .eqIfPresent(ShopProductDO::getShopId, reqVO.getShopId())
            .likeIfPresent(ProductDO::getName, reqVO.getName())
            .eqIfPresent(ProductDO::getType, reqVO.getProductTypeId())
            .eqIfPresent(ShopProductDO::getOnlineProductId, reqVO.getOnlineProductId())
            .eqIfPresent(ShopProductDO::getProductId, reqVO.getProductId())
            .betweenIfPresent(ShopProductDO::getCreateTime, reqVO.getCreateTime())
            .orderByDesc(ProductDO::getCreateTime);


        return selectPage(reqVO, wrapperX);
    }


    // 物理删除
    int deleteByIdsPerm(Collection<Long> idList);

    int deleteByIdPerm(Long id);

}