package cn.iocoder.yudao.module.erp.dal.mysql.stock;

import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.mybatis.core.query.LambdaQueryWrapperX;
import cn.iocoder.yudao.framework.mybatis.core.mapper.BaseMapperX;
import cn.iocoder.yudao.module.erp.controller.admin.stock.vo.move.ErpStockMoveItemQrPageReqVO;
import cn.iocoder.yudao.module.erp.dal.dataobject.stock.ErpStockMoveItemQrDO;
import org.apache.ibatis.annotations.Mapper;

/**
 * ERP 库存调拨项二维码 Mapper
 *
 * @author 管理员
 */
@Mapper
public interface ErpStockMoveItemQrMapper extends BaseMapperX<ErpStockMoveItemQrDO> {

    default PageResult<ErpStockMoveItemQrDO> selectPage(ErpStockMoveItemQrPageReqVO reqVO) {
        return selectPage(reqVO, new LambdaQueryWrapperX<ErpStockMoveItemQrDO>()
                .eqIfPresent(ErpStockMoveItemQrDO::getQr, reqVO.getQr())
                .eqIfPresent(ErpStockMoveItemQrDO::getMoveId, reqVO.getMoveId())
                .eqIfPresent(ErpStockMoveItemQrDO::getFromWarehouseId, reqVO.getFromWarehouseId())
                .eqIfPresent(ErpStockMoveItemQrDO::getFromWarehouseLocationId, reqVO.getFromWarehouseLocationId())
                .eqIfPresent(ErpStockMoveItemQrDO::getToWarehouseId, reqVO.getToWarehouseId())
                .eqIfPresent(ErpStockMoveItemQrDO::getToWarehouseLocationId, reqVO.getToWarehouseLocationId())
                .eqIfPresent(ErpStockMoveItemQrDO::getProductId, reqVO.getProductId())
                .eqIfPresent(ErpStockMoveItemQrDO::getProductUnitId, reqVO.getProductUnitId())
                .eqIfPresent(ErpStockMoveItemQrDO::getProductPrice, reqVO.getProductPrice())
                .eqIfPresent(ErpStockMoveItemQrDO::getCount, reqVO.getCount())
                .eqIfPresent(ErpStockMoveItemQrDO::getTotalPrice, reqVO.getTotalPrice())
                .eqIfPresent(ErpStockMoveItemQrDO::getRemark, reqVO.getRemark())
                .betweenIfPresent(ErpStockMoveItemQrDO::getCreateTime, reqVO.getCreateTime())
                .orderByDesc(ErpStockMoveItemQrDO::getId));
    }

}