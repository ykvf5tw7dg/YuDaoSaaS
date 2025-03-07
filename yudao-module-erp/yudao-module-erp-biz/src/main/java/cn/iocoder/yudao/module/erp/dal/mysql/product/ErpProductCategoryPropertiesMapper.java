package cn.iocoder.yudao.module.erp.dal.mysql.product;

import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.mybatis.core.query.LambdaQueryWrapperX;
import cn.iocoder.yudao.framework.mybatis.core.mapper.BaseMapperX;
import cn.iocoder.yudao.module.erp.controller.admin.product.vo.category.ErpProductCategoryPropertiesPageReqVO;
import cn.iocoder.yudao.module.erp.dal.dataobject.product.ErpProductCategoryPropertiesDO;
import org.apache.ibatis.annotations.Mapper;

/**
 * ERP 产品分类属性 Mapper
 *
 * @author Panda
 */
@Mapper
public interface ErpProductCategoryPropertiesMapper extends BaseMapperX<ErpProductCategoryPropertiesDO> {

    default PageResult<ErpProductCategoryPropertiesDO> selectPage(ErpProductCategoryPropertiesPageReqVO reqVO) {
        return selectPage(reqVO, new LambdaQueryWrapperX<ErpProductCategoryPropertiesDO>()
                .eqIfPresent(ErpProductCategoryPropertiesDO::getProductCategoryId, reqVO.getProductCategoryId())
                .eqIfPresent(ErpProductCategoryPropertiesDO::getIfSingleProperty, reqVO.getIfSingleProperty())
                .eqIfPresent(ErpProductCategoryPropertiesDO::getProductPropertiesEn, reqVO.getProductPropertiesEn())
                .eqIfPresent(ErpProductCategoryPropertiesDO::getProductPropertiesCn, reqVO.getProductPropertiesCn())
                .eqIfPresent(ErpProductCategoryPropertiesDO::getIfRequired, reqVO.getIfRequired())
                .eqIfPresent(ErpProductCategoryPropertiesDO::getProductPropertiesCategory, reqVO.getProductPropertiesCategory())
                .eqIfPresent(ErpProductCategoryPropertiesDO::getIfSn, reqVO.getIfSn())
                .betweenIfPresent(ErpProductCategoryPropertiesDO::getCreateTime, reqVO.getCreateTime())
                .orderByDesc(ErpProductCategoryPropertiesDO::getId));
    }

}