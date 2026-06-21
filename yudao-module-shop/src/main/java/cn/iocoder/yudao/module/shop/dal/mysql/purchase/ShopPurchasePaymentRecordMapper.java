package cn.iocoder.yudao.module.shop.dal.mysql.purchase;

import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.mybatis.core.mapper.BaseMapperX;
import cn.iocoder.yudao.framework.mybatis.core.query.LambdaQueryWrapperX;
import cn.iocoder.yudao.module.shop.controller.admin.purchase.vo.ShopPurchasePaymentPageReqVO;
import cn.iocoder.yudao.module.shop.dal.dataobject.purchase.ShopPurchasePaymentRecordDO;
import org.apache.ibatis.annotations.Mapper;

/**
 * 进货还款记录 Mapper。
 */
@Mapper
public interface ShopPurchasePaymentRecordMapper extends BaseMapperX<ShopPurchasePaymentRecordDO> {

    /**
     * 分页查询进货还款记录。
     *
     * @param reqVO 进货还款分页查询条件
     * @return 进货还款分页
     */
    default PageResult<ShopPurchasePaymentRecordDO> selectPage(ShopPurchasePaymentPageReqVO reqVO) {
        return selectPage(reqVO, new LambdaQueryWrapperX<ShopPurchasePaymentRecordDO>()
                .eqIfPresent(ShopPurchasePaymentRecordDO::getPurchaseOrderId, reqVO.getPurchaseOrderId())
                .eqIfPresent(ShopPurchasePaymentRecordDO::getSupplierId, reqVO.getSupplierId())
                .betweenIfPresent(ShopPurchasePaymentRecordDO::getPaymentTime, reqVO.getPaymentTime())
                .orderByDesc(ShopPurchasePaymentRecordDO::getId));
    }

}
