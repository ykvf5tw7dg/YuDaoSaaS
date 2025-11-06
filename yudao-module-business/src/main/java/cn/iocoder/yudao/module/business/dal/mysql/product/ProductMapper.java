package cn.iocoder.yudao.module.business.dal.mysql.product;

import java.util.*;

import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.mybatis.core.query.LambdaQueryWrapperX;
import cn.iocoder.yudao.framework.mybatis.core.mapper.BaseMapperX;
import cn.iocoder.yudao.module.business.dal.dataobject.product.ProductDO;
import org.apache.ibatis.annotations.Mapper;

import com.baomidou.mybatisplus.core.conditions.update.UpdateWrapper;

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
                .eqIfPresent(ProductDO::getStatus, reqVO.getStatus())
                .orderByDesc(ProductDO::getId));
    }

    int deleteByIdPerm(Long id);

    int deleteByIdsPerm(Collection<Long> idList);

    default int batchUpdateStatus(List<Long> ids, Integer status) {
        return update(new UpdateWrapper<ProductDO>()
                .set("status", status)
                .in("id", ids));
    }

    /**
     * 根据ID列表查询商品列表
     *
     * @param ids ID列表
     * @return 商品列表
     */
    default List<ProductDO> selectListByIds(List<Long> ids) {
        // 查询sku关联的商品ID
        return selectList(new LambdaQueryWrapperX<ProductDO>()
            .inIfPresent(ProductDO::getId, ids));
    }

    /**
     * 根据别名查询商品
     * 别名为商家名+商品编码
     * @param aliasName 别名
     * @return 商品
     */
    default ProductDO selectByAliasName(String aliasName) {
        return selectOne(ProductDO::getAliasName, aliasName);
    }

    /**
     * 根据hash查询商品
     * @param hash hash
     * @return 商品
     */
    default ProductDO selectByHash(String hash) {
        return selectOne(ProductDO::getHash, hash);
    }
}