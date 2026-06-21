package cn.iocoder.yudao.module.shop.dal.mysql.purchase;

import com.baomidou.mybatisplus.core.conditions.update.LambdaUpdateWrapper;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.mybatis.core.mapper.BaseMapperX;
import cn.iocoder.yudao.framework.mybatis.core.query.LambdaQueryWrapperX;
import cn.iocoder.yudao.module.shop.controller.admin.purchase.vo.ShopPurchaseOrderPageReqVO;
import cn.iocoder.yudao.module.shop.dal.dataobject.purchase.ShopPurchaseOrderDO;
import org.apache.ibatis.annotations.Mapper;

import java.math.BigDecimal;

/**
 * 进货记录 Mapper。
 */
@Mapper
public interface ShopPurchaseOrderMapper extends BaseMapperX<ShopPurchaseOrderDO> {

    /**
     * 分页查询进货单。
     *
     * @param reqVO 进货单分页查询条件
     * @return 进货单分页
     */
    default PageResult<ShopPurchaseOrderDO> selectPage(ShopPurchaseOrderPageReqVO reqVO) {
        return selectPage(reqVO, new LambdaQueryWrapperX<ShopPurchaseOrderDO>()
                .likeIfPresent(ShopPurchaseOrderDO::getNo, reqVO.getNo())
                .likeIfPresent(ShopPurchaseOrderDO::getSupplierNameSnapshot, reqVO.getSupplierKeyword())
                .eqIfPresent(ShopPurchaseOrderDO::getSupplierId, reqVO.getSupplierId())
                .eqIfPresent(ShopPurchaseOrderDO::getStatus, reqVO.getStatus())
                .betweenIfPresent(ShopPurchaseOrderDO::getPurchaseTime, reqVO.getPurchaseTime())
                .orderByDesc(ShopPurchaseOrderDO::getId));
    }

    default int adjustPaymentAmounts(Long id, BigDecimal paidDelta, Integer unpaidStatus, Integer paidStatus) {
        String paidDeltaSql = toSqlDecimal(paidDelta);
        String debtExpression = "GREATEST(`debt_amount` - " + paidDeltaSql + ", 0)";
        return update(null, new LambdaUpdateWrapper<ShopPurchaseOrderDO>()
                .eq(ShopPurchaseOrderDO::getId, id)
                .setSql("`paid_amount` = GREATEST(`paid_amount` + " + paidDeltaSql + ", 0)")
                .setSql("`debt_amount` = " + debtExpression)
                .setSql("`status` = CASE WHEN " + debtExpression + " > 0 THEN "
                        + unpaidStatus + " ELSE " + paidStatus + " END"));
    }

    private static String toSqlDecimal(BigDecimal value) {
        return (value == null ? BigDecimal.ZERO : value).toPlainString();
    }

}
