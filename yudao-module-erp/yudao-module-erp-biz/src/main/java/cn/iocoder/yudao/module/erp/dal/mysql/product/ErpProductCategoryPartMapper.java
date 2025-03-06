package cn.iocoder.yudao.module.erp.dal.mysql.product;

import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.mybatis.core.query.LambdaQueryWrapperX;
import cn.iocoder.yudao.framework.mybatis.core.mapper.BaseMapperX;
import cn.iocoder.yudao.module.erp.controller.admin.product.vo.category.ErpProductCategoryPartPageReqVO;
import cn.iocoder.yudao.module.erp.dal.dataobject.product.ErpProductCategoryPartDO;
import org.apache.ibatis.annotations.Mapper;

/**
 * ERP 产品分类部位 Mapper
 *
 * @author 管理员
 */
@Mapper
public interface ErpProductCategoryPartMapper extends BaseMapperX<ErpProductCategoryPartDO> {

    default PageResult<ErpProductCategoryPartDO> selectPage(ErpProductCategoryPartPageReqVO reqVO) {
        return selectPage(reqVO, new LambdaQueryWrapperX<ErpProductCategoryPartDO>()
                .eqIfPresent(ErpProductCategoryPartDO::getProductCategoryId, reqVO.getProductCategoryId())
                .eqIfPresent(ErpProductCategoryPartDO::getProductFaultPart, reqVO.getProductFaultPart())
                .betweenIfPresent(ErpProductCategoryPartDO::getCreateTime, reqVO.getCreateTime())
                .orderByDesc(ErpProductCategoryPartDO::getId));
    }

}