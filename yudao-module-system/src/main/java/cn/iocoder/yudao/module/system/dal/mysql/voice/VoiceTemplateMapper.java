package cn.iocoder.yudao.module.system.dal.mysql.voice;

import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.mybatis.core.mapper.BaseMapperX;
import cn.iocoder.yudao.framework.mybatis.core.query.LambdaQueryWrapperX;
import cn.iocoder.yudao.module.system.controller.admin.voice.vo.template.VoiceTemplatePageReqVO;
import cn.iocoder.yudao.module.system.dal.dataobject.voice.VoiceTemplateDO;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

@Mapper
public interface VoiceTemplateMapper extends BaseMapperX<VoiceTemplateDO> {

    default VoiceTemplateDO selectByCode(String code) {
        return selectOne(VoiceTemplateDO::getCode, code);
    }

    default PageResult<VoiceTemplateDO> selectPage(VoiceTemplatePageReqVO reqVO) {
        return selectPage(reqVO, new LambdaQueryWrapperX<VoiceTemplateDO>()
                .likeIfPresent(VoiceTemplateDO::getCode, reqVO.getCode())
                .likeIfPresent(VoiceTemplateDO::getName, reqVO.getName())
                .eqIfPresent(VoiceTemplateDO::getStatus, reqVO.getStatus())
                .eqIfPresent(VoiceTemplateDO::getChannelId, reqVO.getChannelId())
                .betweenIfPresent(VoiceTemplateDO::getCreateTime, reqVO.getCreateTime())
                .orderByDesc(VoiceTemplateDO::getId));
    }

    default Long selectCountByChannelId(Long channelId) {
        return selectCount(VoiceTemplateDO::getChannelId, channelId);
    }

    default List<VoiceTemplateDO> selectListByStatus(Integer status) {
        return selectList(VoiceTemplateDO::getStatus, status);
    }

}
