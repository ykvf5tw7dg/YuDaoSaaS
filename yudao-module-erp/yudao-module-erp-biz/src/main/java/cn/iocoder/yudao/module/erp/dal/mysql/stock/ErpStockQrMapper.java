package cn.iocoder.yudao.module.erp.dal.mysql.stock;

import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.mybatis.core.query.LambdaQueryWrapperX;
import cn.iocoder.yudao.framework.mybatis.core.mapper.BaseMapperX;
import cn.iocoder.yudao.module.erp.controller.admin.stock.vo.stock.ErpStockQrPageReqVO;
import cn.iocoder.yudao.module.erp.dal.dataobject.stock.ErpStockQrDO;
import org.apache.ibatis.annotations.Mapper;

/**
 * ERP 产品库存二维码 Mapper
 *
 * @author 管理员
 */
@Mapper
public interface ErpStockQrMapper extends BaseMapperX<ErpStockQrDO> {

    default PageResult<ErpStockQrDO> selectPage(ErpStockQrPageReqVO reqVO) {
        return selectPage(reqVO, new LambdaQueryWrapperX<ErpStockQrDO>()
                .likeIfPresent(ErpStockQrDO::getQr, reqVO.getQr())
                .eqIfPresent(ErpStockQrDO::getProductId, reqVO.getProductId())
                .eqIfPresent(ErpStockQrDO::getWarehouseId, reqVO.getWarehouseId())
                .betweenIfPresent(ErpStockQrDO::getCreateTime, reqVO.getCreateTime())
                .orderByDesc(ErpStockQrDO::getId));
    }

}