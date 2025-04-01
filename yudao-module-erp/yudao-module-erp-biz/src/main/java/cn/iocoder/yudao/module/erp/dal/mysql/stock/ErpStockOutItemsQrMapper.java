package cn.iocoder.yudao.module.erp.dal.mysql.stock;

import java.util.*;

import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.mybatis.core.query.LambdaQueryWrapperX;
import cn.iocoder.yudao.framework.mybatis.core.mapper.BaseMapperX;
import cn.iocoder.yudao.module.erp.controller.admin.stock.vo.stock.ErpStockOutItemsQrPageReqVO;

import cn.iocoder.yudao.module.erp.dal.dataobject.stock.ErpStockOutItemsQrDO;
import org.apache.ibatis.annotations.Mapper;


/**
 * ERP 其它出库项二维码 Mapper
 *
 * @author 管理员
 */
@Mapper
public interface ErpStockOutItemsQrMapper extends BaseMapperX<ErpStockOutItemsQrDO> {

    default PageResult<ErpStockOutItemsQrDO> selectPage(ErpStockOutItemsQrPageReqVO reqVO) {
        return selectPage(reqVO, new LambdaQueryWrapperX<ErpStockOutItemsQrDO>()
                .eqIfPresent(ErpStockOutItemsQrDO::getQr, reqVO.getQr())
                .eqIfPresent(ErpStockOutItemsQrDO::getOutId, reqVO.getOutId())
                .eqIfPresent(ErpStockOutItemsQrDO::getOrderItemId, reqVO.getOrderItemId())
                .eqIfPresent(ErpStockOutItemsQrDO::getOutItemId, reqVO.getOutItemId())
                .eqIfPresent(ErpStockOutItemsQrDO::getWarehouseId, reqVO.getWarehouseId())
                .eqIfPresent(ErpStockOutItemsQrDO::getWarehouseLocationId, reqVO.getWarehouseLocationId())
                .eqIfPresent(ErpStockOutItemsQrDO::getProductId, reqVO.getProductId())
                .eqIfPresent(ErpStockOutItemsQrDO::getProductUnitId, reqVO.getProductUnitId())
                .eqIfPresent(ErpStockOutItemsQrDO::getProductPrice, reqVO.getProductPrice())
                .eqIfPresent(ErpStockOutItemsQrDO::getCount, reqVO.getCount())
                .eqIfPresent(ErpStockOutItemsQrDO::getTotalPrice, reqVO.getTotalPrice())
                .eqIfPresent(ErpStockOutItemsQrDO::getTaxPercent, reqVO.getTaxPercent())
                .eqIfPresent(ErpStockOutItemsQrDO::getTaxPrice, reqVO.getTaxPrice())
                .eqIfPresent(ErpStockOutItemsQrDO::getRemark, reqVO.getRemark())
                .betweenIfPresent(ErpStockOutItemsQrDO::getCreateTime, reqVO.getCreateTime())
                .orderByDesc(ErpStockOutItemsQrDO::getId));
    }

}