package cn.iocoder.yudao.module.erp.dal.mysql.product;

import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.mybatis.core.query.LambdaQueryWrapperX;
import cn.iocoder.yudao.framework.mybatis.core.mapper.BaseMapperX;
import cn.iocoder.yudao.module.erp.controller.admin.product.vo.propertiesmap.ErpProductPropertiesMapPageReqVO;
import cn.iocoder.yudao.module.erp.dal.dataobject.product.ErpProductPropertiesMapDO;
import org.apache.ibatis.annotations.Mapper;

/**
 * ERP 产品属性映射 Mapper
 *
 * @author 管理员
 */
@Mapper
public interface ErpProductPropertiesMapMapper extends BaseMapperX<ErpProductPropertiesMapDO> {

    default PageResult<ErpProductPropertiesMapDO> selectPage(ErpProductPropertiesMapPageReqVO reqVO) {
        return selectPage(reqVO, new LambdaQueryWrapperX<ErpProductPropertiesMapDO>()
                .eqIfPresent(ErpProductPropertiesMapDO::getProductId, reqVO.getProductId())
                .eqIfPresent(ErpProductPropertiesMapDO::getProductCategoryPropertiesId, reqVO.getProductCategoryPropertiesId())
                .eqIfPresent(ErpProductPropertiesMapDO::getProductPropertiesProductId, reqVO.getProductPropertiesProductId())
                .eqIfPresent(ErpProductPropertiesMapDO::getProductCategoryPropertiesValue, reqVO.getProductCategoryPropertiesValue())
                .betweenIfPresent(ErpProductPropertiesMapDO::getCreateTime, reqVO.getCreateTime())
                .orderByDesc(ErpProductPropertiesMapDO::getId));
    }

}