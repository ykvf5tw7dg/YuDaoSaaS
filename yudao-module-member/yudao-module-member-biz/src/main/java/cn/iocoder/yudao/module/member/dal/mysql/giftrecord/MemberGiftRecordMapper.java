package cn.iocoder.yudao.module.member.dal.mysql.giftrecord;

import cn.iocoder.yudao.framework.common.pojo.PageParam;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.mybatis.core.mapper.BaseMapperX;
import cn.iocoder.yudao.framework.mybatis.core.query.LambdaQueryWrapperX;
import cn.iocoder.yudao.module.member.controller.admin.giftrecord.vo.MemberGiftRecordPageReqVO;
import cn.iocoder.yudao.module.member.controller.app.giftrecord.vo.AppMemberGiftRecordPageReqVO;
import cn.iocoder.yudao.module.member.dal.dataobject.giftrecord.MemberGiftRecordDO;
import org.apache.ibatis.annotations.Mapper;

import java.util.Set;

/**
 * 礼品卡记录 Mapper
 *
 * @author 梁栋
 */
@Mapper
public interface MemberGiftRecordMapper extends BaseMapperX<MemberGiftRecordDO> {

    default PageResult<MemberGiftRecordDO> selectPage(MemberGiftRecordPageReqVO reqVO, Set<Long> userIds) {
        return selectPage(reqVO, new LambdaQueryWrapperX<MemberGiftRecordDO>()
                .inIfPresent(MemberGiftRecordDO::getUserId, userIds)
                .eqIfPresent(MemberGiftRecordDO::getUserId, reqVO.getUserId())
                .eqIfPresent(MemberGiftRecordDO::getBizType, reqVO.getBizType())
                .likeIfPresent(MemberGiftRecordDO::getTitle, reqVO.getTitle())
                .orderByDesc(MemberGiftRecordDO::getId));
    }

    default PageResult<MemberGiftRecordDO> selectPage(Long userId, AppMemberGiftRecordPageReqVO pageReqVO) {
        return selectPage(pageReqVO, new LambdaQueryWrapperX<MemberGiftRecordDO>()
                .eq(MemberGiftRecordDO::getUserId, userId)
                .betweenIfPresent(MemberGiftRecordDO::getCreateTime, pageReqVO.getCreateTime())
                .gt(Boolean.TRUE.equals(pageReqVO.getAddStatus()),
                        MemberGiftRecordDO::getGift, 0)
                .lt(Boolean.FALSE.equals(pageReqVO.getAddStatus()),
                        MemberGiftRecordDO::getGift, 0)
                .orderByDesc(MemberGiftRecordDO::getId));
    }

}