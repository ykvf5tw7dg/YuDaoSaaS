package cn.iocoder.yudao.module.erp.dal.mysql.purchase;

import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.mybatis.core.query.LambdaQueryWrapperX;
import cn.iocoder.yudao.framework.mybatis.core.mapper.BaseMapperX;
import cn.iocoder.yudao.module.erp.controller.admin.purchase.vo.in.ErpPurchaseInItemsQrPageReqVO;
import cn.iocoder.yudao.module.erp.dal.dataobject.purchase.ErpPurchaseInItemDO;
import cn.iocoder.yudao.module.erp.dal.dataobject.purchase.ErpPurchaseInItemsQrDO;
import org.apache.ibatis.annotations.Mapper;

/**
 * ERP 采购入库设备二维码 Mapper
 *
 * @author 管理员
 */
@Mapper
public interface ErpPurchaseInItemsQrMapper extends BaseMapperX<ErpPurchaseInItemsQrDO> {

    default int deleteByInId(Long inId) {
        return delete(ErpPurchaseInItemsQrDO::getInId, inId);
    }

    default PageResult<ErpPurchaseInItemsQrDO> selectPage(ErpPurchaseInItemsQrPageReqVO reqVO) {
        return selectPage(reqVO, new LambdaQueryWrapperX<ErpPurchaseInItemsQrDO>()
                .eqIfPresent(ErpPurchaseInItemsQrDO::getQr, reqVO.getQr())
                .eqIfPresent(ErpPurchaseInItemsQrDO::getInId, reqVO.getInId())
                .eqIfPresent(ErpPurchaseInItemsQrDO::getOrderItemId, reqVO.getOrderItemId())
                .eqIfPresent(ErpPurchaseInItemsQrDO::getOrderInItemId, reqVO.getOrderInItemId())
                .eqIfPresent(ErpPurchaseInItemsQrDO::getWarehouseId, reqVO.getWarehouseId())
                .eqIfPresent(ErpPurchaseInItemsQrDO::getProductId, reqVO.getProductId())
                .eqIfPresent(ErpPurchaseInItemsQrDO::getProductUnitId, reqVO.getProductUnitId())
                .eqIfPresent(ErpPurchaseInItemsQrDO::getProductPrice, reqVO.getProductPrice())
                .eqIfPresent(ErpPurchaseInItemsQrDO::getTaxPercent, reqVO.getTaxPercent())
                .eqIfPresent(ErpPurchaseInItemsQrDO::getTaxPrice, reqVO.getTaxPrice())
                .eqIfPresent(ErpPurchaseInItemsQrDO::getRemark, reqVO.getRemark())
                .betweenIfPresent(ErpPurchaseInItemsQrDO::getCreateTime, reqVO.getCreateTime())
                .orderByDesc(ErpPurchaseInItemsQrDO::getId));
    }

}