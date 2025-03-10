package cn.iocoder.yudao.module.erp.dal.mysql.product;

import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.mybatis.core.query.LambdaQueryWrapperX;
import cn.iocoder.yudao.framework.mybatis.core.mapper.BaseMapperX;
import cn.iocoder.yudao.module.erp.controller.admin.product.vo.properties.value.ErpProductCategoryPropertiesValuePageReqVO;
import cn.iocoder.yudao.module.erp.dal.dataobject.product.ErpProductCategoryPropertiesValueDO;
import org.apache.ibatis.annotations.Mapper;

/**
 * ERP 产品分类属性值 Mapper
 *
 * @author 管理员
 */
@Mapper
public interface ErpProductCategoryPropertiesValueMapper extends BaseMapperX<ErpProductCategoryPropertiesValueDO> {

    default PageResult<ErpProductCategoryPropertiesValueDO> selectPage(ErpProductCategoryPropertiesValuePageReqVO reqVO) {
        return selectPage(reqVO, new LambdaQueryWrapperX<ErpProductCategoryPropertiesValueDO>()
                .eqIfPresent(ErpProductCategoryPropertiesValueDO::getProductCategoryPropertiesId, reqVO.getProductCategoryPropertiesId())
                .likeIfPresent(ErpProductCategoryPropertiesValueDO::getProductCategoryPropertiesValue, reqVO.getProductCategoryPropertiesValue())
                .betweenIfPresent(ErpProductCategoryPropertiesValueDO::getCreateTime, reqVO.getCreateTime())
                .orderByDesc(ErpProductCategoryPropertiesValueDO::getId));
    }

}