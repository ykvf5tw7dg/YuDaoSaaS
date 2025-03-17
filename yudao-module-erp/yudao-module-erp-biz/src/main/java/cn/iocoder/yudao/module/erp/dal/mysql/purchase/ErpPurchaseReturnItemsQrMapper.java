package cn.iocoder.yudao.module.erp.dal.mysql.purchase;

import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.mybatis.core.query.LambdaQueryWrapperX;
import cn.iocoder.yudao.framework.mybatis.core.mapper.BaseMapperX;
import cn.iocoder.yudao.module.erp.controller.admin.purchase.vo.returns.ErpPurchaseReturnItemsQrPageReqVO;
import cn.iocoder.yudao.module.erp.dal.dataobject.purchase.ErpPurchaseReturnItemDO;
import cn.iocoder.yudao.module.erp.dal.dataobject.purchase.ErpPurchaseReturnItemsQrDO;
import org.apache.ibatis.annotations.Mapper;

/**
 * ERP 销售退货项二维码 Mapper
 *
 * @author 管理员
 */
@Mapper
public interface ErpPurchaseReturnItemsQrMapper extends BaseMapperX<ErpPurchaseReturnItemsQrDO> {

    default int deleteByReturnId(Long returnId) {
        return delete(ErpPurchaseReturnItemsQrDO::getReturnId, returnId);
    }

    default PageResult<ErpPurchaseReturnItemsQrDO> selectPage(ErpPurchaseReturnItemsQrPageReqVO reqVO) {
        return selectPage(reqVO, new LambdaQueryWrapperX<ErpPurchaseReturnItemsQrDO>()
                .eqIfPresent(ErpPurchaseReturnItemsQrDO::getQr, reqVO.getQr())
                .eqIfPresent(ErpPurchaseReturnItemsQrDO::getReturnId, reqVO.getReturnId())
                .eqIfPresent(ErpPurchaseReturnItemsQrDO::getOrderItemId, reqVO.getOrderItemId())
                .eqIfPresent(ErpPurchaseReturnItemsQrDO::getOrderReturnItemId, reqVO.getOrderReturnItemId())
                .eqIfPresent(ErpPurchaseReturnItemsQrDO::getWarehouseId, reqVO.getWarehouseId())
                .eqIfPresent(ErpPurchaseReturnItemsQrDO::getProductId, reqVO.getProductId())
                .eqIfPresent(ErpPurchaseReturnItemsQrDO::getProductUnitId, reqVO.getProductUnitId())
                .eqIfPresent(ErpPurchaseReturnItemsQrDO::getProductPrice, reqVO.getProductPrice())
                .eqIfPresent(ErpPurchaseReturnItemsQrDO::getTaxPercent, reqVO.getTaxPercent())
                .eqIfPresent(ErpPurchaseReturnItemsQrDO::getTaxPrice, reqVO.getTaxPrice())
                .eqIfPresent(ErpPurchaseReturnItemsQrDO::getRemark, reqVO.getRemark())
                .betweenIfPresent(ErpPurchaseReturnItemsQrDO::getCreateTime, reqVO.getCreateTime())
                .orderByDesc(ErpPurchaseReturnItemsQrDO::getId));
    }

}