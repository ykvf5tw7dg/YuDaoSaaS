package cn.iocoder.yudao.module.erp.dal.mysql.stockrecordqr;

import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.mybatis.core.query.LambdaQueryWrapperX;
import cn.iocoder.yudao.framework.mybatis.core.mapper.BaseMapperX;
import cn.iocoder.yudao.module.erp.controller.admin.stock.vo.stock.ErpStockRecordQrPageReqVO;
import cn.iocoder.yudao.module.erp.dal.dataobject.stockrecordqr.ErpStockRecordQrDO;
import org.apache.ibatis.annotations.Mapper;

/**
 * ERP 产品库存明细二维码 Mapper
 *
 * @author 管理员
 */
@Mapper
public interface ErpStockRecordQrMapper extends BaseMapperX<ErpStockRecordQrDO> {

    default PageResult<ErpStockRecordQrDO> selectPage(ErpStockRecordQrPageReqVO reqVO) {
        return selectPage(reqVO, new LambdaQueryWrapperX<ErpStockRecordQrDO>()
                .eqIfPresent(ErpStockRecordQrDO::getRecordId, reqVO.getRecordId())
                .eqIfPresent(ErpStockRecordQrDO::getProductId, reqVO.getProductId())
                .eqIfPresent(ErpStockRecordQrDO::getWarehouseId, reqVO.getWarehouseId())
                .eqIfPresent(ErpStockRecordQrDO::getWarehouseLocationId, reqVO.getWarehouseLocationId())
                .eqIfPresent(ErpStockRecordQrDO::getBizType, reqVO.getBizType())
                .eqIfPresent(ErpStockRecordQrDO::getBizId, reqVO.getBizId())
                .eqIfPresent(ErpStockRecordQrDO::getBizItemId, reqVO.getBizItemId())
                .eqIfPresent(ErpStockRecordQrDO::getBizNo, reqVO.getBizNo())
                .betweenIfPresent(ErpStockRecordQrDO::getCreateTime, reqVO.getCreateTime())
                .orderByDesc(ErpStockRecordQrDO::getId));
    }

}