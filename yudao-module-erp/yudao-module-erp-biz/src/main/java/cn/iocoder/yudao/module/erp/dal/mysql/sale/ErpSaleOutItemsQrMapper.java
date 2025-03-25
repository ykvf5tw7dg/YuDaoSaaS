package cn.iocoder.yudao.module.erp.dal.mysql.sale;

import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.mybatis.core.query.LambdaQueryWrapperX;
import cn.iocoder.yudao.framework.mybatis.core.mapper.BaseMapperX;
import cn.iocoder.yudao.module.erp.controller.admin.sale.vo.out.ErpSaleOutItemsQrPageReqVO;
import cn.iocoder.yudao.module.erp.dal.dataobject.sale.ErpSaleOutItemDO;
import cn.iocoder.yudao.module.erp.dal.dataobject.sale.ErpSaleOutItemsQrDO;
import org.apache.ibatis.annotations.Mapper;

/**
 * ERP 销售出库项二维码 Mapper
 *
 * @author 管理员
 */
@Mapper
public interface ErpSaleOutItemsQrMapper extends BaseMapperX<ErpSaleOutItemsQrDO> {

    default PageResult<ErpSaleOutItemsQrDO> selectPage(ErpSaleOutItemsQrPageReqVO reqVO) {
        return selectPage(reqVO, new LambdaQueryWrapperX<ErpSaleOutItemsQrDO>()
                .eqIfPresent(ErpSaleOutItemsQrDO::getOutId, reqVO.getOutId())
                .eqIfPresent(ErpSaleOutItemsQrDO::getOrderItemId, reqVO.getOrderItemId())
                .eqIfPresent(ErpSaleOutItemsQrDO::getOutItemId, reqVO.getOutItemId())
                .eqIfPresent(ErpSaleOutItemsQrDO::getWarehouseId, reqVO.getWarehouseId())
                .eqIfPresent(ErpSaleOutItemsQrDO::getProductId, reqVO.getProductId())
                .eqIfPresent(ErpSaleOutItemsQrDO::getProductUnitId, reqVO.getProductUnitId())
                .eqIfPresent(ErpSaleOutItemsQrDO::getProductPrice, reqVO.getProductPrice())
                .eqIfPresent(ErpSaleOutItemsQrDO::getCount, reqVO.getCount())
                .eqIfPresent(ErpSaleOutItemsQrDO::getTotalPrice, reqVO.getTotalPrice())
                .eqIfPresent(ErpSaleOutItemsQrDO::getTaxPercent, reqVO.getTaxPercent())
                .eqIfPresent(ErpSaleOutItemsQrDO::getTaxPrice, reqVO.getTaxPrice())
                .eqIfPresent(ErpSaleOutItemsQrDO::getRemark, reqVO.getRemark())
                .betweenIfPresent(ErpSaleOutItemsQrDO::getCreateTime, reqVO.getCreateTime())
                .orderByDesc(ErpSaleOutItemsQrDO::getId));
    }
    default int deleteByOutId(Long outId) {
        return delete(ErpSaleOutItemsQrDO::getOutId, outId);
    }

}