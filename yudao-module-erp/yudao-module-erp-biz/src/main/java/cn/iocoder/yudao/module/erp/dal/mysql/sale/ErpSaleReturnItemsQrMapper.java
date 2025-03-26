package cn.iocoder.yudao.module.erp.dal.mysql.sale;

import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.mybatis.core.query.LambdaQueryWrapperX;
import cn.iocoder.yudao.framework.mybatis.core.mapper.BaseMapperX;
import cn.iocoder.yudao.module.erp.controller.admin.sale.vo.returns.ErpSaleReturnItemsQrPageReqVO;
import cn.iocoder.yudao.module.erp.dal.dataobject.sale.ErpSaleReturnItemsQrDO;
import org.apache.ibatis.annotations.Mapper;

/**
 * ERP 销售退货二维码 Mapper
 *
 * @author 管理员
 */
@Mapper
public interface ErpSaleReturnItemsQrMapper extends BaseMapperX<ErpSaleReturnItemsQrDO> {

    default PageResult<ErpSaleReturnItemsQrDO> selectPage(ErpSaleReturnItemsQrPageReqVO reqVO) {
        return selectPage(reqVO, new LambdaQueryWrapperX<ErpSaleReturnItemsQrDO>()
                .eqIfPresent(ErpSaleReturnItemsQrDO::getQr, reqVO.getQr())
                .eqIfPresent(ErpSaleReturnItemsQrDO::getOutId, reqVO.getOutId())
                .eqIfPresent(ErpSaleReturnItemsQrDO::getOrderItemId, reqVO.getOrderItemId())
                .eqIfPresent(ErpSaleReturnItemsQrDO::getReturnItemId, reqVO.getReturnItemId())
                .eqIfPresent(ErpSaleReturnItemsQrDO::getWarehouseId, reqVO.getWarehouseId())
                .eqIfPresent(ErpSaleReturnItemsQrDO::getWarehouseLocationId, reqVO.getWarehouseLocationId())
                .eqIfPresent(ErpSaleReturnItemsQrDO::getProductId, reqVO.getProductId())
                .likeIfPresent(ErpSaleReturnItemsQrDO::getRemark, reqVO.getRemark())
                .betweenIfPresent(ErpSaleReturnItemsQrDO::getCreateTime, reqVO.getCreateTime())
                .orderByDesc(ErpSaleReturnItemsQrDO::getId));
    }

}