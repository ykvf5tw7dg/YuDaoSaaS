package cn.iocoder.yudao.module.shop.dal.mysql.sale;

import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.mybatis.core.mapper.BaseMapperX;
import cn.iocoder.yudao.framework.mybatis.core.query.LambdaQueryWrapperX;
import cn.iocoder.yudao.module.shop.controller.admin.sale.vo.ShopSaleOrderPageReqVO;
import cn.iocoder.yudao.module.shop.dal.dataobject.sale.ShopSaleOrderDO;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;
import org.springframework.util.StringUtils;

/**
 * 出售订单 Mapper。
 */
@Mapper
public interface ShopSaleOrderMapper extends BaseMapperX<ShopSaleOrderDO> {

    @Select("""
            SELECT no FROM shop_sale_order
            WHERE no LIKE CONCAT(#{prefix}, '-%')
              AND deleted = 0
            ORDER BY no DESC
            LIMIT 1
            """)
    String selectLastNoByPrefix(@Param("prefix") String prefix);

    /**
     * 分页查询出售订单。
     *
     * @param reqVO 出售订单分页查询条件
     * @return 出售订单分页
     */
    default PageResult<ShopSaleOrderDO> selectPage(ShopSaleOrderPageReqVO reqVO) {
        LambdaQueryWrapperX<ShopSaleOrderDO> queryWrapper = new LambdaQueryWrapperX<ShopSaleOrderDO>()
                .likeIfPresent(ShopSaleOrderDO::getNo, reqVO.getNo())
                .eqIfPresent(ShopSaleOrderDO::getStatus, reqVO.getStatus())
                .betweenIfPresent(ShopSaleOrderDO::getOrderTime, reqVO.getOrderTime())
                .orderByDesc(ShopSaleOrderDO::getId);
        if (StringUtils.hasText(reqVO.getMemberKeyword())) {
            queryWrapper.and(wrapper -> wrapper.like(ShopSaleOrderDO::getMemberNameSnapshot, reqVO.getMemberKeyword())
                    .or()
                    .like(ShopSaleOrderDO::getMemberMobileSnapshot, reqVO.getMemberKeyword()));
        }
        return selectPage(reqVO, queryWrapper);
    }

}
