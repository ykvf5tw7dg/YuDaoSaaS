package cn.iocoder.yudao.module.erp.dal.mysql.stock;

import java.util.*;

import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.mybatis.core.query.LambdaQueryWrapperX;
import cn.iocoder.yudao.framework.mybatis.core.mapper.BaseMapperX;

import cn.iocoder.yudao.module.erp.controller.admin.stock.vo.stock.ErpStockInItemsQrPageReqVO;
import cn.iocoder.yudao.module.erp.dal.dataobject.stock.ErpStockInItemsQrDO;
import org.apache.ibatis.annotations.Mapper;


/**
 * ERP 其它入库项二维码 Mapper
 *
 * @author 管理员
 */
@Mapper
public interface ErpStockInItemsQrMapper extends BaseMapperX<ErpStockInItemsQrDO> {

    default PageResult<ErpStockInItemsQrDO> selectPage(ErpStockInItemsQrPageReqVO reqVO) {
        return selectPage(reqVO, new LambdaQueryWrapperX<ErpStockInItemsQrDO>()
                .eqIfPresent(ErpStockInItemsQrDO::getQr, reqVO.getQr())
                .eqIfPresent(ErpStockInItemsQrDO::getInId, reqVO.getInId())
                .eqIfPresent(ErpStockInItemsQrDO::getOrderItemId, reqVO.getOrderItemId())
                .eqIfPresent(ErpStockInItemsQrDO::getOrderInItemId, reqVO.getOrderInItemId())
                .eqIfPresent(ErpStockInItemsQrDO::getWarehouseId, reqVO.getWarehouseId())
                .eqIfPresent(ErpStockInItemsQrDO::getWarehouseLocationId, reqVO.getWarehouseLocationId())
                .eqIfPresent(ErpStockInItemsQrDO::getProductId, reqVO.getProductId())
                .eqIfPresent(ErpStockInItemsQrDO::getProductUnitId, reqVO.getProductUnitId())
                .eqIfPresent(ErpStockInItemsQrDO::getProductPrice, reqVO.getProductPrice())
                .eqIfPresent(ErpStockInItemsQrDO::getTaxPercent, reqVO.getTaxPercent())
                .eqIfPresent(ErpStockInItemsQrDO::getTaxPrice, reqVO.getTaxPrice())
                .eqIfPresent(ErpStockInItemsQrDO::getRemark, reqVO.getRemark())
                .betweenIfPresent(ErpStockInItemsQrDO::getCreateTime, reqVO.getCreateTime())
                .orderByDesc(ErpStockInItemsQrDO::getId));
    }

}