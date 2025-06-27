package cn.iocoder.yudao.module.business.dal.mysql.product;

import java.util.*;

import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.mybatis.core.query.LambdaQueryWrapperX;
import cn.iocoder.yudao.framework.mybatis.core.mapper.BaseMapperX;
import cn.iocoder.yudao.module.business.dal.dataobject.product.ProductDO;
import org.apache.ibatis.annotations.Mapper;
import cn.iocoder.yudao.module.business.controller.admin.product.vo.*;

/**
 * 产品管理 Mapper
 *
 * @author 德鲁艾萌
 */
@Mapper
public interface ProductMapper extends BaseMapperX<ProductDO> {

    default PageResult<ProductDO> selectPage(ProductPageReqVO reqVO) {
        return selectPage(reqVO, new LambdaQueryWrapperX<ProductDO>()
                .likeIfPresent(ProductDO::getName, reqVO.getName())
                .likeIfPresent(ProductDO::getAliasName, reqVO.getAliasName())
                .eqIfPresent(ProductDO::getHash, reqVO.getHash())
                .eqIfPresent(ProductDO::getType, reqVO.getType())
                .eqIfPresent(ProductDO::getNoteImages, reqVO.getNoteImages())
                .betweenIfPresent(ProductDO::getCreateTime, reqVO.getCreateTime())
                .orderByDesc(ProductDO::getId));
    }

    int deleteByIdPerm(Long id);

    int deleteByIdsPerm(Collection<Long> idList);
}