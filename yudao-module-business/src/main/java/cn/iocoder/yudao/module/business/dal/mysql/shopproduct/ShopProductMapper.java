package cn.iocoder.yudao.module.business.dal.mysql.shopproduct;

import java.util.*;

import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.mybatis.core.query.LambdaQueryWrapperX;
import cn.iocoder.yudao.framework.mybatis.core.mapper.BaseMapperX;
import cn.iocoder.yudao.module.business.dal.dataobject.shopproduct.ShopProductDO;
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
        return selectPage(reqVO, new LambdaQueryWrapperX<ShopProductDO>()
                .eqIfPresent(ShopProductDO::getShopId, reqVO.getShopId())
                .likeIfPresent(ShopProductDO::getName, reqVO.getName())
                .eqIfPresent(ShopProductDO::getProductId, reqVO.getProductId())
                .betweenIfPresent(ShopProductDO::getCreateTime, reqVO.getCreateTime())
                .orderByDesc(ShopProductDO::getId));
    }

}