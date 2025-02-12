package cn.iocoder.yudao.module.erp.dal.mysql.product;

import java.util.*;

import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.mybatis.core.query.LambdaQueryWrapperX;
import cn.iocoder.yudao.framework.mybatis.core.mapper.BaseMapperX;
import cn.iocoder.yudao.module.erp.controller.admin.product.vo.ErpProductCategoryFaultPageReqVO;
import cn.iocoder.yudao.module.erp.dal.dataobject.product.ErpProductCategoryFaultDO;
import org.apache.ibatis.annotations.Mapper;

/**
 * ERP 产品分类故障 Mapper
 *
 * @author Panda
 */
@Mapper
public interface ErpProductCategoryFaultMapper extends BaseMapperX<ErpProductCategoryFaultDO> {

    default PageResult<ErpProductCategoryFaultDO> selectPage(ErpProductCategoryFaultPageReqVO reqVO) {
        return selectPage(reqVO, new LambdaQueryWrapperX<ErpProductCategoryFaultDO>()
                .eqIfPresent(ErpProductCategoryFaultDO::getProductCategoryId, reqVO.getProductCategoryId())
                .eqIfPresent(ErpProductCategoryFaultDO::getProductFaultPart, reqVO.getProductFaultPart())
                .eqIfPresent(ErpProductCategoryFaultDO::getProductFault, reqVO.getProductFault())
                .betweenIfPresent(ErpProductCategoryFaultDO::getCreateTime, reqVO.getCreateTime())
                .eqIfPresent(ErpProductCategoryFaultDO::getIfAffectSale, reqVO.getIfAffectSale())
                .eqIfPresent(ErpProductCategoryFaultDO::getAffectSalePercentage, reqVO.getAffectSalePercentage())
                .eqIfPresent(ErpProductCategoryFaultDO::getAffectSaleMoney, reqVO.getAffectSaleMoney())
                .eqIfPresent(ErpProductCategoryFaultDO::getIfAffectRecycle, reqVO.getIfAffectRecycle())
                .eqIfPresent(ErpProductCategoryFaultDO::getAffectRecyclePercentage, reqVO.getAffectRecyclePercentage())
                .eqIfPresent(ErpProductCategoryFaultDO::getAffectRecycleMoney, reqVO.getAffectRecycleMoney())
                .orderByDesc(ErpProductCategoryFaultDO::getId));
    }

}