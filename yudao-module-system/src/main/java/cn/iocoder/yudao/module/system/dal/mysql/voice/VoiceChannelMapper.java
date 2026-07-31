package cn.iocoder.yudao.module.system.dal.mysql.voice;

import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.mybatis.core.mapper.BaseMapperX;
import cn.iocoder.yudao.framework.mybatis.core.query.LambdaQueryWrapperX;
import cn.iocoder.yudao.module.system.controller.admin.voice.vo.channel.VoiceChannelPageReqVO;
import cn.iocoder.yudao.module.system.dal.dataobject.voice.VoiceChannelDO;
import org.apache.ibatis.annotations.Mapper;

@Mapper
public interface VoiceChannelMapper extends BaseMapperX<VoiceChannelDO> {

    default PageResult<VoiceChannelDO> selectPage(VoiceChannelPageReqVO reqVO) {
        return selectPage(reqVO, new LambdaQueryWrapperX<VoiceChannelDO>()
                .likeIfPresent(VoiceChannelDO::getName, reqVO.getName())
                .eqIfPresent(VoiceChannelDO::getStatus, reqVO.getStatus())
                .eqIfPresent(VoiceChannelDO::getProvider, reqVO.getProvider())
                .betweenIfPresent(VoiceChannelDO::getCreateTime, reqVO.getCreateTime())
                .orderByDesc(VoiceChannelDO::getId));
    }

    default VoiceChannelDO selectByName(String name) {
        return selectOne(VoiceChannelDO::getName, name);
    }

}
