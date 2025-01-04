package cn.iocoder.yudao.module.member.convert.giftrecord;

import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.common.util.collection.MapUtils;
import cn.iocoder.yudao.module.member.controller.admin.giftrecord.vo.MemberGiftRecordRespVO;
import cn.iocoder.yudao.module.member.controller.app.giftrecord.vo.AppMemberGiftRecordRespVO;
import cn.iocoder.yudao.module.member.dal.dataobject.giftrecord.MemberGiftRecordDO;
import cn.iocoder.yudao.module.member.dal.dataobject.user.MemberUserDO;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;
import java.util.Map;

import static cn.iocoder.yudao.framework.common.util.collection.CollectionUtils.convertMap;

/**
 * 用户积分记录 Convert
 *
 * @author QingX
 */
@Mapper
public interface MemberGiftRecordConvert {

    MemberGiftRecordConvert INSTANCE = Mappers.getMapper(MemberGiftRecordConvert.class);

    default PageResult<MemberGiftRecordRespVO> convertPage(PageResult<MemberGiftRecordDO> pageResult, List<MemberUserDO> users) {
        PageResult<MemberGiftRecordRespVO> voPageResult = convertPage(pageResult);
        // user 拼接
        Map<Long, MemberUserDO> userMap = convertMap(users, MemberUserDO::getId);
        voPageResult.getList().forEach(record -> MapUtils.findAndThen(userMap, record.getUserId(),
                memberUserRespDTO -> record.setNickname(memberUserRespDTO.getNickname())));
        return voPageResult;
    }
    PageResult<MemberGiftRecordRespVO> convertPage(PageResult<MemberGiftRecordDO> pageResult);

}
