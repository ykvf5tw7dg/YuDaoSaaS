package cn.iocoder.yudao.module.erp.dal.mysql.stock;

import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.mybatis.core.query.LambdaQueryWrapperX;
import cn.iocoder.yudao.framework.mybatis.core.mapper.BaseMapperX;
import cn.iocoder.yudao.module.erp.controller.admin.stock.vo.stock.ErpStockCheckItemQrPageReqVO;
import cn.iocoder.yudao.module.erp.dal.dataobject.stock.ErpStockCheckItemQrDO;
import org.apache.ibatis.annotations.Mapper;

/**
 * ERP 库存盘点项二维码 Mapper
 *
 * @author 管理员
 */
@Mapper
public interface ErpStockCheckItemQrMapper extends BaseMapperX<ErpStockCheckItemQrDO> {

    default PageResult<ErpStockCheckItemQrDO> selectPage(ErpStockCheckItemQrPageReqVO reqVO) {
        return selectPage(reqVO, new LambdaQueryWrapperX<ErpStockCheckItemQrDO>()
                .eqIfPresent(ErpStockCheckItemQrDO::getCheckId, reqVO.getCheckId())
                .eqIfPresent(ErpStockCheckItemQrDO::getCheckItemId, reqVO.getCheckItemId())
                .eqIfPresent(ErpStockCheckItemQrDO::getWarehouseId, reqVO.getWarehouseId())
                .eqIfPresent(ErpStockCheckItemQrDO::getWarehouseLocationId, reqVO.getWarehouseLocationId())
                .eqIfPresent(ErpStockCheckItemQrDO::getProductId, reqVO.getProductId())
                .eqIfPresent(ErpStockCheckItemQrDO::getProductUnitId, reqVO.getProductUnitId())
                .eqIfPresent(ErpStockCheckItemQrDO::getProductPrice, reqVO.getProductPrice())
                .eqIfPresent(ErpStockCheckItemQrDO::getStockCount, reqVO.getStockCount())
                .eqIfPresent(ErpStockCheckItemQrDO::getActualCount, reqVO.getActualCount())
                .eqIfPresent(ErpStockCheckItemQrDO::getCount, reqVO.getCount())
                .eqIfPresent(ErpStockCheckItemQrDO::getTotalPrice, reqVO.getTotalPrice())
                .eqIfPresent(ErpStockCheckItemQrDO::getRemark, reqVO.getRemark())
                .betweenIfPresent(ErpStockCheckItemQrDO::getCreateTime, reqVO.getCreateTime())
                .orderByDesc(ErpStockCheckItemQrDO::getId));
    }

}