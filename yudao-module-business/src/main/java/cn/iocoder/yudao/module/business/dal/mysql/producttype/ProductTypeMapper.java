package cn.iocoder.yudao.module.business.dal.mysql.producttype;

import java.util.*;

import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.mybatis.core.query.LambdaQueryWrapperX;
import cn.iocoder.yudao.framework.mybatis.core.mapper.BaseMapperX;
import cn.iocoder.yudao.module.business.dal.dataobject.producttype.ProductTypeDO;
import org.apache.ibatis.annotations.Mapper;
import cn.iocoder.yudao.module.business.controller.admin.producttype.vo.*;

/**
 * 产品分类 Mapper
 *
 * @author 德鲁艾萌
 */
@Mapper
public interface ProductTypeMapper extends BaseMapperX<ProductTypeDO> {

    default PageResult<ProductTypeDO> selectPage(ProductTypePageReqVO reqVO) {
        return selectPage(reqVO, new LambdaQueryWrapperX<ProductTypeDO>()
                .likeIfPresent(ProductTypeDO::getName, reqVO.getName())
                .eqIfPresent(ProductTypeDO::getTitle, reqVO.getTitle())
                .eqIfPresent(ProductTypeDO::getSubtitle, reqVO.getSubtitle())
                .eqIfPresent(ProductTypeDO::getSellingPoint, reqVO.getSellingPoint())
                .betweenIfPresent(ProductTypeDO::getCreateTime, reqVO.getCreateTime())
                .orderByDesc(ProductTypeDO::getId));
    }

    default ProductTypeDO selectByName(String name) {
        return selectOne(ProductTypeDO::getName, name);
    }

}