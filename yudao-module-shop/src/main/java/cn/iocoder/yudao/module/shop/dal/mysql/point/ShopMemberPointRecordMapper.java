package cn.iocoder.yudao.module.shop.dal.mysql.point;

import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.mybatis.core.mapper.BaseMapperX;
import cn.iocoder.yudao.framework.mybatis.core.query.LambdaQueryWrapperX;
import cn.iocoder.yudao.module.shop.controller.admin.point.vo.ShopMemberPointRecordPageReqVO;
import cn.iocoder.yudao.module.shop.dal.dataobject.point.ShopMemberPointRecordDO;
import org.apache.ibatis.annotations.Mapper;

/**
 * 会员积分流水 Mapper。
 */
@Mapper
public interface ShopMemberPointRecordMapper extends BaseMapperX<ShopMemberPointRecordDO> {

    /**
     * 分页查询会员积分流水。
     *
     * @param reqVO 积分流水分页查询条件
     * @return 积分流水分页
     */
    default PageResult<ShopMemberPointRecordDO> selectPage(ShopMemberPointRecordPageReqVO reqVO) {
        return selectPage(reqVO, new LambdaQueryWrapperX<ShopMemberPointRecordDO>()
                .eqIfPresent(ShopMemberPointRecordDO::getMemberId, reqVO.getMemberId())
                .eqIfPresent(ShopMemberPointRecordDO::getBizType, reqVO.getBizType())
                .likeIfPresent(ShopMemberPointRecordDO::getBizNo, reqVO.getBizNo())
                .orderByDesc(ShopMemberPointRecordDO::getId));
    }

}
