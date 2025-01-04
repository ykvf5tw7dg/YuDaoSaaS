package cn.iocoder.yudao.module.member.dal.mysql.gift;

import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.mybatis.core.query.LambdaQueryWrapperX;
import cn.iocoder.yudao.framework.mybatis.core.mapper.BaseMapperX;
import cn.iocoder.yudao.module.member.controller.admin.gift.vo.GiftPageReqVO;
import cn.iocoder.yudao.module.member.controller.admin.gift.vo.GiftRespVO;
import cn.iocoder.yudao.module.member.dal.dataobject.gift.GiftDO;
import org.apache.ibatis.annotations.Mapper;
import cn.iocoder.yudao.module.member.controller.app.gift.vo.*;

/**
 * 礼品卡 Mapper
 *
 * @author 梁栋
 */
@Mapper
public interface GiftMapper extends BaseMapperX<GiftDO> {

    default Long selectCountByActiveId(Long activeId, Integer cardStatus) {
        return selectCount(new LambdaQueryWrapperX<GiftDO>()
                .eq(GiftDO::getActiveUserId, activeId)
                .eq(GiftDO::getStatus, cardStatus));
    }

    default GiftDO selectById(Long activeId,Long giftId) {
        return selectOne(new LambdaQueryWrapperX<GiftDO>()
                .eqIfPresent(GiftDO::getActiveUserId, activeId)
                .eqIfPresent(GiftDO::getId, giftId));
    }
    default GiftDO selectById(Long giftId) {
        return selectOne(new LambdaQueryWrapperX<GiftDO>()
            .eqIfPresent(GiftDO::getId, giftId));
    }
    default GiftDO selectEmptyByKey(String key) {
        return selectOne(new LambdaQueryWrapperX<GiftDO>()
                .eqIfPresent(GiftDO::getCardKey, key)
                .eqIfPresent(GiftDO::getStatus, 11));
    }
    default GiftDO selectActiveByKey(String key) {
        return selectOne(new LambdaQueryWrapperX<GiftDO>()
                .eqIfPresent(GiftDO::getCardKey, key)
                .eqIfPresent(GiftDO::getStatus, 21));
    }
    default PageResult<GiftDO> selectPage(AppGiftPageReqVO reqVO) {
        return selectPage(reqVO, new LambdaQueryWrapperX<GiftDO>()
                .eqIfPresent(GiftDO::getCardId, reqVO.getCardId())
                .eqIfPresent(GiftDO::getCardKey, reqVO.getCardKey())
                .likeIfPresent(GiftDO::getName, reqVO.getName())
                .eqIfPresent(GiftDO::getPrice, reqVO.getPrice())
                .betweenIfPresent(GiftDO::getValidStartTime, reqVO.getValidStartTime())
                .betweenIfPresent(GiftDO::getValidEndTime, reqVO.getValidEndTime())
                .eqIfPresent(GiftDO::getStatus, reqVO.getStatus())
                .eqIfPresent(GiftDO::getActiveUserId, reqVO.getActiveUserId())
                .betweenIfPresent(GiftDO::getActiveTime, reqVO.getActiveTime())
                .eqIfPresent(GiftDO::getUseUserId, reqVO.getUseUserId())
                .betweenIfPresent(GiftDO::getUseTime, reqVO.getUseTime())
                .eqIfPresent(GiftDO::getTakeType, reqVO.getTakeType())
                .betweenIfPresent(GiftDO::getCreateTime, reqVO.getCreateTime())
                .orderByDesc(GiftDO::getActiveTime));
    }
    default PageResult<GiftDO> selectPage(GiftPageReqVO reqVO) {
        return selectPage(reqVO, new LambdaQueryWrapperX<GiftDO>()
                .eqIfPresent(GiftDO::getCardId, reqVO.getCardId())
                .eqIfPresent(GiftDO::getCardKey, reqVO.getCardKey())
                .likeIfPresent(GiftDO::getName, reqVO.getName())
                .eqIfPresent(GiftDO::getPrice, reqVO.getPrice())
                .betweenIfPresent(GiftDO::getValidStartTime, reqVO.getValidStartTime())
                .betweenIfPresent(GiftDO::getValidEndTime, reqVO.getValidEndTime())
                .eqIfPresent(GiftDO::getStatus, reqVO.getStatus())
                .eqIfPresent(GiftDO::getActiveUserId, reqVO.getActiveUserId())
                .betweenIfPresent(GiftDO::getActiveTime, reqVO.getActiveTime())
                .eqIfPresent(GiftDO::getUseUserId, reqVO.getUseUserId())
                .betweenIfPresent(GiftDO::getUseTime, reqVO.getUseTime())
                .eqIfPresent(GiftDO::getTakeType, reqVO.getTakeType())
                .betweenIfPresent(GiftDO::getCreateTime, reqVO.getCreateTime())
                .orderByDesc(GiftDO::getActiveTime));
    }
}