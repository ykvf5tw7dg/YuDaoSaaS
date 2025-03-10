package cn.iocoder.yudao.module.erp.dal.mysql.product;

import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.mybatis.core.query.LambdaQueryWrapperX;
import cn.iocoder.yudao.framework.mybatis.core.mapper.BaseMapperX;
import cn.iocoder.yudao.module.erp.controller.admin.product.vo.properties.ErpProductCategoryPropertiesCategoryMapPageReqVO;
import cn.iocoder.yudao.module.erp.dal.dataobject.product.ErpProductCategoryPropertiesCategoryMapDO;
import org.apache.ibatis.annotations.Mapper;

/**
 * ERP 产品分类属性绑定 Mapper
 *
 * @author 管理员
 */
@Mapper
public interface ErpProductCategoryPropertiesCategoryMapMapper extends BaseMapperX<ErpProductCategoryPropertiesCategoryMapDO> {

    default PageResult<ErpProductCategoryPropertiesCategoryMapDO> selectPage(ErpProductCategoryPropertiesCategoryMapPageReqVO reqVO) {
        return selectPage(reqVO, new LambdaQueryWrapperX<ErpProductCategoryPropertiesCategoryMapDO>()
                .eqIfPresent(ErpProductCategoryPropertiesCategoryMapDO::getProductCategoryPropertiesId, reqVO.getProductCategoryPropertiesId())
                .eqIfPresent(ErpProductCategoryPropertiesCategoryMapDO::getProductCategoryId, reqVO.getProductCategoryId())
                .eqIfPresent(ErpProductCategoryPropertiesCategoryMapDO::getProductCategoryPropertiesValue, reqVO.getProductCategoryPropertiesValue())
                .betweenIfPresent(ErpProductCategoryPropertiesCategoryMapDO::getCreateTime, reqVO.getCreateTime())
                .orderByDesc(ErpProductCategoryPropertiesCategoryMapDO::getId));
    }

}