package cn.iocoder.yudao.module.shop.dal.mysql.supplier;

import com.baomidou.mybatisplus.core.conditions.update.LambdaUpdateWrapper;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.mybatis.core.mapper.BaseMapperX;
import cn.iocoder.yudao.framework.mybatis.core.query.LambdaQueryWrapperX;
import cn.iocoder.yudao.module.shop.controller.admin.supplier.vo.ShopSupplierPageReqVO;
import cn.iocoder.yudao.module.shop.dal.dataobject.supplier.ShopSupplierDO;
import org.apache.ibatis.annotations.Mapper;
import org.springframework.util.StringUtils;

import java.math.BigDecimal;

/**
 * 供应商 Mapper。
 */
@Mapper
public interface ShopSupplierMapper extends BaseMapperX<ShopSupplierDO> {

    /**
     * 分页查询供应商。
     *
     * @param reqVO 供应商分页查询条件
     * @return 供应商分页
     */
    default PageResult<ShopSupplierDO> selectPage(ShopSupplierPageReqVO reqVO) {
        LambdaQueryWrapperX<ShopSupplierDO> queryWrapper = new LambdaQueryWrapperX<ShopSupplierDO>()
                .eqIfPresent(ShopSupplierDO::getStatus, reqVO.getStatus())
                .orderByDesc(ShopSupplierDO::getId);
        if (StringUtils.hasText(reqVO.getKeyword())) {
            queryWrapper.and(wrapper -> wrapper.like(ShopSupplierDO::getName, reqVO.getKeyword())
                    .or()
                    .like(ShopSupplierDO::getPhone, reqVO.getKeyword()));
        }
        return selectPage(reqVO, queryWrapper);
    }

    default int adjustAmounts(Long id, BigDecimal totalPurchaseDelta, BigDecimal debtDelta) {
        return update(null, new LambdaUpdateWrapper<ShopSupplierDO>()
                .eq(ShopSupplierDO::getId, id)
                .setSql("`total_purchase_amount` = GREATEST(`total_purchase_amount` + "
                        + toSqlDecimal(totalPurchaseDelta) + ", 0)")
                .setSql("`debt_amount` = GREATEST(`debt_amount` + " + toSqlDecimal(debtDelta) + ", 0)"));
    }

    private static String toSqlDecimal(BigDecimal value) {
        return (value == null ? BigDecimal.ZERO : value).toPlainString();
    }

}
