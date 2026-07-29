package cn.iocoder.yudao.module.system.service.voice;

import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.common.util.object.BeanUtils;
import cn.iocoder.yudao.module.system.controller.admin.voice.vo.channel.VoiceChannelPageReqVO;
import cn.iocoder.yudao.module.system.controller.admin.voice.vo.channel.VoiceChannelSaveReqVO;
import cn.iocoder.yudao.module.system.dal.dataobject.voice.VoiceChannelDO;
import cn.iocoder.yudao.module.system.dal.mysql.voice.VoiceChannelMapper;
import jakarta.annotation.Resource;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.List;

import static cn.iocoder.yudao.framework.common.exception.util.ServiceExceptionUtil.exception;
import static cn.iocoder.yudao.module.system.enums.ErrorCodeConstants.VOICE_CHANNEL_HAS_CHILDREN;
import static cn.iocoder.yudao.module.system.enums.ErrorCodeConstants.VOICE_CHANNEL_NOT_EXISTS;

/**
 * 语音渠道 Service 实现类
 *
 * @author eli
 */
@Service
@Slf4j
public class VoiceChannelServiceImpl implements VoiceChannelService {

    @Resource
    private VoiceChannelMapper voiceChannelMapper;

    @Resource
    private VoiceTemplateService voiceTemplateService;

    @Override
    public Long createVoiceChannel(VoiceChannelSaveReqVO createReqVO) {
        VoiceChannelDO channel = BeanUtils.toBean(createReqVO, VoiceChannelDO.class);
        voiceChannelMapper.insert(channel);
        return channel.getId();
    }

    @Override
    public void updateVoiceChannel(VoiceChannelSaveReqVO updateReqVO) {
        // 校验存在
        validateVoiceChannelExists(updateReqVO.getId());
        // 更新
        VoiceChannelDO updateObj = BeanUtils.toBean(updateReqVO, VoiceChannelDO.class);
        voiceChannelMapper.updateById(updateObj);
    }

    @Override
    public void deleteVoiceChannel(Long id) {
        // 校验存在
        validateVoiceChannelExists(id);
        // 校验是否有在使用该账号的模版
        if (voiceTemplateService.getVoiceTemplateCountByChannelId(id) > 0) {
            throw exception(VOICE_CHANNEL_HAS_CHILDREN);
        }
        // 删除
        voiceChannelMapper.deleteById(id);
    }

    @Override
    public void deleteVoiceChannelList(List<Long> ids) {
        // 1. 校验是否有在使用该账号的模版
        ids.forEach(id -> {
            if (voiceTemplateService.getVoiceTemplateCountByChannelId(id) > 0) {
                throw exception(VOICE_CHANNEL_HAS_CHILDREN);
            }
        });

        // 2. 批量删除
        voiceChannelMapper.deleteByIds(ids);
    }

    private VoiceChannelDO validateVoiceChannelExists(Long id) {
        VoiceChannelDO channel = voiceChannelMapper.selectById(id);
        if (channel == null) {
            throw exception(VOICE_CHANNEL_NOT_EXISTS);
        }
        return channel;
    }

    @Override
    public VoiceChannelDO getVoiceChannel(Long id) {
        return voiceChannelMapper.selectById(id);
    }

    @Override
    public List<VoiceChannelDO> getVoiceChannelList() {
        return voiceChannelMapper.selectList();
    }

    @Override
    public PageResult<VoiceChannelDO> getVoiceChannelPage(VoiceChannelPageReqVO pageReqVO) {
        return voiceChannelMapper.selectPage(pageReqVO);
    }

}
